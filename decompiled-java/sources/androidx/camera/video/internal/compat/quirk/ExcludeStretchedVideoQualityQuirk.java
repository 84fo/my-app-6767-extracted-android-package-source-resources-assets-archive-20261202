package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import p118f1.C4842x;
import p297n0.InterfaceC8520o0;

/* JADX INFO: loaded from: classes.dex */
public class ExcludeStretchedVideoQualityQuirk implements VideoQualityQuirk {
    /* JADX INFO: renamed from: g */
    public static boolean m1526g() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J260F".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1527h() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J400G".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m1528i() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J530F".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1529j() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "sm-j600g".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: k */
    private static boolean m1530k() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J710MN".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1531l() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J701F".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: m */
    private static boolean m1532m() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-G610M".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m1533n() {
        return m1526g() || m1527h() || m1528i() || m1529j() || m1531l() || m1532m() || m1530k();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    /* JADX INFO: renamed from: c */
    public boolean mo1534c(InterfaceC8520o0 interfaceC8520o0, C4842x c4842x) {
        if (m1527h()) {
            return c4842x == C4842x.f19461c || c4842x == C4842x.f19462d;
        }
        return (m1526g() || m1528i() || m1529j() || m1531l() || m1532m() || m1530k()) && c4842x == C4842x.f19461c;
    }
}
