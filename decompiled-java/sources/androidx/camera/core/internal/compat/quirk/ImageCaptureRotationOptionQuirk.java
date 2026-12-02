package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import p297n0.C8506l1;
import p297n0.InterfaceC8479g3;
import p297n0.InterfaceC8516n1;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureRotationOptionQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    public static boolean m1484g() {
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith("unknown")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Cuttlefish") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || Build.PRODUCT.equals("google_sdk") || Build.HARDWARE.contains("ranchu");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1485h() {
        m1484g();
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m1486i() {
        return "HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1487j() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1488l() {
        return m1487j() || m1486i() || m1485h();
    }

    /* JADX INFO: renamed from: k */
    public boolean m1489k(InterfaceC8516n1.a<?> aVar) {
        return aVar != C8506l1.f32505i;
    }
}
