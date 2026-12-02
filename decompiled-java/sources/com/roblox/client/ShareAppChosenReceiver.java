package com.roblox.client;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bh.C1321x0;
import hk.C6209a;

/* JADX INFO: loaded from: classes2.dex */
public class ShareAppChosenReceiver extends C1321x0 {
    @Override // bh.C1321x0, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Object obj = extras.get("android.intent.extra.CHOSEN_COMPONENT");
            if (obj instanceof ComponentName) {
                C6209a.m26895b(((ComponentName) obj).getPackageName());
            }
        }
    }
}
