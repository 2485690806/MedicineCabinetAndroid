// IDetectInterface.aidl
package com.herohan.rknn_yolov5;

// Declare any non-default types here with import statements

import com.herohan.rknn_yolov5.IRemoteCallback; // 确保这行存在
interface IDetectInterface {
    /**
     * Demonstrates some basic types that you can use as parameters
     * and return values in AIDL.
     */
    void basicTypes(int anInt, long aLong, boolean aBoolean, float aFloat,
            double aDouble, String aString);


    String getDetect(String url, boolean isChangeImg);

    String getAiAppVersion();

    byte[] sendAndReceiveBytes(in byte[] data);


    // 客户端调用服务端的方法
    void registerCallback(IRemoteCallback callback);

    void unregisterCallback(IRemoteCallback callback);
}