package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class AudioEncoderIgnoresInputTimestampQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    public static boolean m1507g() {
        return "Sony".equalsIgnoreCase(Build.BRAND) && "G3125".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1508h() {
        return m1507g();
    }
}
