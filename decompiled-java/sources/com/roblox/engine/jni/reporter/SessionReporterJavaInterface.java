package com.roblox.engine.jni.reporter;

import androidx.annotation.Keep;
import p596yk.C13285b;
import p596yk.InterfaceC13284a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class SessionReporterJavaInterface {
    private static InterfaceC13284a sImplementation = new C13285b();

    public static String getAppVersion() {
        return sImplementation.mo46697e();
    }

    public static String getFilesDir() {
        return sImplementation.mo46693a();
    }

    public static String getLastLoggedInUser() {
        return sImplementation.mo46696d();
    }

    public static String getLastLoggedInUserId() {
        return sImplementation.mo46695c();
    }

    public static void sendSessionReport(String str, String str2) {
        sImplementation.mo46694b(str, str2);
    }

    public static void setEventTrackingGoogleAnalytics(String str, String str2, String str3, long j10) {
        sImplementation.mo46698f(str, str2, str3, j10);
    }

    public static void setImplementation(InterfaceC13284a interfaceC13284a) {
        if (interfaceC13284a != null) {
            sImplementation = interfaceC13284a;
        }
    }
}
