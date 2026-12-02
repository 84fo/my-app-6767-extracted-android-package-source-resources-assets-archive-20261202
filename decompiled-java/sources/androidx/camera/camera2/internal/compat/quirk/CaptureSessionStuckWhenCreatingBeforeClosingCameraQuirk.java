package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import p001a0.C0008c0;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    public static boolean m1297g(C0008c0 c0008c0) {
        return m1298h(c0008c0);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1298h(C0008c0 c0008c0) {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && c0008c0.m10b().equals("1");
    }
}
