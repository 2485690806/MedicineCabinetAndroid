//package com.leesche.smartrecycling.activity;
//
//
//
//import android.app.Application;
//import android.util.Log;
//
//import com.example.myapplication1.utils.CrashHandler;
//
//import java.text.SimpleDateFormat;
//import java.util.Locale;
//
//
//public class MyApplication extends Application {
//    private static String TAG = "MyApplication";
//    private int registerFURenderNum = 0;
//    public static final String LOG_FILE_TYPE = ".txt";
//
//    private SimpleDateFormat fileNameFormat = new SimpleDateFormat("yyyyMMdd", Locale.CHINESE);
//
//    @Override
//    public void onCreate() {
//        super.onCreate();
//
//
//        //日志保存
//        CrashHandler crashHandler = new CrashHandler();
//        crashHandler.initCrashHandler(this);
//        Thread.setDefaultUncaughtExceptionHandler(crashHandler);
//
//        long current = System.currentTimeMillis();
//        String fileName = fileNameFormat.format(current) + LOG_FILE_TYPE;
//        String filePath =  "/sdcard/crash/"+fileName;
////        String filePath =  "/sdcard/crash/all_logcat.txt";
//        try {
//            Runtime.getRuntime().exec(new String[]{"logcat","-f", filePath});//日志保存
//        } catch (Exception e) {
//            Log.e("zzf_logcat",e.getMessage());
//        }
//
//    }
//
//    @Override
//    public void onTerminate() {
//        super.onTerminate();
//    }
//
//}
