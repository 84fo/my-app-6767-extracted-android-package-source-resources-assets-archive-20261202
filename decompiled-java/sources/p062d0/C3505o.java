package p062d0;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import p036c0.C1434e;
import p297n0.C8523o3;
import p577y.C12985a;

/* JADX INFO: renamed from: d0.o */
/* JADX INFO: loaded from: classes.dex */
public class C3505o {

    /* JADX INFO: renamed from: a */
    public static final Rational f15152a = new Rational(16, 9);

    /* JADX INFO: renamed from: a */
    public static boolean m18586a(Size size, Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }

    /* JADX INFO: renamed from: b */
    public static void m18587b(Size size, C8523o3.b bVar) {
        if (((PreviewPixelHDRnetQuirk) C1434e.m7711b(PreviewPixelHDRnetQuirk.class)) == null || m18586a(size, f15152a)) {
            return;
        }
        C12985a.a aVar = new C12985a.a();
        aVar.m49587f(CaptureRequest.TONEMAP_MODE, 2);
        bVar.m35036g(aVar.m49584b());
    }
}
