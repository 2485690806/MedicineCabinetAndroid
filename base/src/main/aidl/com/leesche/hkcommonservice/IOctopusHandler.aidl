package com.leesche.hkcommonservice;
import com.leesche.hkcommonservice.ITaskCallback;

interface IOctopusHandler {
    void copyOctopusFileToSdcard();
    void loadLib();
    int initCommIO();
    int timeVer();
    int reset();
    int portClose();
    int writeID(long ID);
    int pollEx(int com, int timeout);
//    int deduct(int amount, long receiptNumber);
//    int addValue(int amount, long receiptNumber)
    int addFund(int amount, long receiptNumber);
    int xFile();
    int getExtraInfo(int com, int param);
    String getLibVer();
    void registerCallback(ITaskCallback cb);
    void unregisterCallback(ITaskCallback cb);
}