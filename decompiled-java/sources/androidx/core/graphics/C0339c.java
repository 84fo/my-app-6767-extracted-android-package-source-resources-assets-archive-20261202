package androidx.core.graphics;

import android.graphics.Color;

/* JADX INFO: renamed from: androidx.core.graphics.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0339c {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<double[]> f2005a = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public static void m1913a(int i10, int i11, int i12, double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d10 = ((double) i10) / 255.0d;
        double dPow = d10 < 0.04045d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
        double d11 = ((double) i11) / 255.0d;
        double dPow2 = d11 < 0.04045d ? d11 / 12.92d : Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
        double d12 = ((double) i12) / 255.0d;
        double dPow3 = d12 < 0.04045d ? d12 / 12.92d : Math.pow((d12 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
    }

    /* JADX INFO: renamed from: b */
    public static int m1914b(double d10, double d11, double d12) {
        double d13 = (((3.2406d * d10) + ((-1.5372d) * d11)) + ((-0.4986d) * d12)) / 100.0d;
        double d14 = ((((-0.9689d) * d10) + (1.8758d * d11)) + (0.0415d * d12)) / 100.0d;
        double d15 = (((0.0557d * d10) + ((-0.204d) * d11)) + (1.057d * d12)) / 100.0d;
        return Color.rgb(m1922j((int) Math.round((d13 > 0.0031308d ? (Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d : d13 * 12.92d) * 255.0d), 0, 255), m1922j((int) Math.round((d14 > 0.0031308d ? (Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d : d14 * 12.92d) * 255.0d), 0, 255), m1922j((int) Math.round((d15 > 0.0031308d ? (Math.pow(d15, 0.4166666666666667d) * 1.055d) - 0.055d : d15 * 12.92d) * 255.0d), 0, 255));
    }

    /* JADX INFO: renamed from: c */
    public static int m1915c(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb((int) ((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), (int) ((Color.red(i10) * f11) + (Color.red(i11) * f10)), (int) ((Color.green(i10) * f11) + (Color.green(i11) * f10)), (int) ((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    /* JADX INFO: renamed from: d */
    public static double m1916d(int i10, int i11) {
        if (Color.alpha(i11) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i11));
        }
        if (Color.alpha(i10) < 255) {
            i10 = m1920h(i10, i11);
        }
        double dM1917e = m1917e(i10) + 0.05d;
        double dM1917e2 = m1917e(i11) + 0.05d;
        return Math.max(dM1917e, dM1917e2) / Math.min(dM1917e, dM1917e2);
    }

    /* JADX INFO: renamed from: e */
    public static double m1917e(int i10) {
        double[] dArrM1923k = m1923k();
        m1918f(i10, dArrM1923k);
        return dArrM1923k[1] / 100.0d;
    }

    /* JADX INFO: renamed from: f */
    public static void m1918f(int i10, double[] dArr) {
        m1913a(Color.red(i10), Color.green(i10), Color.blue(i10), dArr);
    }

    /* JADX INFO: renamed from: g */
    public static int m1919g(int i10, int i11) {
        return 255 - (((255 - i11) * (255 - i10)) / 255);
    }

    /* JADX INFO: renamed from: h */
    public static int m1920h(int i10, int i11) {
        int iAlpha = Color.alpha(i11);
        int iAlpha2 = Color.alpha(i10);
        int iM1919g = m1919g(iAlpha2, iAlpha);
        return Color.argb(iM1919g, m1921i(Color.red(i10), iAlpha2, Color.red(i11), iAlpha, iM1919g), m1921i(Color.green(i10), iAlpha2, Color.green(i11), iAlpha, iM1919g), m1921i(Color.blue(i10), iAlpha2, Color.blue(i11), iAlpha, iM1919g));
    }

    /* JADX INFO: renamed from: i */
    public static int m1921i(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            return 0;
        }
        return (((i10 * 255) * i11) + ((i12 * i13) * (255 - i11))) / (i14 * 255);
    }

    /* JADX INFO: renamed from: j */
    public static int m1922j(int i10, int i11, int i12) {
        return i10 < i11 ? i11 : Math.min(i10, i12);
    }

    /* JADX INFO: renamed from: k */
    public static double[] m1923k() {
        ThreadLocal<double[]> threadLocal = f2005a;
        double[] dArr = threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    /* JADX INFO: renamed from: l */
    public static int m1924l(int i10, int i11) {
        if (i11 < 0 || i11 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i10 & 16777215) | (i11 << 24);
    }
}
