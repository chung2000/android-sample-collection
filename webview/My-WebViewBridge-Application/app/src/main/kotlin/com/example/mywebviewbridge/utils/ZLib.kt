@file:JvmName("ZLib")
@file:JvmMultifileClass
package com.example.mywebviewbridge.utils

import android.content.Context
import android.util.Log
import android.widget.Toast
import java.io.ByteArrayOutputStream
import java.util.zip.Deflater
import java.util.zip.Inflater

class ZLib {
    //private final String TAG = "ZLib";

    /**
     * Compress a string using ZLIB.
     *
     * @return an UTF-8 encoded byte array.
     */
    fun String.zlibCompress(): ByteArray {
        val input = this.toByteArray(charset("UTF-8"))

        // Compress the bytes
        // 1 to 4 bytes/char for UTF-8
        val output = ByteArray(input.size * 4)
        val compressor = Deflater().apply {
            setInput(input)
            finish()
        }
        val compressedDataLength: Int = compressor.deflate(output)
        return output.copyOfRange(0, compressedDataLength)
    }

    fun ByteArray.zlibCompress(): ByteArray {
        val input = this;//.toByteArray(charset("UTF-8"))

        // Compress the bytes
        // 1 to 4 bytes/char for UTF-8
        val output = ByteArray(input.size * 4)
        val compressor = Deflater().apply {
            setInput(input)
            finish()
        }
        val compressedDataLength: Int = compressor.deflate(output)
        return output.copyOfRange(0, compressedDataLength)
    }

    /**
     * Decompress a byte array using ZLIB.
     *
     * @return an UTF-8 encoded string.
     */
    fun ByteArray.zlibDecompress(): String {
        val inflater = Inflater()
        val outputStream = ByteArrayOutputStream()

        return outputStream.use {
            val buffer = ByteArray(1024)

            inflater.setInput(this)

            var count = -1
            while (count != 0) {
                count = inflater.inflate(buffer)
                outputStream.write(buffer, 0, count)
            }

            inflater.end()
            outputStream.toString("UTF-8")
        }
    }

    fun ByteArray.zlibDecompressByteArray(): ByteArray {
        val inflater = Inflater()
        val outputStream = ByteArrayOutputStream()

        return outputStream.use {
            val buffer = ByteArray(1024)

            inflater.setInput(this)

            var count = -1
            while(count != 0) {
                count = inflater.inflate(buffer)
                outputStream.write(buffer, 0, count)
            }

            inflater.end()
            outputStream.toByteArray()
        }
    }

//    fun ByteArray.zlibDecompress(): ByteArray {
//        val inflater = Inflater()
//        val outputStream = ByteArrayOutputStream()
//
//        return outputStream.use {
//            val buffer = ByteArray(1024)
//
//            inflater.setInput(this)
//
//            var count = -1
//            while (count != 0) {
//                count = inflater.inflate(buffer)
//                outputStream.write(buffer, 0, count)
//            }
//
//            inflater.end()
//            outputStream.toByteArray()
//        }
//    }

    //@TEST
    companion object {
        @JvmStatic fun callStatic(context: Context, stringFromJNI: String) {
            Toast.makeText(context, "kotlin : $stringFromJNI", Toast.LENGTH_SHORT).show()
            Log.d("ZLib", "callStatic kotlin : $stringFromJNI")
        }
        fun callNonStatic() {
            Log.d("ZLib", "callNonStatic kotlin")
        }
    }
}