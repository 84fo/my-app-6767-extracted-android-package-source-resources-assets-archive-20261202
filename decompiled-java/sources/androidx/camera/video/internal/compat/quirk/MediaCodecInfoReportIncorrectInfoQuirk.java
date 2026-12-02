package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class MediaCodecInfoReportIncorrectInfoQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f1522a = Arrays.asList("lg-k430", "redmi note 4", "m2003j15sc", "m2004j19c", "rmx3231", "v2117", "sm-a032f", "moto g(20)", "sm-a035m", "v2204", "23078pnd5g", "pht110", "23053rn02l", "rmx3710", "rmx3511", "v2207", "moto e20");

    /* JADX INFO: renamed from: g */
    public static Set<Size> m1547g() {
        return m1548h() ? Collections.singleton(new Size(1920, 1080)) : Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1548h() {
        return f1522a.contains(Build.MODEL.toLowerCase(Locale.US));
    }

    /* JADX INFO: renamed from: i */
    private static boolean m1549i() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: j */
    private static boolean m1550j() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: k */
    private static boolean m1551k() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: l */
    private static boolean m1552l() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m1553m() {
        return "Redmi".equalsIgnoreCase(Build.BRAND) && "Redmi Note 8 Pro".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m1554n() {
        return "LGE".equalsIgnoreCase(Build.BRAND) && "LG-X230".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m1555o() {
        return "infinix".equalsIgnoreCase(Build.BRAND) && "infinix x650".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m1556p() {
        return m1551k() || m1550j() || m1555o() || m1554n() || m1549i() || m1553m() || m1552l() || m1548h();
    }
}
