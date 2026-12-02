package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class CameraUseInconsistentTimebaseQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f1518a = new HashSet(Arrays.asList("samsungexynos7570", "samsungexynos7870", "qcom"));

    /* JADX INFO: renamed from: b */
    public static final Set<String> f1519b = new HashSet(Arrays.asList("sm4350", "sm6375", "sm7325"));

    /* JADX INFO: renamed from: c */
    public static final Set<String> f1520c = new HashSet(Arrays.asList("m2007j20cg", "m2007j20ct"));

    /* JADX INFO: renamed from: g */
    private static boolean m1517g() {
        return f1520c.contains(Build.MODEL.toLowerCase());
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1518h() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && f1518a.contains(Build.HARDWARE.toLowerCase());
    }

    /* JADX INFO: renamed from: i */
    public static boolean m1519i() {
        return m1520j() || m1518h() || m1517g();
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1520j() {
        return Build.VERSION.SDK_INT >= 31 && f1519b.contains(Build.SOC_MODEL.toLowerCase());
    }
}
