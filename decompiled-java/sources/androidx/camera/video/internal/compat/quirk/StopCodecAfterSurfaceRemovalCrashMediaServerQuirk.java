package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class StopCodecAfterSurfaceRemovalCrashMediaServerQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    private static boolean m1581g() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1582h() {
        return m1581g();
    }
}
