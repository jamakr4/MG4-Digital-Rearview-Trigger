package com.jan.mg4digitalrearviewtrigger;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final String ACTION_SET_DIGITAL_REARVIEW =
            "com.drivehub.kamera.action.SET_DIGITAL_REARVIEW";
    private static final String TARGET_PACKAGE = "com.drivehub.kamera";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        sendDigitalRearviewTrigger();
        finish();
        overridePendingTransition(0, 0);
    }

    private void sendDigitalRearviewTrigger() {
        PackageManager pm = getPackageManager();
        try {
            pm.getPackageInfo(TARGET_PACKAGE, 0);
        } catch (PackageManager.NameNotFoundException e) {
            return;
        }

        Intent intent = new Intent(ACTION_SET_DIGITAL_REARVIEW);
        intent.setPackage(TARGET_PACKAGE);
        List<ResolveInfo> receivers = pm.queryBroadcastReceivers(intent, 0);
        if (receivers == null || receivers.isEmpty()) {
            return;
        }
        sendBroadcast(intent);
    }
}
