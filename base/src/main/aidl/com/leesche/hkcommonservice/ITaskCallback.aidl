package com.leesche.hkcommonservice;

interface ITaskCallback {
    void OnReult(int msgWhat, String msg);
    void OnRvmResult(int location, int errorCode, String result);
}