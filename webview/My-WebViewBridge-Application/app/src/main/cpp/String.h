//
// Created by chung on 2022-12-15.
//

#ifndef MY_WEBVIEWBRIDGE_APPLICATION_STRING_H
#define MY_WEBVIEWBRIDGE_APPLICATION_STRING_H

#include <iostream>
#include <string>
using namespace std;

std::string a = "";

class String {
  String(); //생성자
  ~String(); //소멸자
  int length();
  int size();
  String replace(CharSequence target, CharSequence replacement);
  void replaceAll();
  boolean equals(Object anObject);
  String[] split(String regex);
  string substr (size_t pos = 0, size_t len = npos) const;
  string substring (size_t pos = 0, size_t len = npos);
  std::size_t find("live"); 
};

String::String() { //생성자
}

String::~String() { //소멸자
}

int String::length() {
	return 0;
}

int String::size() {
	return 0;
}

String String::replace(CharSequence target, CharSequence replacement) {
	//cout << "이름: " << name << ", 나이: " << age << ", 취미: " << hobby << endl;
  return "";
}

String String::replaceAll(CharSequence target, CharSequence replacement) {
	//cout << "이름: " << name << ", 나이: " << age << ", 취미: " << hobby << endl;
  return "";
}

boolean String::equals(Object anObject) {
  return false;
}

public String[] split(String regex) {
  return split(regex, 0);
}

public String[] split(String regex, int limit) {
  String[] fast = {};
  
  return fast;
}

string substr (size_t pos = 0, size_t len = npos) {
}

string substring (size_t pos = 0, size_t len = npos) {
  return substr(pos, npos);
}


std::size_t find("live") {
}
#endif //MY_WEBVIEWBRIDGE_APPLICATION_STRING_H
