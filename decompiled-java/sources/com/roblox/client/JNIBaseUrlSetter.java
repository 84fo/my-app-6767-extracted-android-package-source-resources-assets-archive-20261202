package com.roblox.client;

import android.util.Log;
import androidx.annotation.Keep;
import bh.C1250b1;

/* JADX INFO: loaded from: classes2.dex */
public class JNIBaseUrlSetter {

    /* JADX INFO: renamed from: a */
    public static final String f11487a = "JNIBaseUrlSetter";

    @Keep
    public static void setBaseUrl(String str) {
        Log.d(f11487a, "setBaseUrl(" + str + ")");
        C1250b1.m6740K0(str);
    }
}
