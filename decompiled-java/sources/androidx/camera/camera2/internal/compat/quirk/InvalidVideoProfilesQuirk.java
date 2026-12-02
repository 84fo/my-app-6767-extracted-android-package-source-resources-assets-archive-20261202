package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import com.appsflyer.sdk_base.referrer.Payload;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class InvalidVideoProfilesQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f1444a = Arrays.asList("pixel 4", "pixel 4a", "pixel 4a (5g)", "pixel 4 xl", "pixel 5", "pixel 5a", "pixel 6", "pixel 6a", "pixel 6 pro", "pixel 7", "pixel 7 pro");

    /* JADX INFO: renamed from: b */
    public static final List<String> f1445b = Arrays.asList("cph2417", "cph2451");

    /* JADX INFO: renamed from: c */
    public static final List<String> f1446c = Arrays.asList("cph2437", "cph2525", "pht110");

    /* JADX INFO: renamed from: g */
    public static boolean m1356g() {
        return Build.VERSION.SDK_INT == 33;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1357h() {
        return m1358i() && m1356g();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m1358i() {
        return f1445b.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1359j() {
        return m1360k() && m1356g();
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1360k() {
        return f1446c.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1361l() {
        return m1368s() || m1366q();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m1362m() {
        return m1363n() && m1361l();
    }

    /* JADX INFO: renamed from: n */
    public static boolean m1363n() {
        return f1444a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* JADX INFO: renamed from: o */
    public static boolean m1364o() {
        return Payload.SOURCE_SAMSUNG.equalsIgnoreCase(Build.BRAND) && m1368s();
    }

    /* JADX INFO: renamed from: p */
    public static boolean m1365p() {
        String str = Build.BRAND;
        if ("redmi".equalsIgnoreCase(str) || Payload.SOURCE_XIAOMI.equalsIgnoreCase(str)) {
            return m1367r() || m1368s();
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m1366q() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("td1a");
    }

    /* JADX INFO: renamed from: r */
    public static boolean m1367r() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tkq1");
    }

    /* JADX INFO: renamed from: s */
    public static boolean m1368s() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a");
    }

    /* JADX INFO: renamed from: t */
    public static boolean m1369t() {
        return m1364o() || m1362m() || m1365p() || m1357h() || m1359j();
    }
}
