package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import com.appsflyer.sdk_base.referrer.Payload;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class AudioTimestampFramePositionIncorrectQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f1517a = Arrays.asList("cph1920", "cph1923", "cph2015", "cph2083");

    /* JADX INFO: renamed from: g */
    private static boolean m1509g() {
        return "oppo".equalsIgnoreCase(Build.BRAND) && f1517a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1510h() {
        return "lge".equalsIgnoreCase(Build.BRAND) && "lg-m250".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m1511i() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1512j() {
        return "realme".equalsIgnoreCase(Build.BRAND) && "rmx1941".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1513k() {
        return "Xiaomi".equalsIgnoreCase(Build.BRAND) && "Redmi 6A".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1514l() {
        return Payload.SOURCE_VIVO.equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m1515m() {
        return Payload.SOURCE_VIVO.equalsIgnoreCase(Build.BRAND) && "VIVO Y17".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m1516n() {
        return m1509g() || m1510h() || m1511i() || m1512j() || m1513k() || m1514l() || m1515m();
    }
}
