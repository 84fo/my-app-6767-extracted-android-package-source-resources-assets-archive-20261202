package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p144g0.C5555r1;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class ExcludedSupportedSizesQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: p */
    public static boolean m1301p() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "HWANE".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m1302q() {
        if (!"Nokia".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String str = Build.DEVICE;
        return "B2N".equalsIgnoreCase(str) || "B2N_sprout".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m1303r() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m1304s() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m1305t() {
        return "REDMI".equalsIgnoreCase(Build.BRAND) && "joyeuse".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m1306u() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "a05s".equalsIgnoreCase(Build.DEVICE) && Build.MODEL.toUpperCase().contains("SM-A057");
    }

    /* JADX INFO: renamed from: v */
    public static boolean m1307v() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "J7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m1308w() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m1309x() {
        return m1303r() || m1304s() || m1301p() || m1308w() || m1307v() || m1305t() || m1306u() || m1302q();
    }

    /* JADX INFO: renamed from: g */
    public List<Size> m1310g(String str, int i10) {
        if (m1303r()) {
            return m1313j(str, i10);
        }
        if (m1304s()) {
            return m1314k(str, i10);
        }
        if (m1301p()) {
            return m1311h(str, i10, null);
        }
        if (m1308w()) {
            return m1318o(str, i10, null);
        }
        if (m1307v()) {
            return m1317n(str, i10, null);
        }
        if (m1305t()) {
            return m1315l(str, i10);
        }
        if (m1306u()) {
            return m1316m(i10);
        }
        if (m1302q()) {
            return m1312i(i10);
        }
        C5555r1.m25300l("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: h */
    public final List<Size> m1311h(String str, int i10, Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && (i10 == 34 || i10 == 35 || cls != null)) {
            arrayList.add(new Size(720, 720));
            arrayList.add(new Size(400, 400));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final List<Size> m1312i(int i10) {
        ArrayList arrayList = new ArrayList();
        if (i10 == 35) {
            arrayList.add(new Size(4032, 3024));
            arrayList.add(new Size(4000, 3000));
            arrayList.add(new Size(3264, 2448));
            arrayList.add(new Size(3200, 2400));
            arrayList.add(new Size(3024, 3024));
            arrayList.add(new Size(2976, 2976));
            arrayList.add(new Size(2448, 2448));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final List<Size> m1313j(String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final List<Size> m1314k(String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final List<Size> m1315l(String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(9280, 6944));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final List<Size> m1316m(int i10) {
        ArrayList arrayList = new ArrayList();
        if (i10 == 35) {
            arrayList.add(new Size(3840, 2160));
            arrayList.add(new Size(3264, 2448));
            arrayList.add(new Size(3200, 2400));
            arrayList.add(new Size(2688, 1512));
            arrayList.add(new Size(2592, 1944));
            arrayList.add(new Size(2592, 1940));
            arrayList.add(new Size(1920, 1440));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public final List<Size> m1317n(String str, int i10, Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i10 == 34 || cls != null) {
                arrayList.add(new Size(4128, 3096));
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(Barcode.FORMAT_PDF417, 1536));
                arrayList.add(new Size(Barcode.FORMAT_PDF417, 1152));
                arrayList.add(new Size(1920, 1080));
                return arrayList;
            }
            if (i10 == 35) {
                arrayList.add(new Size(Barcode.FORMAT_PDF417, 1536));
                arrayList.add(new Size(Barcode.FORMAT_PDF417, 1152));
                arrayList.add(new Size(1920, 1080));
                return arrayList;
            }
        } else if (str.equals("1") && (i10 == 34 || i10 == 35 || cls != null)) {
            arrayList.add(new Size(2576, 1932));
            arrayList.add(new Size(2560, 1440));
            arrayList.add(new Size(1920, 1920));
            arrayList.add(new Size(Barcode.FORMAT_PDF417, 1536));
            arrayList.add(new Size(Barcode.FORMAT_PDF417, 1152));
            arrayList.add(new Size(1920, 1080));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public final List<Size> m1318o(String str, int i10, Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i10 == 34 || cls != null) {
                arrayList.add(new Size(4128, 3096));
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(Barcode.FORMAT_PDF417, 1536));
                arrayList.add(new Size(Barcode.FORMAT_PDF417, 1152));
                arrayList.add(new Size(1920, 1080));
                return arrayList;
            }
            if (i10 == 35) {
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(Barcode.FORMAT_PDF417, 1536));
                arrayList.add(new Size(Barcode.FORMAT_PDF417, 1152));
                arrayList.add(new Size(1920, 1080));
                return arrayList;
            }
        } else if (str.equals("1") && (i10 == 34 || i10 == 35 || cls != null)) {
            arrayList.add(new Size(3264, 2448));
            arrayList.add(new Size(3264, 1836));
            arrayList.add(new Size(2448, 2448));
            arrayList.add(new Size(1920, 1920));
            arrayList.add(new Size(Barcode.FORMAT_PDF417, 1536));
            arrayList.add(new Size(Barcode.FORMAT_PDF417, 1152));
            arrayList.add(new Size(1920, 1080));
        }
        return arrayList;
    }
}
