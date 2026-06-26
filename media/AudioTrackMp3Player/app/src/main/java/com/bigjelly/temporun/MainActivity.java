package com.bigjelly.temporun;

import android.app.Activity;
import android.content.res.AssetManager;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

import javazoom.jl.decoder.Bitstream;
import javazoom.jl.decoder.Decoder;
import javazoom.jl.decoder.Header;
import javazoom.jl.decoder.SampleBuffer;


public class MainActivity extends Activity {

    private Decoder mDecoder;
    private AudioTrack mAudioTrack;
    private AudioTrack at;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button streaming = findViewById(R.id.streaming);
        Button assets    = findViewById(R.id.assets);

        streaming.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playStreaming();
            }
        });

        assets.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    playAsset("stay_with_me.mp3");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

    }

    @Override
    protected void onPause() {
        super.onPause();

        if(mAudioTrack != null) {
            mAudioTrack.stop();
        }
        if(at != null) {
            at.stop();
            at.release();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if(mAudioTrack != null) {
            mAudioTrack.stop();
        }
        if(at != null) {
            at.stop();
            at.release();
        }

    }




    private void playStreaming() {
        final int sampleRate = 44100;
        final int minBufferSize = AudioTrack.getMinBufferSize(sampleRate,
                AudioFormat.CHANNEL_OUT_STEREO,
                AudioFormat.ENCODING_PCM_16BIT);

        mAudioTrack = new AudioTrack(AudioManager.STREAM_MUSIC,
                sampleRate,
                AudioFormat.CHANNEL_OUT_STEREO,
                AudioFormat.ENCODING_PCM_16BIT,
                minBufferSize,
                AudioTrack.MODE_STREAM);

        mDecoder = new Decoder();
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    InputStream in = new URL("http://icecast.omroep.nl:80/radio1-sb-mp3")
                            .openConnection()
                            .getInputStream();
                    Bitstream bitstream = new Bitstream(in);

                    final int READ_THRESHOLD = 2147483647;
                    int framesReaded = 0;

                    Header header;
                    for(; framesReaded++ <= READ_THRESHOLD && (header = bitstream.readFrame()) != null;) {
                        SampleBuffer sampleBuffer = (SampleBuffer) mDecoder.decodeFrame(header, bitstream);
                        short[] buffer = sampleBuffer.getBuffer();
                        mAudioTrack.write(buffer, 0, buffer.length);
                        bitstream.closeFrame();
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        thread.start();

        mAudioTrack.play();
    }

    private void playAsset(String filePath) throws IOException {
        PlayAssetShortAudioFileViaAudioTrack(filePath);
    }
    private void PlayAssetShortAudioFileViaAudioTrack(String filePath) throws IOException
    {
        // We keep temporarily filePath globally as we have only two sample sounds now..
        if (filePath==null)
            return;

        AssetManager assetMgr = getAssets();
        InputStream is = assetMgr.open(filePath);


        //Reading the file..
        int size = is.available();
        byte[] byteData = null;
        if (size > 0) {
            byteData = new byte[size*2];
            is.read(byteData);
        }

        // Set and push to audio track..
        //int intSize = android.media.AudioTrack.getMinBufferSize(8000, AudioFormat.CHANNEL_CONFIGURATION_MONO, AudioFormat.ENCODING_PCM_8BIT);
        //AudioTrack at = new AudioTrack(AudioManager.STREAM_MUSIC, 8000, AudioFormat.CHANNEL_CONFIGURATION_MONO, AudioFormat.ENCODING_PCM_8BIT, intSize, AudioTrack.MODE_STREAM);

        final int sampleRate = 44100;
        final int intSize = AudioTrack.getMinBufferSize(sampleRate,
                AudioFormat.CHANNEL_OUT_STEREO,
                AudioFormat.ENCODING_MP3);

        at = new AudioTrack(AudioManager.STREAM_MUSIC,
                sampleRate,
                AudioFormat.CHANNEL_OUT_STEREO,
                AudioFormat.ENCODING_MP3,
                intSize,
                AudioTrack.MODE_STREAM);

        if (at!=null) {
            at.play();
            // Write the byte array to the track
            at.write(byteData, 0, byteData.length);
            at.stop();
            at.release();
        }
        else {
            Log.d("TCAudio", "audio track is not initialised ");
        }
    }
}
