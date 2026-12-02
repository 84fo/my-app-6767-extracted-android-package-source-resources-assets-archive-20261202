package p416rc;

import androidx.annotation.NonNull;
import p435s2.C10875a;

/* JADX INFO: renamed from: rc.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10654a {

    /* JADX INFO: renamed from: a */
    public final int f39656a;

    /* JADX INFO: renamed from: b */
    public float f39657b;

    /* JADX INFO: renamed from: c */
    public int f39658c;

    /* JADX INFO: renamed from: d */
    public int f39659d;

    /* JADX INFO: renamed from: e */
    public float f39660e;

    /* JADX INFO: renamed from: f */
    public float f39661f;

    /* JADX INFO: renamed from: g */
    public final int f39662g;

    /* JADX INFO: renamed from: h */
    public final float f39663h;

    public C10654a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        this.f39656a = i10;
        this.f39657b = C10875a.m42896b(f10, f11, f12);
        this.f39658c = i11;
        this.f39660e = f13;
        this.f39659d = i12;
        this.f39661f = f14;
        this.f39662g = i13;
        m42031d(f15, f11, f12, f14);
        this.f39663h = m42030b(f14);
    }

    /* JADX INFO: renamed from: c */
    public static C10654a m42028c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        C10654a c10654a = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = length;
                    int i16 = i12;
                    int i17 = i10;
                    int i18 = length2;
                    int i19 = i14;
                    C10654a c10654a2 = new C10654a(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (c10654a == null || c10654a2.f39663h < c10654a.f39663h) {
                        if (c10654a2.f39663h == 0.0f) {
                            return c10654a2;
                        }
                        c10654a = c10654a2;
                    }
                    int i20 = i17 + 1;
                    i14 = i19 + 1;
                    i12 = i16;
                    i10 = i20;
                    length = i15;
                    length2 = i18;
                }
                i12++;
                i10 = i10;
                length = length;
            }
        }
        return c10654a;
    }

    /* JADX INFO: renamed from: a */
    public final float m42029a(float f10, int i10, float f11, int i11, int i12) {
        if (i10 <= 0) {
            f11 = 0.0f;
        }
        float f12 = i11 / 2.0f;
        return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
    }

    /* JADX INFO: renamed from: b */
    public final float m42030b(float f10) {
        if (m42034g()) {
            return Math.abs(f10 - this.f39661f) * this.f39656a;
        }
        return Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: d */
    public final void m42031d(float f10, float f11, float f12, float f13) {
        float fM42033f = f10 - m42033f();
        int i10 = this.f39658c;
        if (i10 > 0 && fM42033f > 0.0f) {
            float f14 = this.f39657b;
            this.f39657b = f14 + Math.min(fM42033f / i10, f12 - f14);
        } else if (i10 > 0 && fM42033f < 0.0f) {
            float f15 = this.f39657b;
            this.f39657b = f15 + Math.max(fM42033f / i10, f11 - f15);
        }
        int i11 = this.f39658c;
        float f16 = i11 > 0 ? this.f39657b : 0.0f;
        this.f39657b = f16;
        float fM42029a = m42029a(f10, i11, f16, this.f39659d, this.f39662g);
        this.f39661f = fM42029a;
        float f17 = (this.f39657b + fM42029a) / 2.0f;
        this.f39660e = f17;
        int i12 = this.f39659d;
        if (i12 <= 0 || fM42029a == f13) {
            return;
        }
        float f18 = (f13 - fM42029a) * this.f39662g;
        float fMin = Math.min(Math.abs(f18), f17 * 0.1f * i12);
        if (f18 > 0.0f) {
            this.f39660e -= fMin / this.f39659d;
            this.f39661f += fMin / this.f39662g;
        } else {
            this.f39660e += fMin / this.f39659d;
            this.f39661f -= fMin / this.f39662g;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m42032e() {
        return this.f39658c + this.f39659d + this.f39662g;
    }

    /* JADX INFO: renamed from: f */
    public final float m42033f() {
        return (this.f39661f * this.f39662g) + (this.f39660e * this.f39659d) + (this.f39657b * this.f39658c);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m42034g() {
        int i10 = this.f39662g;
        if (i10 <= 0 || this.f39658c <= 0 || this.f39659d <= 0) {
            return i10 <= 0 || this.f39658c <= 0 || this.f39661f > this.f39657b;
        }
        float f10 = this.f39661f;
        float f11 = this.f39660e;
        return f10 > f11 && f11 > this.f39657b;
    }

    @NonNull
    public String toString() {
        return "Arrangement [priority=" + this.f39656a + ", smallCount=" + this.f39658c + ", smallSize=" + this.f39657b + ", mediumCount=" + this.f39659d + ", mediumSize=" + this.f39660e + ", largeCount=" + this.f39662g + ", largeSize=" + this.f39661f + ", cost=" + this.f39663h + "]";
    }
}
