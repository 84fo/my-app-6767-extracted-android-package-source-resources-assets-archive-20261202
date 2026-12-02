package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class CodecStuckOnFlushQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    public static boolean m1521g() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m1522i() {
        return m1521g();
    }

    /* JADX INFO: renamed from: h */
    public boolean m1523h(String str) {
        return "video/mp4v-es".equals(str);
    }
}
