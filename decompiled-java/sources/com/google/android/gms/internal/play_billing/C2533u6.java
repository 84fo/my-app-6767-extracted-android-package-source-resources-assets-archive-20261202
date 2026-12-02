package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2533u6 {

    /* JADX INFO: renamed from: f */
    public static final C2533u6 f9571f = new C2533u6(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f9572a;

    /* JADX INFO: renamed from: b */
    public int[] f9573b;

    /* JADX INFO: renamed from: c */
    public Object[] f9574c;

    /* JADX INFO: renamed from: d */
    public int f9575d;

    /* JADX INFO: renamed from: e */
    public boolean f9576e;

    public C2533u6(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f9575d = -1;
        this.f9572a = i10;
        this.f9573b = iArr;
        this.f9574c = objArr;
        this.f9576e = z10;
    }

    /* JADX INFO: renamed from: c */
    public static C2533u6 m12155c() {
        return f9571f;
    }

    /* JADX INFO: renamed from: e */
    public static C2533u6 m12156e(C2533u6 c2533u6, C2533u6 c2533u7) {
        int i10 = c2533u6.f9572a + c2533u7.f9572a;
        int[] iArrCopyOf = Arrays.copyOf(c2533u6.f9573b, i10);
        System.arraycopy(c2533u7.f9573b, 0, iArrCopyOf, c2533u6.f9572a, c2533u7.f9572a);
        Object[] objArrCopyOf = Arrays.copyOf(c2533u6.f9574c, i10);
        System.arraycopy(c2533u7.f9574c, 0, objArrCopyOf, c2533u6.f9572a, c2533u7.f9572a);
        return new C2533u6(i10, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: f */
    public static C2533u6 m12157f() {
        return new C2533u6(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final int m12158a() {
        int iM11552v;
        int iM11553w;
        int iM11552v2;
        int i10 = this.f9575d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f9572a; i12++) {
            int i13 = this.f9573b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f9574c[i12]).getClass();
                    iM11552v2 = AbstractC2311a4.m11552v(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    AbstractC2508s3 abstractC2508s3 = (AbstractC2508s3) this.f9574c[i12];
                    int iM11552v3 = AbstractC2311a4.m11552v(i16);
                    int iMo11966d = abstractC2508s3.mo11966d();
                    iM11552v2 = iM11552v3 + AbstractC2311a4.m11552v(iMo11966d) + iMo11966d;
                } else if (i15 == 3) {
                    int iM11552v4 = AbstractC2311a4.m11552v(i14 << 3);
                    iM11552v = iM11552v4 + iM11552v4;
                    iM11553w = ((C2533u6) this.f9574c[i12]).m12158a();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(new C2356e5("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f9574c[i12]).getClass();
                    iM11552v2 = AbstractC2311a4.m11552v(i14 << 3) + 4;
                }
                i11 += iM11552v2;
            } else {
                int i17 = i14 << 3;
                long jLongValue = ((Long) this.f9574c[i12]).longValue();
                iM11552v = AbstractC2311a4.m11552v(i17);
                iM11553w = AbstractC2311a4.m11553w(jLongValue);
            }
            iM11552v2 = iM11552v + iM11553w;
            i11 += iM11552v2;
        }
        this.f9575d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public final int m12159b() {
        int i10 = this.f9575d;
        if (i10 != -1) {
            return i10;
        }
        int iM11552v = 0;
        for (int i11 = 0; i11 < this.f9572a; i11++) {
            int i12 = this.f9573b[i11] >>> 3;
            AbstractC2508s3 abstractC2508s3 = (AbstractC2508s3) this.f9574c[i11];
            int iM11552v2 = AbstractC2311a4.m11552v(8);
            int iM11552v3 = AbstractC2311a4.m11552v(16) + AbstractC2311a4.m11552v(i12);
            int iM11552v4 = AbstractC2311a4.m11552v(24);
            int iMo11966d = abstractC2508s3.mo11966d();
            iM11552v += iM11552v2 + iM11552v2 + iM11552v3 + iM11552v4 + AbstractC2311a4.m11552v(iMo11966d) + iMo11966d;
        }
        this.f9575d = iM11552v;
        return iM11552v;
    }

    /* JADX INFO: renamed from: d */
    public final C2533u6 m12160d(C2533u6 c2533u6) {
        if (c2533u6.equals(f9571f)) {
            return this;
        }
        m12161g();
        int i10 = this.f9572a + c2533u6.f9572a;
        m12167m(i10);
        System.arraycopy(c2533u6.f9573b, 0, this.f9573b, this.f9572a, c2533u6.f9572a);
        System.arraycopy(c2533u6.f9574c, 0, this.f9574c, this.f9572a, c2533u6.f9572a);
        this.f9572a = i10;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2533u6)) {
            return false;
        }
        C2533u6 c2533u6 = (C2533u6) obj;
        int i10 = this.f9572a;
        if (i10 == c2533u6.f9572a) {
            int[] iArr = this.f9573b;
            int[] iArr2 = c2533u6.f9573b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f9574c;
            Object[] objArr2 = c2533u6.f9574c;
            int i12 = this.f9572a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m12161g() {
        if (!this.f9576e) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12162h() {
        if (this.f9576e) {
            this.f9576e = false;
        }
    }

    public final int hashCode() {
        int i10 = this.f9572a;
        int i11 = i10 + 527;
        int[] iArr = this.f9573b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.f9574c;
        int i15 = this.f9572a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m12163i(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f9572a; i11++) {
            C2587z5.m12239b(sb2, i10, String.valueOf(this.f9573b[i11] >>> 3), this.f9574c[i11]);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12164j(int i10, Object obj) {
        m12161g();
        m12167m(this.f9572a + 1);
        int[] iArr = this.f9573b;
        int i11 = this.f9572a;
        iArr[i11] = i10;
        this.f9574c[i11] = obj;
        this.f9572a = i11 + 1;
    }

    /* JADX INFO: renamed from: k */
    public final void m12165k(InterfaceC2402i7 interfaceC2402i7) {
        for (int i10 = 0; i10 < this.f9572a; i10++) {
            interfaceC2402i7.mo11659D(this.f9573b[i10] >>> 3, this.f9574c[i10]);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m12166l(InterfaceC2402i7 interfaceC2402i7) {
        if (this.f9572a != 0) {
            for (int i10 = 0; i10 < this.f9572a; i10++) {
                int i11 = this.f9573b[i10];
                Object obj = this.f9574c[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    interfaceC2402i7.mo11678k(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    interfaceC2402i7.mo11667L(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    interfaceC2402i7.mo11660E(i13, (AbstractC2508s3) obj);
                } else if (i12 == 3) {
                    interfaceC2402i7.mo11684q(i13);
                    ((C2533u6) obj).m12166l(interfaceC2402i7);
                    interfaceC2402i7.mo11693z(i13);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new C2356e5("Protocol message tag had invalid wire type."));
                    }
                    interfaceC2402i7.mo11671d(i13, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m12167m(int i10) {
        int[] iArr = this.f9573b;
        if (i10 > iArr.length) {
            int i11 = this.f9572a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f9573b = Arrays.copyOf(iArr, i10);
            this.f9574c = Arrays.copyOf(this.f9574c, i10);
        }
    }

    public C2533u6() {
        this(0, new int[8], new Object[8], true);
    }
}
