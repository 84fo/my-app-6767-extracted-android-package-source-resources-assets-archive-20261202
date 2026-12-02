package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0636o1 {

    /* JADX INFO: renamed from: f */
    public static final C0636o1 f2651f = new C0636o1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f2652a;

    /* JADX INFO: renamed from: b */
    public int[] f2653b;

    /* JADX INFO: renamed from: c */
    public Object[] f2654c;

    /* JADX INFO: renamed from: d */
    public int f2655d;

    /* JADX INFO: renamed from: e */
    public boolean f2656e;

    public C0636o1() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: c */
    public static C0636o1 m3155c() {
        return f2651f;
    }

    /* JADX INFO: renamed from: f */
    public static int m3156f(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    /* JADX INFO: renamed from: g */
    public static int m3157g(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public static C0636o1 m3158j(C0636o1 c0636o1, C0636o1 c0636o2) {
        int i10 = c0636o1.f2652a + c0636o2.f2652a;
        int[] iArrCopyOf = Arrays.copyOf(c0636o1.f2653b, i10);
        System.arraycopy(c0636o2.f2653b, 0, iArrCopyOf, c0636o1.f2652a, c0636o2.f2652a);
        Object[] objArrCopyOf = Arrays.copyOf(c0636o1.f2654c, i10);
        System.arraycopy(c0636o2.f2654c, 0, objArrCopyOf, c0636o1.f2652a, c0636o2.f2652a);
        return new C0636o1(i10, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: k */
    public static C0636o1 m3159k() {
        return new C0636o1();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m3160l(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m3161o(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static void m3162q(int i10, Object obj, InterfaceC0651t1 interfaceC0651t1) {
        int iM3297a = C0648s1.m3297a(i10);
        int iM3298b = C0648s1.m3298b(i10);
        if (iM3298b == 0) {
            interfaceC0651t1.mo3082u(iM3297a, ((Long) obj).longValue());
            return;
        }
        if (iM3298b == 1) {
            interfaceC0651t1.mo3078s(iM3297a, ((Long) obj).longValue());
            return;
        }
        if (iM3298b == 2) {
            interfaceC0651t1.mo3027K(iM3297a, (AbstractC0610g) obj);
            return;
        }
        if (iM3298b != 3) {
            if (iM3298b != 5) {
                throw new RuntimeException(C0593a0.m2581e());
            }
            interfaceC0651t1.mo3046c(iM3297a, ((Integer) obj).intValue());
        } else if (interfaceC0651t1.mo3080t() == InterfaceC0651t1.a.ASCENDING) {
            interfaceC0651t1.mo3088x(iM3297a);
            ((C0636o1) obj).m3172r(interfaceC0651t1);
            interfaceC0651t1.mo3019C(iM3297a);
        } else {
            interfaceC0651t1.mo3019C(iM3297a);
            ((C0636o1) obj).m3172r(interfaceC0651t1);
            interfaceC0651t1.mo3088x(iM3297a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3163a() {
        if (!this.f2656e) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3164b(int i10) {
        int[] iArr = this.f2653b;
        if (i10 > iArr.length) {
            int i11 = this.f2652a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f2653b = Arrays.copyOf(iArr, i10);
            this.f2654c = Arrays.copyOf(this.f2654c, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public int m3165d() {
        int iM2888X;
        int i10 = this.f2655d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f2652a; i12++) {
            int i13 = this.f2653b[i12];
            int iM3297a = C0648s1.m3297a(i13);
            int iM3298b = C0648s1.m3298b(i13);
            if (iM3298b == 0) {
                iM2888X = AbstractC0619j.m2888X(iM3297a, ((Long) this.f2654c[i12]).longValue());
            } else if (iM3298b == 1) {
                iM2888X = AbstractC0619j.m2907o(iM3297a, ((Long) this.f2654c[i12]).longValue());
            } else if (iM3298b == 2) {
                iM2888X = AbstractC0619j.m2898g(iM3297a, (AbstractC0610g) this.f2654c[i12]);
            } else if (iM3298b == 3) {
                iM2888X = (AbstractC0619j.m2885U(iM3297a) * 2) + ((C0636o1) this.f2654c[i12]).m3165d();
            } else {
                if (iM3298b != 5) {
                    throw new IllegalStateException(C0593a0.m2581e());
                }
                iM2888X = AbstractC0619j.m2905m(iM3297a, ((Integer) this.f2654c[i12]).intValue());
            }
            i11 += iM2888X;
        }
        this.f2655d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public int m3166e() {
        int i10 = this.f2655d;
        if (i10 != -1) {
            return i10;
        }
        int iM2874J = 0;
        for (int i11 = 0; i11 < this.f2652a; i11++) {
            iM2874J += AbstractC0619j.m2874J(C0648s1.m3297a(this.f2653b[i11]), (AbstractC0610g) this.f2654c[i11]);
        }
        this.f2655d = iM2874J;
        return iM2874J;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0636o1)) {
            return false;
        }
        C0636o1 c0636o1 = (C0636o1) obj;
        int i10 = this.f2652a;
        return i10 == c0636o1.f2652a && m3161o(this.f2653b, c0636o1.f2653b, i10) && m3160l(this.f2654c, c0636o1.f2654c, this.f2652a);
    }

    /* JADX INFO: renamed from: h */
    public void m3167h() {
        if (this.f2656e) {
            this.f2656e = false;
        }
    }

    public int hashCode() {
        int i10 = this.f2652a;
        return ((((527 + i10) * 31) + m3156f(this.f2653b, i10)) * 31) + m3157g(this.f2654c, this.f2652a);
    }

    /* JADX INFO: renamed from: i */
    public C0636o1 m3168i(C0636o1 c0636o1) {
        if (c0636o1.equals(m3155c())) {
            return this;
        }
        m3163a();
        int i10 = this.f2652a + c0636o1.f2652a;
        m3164b(i10);
        System.arraycopy(c0636o1.f2653b, 0, this.f2653b, this.f2652a, c0636o1.f2652a);
        System.arraycopy(c0636o1.f2654c, 0, this.f2654c, this.f2652a, c0636o1.f2652a);
        this.f2652a = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final void m3169m(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f2652a; i11++) {
            C0650t0.m3338d(sb2, i10, String.valueOf(C0648s1.m3297a(this.f2653b[i11])), this.f2654c[i11]);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m3170n(int i10, Object obj) {
        m3163a();
        m3164b(this.f2652a + 1);
        int[] iArr = this.f2653b;
        int i11 = this.f2652a;
        iArr[i11] = i10;
        this.f2654c[i11] = obj;
        this.f2652a = i11 + 1;
    }

    /* JADX INFO: renamed from: p */
    public void m3171p(InterfaceC0651t1 interfaceC0651t1) {
        if (interfaceC0651t1.mo3080t() == InterfaceC0651t1.a.DESCENDING) {
            for (int i10 = this.f2652a - 1; i10 >= 0; i10--) {
                interfaceC0651t1.mo3044b(C0648s1.m3297a(this.f2653b[i10]), this.f2654c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f2652a; i11++) {
            interfaceC0651t1.mo3044b(C0648s1.m3297a(this.f2653b[i11]), this.f2654c[i11]);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m3172r(InterfaceC0651t1 interfaceC0651t1) {
        if (this.f2652a == 0) {
            return;
        }
        if (interfaceC0651t1.mo3080t() == InterfaceC0651t1.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f2652a; i10++) {
                m3162q(this.f2653b[i10], this.f2654c[i10], interfaceC0651t1);
            }
            return;
        }
        for (int i11 = this.f2652a - 1; i11 >= 0; i11--) {
            m3162q(this.f2653b[i11], this.f2654c[i11], interfaceC0651t1);
        }
    }

    public C0636o1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f2655d = -1;
        this.f2652a = i10;
        this.f2653b = iArr;
        this.f2654c = objArr;
        this.f2656e = z10;
    }
}
