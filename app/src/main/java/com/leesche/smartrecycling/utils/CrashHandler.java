//package com.leesche.smartrecycling.utils;
//
//import android.app.AlarmManager;
//import android.app.PendingIntent;
//import android.content.Context;
//import android.content.Intent;
//import android.content.pm.PackageInfo;
//import android.content.pm.PackageManager;
//import android.os.Build;
//import android.os.Environment;
//import android.util.Log;
//
//import com.alibaba.fastjson.JSON;
//
//import java.io.File;
//import java.io.FileOutputStream;
//import java.io.PrintWriter;
//import java.io.StringWriter;
//import java.io.Writer;
//import java.lang.reflect.Field;
//import java.text.DateFormat;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//
//public class CrashHandler implements Thread.UncaughtExceptionHandler {
//
//    public static CrashHandler mAppCrashHandler;
//
//    private Thread.UncaughtExceptionHandler mDefaultHandler;
//
//    private MyApplication mAppContext;
//
//    //-- -------------------------------
//    public static final String TAG = "CrashHandler";
//    // 系统默认的UncaughtException处理类
//    //private Thread.UncaughtExceptionHandler mDefaultHandler;
//    // CrashHandler实例
//    private static CrashHandler INSTANCE = new CrashHandler();
//    // 程序的Context对象
//    private Context mContext;
//    // 用来存储设备信息和异常信息
//    private Map<String, String> infos = new HashMap<String, String>();
//    // 用于格式化日期,作为日志文件名的一部分
//    private DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
//
//
//
//    public void initCrashHandler(MyApplication application) {
//        this.mAppContext = application;
//
//        mContext = application;
//
//        // 获取系统默认的UncaughtException处理器
//        mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
//        Thread.setDefaultUncaughtExceptionHandler(this);
//    }
//
//    public static CrashHandler getInstance() {
//        if (mAppCrashHandler == null) {
//            mAppCrashHandler = new CrashHandler();
//        }
//        return mAppCrashHandler;
//    }
//
//    @Override
//    public void uncaughtException(Thread thread, Throwable ex) {
//        if (!handleException(ex) && mDefaultHandler != null) {
//            // 如果用户没有处理则让系统默认的异常处理器来处理
//            mDefaultHandler.uncaughtException(thread, ex);
//        } else {
//            AlarmManager mgr = (AlarmManager) mAppContext.getSystemService(Context.ALARM_SERVICE);
//
//            Intent intent = new Intent(mAppContext, ActivityBuy.class);
//            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//            intent.putExtra("crash", true);
//            PendingIntent restartIntent = PendingIntent.getActivity(mAppContext, 0, intent, PendingIntent.FLAG_ONE_SHOT | PendingIntent.FLAG_IMMUTABLE);
//            mgr.set(AlarmManager.RTC, System.currentTimeMillis() + 1000, restartIntent); // 1秒钟后重启应用
//
//            android.os.Process.killProcess(android.os.Process.myPid());
//            System.exit(0);
//            System.gc();
//        }
//    }
//
//    /**
//     * 错误处理,收集错误信息 发送错误报告等操作均在此完成.
//     * @param ex
//     * @return true:如果处理了该异常信息;否则返回false.
//     */
//    private boolean handleException(Throwable ex) {
//        if (ex == null) {
//            return false;
//        }
//        /* 自定义处理错误信息开始 */
//
//        // 收集设备参数信息
//        //collectDeviceInfo(mContext);
//        // 保存日志文件
//        saveCrashInfo2File(ex);
//
//        /* 自定义处理错误信息结束 */
//
//        return true;
//    }
//
//    /**
//     * 收集设备参数信息
//     */
//    public void collectDeviceInfo(Context ctx) {
//        try {
//            PackageManager pm = ctx.getPackageManager();
//            PackageInfo pi = pm.getPackageInfo(ctx.getPackageName(), PackageManager.GET_ACTIVITIES);
//            if (pi != null) {
//                String versionName = pi.versionName == null ? "null" : pi.versionName;
//                String versionCode = pi.versionCode + "";
//                infos.put("versionName", versionName);
//                infos.put("versionCode", versionCode);
//            }
//        } catch (PackageManager.NameNotFoundException e) {
//            Log.e(TAG, "an error occured when collect package info", e);
//        }
//        Field[] fields = Build.class.getDeclaredFields();
//        for (Field field : fields) {
//            try {
//                field.setAccessible(true);
//                infos.put(field.getName(), field.get(null).toString());
//                Log.d(TAG, field.getName() + " : " + field.get(null));
//            } catch (Exception e) {
//                Log.e(TAG, "an error occured when collect crash info", e);
//            }
//        }
//    }
//
//    /**
//     * 保存错误信息到文件中，需要有对SD的读写权限！
//     *
//     * @param ex
//     * @return 返回文件名称, 便于将文件传送到服务器
//     */
//    private String saveCrashInfo2File(Throwable ex) {
//        Log.d(TAG, "saveCrashInfo2File: "+ JSON.toJSONString(ex));
//        StringBuffer sb = new StringBuffer();
//        for (Map.Entry<String, String> entry : infos.entrySet()) {
//            String key = entry.getKey();
//            String value = entry.getValue();
//            sb.append(key + "=" + value + "\n");
//        }
//        Writer writer = new StringWriter();
//        PrintWriter printWriter = new PrintWriter(writer);
//        ex.printStackTrace(printWriter);
//        Throwable cause = ex.getCause();
//        while (cause != null) {
//            cause.printStackTrace(printWriter);
//            cause = cause.getCause();
//        }
//        printWriter.close();
//        String result = writer.toString();
//        sb.append(result);
////        uploadLog(sb.toString());//上传日志到服务端
//        try {
//            long timestamp = System.currentTimeMillis();
//            String time = formatter.format(new Date());
//            String fileName = "crash-" + time + "-" + timestamp + ".log"; // 崩溃日志的文件
//            if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
//                String path = "/sdcard/crash/"; // 崩溃日志的存储路径
//                File dir = new File(path);
//                if (!dir.exists()) {
//                    dir.mkdirs();
//                }
//                FileOutputStream fos = new FileOutputStream(path + fileName);
//                fos.write(sb.toString().getBytes());
//                fos.flush();
//                fos.close();
//            }
//            return fileName;
//        } catch (Exception e) {
//            Log.e(TAG, "an error occured while writing file...", e);
//        }
//        return null;
//    }
//
////    public static void uploadLog(String log){
////
////        RequestParams params = new RequestParams("http://yexd5r.natappfree.cc/device_log/addLog");
////        params.addBodyParameter("deviceId","test01");
////        params.addBodyParameter("log",log);
////        x.http().post(params, new Callback.ProgressCallback<String>() {
////            @Override
////            public void onWaiting() {
////
////            }
////
////            @Override
////            public void onStarted() {
////
////            }
////
////            @Override
////            public void onLoading(long total, long current, boolean isDownloading) {
////
////            }
////
////            @Override
////            public void onSuccess(String result) {
////
////            }
////
////            @Override
////            public void onError(Throwable ex, boolean isOnCallback) {
////               Log.e("CrashHandler",ex.getMessage());
////            }
////
////            @Override
////            public void onCancelled(CancelledException cex) {
////
////            }
////
////            @Override
////            public void onFinished() {
////
////            }
////        });
////    }
//}
