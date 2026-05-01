package com.xz.bt.mcu.android;

import android.app.Application;
import android.os.Environment;
import android.util.Log;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BTApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            try {
                File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "bt_crash_logs");
                if (!dir.exists()) dir.mkdirs();
                String time = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault()).format(new Date());
                File file = new File(dir, "crash_" + time + ".txt");
                PrintWriter pw = new PrintWriter(new FileWriter(file));
                pw.println("Time: " + new Date().toString());
                pw.println("Device: " + android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL);
                pw.println("Android: " + android.os.Build.VERSION.RELEASE + " (API " + android.os.Build.VERSION.SDK_INT + ")");
                pw.println();
                throwable.printStackTrace(pw);
                pw.close();
                Log.e("BTApp", "Crash saved: " + file.getAbsolutePath());
            } catch (Exception e2) {
                Log.e("BTApp", "Crash log failed", e2);
            }
            android.os.Process.killProcess(android.os.Process.myPid());
            System.exit(1);
        });
    }
}
