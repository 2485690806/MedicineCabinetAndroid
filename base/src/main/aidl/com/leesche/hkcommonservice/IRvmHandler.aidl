package com.leesche.hkcommonservice;
import com.leesche.hkcommonservice.ITaskCallback;

interface IRvmHandler {
    void initDev(int type);
    void upgradeFW(String upgradeUrl, int portNum);
    boolean openOrCloseEntrance(int entranceId, boolean isOpen);
    boolean testOpenOrCloseCrashMotor(boolean isOpen);
    boolean sendOtherControlCmd(int value);
    boolean getDistanceByDisId(int disID);
    boolean getWeightByWId(int wid);
    boolean getRvmStatus();
    boolean openOrCloseRearDoor(boolean isOpen);
    boolean issueInspectionResult(int entranceId, int result);
    int getRearDoorStatus(long timeout);
    void startUpSpary(int timeLength);
    void deInitDev();
    void registerCallback(ITaskCallback cb);
    void unregisterCallback(ITaskCallback cb);
}