package p454t7;

/* JADX INFO: renamed from: t7.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11194c {
    /* JADX INFO: renamed from: a */
    public static float m44050a(float f10) {
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX INFO: renamed from: b */
    public static float m44051b(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* JADX INFO: renamed from: c */
    public static int m44052c(float f10, int i10, int i11) {
        if (i10 == i11 || f10 <= 0.0f) {
            return i10;
        }
        if (f10 >= 1.0f) {
            return i11;
        }
        float f11 = ((i10 >> 24) & 255) / 255.0f;
        float fM44050a = m44050a(((i10 >> 16) & 255) / 255.0f);
        float fM44050a2 = m44050a(((i10 >> 8) & 255) / 255.0f);
        float fM44050a3 = m44050a((i10 & 255) / 255.0f);
        float fM44050a4 = m44050a(((i11 >> 16) & 255) / 255.0f);
        float f12 = f11 + (((((i11 >> 24) & 255) / 255.0f) - f11) * f10);
        float fM44050a5 = fM44050a2 + ((m44050a(((i11 >> 8) & 255) / 255.0f) - fM44050a2) * f10);
        float fM44050a6 = fM44050a3 + (f10 * (m44050a((i11 & 255) / 255.0f) - fM44050a3));
        return (Math.round(m44051b(fM44050a + ((fM44050a4 - fM44050a) * f10)) * 255.0f) << 16) | (Math.round(f12 * 255.0f) << 24) | (Math.round(m44051b(fM44050a5) * 255.0f) << 8) | Math.round(m44051b(fM44050a6) * 255.0f);
    }
}
