package com.xz.bt.mcu.android;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.List;

public class SplashActivity extends Activity {

    private static final int PERMISSION_REQUEST_CODE = 1023;
    private boolean hasPendingJump = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 上报服务已停用
        // Intent intent = new Intent(this, ReportService.class);
        // startService(intent);

        setContentView(R.layout.splash_layout);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            checkAndRequestPermissions();
        } else {
            delayThenJump();
        }
    }

    private void checkAndRequestPermissions() {
        List<String> needed = new ArrayList<>();

        if (Build.VERSION.SDK_INT >= 31) {
            if (checkSelfPermission(Manifest.permission.BLUETOOTH_SCAN) != PackageManager.PERMISSION_GRANTED)
                needed.add(Manifest.permission.BLUETOOTH_SCAN);
            if (checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED)
                needed.add(Manifest.permission.BLUETOOTH_CONNECT);
        }

        if (Build.VERSION.SDK_INT >= 29) {
            if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)
                needed.add(Manifest.permission.ACCESS_FINE_LOCATION);
        } else {
            if (checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED)
                needed.add(Manifest.permission.ACCESS_COARSE_LOCATION);
            if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED)
                needed.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }

        if (needed.isEmpty()) {
            delayThenJump();
        } else {
            requestPermissions(needed.toArray(new String[0]), PERMISSION_REQUEST_CODE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != PERMISSION_REQUEST_CODE) return;

        List<String> denied = new ArrayList<>();
        for (int i = 0; i < grantResults.length; i++) {
            if (grantResults[i] != PackageManager.PERMISSION_GRANTED) {
                String p = permissions[i];
                String label;
                if (p.contains("BLUETOOTH_SCAN")) label = "蓝牙扫描";
                else if (p.contains("BLUETOOTH_CONNECT")) label = "蓝牙连接";
                else if (p.contains("ACCESS_FINE_LOCATION") || p.contains("ACCESS_COARSE_LOCATION")) label = "位置";
                else if (p.contains("STORAGE")) label = "存储";
                else label = p;
                denied.add(label);
            }
        }

        if (denied.isEmpty()) {
            delayThenJump();
        } else {
            StringBuilder sb = new StringBuilder();
            for (String d : denied) {
                sb.append("  · ").append(d).append("\n");
            }
            String msg = "缺少以下权限，蓝牙调试功能将无法正常使用：\n\n" + sb + "\n是否前往设置手动开启？";

            new MaterialAlertDialogBuilder(this)
                    .setTitle("需要权限")
                    .setMessage(msg)
                    .setPositiveButton("去设置", (dialog, which) -> {
                        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                        intent.setData(Uri.parse("package:" + getPackageName()));
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("取消", (dialog, which) -> finish())
                    .setCancelable(false)
                    .show();
        }
    }

    private void delayThenJump() {
        hasPendingJump = true;
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (hasPendingJump && !isFinishing()) {
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
                finish();
            }
        }, 600);
    }

    @Override
    protected void onPause() {
        super.onPause();
        hasPendingJump = false;
    }

    @Override
    public void onBackPressed() {
    }
}
