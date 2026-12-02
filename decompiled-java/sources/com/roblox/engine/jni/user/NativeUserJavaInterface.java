package com.roblox.engine.jni.user;

import androidx.annotation.Keep;
import p626zk.C13866a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class NativeUserJavaInterface {
    private static C13866a sImplementation;

    public static String getAlternateName() {
        return sImplementation.mo46699a();
    }

    public static String getDisplayName() {
        return sImplementation.mo46700b();
    }

    public static boolean getHasRobloxSubscription() {
        return sImplementation.mo46705h();
    }

    public static boolean getIsUnder13() {
        return sImplementation.mo46706i();
    }

    public static int getMembershipType() {
        return sImplementation.mo46701c();
    }

    public static String getPlatformName() {
        return sImplementation.m52475d();
    }

    public static String getTheme() {
        return sImplementation.mo46702e();
    }

    public static long getUserId() {
        return sImplementation.mo46703f();
    }

    public static String getUsername() {
        return sImplementation.mo46704g();
    }

    public static void setImplementation(C13866a c13866a) {
        if (c13866a != null) {
            sImplementation = c13866a;
        }
    }
}
