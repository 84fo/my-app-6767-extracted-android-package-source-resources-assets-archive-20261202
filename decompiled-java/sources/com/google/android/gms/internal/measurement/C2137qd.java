package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.qd */
/* JADX INFO: loaded from: classes.dex */
public final class C2137qd {

    /* JADX INFO: renamed from: f */
    public static final C2137qd f8838f = new C2137qd(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f8839a;

    /* JADX INFO: renamed from: b */
    public int[] f8840b;

    /* JADX INFO: renamed from: c */
    public Object[] f8841c;

    /* JADX INFO: renamed from: d */
    public int f8842d;

    /* JADX INFO: renamed from: e */
    public boolean f8843e;

    public C2137qd(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f8842d = -1;
        this.f8839a = i10;
        this.f8840b = iArr;
        this.f8841c = objArr;
        this.f8843e = z10;
    }

    /* JADX INFO: renamed from: a */
    public static C2137qd m11107a() {
        return f8838f;
    }

    /* JADX INFO: renamed from: b */
    public static C2137qd m11108b() {
        return new C2137qd(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: c */
    public static C2137qd m11109c(C2137qd c2137qd, C2137qd c2137qd2) {
        int i10 = c2137qd.f8839a + c2137qd2.f8839a;
        int[] iArrCopyOf = Arrays.copyOf(c2137qd.f8840b, i10);
        System.arraycopy(c2137qd2.f8840b, 0, iArrCopyOf, c2137qd.f8839a, c2137qd2.f8839a);
        Object[] objArrCopyOf = Arrays.copyOf(c2137qd.f8841c, i10);
        System.arraycopy(c2137qd2.f8841c, 0, objArrCopyOf, c2137qd.f8839a, c2137qd2.f8839a);
        return new C2137qd(i10, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: d */
    public final void m11110d() {
        if (this.f8843e) {
            this.f8843e = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11111e() {
        if (!this.f8843e) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2137qd)) {
            return false;
        }
        C2137qd c2137qd = (C2137qd) obj;
        int i10 = this.f8839a;
        if (i10 == c2137qd.f8839a) {
            int[] iArr = this.f8840b;
            int[] iArr2 = c2137qd.f8840b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f8841c;
            Object[] objArr2 = c2137qd.f8841c;
            int i12 = this.f8839a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m11112f(InterfaceC1877ce interfaceC1877ce) {
        for (int i10 = 0; i10 < this.f8839a; i10++) {
            interfaceC1877ce.mo10138J(this.f8840b[i10] >>> 3, this.f8841c[i10]);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11113g(InterfaceC1877ce interfaceC1877ce) {
        if (this.f8839a != 0) {
            for (int i10 = 0; i10 < this.f8839a; i10++) {
                int i11 = this.f8840b[i10];
                Object obj = this.f8841c[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    interfaceC1877ce.mo10151k(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    interfaceC1877ce.mo10163w(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    interfaceC1877ce.mo10162v(i13, (AbstractC2043la) obj);
                } else if (i12 == 3) {
                    interfaceC1877ce.mo10154n(i13);
                    ((C2137qd) obj).m11113g(interfaceC1877ce);
                    interfaceC1877ce.mo10155o(i13);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new C2225vb("Protocol message tag had invalid wire type."));
                    }
                    interfaceC1877ce.mo10144d(i13, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m11114h() {
        int i10 = this.f8842d;
        if (i10 != -1) {
            return i10;
        }
        int iM11098G = 0;
        for (int i11 = 0; i11 < this.f8839a; i11++) {
            int i12 = this.f8840b[i11] >>> 3;
            AbstractC2043la abstractC2043la = (AbstractC2043la) this.f8841c[i11];
            int iM11098G2 = AbstractC2134qa.m11098G(8);
            int iM11098G3 = AbstractC2134qa.m11098G(16) + AbstractC2134qa.m11098G(i12);
            int iM11098G4 = AbstractC2134qa.m11098G(24);
            int iMo10609d = abstractC2043la.mo10609d();
            iM11098G += iM11098G2 + iM11098G2 + iM11098G3 + iM11098G4 + AbstractC2134qa.m11098G(iMo10609d) + iMo10609d;
        }
        this.f8842d = iM11098G;
        return iM11098G;
    }

    public final int hashCode() {
        int i10 = this.f8839a;
        int i11 = i10 + 527;
        int[] iArr = this.f8840b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.f8841c;
        int i15 = this.f8839a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final int m11115i() {
        int iM11098G;
        int iM11099a;
        int iM11098G2;
        int i10 = this.f8842d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f8839a; i12++) {
            int i13 = this.f8840b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f8841c[i12]).getClass();
                    iM11098G2 = AbstractC2134qa.m11098G(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    AbstractC2043la abstractC2043la = (AbstractC2043la) this.f8841c[i12];
                    int iM11098G3 = AbstractC2134qa.m11098G(i16);
                    int iMo10609d = abstractC2043la.mo10609d();
                    iM11098G2 = iM11098G3 + AbstractC2134qa.m11098G(iMo10609d) + iMo10609d;
                } else if (i15 == 3) {
                    int iM11098G4 = AbstractC2134qa.m11098G(i14 << 3);
                    iM11098G = iM11098G4 + iM11098G4;
                    iM11099a = ((C2137qd) this.f8841c[i12]).m11115i();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(new C2225vb("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f8841c[i12]).getClass();
                    iM11098G2 = AbstractC2134qa.m11098G(i14 << 3) + 4;
                }
                i11 += iM11098G2;
            } else {
                int i17 = i14 << 3;
                long jLongValue = ((Long) this.f8841c[i12]).longValue();
                iM11098G = AbstractC2134qa.m11098G(i17);
                iM11099a = AbstractC2134qa.m11099a(jLongValue);
            }
            iM11098G2 = iM11098G + iM11099a;
            i11 += iM11098G2;
        }
        this.f8842d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: j */
    public final void m11116j(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f8839a; i11++) {
            C2208uc.m11256b(sb2, i10, String.valueOf(this.f8840b[i11] >>> 3), this.f8841c[i11]);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m11117k(int i10, Object obj) {
        m11111e();
        m11119m(this.f8839a + 1);
        int[] iArr = this.f8840b;
        int i11 = this.f8839a;
        iArr[i11] = i10;
        this.f8841c[i11] = obj;
        this.f8839a = i11 + 1;
    }

    /* JADX INFO: renamed from: l */
    public final C2137qd m11118l(C2137qd c2137qd) {
        if (c2137qd.equals(f8838f)) {
            return this;
        }
        m11111e();
        int i10 = this.f8839a + c2137qd.f8839a;
        m11119m(i10);
        System.arraycopy(c2137qd.f8840b, 0, this.f8840b, this.f8839a, c2137qd.f8839a);
        System.arraycopy(c2137qd.f8841c, 0, this.f8841c, this.f8839a, c2137qd.f8839a);
        this.f8839a = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final void m11119m(int i10) {
        int[] iArr = this.f8840b;
        if (i10 > iArr.length) {
            int i11 = this.f8839a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f8840b = Arrays.copyOf(iArr, i10);
            this.f8841c = Arrays.copyOf(this.f8841c, i10);
        }
    }

    public C2137qd() {
        this(0, new int[8], new Object[8], true);
    }
}
