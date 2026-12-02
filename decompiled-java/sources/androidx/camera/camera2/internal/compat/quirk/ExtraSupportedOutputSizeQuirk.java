package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedOutputSizeQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: i */
    public static boolean m1322i() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1323j() {
        return m1322i();
    }

    /* JADX INFO: renamed from: g */
    public Size[] m1324g(int i10) {
        return (i10 == 34 && m1322i()) ? m1325h() : new Size[0];
    }

    /* JADX INFO: renamed from: h */
    public final Size[] m1325h() {
        return new Size[]{new Size(1440, 1080), new Size(960, 720)};
    }
}
