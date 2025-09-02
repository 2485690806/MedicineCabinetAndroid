// IRemoteApi.aidl
package com.leesche.smartrecycling.service;


interface IRemoteApi {

     /*
      * 启动监听
      */
     void join(IBinder token);

     /**
      * 断开监听
      */
     void leave(IBinder token);

     /**
      * 发送心跳
      */
     void sendHeartbeat();

     /**
      * 允许上传未上报的投递记录
      */
     void startUploadDeliveryInfo(String device_token, boolean allow);

     /**
      * 设置更新人脸路径
      */
     void setUpdateFacePath(String facePath);

     /**
       * 设置OssEntity
       */
     void setOssEntity(String ossEntity);
}
