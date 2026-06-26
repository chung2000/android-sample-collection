#include <jni.h>
#include <string>

//#include <string.h>
//#include "stdio.h"
//#include "assert.h"
#include "zlib.h"

extern "C" JNIEXPORT jstring JNICALL
Java_com_example_mywebviewbridge_MainActivity_stringFromJNI(
        JNIEnv* env,
        jobject /* this */) {
    std::string hello = "Hello from C++";
    return env->NewStringUTF(hello.c_str());
}




//압축, 해제
void compress() {
    //TODO
}

void uncompress() {
    //TODO
}