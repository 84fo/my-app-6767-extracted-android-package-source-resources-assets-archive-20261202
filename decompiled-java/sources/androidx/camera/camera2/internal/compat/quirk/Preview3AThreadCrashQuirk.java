package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class Preview3AThreadCrashQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    public static boolean m1377g() {
        return "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE);
    }
}
