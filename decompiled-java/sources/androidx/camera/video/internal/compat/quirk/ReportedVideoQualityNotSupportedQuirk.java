package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import java.util.Arrays;
import java.util.Locale;
import p118f1.C4842x;
import p297n0.InterfaceC8520o0;

/* JADX INFO: loaded from: classes.dex */
public class ReportedVideoQualityNotSupportedQuirk implements VideoQualityQuirk, SurfaceProcessingQuirk {
    /* JADX INFO: renamed from: g */
    public static boolean m1568g() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "HMA-L29".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1569h() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "LYA-AL00".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m1570i() {
        return "Huawei".equalsIgnoreCase(Build.MANUFACTURER) && Arrays.asList("JNY-L21A", "JNY-L01A", "JNY-L21B", "JNY-L22A", "JNY-L02A", "JNY-L22B", "JNY-LX1").contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1571j() {
        return "OPPO".equalsIgnoreCase(Build.BRAND) && "PHT110".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1572k() {
        return "Vivo".equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1573l() {
        return m1568g() || m1569h() || m1572k() || m1570i() || m1571j();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    /* JADX INFO: renamed from: c */
    public boolean mo1534c(InterfaceC8520o0 interfaceC8520o0, C4842x c4842x) {
        if (m1568g() || m1569h()) {
            return c4842x == C4842x.f19462d;
        }
        if (m1572k()) {
            return c4842x == C4842x.f19460b || c4842x == C4842x.f19461c;
        }
        if (m1570i()) {
            return interfaceC8520o0.mo25311i() == 0 && (c4842x == C4842x.f19461c || c4842x == C4842x.f19460b);
        }
        return m1571j() && interfaceC8520o0.mo25311i() == 1 && c4842x == C4842x.f19462d;
    }

    @Override // androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk
    /* JADX INFO: renamed from: f */
    public boolean mo1350f() {
        return m1568g() || m1569h() || m1570i() || m1571j();
    }
}
