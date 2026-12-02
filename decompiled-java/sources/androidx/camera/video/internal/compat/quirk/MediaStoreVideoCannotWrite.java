package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class MediaStoreVideoCannotWrite implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    public static boolean m1558g() {
        return "itel".equalsIgnoreCase(Build.BRAND) && "itel w6004".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1559h() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m1560i() {
        return m1559h() || m1558g();
    }
}
