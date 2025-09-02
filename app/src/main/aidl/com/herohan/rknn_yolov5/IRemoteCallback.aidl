package com.herohan.rknn_yolov5;


interface IRemoteCallback {
    // 服务端回调客户端的方法
    void onResponse(String response);
    void onResponseBytes(inout  byte[] response);

}