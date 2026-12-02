package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import com.appsflyer.sdk_base.referrer.Payload;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p297n0.C8558v3;
import p297n0.InterfaceC8479g3;
import p297n0.SurfaceConfig;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final C8558v3 f1431a = m1326g();

    /* JADX INFO: renamed from: b */
    public static final C8558v3 f1432b = m1327h();

    /* JADX INFO: renamed from: c */
    public static final Set<String> f1433c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"));

    /* JADX INFO: renamed from: d */
    public static final Set<String> f1434d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"));

    /* JADX INFO: renamed from: g */
    public static C8558v3 m1326g() {
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.YUV;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, SurfaceConfig.b.f32723c));
        c8558v3.m35181a(SurfaceConfig.m35190c(SurfaceConfig.d.PRIV, SurfaceConfig.b.f32726f));
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, SurfaceConfig.b.f32733m));
        return c8558v3;
    }

    /* JADX INFO: renamed from: h */
    public static C8558v3 m1327h() {
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, SurfaceConfig.b.f32726f));
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, SurfaceConfig.b.f32723c));
        c8558v3.m35181a(SurfaceConfig.m35190c(SurfaceConfig.d.YUV, SurfaceConfig.b.f32733m));
        return c8558v3;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1328k() {
        String str = Build.DEVICE;
        return "heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1329l() {
        return m1328k() || m1330m() || m1331n();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m1330m() {
        if (!Payload.SOURCE_GOOGLE.equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return f1433c.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m1331n() {
        if (!Payload.SOURCE_SAMSUNG.equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator<String> it = f1434d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public List<C8558v3> m1332i(String str) {
        if (m1328k()) {
            return m1333j(str);
        }
        return (m1330m() || m1331n()) ? Collections.singletonList(f1432b) : Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: j */
    public final List<C8558v3> m1333j(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("1")) {
            arrayList.add(f1431a);
        }
        return arrayList;
    }
}
