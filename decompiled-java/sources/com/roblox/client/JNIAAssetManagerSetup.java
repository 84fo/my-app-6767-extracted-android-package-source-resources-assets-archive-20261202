package com.roblox.client;

import android.content.Context;
import android.content.res.AssetManager;
import p340ok.C9721q;

/* JADX INFO: loaded from: classes2.dex */
public class JNIAAssetManagerSetup {

    /* JADX INFO: renamed from: a */
    public static final String f11485a = "JNIAAssetManagerSetup";

    /* JADX INFO: renamed from: a */
    public static void m15162a(Context context) {
        C9721q.m38942b(f11485a, "Initialize Android AssetReader");
        initNative(context.getAssets());
    }

    private static native void initNative(AssetManager assetManager);
}
