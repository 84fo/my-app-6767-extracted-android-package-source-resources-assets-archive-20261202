package com.google.crypto.tink.shaded.protobuf;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C2776e {

    /* JADX INFO: renamed from: a */
    public static volatile int f10907a = 100;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10908a;

        static {
            int[] iArr = new int[C2820s1.b.values().length];
            f10908a = iArr;
            try {
                iArr[C2820s1.b.f11068c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10908a[C2820s1.b.f11069d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10908a[C2820s1.b.f11070e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10908a[C2820s1.b.f11071f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10908a[C2820s1.b.f11072g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10908a[C2820s1.b.f11080o.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10908a[C2820s1.b.f11073h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10908a[C2820s1.b.f11083r.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10908a[C2820s1.b.f11074i.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10908a[C2820s1.b.f11082q.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10908a[C2820s1.b.f11075j.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10908a[C2820s1.b.f11084s.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10908a[C2820s1.b.f11085t.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10908a[C2820s1.b.f11081p.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10908a[C2820s1.b.f11079n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f10908a[C2820s1.b.f11076k.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f10908a[C2820s1.b.f11077l.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f10908a[C2820s1.b.f11078m.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f10909a;

        /* JADX INFO: renamed from: b */
        public long f10910b;

        /* JADX INFO: renamed from: c */
        public Object f10911c;

        /* JADX INFO: renamed from: d */
        public final C2809p f10912d;

        /* JADX INFO: renamed from: e */
        public int f10913e;

        public b(C2809p c2809p) {
            c2809p.getClass();
            this.f10912d = c2809p;
        }
    }

    /* JADX INFO: renamed from: A */
    public static int m13784A(byte[] bArr, int i10, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        C2792j0 c2792j0 = (C2792j0) iVar;
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a + iM13793J;
        while (iM13793J < i11) {
            iM13793J = m13796M(bArr, iM13793J, bVar);
            c2792j0.m14078e(bVar.f10910b);
        }
        if (iM13793J == i11) {
            return iM13793J;
        }
        throw C2768b0.m13763m();
    }

    /* JADX INFO: renamed from: B */
    public static int m13785B(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) {
        C2834z c2834z = (C2834z) iVar;
        int iM13793J = m13793J(bArr, i11, bVar);
        c2834z.m14720d(AbstractC2788i.m13938c(bVar.f10909a));
        while (iM13793J < i12) {
            int iM13793J2 = m13793J(bArr, iM13793J, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13793J = m13793J(bArr, iM13793J2, bVar);
            c2834z.m14720d(AbstractC2788i.m13938c(bVar.f10909a));
        }
        return iM13793J;
    }

    /* JADX INFO: renamed from: C */
    public static int m13786C(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) {
        C2792j0 c2792j0 = (C2792j0) iVar;
        int iM13796M = m13796M(bArr, i11, bVar);
        c2792j0.m14078e(AbstractC2788i.m13939d(bVar.f10910b));
        while (iM13796M < i12) {
            int iM13793J = m13793J(bArr, iM13796M, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13796M = m13796M(bArr, iM13793J, bVar);
            c2792j0.m14078e(AbstractC2788i.m13939d(bVar.f10910b));
        }
        return iM13796M;
    }

    /* JADX INFO: renamed from: D */
    public static int m13787D(byte[] bArr, int i10, b bVar) throws C2768b0 {
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a;
        if (i11 < 0) {
            throw C2768b0.m13759g();
        }
        if (i11 == 0) {
            bVar.f10911c = BuildConfig.FLAVOR;
            return iM13793J;
        }
        bVar.f10911c = new String(bArr, iM13793J, i11, C2765a0.f10867b);
        return iM13793J + i11;
    }

    /* JADX INFO: renamed from: E */
    public static int m13788E(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        int iM13793J = m13793J(bArr, i11, bVar);
        int i13 = bVar.f10909a;
        if (i13 < 0) {
            throw C2768b0.m13759g();
        }
        if (i13 == 0) {
            iVar.add(BuildConfig.FLAVOR);
        } else {
            iVar.add(new String(bArr, iM13793J, i13, C2765a0.f10867b));
            iM13793J += i13;
        }
        while (iM13793J < i12) {
            int iM13793J2 = m13793J(bArr, iM13793J, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13793J = m13793J(bArr, iM13793J2, bVar);
            int i14 = bVar.f10909a;
            if (i14 < 0) {
                throw C2768b0.m13759g();
            }
            if (i14 == 0) {
                iVar.add(BuildConfig.FLAVOR);
            } else {
                iVar.add(new String(bArr, iM13793J, i14, C2765a0.f10867b));
                iM13793J += i14;
            }
        }
        return iM13793J;
    }

    /* JADX INFO: renamed from: F */
    public static int m13789F(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        int iM13793J = m13793J(bArr, i11, bVar);
        int i13 = bVar.f10909a;
        if (i13 < 0) {
            throw C2768b0.m13759g();
        }
        if (i13 == 0) {
            iVar.add(BuildConfig.FLAVOR);
        } else {
            int i14 = iM13793J + i13;
            if (!C2817r1.m14501m(bArr, iM13793J, i14)) {
                throw C2768b0.m13756d();
            }
            iVar.add(new String(bArr, iM13793J, i13, C2765a0.f10867b));
            iM13793J = i14;
        }
        while (iM13793J < i12) {
            int iM13793J2 = m13793J(bArr, iM13793J, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13793J = m13793J(bArr, iM13793J2, bVar);
            int i15 = bVar.f10909a;
            if (i15 < 0) {
                throw C2768b0.m13759g();
            }
            if (i15 == 0) {
                iVar.add(BuildConfig.FLAVOR);
            } else {
                int i16 = iM13793J + i15;
                if (!C2817r1.m14501m(bArr, iM13793J, i16)) {
                    throw C2768b0.m13756d();
                }
                iVar.add(new String(bArr, iM13793J, i15, C2765a0.f10867b));
                iM13793J = i16;
            }
        }
        return iM13793J;
    }

    /* JADX INFO: renamed from: G */
    public static int m13790G(byte[] bArr, int i10, b bVar) throws C2768b0 {
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a;
        if (i11 < 0) {
            throw C2768b0.m13759g();
        }
        if (i11 == 0) {
            bVar.f10911c = BuildConfig.FLAVOR;
            return iM13793J;
        }
        bVar.f10911c = C2817r1.m14493e(bArr, iM13793J, i11);
        return iM13793J + i11;
    }

    /* JADX INFO: renamed from: H */
    public static int m13791H(int i10, byte[] bArr, int i11, int i12, C2808o1 c2808o1, b bVar) throws C2768b0 {
        if (C2820s1.m14536a(i10) == 0) {
            throw C2768b0.m13755c();
        }
        int iM14537b = C2820s1.m14537b(i10);
        if (iM14537b == 0) {
            int iM13796M = m13796M(bArr, i11, bVar);
            c2808o1.m14389n(i10, Long.valueOf(bVar.f10910b));
            return iM13796M;
        }
        if (iM14537b == 1) {
            c2808o1.m14389n(i10, Long.valueOf(m13811k(bArr, i11)));
            return i11 + 8;
        }
        if (iM14537b == 2) {
            int iM13793J = m13793J(bArr, i11, bVar);
            int i13 = bVar.f10909a;
            if (i13 < 0) {
                throw C2768b0.m13759g();
            }
            if (i13 > bArr.length - iM13793J) {
                throw C2768b0.m13763m();
            }
            if (i13 == 0) {
                c2808o1.m14389n(i10, AbstractC2785h.f10925b);
            } else {
                c2808o1.m14389n(i10, AbstractC2785h.m13913f(bArr, iM13793J, i13));
            }
            return iM13793J + i13;
        }
        if (iM14537b != 3) {
            if (iM14537b != 5) {
                throw C2768b0.m13755c();
            }
            c2808o1.m14389n(i10, Integer.valueOf(m13809i(bArr, i11)));
            return i11 + 4;
        }
        C2808o1 c2808o1M14378k = C2808o1.m14378k();
        int i14 = (i10 & (-8)) | 4;
        int i15 = bVar.f10913e + 1;
        bVar.f10913e = i15;
        m13801a(i15);
        int i16 = 0;
        while (i11 < i12) {
            int iM13793J2 = m13793J(bArr, i11, bVar);
            i16 = bVar.f10909a;
            if (i16 == i14) {
                i11 = iM13793J2;
                break;
            }
            i11 = m13791H(i16, bArr, iM13793J2, i12, c2808o1M14378k, bVar);
        }
        bVar.f10913e--;
        if (i11 > i12 || i16 != i14) {
            throw C2768b0.m13760h();
        }
        c2808o1.m14389n(i10, c2808o1M14378k);
        return i11;
    }

    /* JADX INFO: renamed from: I */
    public static int m13792I(int i10, byte[] bArr, int i11, b bVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            bVar.f10909a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            bVar.f10909a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            bVar.f10909a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            bVar.f10909a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                bVar.f10909a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    /* JADX INFO: renamed from: J */
    public static int m13793J(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return m13792I(b10, bArr, i11, bVar);
        }
        bVar.f10909a = b10;
        return i11;
    }

    /* JADX INFO: renamed from: K */
    public static int m13794K(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) {
        C2834z c2834z = (C2834z) iVar;
        int iM13793J = m13793J(bArr, i11, bVar);
        c2834z.m14720d(bVar.f10909a);
        while (iM13793J < i12) {
            int iM13793J2 = m13793J(bArr, iM13793J, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13793J = m13793J(bArr, iM13793J2, bVar);
            c2834z.m14720d(bVar.f10909a);
        }
        return iM13793J;
    }

    /* JADX INFO: renamed from: L */
    public static int m13795L(long j10, byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j11 |= ((long) (b11 & 127)) << i12;
            i11 = i13;
            b10 = b11;
        }
        bVar.f10910b = j11;
        return i11;
    }

    /* JADX INFO: renamed from: M */
    public static int m13796M(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 < 0) {
            return m13795L(j10, bArr, i11, bVar);
        }
        bVar.f10910b = j10;
        return i11;
    }

    /* JADX INFO: renamed from: N */
    public static int m13797N(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) {
        C2792j0 c2792j0 = (C2792j0) iVar;
        int iM13796M = m13796M(bArr, i11, bVar);
        c2792j0.m14078e(bVar.f10910b);
        while (iM13796M < i12) {
            int iM13793J = m13793J(bArr, iM13796M, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13796M = m13796M(bArr, iM13793J, bVar);
            c2792j0.m14078e(bVar.f10910b);
        }
        return iM13796M;
    }

    /* JADX INFO: renamed from: O */
    public static int m13798O(Object obj, InterfaceC2784g1 interfaceC2784g1, byte[] bArr, int i10, int i11, int i12, b bVar) throws C2768b0 {
        int i13 = bVar.f10913e + 1;
        bVar.f10913e = i13;
        m13801a(i13);
        int iM14615d0 = ((C2827v0) interfaceC2784g1).m14615d0(obj, bArr, i10, i11, i12, bVar);
        bVar.f10913e--;
        bVar.f10911c = obj;
        return iM14615d0;
    }

    /* JADX INFO: renamed from: P */
    public static int m13799P(Object obj, InterfaceC2784g1 interfaceC2784g1, byte[] bArr, int i10, int i11, b bVar) throws C2768b0 {
        int iM13792I = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iM13792I = m13792I(i12, bArr, iM13792I, bVar);
            i12 = bVar.f10909a;
        }
        int i13 = iM13792I;
        if (i12 < 0 || i12 > i11 - i13) {
            throw C2768b0.m13763m();
        }
        int i14 = bVar.f10913e + 1;
        bVar.f10913e = i14;
        m13801a(i14);
        int i15 = i13 + i12;
        interfaceC2784g1.mo13904h(obj, bArr, i13, i15, bVar);
        bVar.f10913e--;
        bVar.f10911c = obj;
        return i15;
    }

    /* JADX INFO: renamed from: Q */
    public static int m13800Q(int i10, byte[] bArr, int i11, int i12, b bVar) throws C2768b0 {
        if (C2820s1.m14536a(i10) == 0) {
            throw C2768b0.m13755c();
        }
        int iM14537b = C2820s1.m14537b(i10);
        if (iM14537b == 0) {
            return m13796M(bArr, i11, bVar);
        }
        if (iM14537b == 1) {
            return i11 + 8;
        }
        if (iM14537b == 2) {
            return m13793J(bArr, i11, bVar) + bVar.f10909a;
        }
        if (iM14537b != 3) {
            if (iM14537b == 5) {
                return i11 + 4;
            }
            throw C2768b0.m13755c();
        }
        int i13 = (i10 & (-8)) | 4;
        int i14 = 0;
        while (i11 < i12) {
            i11 = m13793J(bArr, i11, bVar);
            i14 = bVar.f10909a;
            if (i14 == i13) {
                break;
            }
            i11 = m13800Q(i14, bArr, i11, i12, bVar);
        }
        if (i11 > i12 || i14 != i13) {
            throw C2768b0.m13760h();
        }
        return i11;
    }

    /* JADX INFO: renamed from: a */
    public static void m13801a(int i10) throws C2768b0 {
        if (i10 >= f10907a) {
            throw C2768b0.m13761i();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m13802b(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) {
        C2779f c2779f = (C2779f) iVar;
        int iM13796M = m13796M(bArr, i11, bVar);
        c2779f.m13840e(bVar.f10910b != 0);
        while (iM13796M < i12) {
            int iM13793J = m13793J(bArr, iM13796M, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13796M = m13796M(bArr, iM13793J, bVar);
            c2779f.m13840e(bVar.f10910b != 0);
        }
        return iM13796M;
    }

    /* JADX INFO: renamed from: c */
    public static int m13803c(byte[] bArr, int i10, b bVar) throws C2768b0 {
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a;
        if (i11 < 0) {
            throw C2768b0.m13759g();
        }
        if (i11 > bArr.length - iM13793J) {
            throw C2768b0.m13763m();
        }
        if (i11 == 0) {
            bVar.f10911c = AbstractC2785h.f10925b;
            return iM13793J;
        }
        bVar.f10911c = AbstractC2785h.m13913f(bArr, iM13793J, i11);
        return iM13793J + i11;
    }

    /* JADX INFO: renamed from: d */
    public static int m13804d(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        int iM13793J = m13793J(bArr, i11, bVar);
        int i13 = bVar.f10909a;
        if (i13 < 0) {
            throw C2768b0.m13759g();
        }
        if (i13 > bArr.length - iM13793J) {
            throw C2768b0.m13763m();
        }
        if (i13 == 0) {
            iVar.add(AbstractC2785h.f10925b);
        } else {
            iVar.add(AbstractC2785h.m13913f(bArr, iM13793J, i13));
            iM13793J += i13;
        }
        while (iM13793J < i12) {
            int iM13793J2 = m13793J(bArr, iM13793J, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13793J = m13793J(bArr, iM13793J2, bVar);
            int i14 = bVar.f10909a;
            if (i14 < 0) {
                throw C2768b0.m13759g();
            }
            if (i14 > bArr.length - iM13793J) {
                throw C2768b0.m13763m();
            }
            if (i14 == 0) {
                iVar.add(AbstractC2785h.f10925b);
            } else {
                iVar.add(AbstractC2785h.m13913f(bArr, iM13793J, i14));
                iM13793J += i14;
            }
        }
        return iM13793J;
    }

    /* JADX INFO: renamed from: e */
    public static double m13805e(byte[] bArr, int i10) {
        return Double.longBitsToDouble(m13811k(bArr, i10));
    }

    /* JADX INFO: renamed from: f */
    public static int m13806f(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) {
        C2800m c2800m = (C2800m) iVar;
        c2800m.m14321d(m13805e(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iM13793J = m13793J(bArr, i13, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            c2800m.m14321d(m13805e(bArr, iM13793J));
            i13 = iM13793J + 8;
        }
        return i13;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: g */
    public static int m13807g(int i10, byte[] bArr, int i11, int i12, AbstractC2832y.c<?, ?> cVar, AbstractC2832y.e<?, ?> eVar, AbstractC2805n1<C2808o1, C2808o1> abstractC2805n1, b bVar) throws C2768b0 {
        int i13;
        int i14;
        C2824u<AbstractC2832y.d> c2824u = cVar.extensions;
        int i15 = i10 >>> 3;
        if (eVar.f11213b.mo14565f() && eVar.f11213b.mo14569l()) {
            switch (a.f10908a[eVar.m14712a().ordinal()]) {
                case 1:
                    C2800m c2800m = new C2800m();
                    int iM13820t = m13820t(bArr, i11, c2800m, bVar);
                    c2824u.m14563x(eVar.f11213b, c2800m);
                    return iM13820t;
                case 2:
                    C2828w c2828w = new C2828w();
                    int iM13823w = m13823w(bArr, i11, c2828w, bVar);
                    c2824u.m14563x(eVar.f11213b, c2828w);
                    return iM13823w;
                case 3:
                case 4:
                    C2792j0 c2792j0 = new C2792j0();
                    int iM13784A = m13784A(bArr, i11, c2792j0, bVar);
                    c2824u.m14563x(eVar.f11213b, c2792j0);
                    return iM13784A;
                case 5:
                case 6:
                    C2834z c2834z = new C2834z();
                    int iM13826z = m13826z(bArr, i11, c2834z, bVar);
                    c2824u.m14563x(eVar.f11213b, c2834z);
                    return iM13826z;
                case 7:
                case 8:
                    C2792j0 c2792j1 = new C2792j0();
                    int iM13822v = m13822v(bArr, i11, c2792j1, bVar);
                    c2824u.m14563x(eVar.f11213b, c2792j1);
                    return iM13822v;
                case 9:
                case 10:
                    C2834z c2834z2 = new C2834z();
                    int iM13821u = m13821u(bArr, i11, c2834z2, bVar);
                    c2824u.m14563x(eVar.f11213b, c2834z2);
                    return iM13821u;
                case 11:
                    C2779f c2779f = new C2779f();
                    int iM13819s = m13819s(bArr, i11, c2779f, bVar);
                    c2824u.m14563x(eVar.f11213b, c2779f);
                    return iM13819s;
                case 12:
                    C2834z c2834z3 = new C2834z();
                    int iM13824x = m13824x(bArr, i11, c2834z3, bVar);
                    c2824u.m14563x(eVar.f11213b, c2834z3);
                    return iM13824x;
                case 13:
                    C2792j0 c2792j2 = new C2792j0();
                    int iM13825y = m13825y(bArr, i11, c2792j2, bVar);
                    c2824u.m14563x(eVar.f11213b, c2792j2);
                    return iM13825y;
                case 14:
                    C2834z c2834z4 = new C2834z();
                    int iM13826z2 = m13826z(bArr, i11, c2834z4, bVar);
                    C2790i1.m14062z(cVar, i15, c2834z4, eVar.f11213b.m14711b(), null, abstractC2805n1);
                    c2824u.m14563x(eVar.f11213b, c2834z4);
                    return iM13826z2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f11213b.mo14566g());
            }
        }
        Object objValueOf = null;
        if (eVar.m14712a() == C2820s1.b.f11081p) {
            i11 = m13793J(bArr, i11, bVar);
            if (eVar.f11213b.m14711b().mo8399a(bVar.f10909a) == null) {
                C2790i1.m14016J(cVar, i15, bVar.f10909a, null, abstractC2805n1);
                return i11;
            }
            objValueOf = Integer.valueOf(bVar.f10909a);
        } else {
            switch (a.f10908a[eVar.m14712a().ordinal()]) {
                case 1:
                    i13 = i11;
                    objValueOf = Double.valueOf(m13805e(bArr, i13));
                    i11 = i13 + 8;
                    break;
                case 2:
                    i14 = i11;
                    objValueOf = Float.valueOf(m13813m(bArr, i14));
                    i11 = i14 + 4;
                    break;
                case 3:
                case 4:
                    i11 = m13796M(bArr, i11, bVar);
                    objValueOf = Long.valueOf(bVar.f10910b);
                    break;
                case 5:
                case 6:
                    i11 = m13793J(bArr, i11, bVar);
                    objValueOf = Integer.valueOf(bVar.f10909a);
                    break;
                case 7:
                case 8:
                    i13 = i11;
                    objValueOf = Long.valueOf(m13811k(bArr, i13));
                    i11 = i13 + 8;
                    break;
                case 9:
                case 10:
                    i14 = i11;
                    objValueOf = Integer.valueOf(m13809i(bArr, i14));
                    i11 = i14 + 4;
                    break;
                case 11:
                    i11 = m13796M(bArr, i11, bVar);
                    objValueOf = Boolean.valueOf(bVar.f10910b != 0);
                    break;
                case 12:
                    i11 = m13793J(bArr, i11, bVar);
                    objValueOf = Integer.valueOf(AbstractC2788i.m13938c(bVar.f10909a));
                    break;
                case 13:
                    i11 = m13796M(bArr, i11, bVar);
                    objValueOf = Long.valueOf(AbstractC2788i.m13939d(bVar.f10910b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i11 = m13803c(bArr, i11, bVar);
                    objValueOf = bVar.f10911c;
                    break;
                case 16:
                    i11 = m13787D(bArr, i11, bVar);
                    objValueOf = bVar.f10911c;
                    break;
                case 17:
                    int i16 = (i15 << 3) | 4;
                    InterfaceC2784g1 interfaceC2784g1M13771c = C2772c1.m13769a().m13771c(eVar.m14713b().getClass());
                    if (eVar.m14715d()) {
                        int iM13815o = m13815o(interfaceC2784g1M13771c, bArr, i11, i12, i16, bVar);
                        c2824u.m14549a(eVar.f11213b, bVar.f10911c);
                        return iM13815o;
                    }
                    Object objM14552i = c2824u.m14552i(eVar.f11213b);
                    if (objM14552i == null) {
                        objM14552i = interfaceC2784g1M13771c.mo13901e();
                        c2824u.m14563x(eVar.f11213b, objM14552i);
                    }
                    return m13798O(objM14552i, interfaceC2784g1M13771c, bArr, i11, i12, i16, bVar);
                case MlKitException.UNSUPPORTED /* 18 */:
                    InterfaceC2784g1 interfaceC2784g1M13771c2 = C2772c1.m13769a().m13771c(eVar.m14713b().getClass());
                    if (eVar.m14715d()) {
                        int iM13817q = m13817q(interfaceC2784g1M13771c2, bArr, i11, i12, bVar);
                        c2824u.m14549a(eVar.f11213b, bVar.f10911c);
                        return iM13817q;
                    }
                    Object objM14552i2 = c2824u.m14552i(eVar.f11213b);
                    if (objM14552i2 == null) {
                        objM14552i2 = interfaceC2784g1M13771c2.mo13901e();
                        c2824u.m14563x(eVar.f11213b, objM14552i2);
                    }
                    return m13799P(objM14552i2, interfaceC2784g1M13771c2, bArr, i11, i12, bVar);
            }
        }
        if (eVar.m14715d()) {
            c2824u.m14549a(eVar.f11213b, objValueOf);
            return i11;
        }
        c2824u.m14563x(eVar.f11213b, objValueOf);
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public static int m13808h(int i10, byte[] bArr, int i11, int i12, Object obj, InterfaceC2819s0 interfaceC2819s0, AbstractC2805n1<C2808o1, C2808o1> abstractC2805n1, b bVar) {
        AbstractC2832y.e eVarM14393a = bVar.f10912d.m14393a(interfaceC2819s0, i10 >>> 3);
        if (eVarM14393a == null) {
            return m13791H(i10, bArr, i11, i12, C2827v0.m14597w(obj), bVar);
        }
        AbstractC2832y.c cVar = (AbstractC2832y.c) obj;
        cVar.m14709Z();
        return m13807g(i10, bArr, i11, i12, cVar, eVarM14393a, abstractC2805n1, bVar);
    }

    /* JADX INFO: renamed from: i */
    public static int m13809i(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: j */
    public static int m13810j(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) {
        C2834z c2834z = (C2834z) iVar;
        c2834z.m14720d(m13809i(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iM13793J = m13793J(bArr, i13, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            c2834z.m14720d(m13809i(bArr, iM13793J));
            i13 = iM13793J + 4;
        }
        return i13;
    }

    /* JADX INFO: renamed from: k */
    public static long m13811k(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: l */
    public static int m13812l(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) {
        C2792j0 c2792j0 = (C2792j0) iVar;
        c2792j0.m14078e(m13811k(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iM13793J = m13793J(bArr, i13, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            c2792j0.m14078e(m13811k(bArr, iM13793J));
            i13 = iM13793J + 8;
        }
        return i13;
    }

    /* JADX INFO: renamed from: m */
    public static float m13813m(byte[] bArr, int i10) {
        return Float.intBitsToFloat(m13809i(bArr, i10));
    }

    /* JADX INFO: renamed from: n */
    public static int m13814n(int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) {
        C2828w c2828w = (C2828w) iVar;
        c2828w.m14649d(m13813m(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iM13793J = m13793J(bArr, i13, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            c2828w.m14649d(m13813m(bArr, iM13793J));
            i13 = iM13793J + 4;
        }
        return i13;
    }

    /* JADX INFO: renamed from: o */
    public static int m13815o(InterfaceC2784g1 interfaceC2784g1, byte[] bArr, int i10, int i11, int i12, b bVar) throws C2768b0 {
        Object objMo13901e = interfaceC2784g1.mo13901e();
        int iM13798O = m13798O(objMo13901e, interfaceC2784g1, bArr, i10, i11, i12, bVar);
        interfaceC2784g1.mo13898b(objMo13901e);
        bVar.f10911c = objMo13901e;
        return iM13798O;
    }

    /* JADX INFO: renamed from: p */
    public static int m13816p(InterfaceC2784g1 interfaceC2784g1, int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        int i13 = (i10 & (-8)) | 4;
        int iM13815o = m13815o(interfaceC2784g1, bArr, i11, i12, i13, bVar);
        iVar.add(bVar.f10911c);
        while (iM13815o < i12) {
            int iM13793J = m13793J(bArr, iM13815o, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13815o = m13815o(interfaceC2784g1, bArr, iM13793J, i12, i13, bVar);
            iVar.add(bVar.f10911c);
        }
        return iM13815o;
    }

    /* JADX INFO: renamed from: q */
    public static int m13817q(InterfaceC2784g1 interfaceC2784g1, byte[] bArr, int i10, int i11, b bVar) throws C2768b0 {
        Object objMo13901e = interfaceC2784g1.mo13901e();
        int iM13799P = m13799P(objMo13901e, interfaceC2784g1, bArr, i10, i11, bVar);
        interfaceC2784g1.mo13898b(objMo13901e);
        bVar.f10911c = objMo13901e;
        return iM13799P;
    }

    /* JADX INFO: renamed from: r */
    public static int m13818r(InterfaceC2784g1<?> interfaceC2784g1, int i10, byte[] bArr, int i11, int i12, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        int iM13817q = m13817q(interfaceC2784g1, bArr, i11, i12, bVar);
        iVar.add(bVar.f10911c);
        while (iM13817q < i12) {
            int iM13793J = m13793J(bArr, iM13817q, bVar);
            if (i10 != bVar.f10909a) {
                break;
            }
            iM13817q = m13817q(interfaceC2784g1, bArr, iM13793J, i12, bVar);
            iVar.add(bVar.f10911c);
        }
        return iM13817q;
    }

    /* JADX INFO: renamed from: s */
    public static int m13819s(byte[] bArr, int i10, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        C2779f c2779f = (C2779f) iVar;
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a + iM13793J;
        while (iM13793J < i11) {
            iM13793J = m13796M(bArr, iM13793J, bVar);
            c2779f.m13840e(bVar.f10910b != 0);
        }
        if (iM13793J == i11) {
            return iM13793J;
        }
        throw C2768b0.m13763m();
    }

    /* JADX INFO: renamed from: t */
    public static int m13820t(byte[] bArr, int i10, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        C2800m c2800m = (C2800m) iVar;
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a + iM13793J;
        while (iM13793J < i11) {
            c2800m.m14321d(m13805e(bArr, iM13793J));
            iM13793J += 8;
        }
        if (iM13793J == i11) {
            return iM13793J;
        }
        throw C2768b0.m13763m();
    }

    /* JADX INFO: renamed from: u */
    public static int m13821u(byte[] bArr, int i10, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        C2834z c2834z = (C2834z) iVar;
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a + iM13793J;
        while (iM13793J < i11) {
            c2834z.m14720d(m13809i(bArr, iM13793J));
            iM13793J += 4;
        }
        if (iM13793J == i11) {
            return iM13793J;
        }
        throw C2768b0.m13763m();
    }

    /* JADX INFO: renamed from: v */
    public static int m13822v(byte[] bArr, int i10, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        C2792j0 c2792j0 = (C2792j0) iVar;
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a + iM13793J;
        while (iM13793J < i11) {
            c2792j0.m14078e(m13811k(bArr, iM13793J));
            iM13793J += 8;
        }
        if (iM13793J == i11) {
            return iM13793J;
        }
        throw C2768b0.m13763m();
    }

    /* JADX INFO: renamed from: w */
    public static int m13823w(byte[] bArr, int i10, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        C2828w c2828w = (C2828w) iVar;
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a + iM13793J;
        while (iM13793J < i11) {
            c2828w.m14649d(m13813m(bArr, iM13793J));
            iM13793J += 4;
        }
        if (iM13793J == i11) {
            return iM13793J;
        }
        throw C2768b0.m13763m();
    }

    /* JADX INFO: renamed from: x */
    public static int m13824x(byte[] bArr, int i10, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        C2834z c2834z = (C2834z) iVar;
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a + iM13793J;
        while (iM13793J < i11) {
            iM13793J = m13793J(bArr, iM13793J, bVar);
            c2834z.m14720d(AbstractC2788i.m13938c(bVar.f10909a));
        }
        if (iM13793J == i11) {
            return iM13793J;
        }
        throw C2768b0.m13763m();
    }

    /* JADX INFO: renamed from: y */
    public static int m13825y(byte[] bArr, int i10, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        C2792j0 c2792j0 = (C2792j0) iVar;
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a + iM13793J;
        while (iM13793J < i11) {
            iM13793J = m13796M(bArr, iM13793J, bVar);
            c2792j0.m14078e(AbstractC2788i.m13939d(bVar.f10910b));
        }
        if (iM13793J == i11) {
            return iM13793J;
        }
        throw C2768b0.m13763m();
    }

    /* JADX INFO: renamed from: z */
    public static int m13826z(byte[] bArr, int i10, C2765a0.i<?> iVar, b bVar) throws C2768b0 {
        C2834z c2834z = (C2834z) iVar;
        int iM13793J = m13793J(bArr, i10, bVar);
        int i11 = bVar.f10909a + iM13793J;
        while (iM13793J < i11) {
            iM13793J = m13793J(bArr, iM13793J, bVar);
            c2834z.m14720d(bVar.f10909a);
        }
        if (iM13793J == i11) {
            return iM13793J;
        }
        throw C2768b0.m13763m();
    }
}
