package com.roblox.engine.jni.locale;

import androidx.annotation.Keep;
import p565xk.C12875a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class NativeLocaleJavaInterface {
    private static C12875a sImplementation = new C12875a();

    public static String getGameLocale() {
        return sImplementation.mo46690a();
    }

    public static String getLocale() {
        return sImplementation.mo46691b();
    }

    public static String getRobloxLocale() {
        return sImplementation.mo46692c();
    }

    public static void setImplementation(C12875a c12875a) {
        sImplementation = c12875a;
    }
}
