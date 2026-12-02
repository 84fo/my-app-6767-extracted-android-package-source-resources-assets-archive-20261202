package p454t7;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p191i7.InterfaceC6438k;
import p289m7.C7890a;
import p289m7.C7894e;
import p327o7.C9115o;

/* JADX INFO: renamed from: t7.j */
/* JADX INFO: loaded from: classes3.dex */
public class C11201j {

    /* JADX INFO: renamed from: a */
    public static final PointF f41503a = new PointF();

    /* JADX INFO: renamed from: a */
    public static PointF m44086a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* JADX INFO: renamed from: b */
    public static float m44087b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    /* JADX INFO: renamed from: c */
    public static int m44088c(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i12, i10));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m44089d(float f10, float f11, float f12) {
        return f10 >= f11 && f10 <= f12;
    }

    /* JADX INFO: renamed from: e */
    public static int m44090e(int i10, int i11) {
        int i12 = i10 / i11;
        return (((i10 ^ i11) >= 0) || i10 % i11 == 0) ? i12 : i12 - 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m44091f(float f10, float f11) {
        return m44092g((int) f10, (int) f11);
    }

    /* JADX INFO: renamed from: g */
    public static int m44092g(int i10, int i11) {
        return i10 - (i11 * m44090e(i10, i11));
    }

    /* JADX INFO: renamed from: h */
    public static void m44093h(C9115o c9115o, Path path) {
        Path path2;
        path.reset();
        PointF pointFM37354b = c9115o.m37354b();
        path.moveTo(pointFM37354b.x, pointFM37354b.y);
        f41503a.set(pointFM37354b.x, pointFM37354b.y);
        int i10 = 0;
        while (i10 < c9115o.m37353a().size()) {
            C7890a c7890a = c9115o.m37353a().get(i10);
            PointF pointFM32372a = c7890a.m32372a();
            PointF pointFM32373b = c7890a.m32373b();
            PointF pointFM32374c = c7890a.m32374c();
            PointF pointF = f41503a;
            if (pointFM32372a.equals(pointF) && pointFM32373b.equals(pointFM32374c)) {
                path.lineTo(pointFM32374c.x, pointFM32374c.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFM32372a.x, pointFM32372a.y, pointFM32373b.x, pointFM32373b.y, pointFM32374c.x, pointFM32374c.y);
            }
            pointF.set(pointFM32374c.x, pointFM32374c.y);
            i10++;
            path = path2;
        }
        Path path3 = path;
        if (c9115o.m37356d()) {
            path3.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static float m44094i(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    /* JADX INFO: renamed from: j */
    public static int m44095j(int i10, int i11, float f10) {
        return (int) (i10 + (f10 * (i11 - i10)));
    }

    /* JADX INFO: renamed from: k */
    public static void m44096k(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2, InterfaceC6438k interfaceC6438k) {
        if (c7894e.m32390c(interfaceC6438k.getName(), i10)) {
            list.add(c7894e2.m32388a(interfaceC6438k.getName()).m32396i(interfaceC6438k));
        }
    }
}
