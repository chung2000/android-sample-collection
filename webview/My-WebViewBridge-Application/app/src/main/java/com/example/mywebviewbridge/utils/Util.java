package com.example.mywebviewbridge.utils;

import android.util.Base64OutputStream;
import android.util.Log;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

public class Util {

    private static final String TAG = Util.class.getSimpleName();

    //@TEST
    public static void testCompressDecompress() {
        compress();
    }

    //압축
    public static void compress() {
        try {
            // Encode a String into bytes
            //String inputString = "blahblahblah";
            //String inputString = "abcdefghijklmnopqrstuvwxyz";
            String inputString = TestText.Script;//1600 byte 문자열
            Log.d(TAG, "inputString length= " + inputString.length());

            byte[] input = inputString.getBytes("UTF-8");

            // Compress the bytes
            //ByteBuffer byteBuffer = ByteBuffer.allocate(545950);
            ByteBuffer byteBuffer = ByteBuffer.wrap(inputString.getBytes(StandardCharsets.UTF_8));
            //byte[] output = byteBuffer.array();
            byte[] output = new byte[6800];
            Deflater compresser = new Deflater();
            compresser.setInput(input);
            compresser.finish();
            int compressedDataLength = compresser.deflate(output);
            compresser.end();
            Log.d(TAG, "compressedDataLength= " + compressedDataLength);
            //String converted = new String(output, StandardCharsets.UTF_8);
            //Log.d(TAG, "converted output= " + converted);


            String base64Encoded = null;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                base64Encoded = Base64.getEncoder().encodeToString(inputString.getBytes(StandardCharsets.UTF_8));
            }
            Log.d(TAG, "base64Encoded length= " + base64Encoded.length());
            Log.d(TAG, "base64Encoded= " + base64Encoded);



            //@TEST
            byte[] gizpCompress = null;
            try {
                gizpCompress = GZIPExample.gzipCompress(inputString);
            } catch (IOException e) {
                e.printStackTrace();
            }
            Log.d(TAG, "gizpCompress length= " + gizpCompress.length);
            //Log.d(TAG, "gizpCompress= " + gizpCompress);



            //@TEST
            String base64Encoded2 = null;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                base64Encoded2 = Base64.getEncoder().encodeToString(gizpCompress);
            }
            Log.d(TAG, "base64Encoded2 length= " + base64Encoded2.length());
            Log.d(TAG, "base64Encoded2= " + base64Encoded2);



            // Decompress the bytes
            Inflater decompresser = new Inflater();
            decompresser.setInput(output, 0, compressedDataLength);
            byte[] result = new byte[6800];
            int resultLength = decompresser.inflate(result);
            decompresser.end();

            // Decode the bytes into a String
            String outputString = new String(result, 0, resultLength, "UTF-8");
            Log.d(TAG, "outputString= " + outputString);
            Log.d(TAG, "outputString length= " + outputString.length());
        } catch(java.io.UnsupportedEncodingException ex) {
            // handle
        } catch (java.util.zip.DataFormatException ex) {
            // handle
        }
    }

    //압축 해제
    public static void uncompress() {

    }
}
