package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2808o1 {

    /* JADX INFO: renamed from: f */
    public static final C2808o1 f11023f = new C2808o1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f11024a;

    /* JADX INFO: renamed from: b */
    public int[] f11025b;

    /* JADX INFO: renamed from: c */
    public Object[] f11026c;

    /* JADX INFO: renamed from: d */
    public int f11027d;

    /* JADX INFO: renamed from: e */
    public boolean f11028e;

    public C2808o1() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: c */
    public static C2808o1 m14374c() {
        return f11023f;
    }

    /* JADX INFO: renamed from: f */
    public static int m14375f(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    /* JADX INFO: renamed from: g */
    public static int m14376g(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public static C2808o1 m14377j(C2808o1 c2808o1, C2808o1 c2808o2) {
        int i10 = c2808o1.f11024a + c2808o2.f11024a;
        int[] iArrCopyOf = Arrays.copyOf(c2808o1.f11025b, i10);
        System.arraycopy(c2808o2.f11025b, 0, iArrCopyOf, c2808o1.f11024a, c2808o2.f11024a);
        Object[] objArrCopyOf = Arrays.copyOf(c2808o1.f11026c, i10);
        System.arraycopy(c2808o2.f11026c, 0, objArrCopyOf, c2808o1.f11024a, c2808o2.f11024a);
        return new C2808o1(i10, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: k */
    public static C2808o1 m14378k() {
        return new C2808o1();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m14379l(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m14380o(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static void m14381q(int i10, Object obj, InterfaceC2823t1 interfaceC2823t1) {
        int iM14536a = C2820s1.m14536a(i10);
        int iM14537b = C2820s1.m14537b(i10);
        if (iM14537b == 0) {
            interfaceC2823t1.mo14303u(iM14536a, ((Long) obj).longValue());
            return;
        }
        if (iM14537b == 1) {
            interfaceC2823t1.mo14299s(iM14536a, ((Long) obj).longValue());
            return;
        }
        if (iM14537b == 2) {
            interfaceC2823t1.mo14250M(iM14536a, (AbstractC2785h) obj);
            return;
        }
        if (iM14537b != 3) {
            if (iM14537b != 5) {
                throw new RuntimeException(C2768b0.m13757e());
            }
            interfaceC2823t1.mo14267c(iM14536a, ((Integer) obj).intValue());
        } else if (interfaceC2823t1.mo14301t() == InterfaceC2823t1.a.ASCENDING) {
            interfaceC2823t1.mo14306x(iM14536a);
            ((C2808o1) obj).m14391r(interfaceC2823t1);
            interfaceC2823t1.mo14240C(iM14536a);
        } else {
            interfaceC2823t1.mo14240C(iM14536a);
            ((C2808o1) obj).m14391r(interfaceC2823t1);
            interfaceC2823t1.mo14306x(iM14536a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14382a() {
        if (!this.f11028e) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m14383b(int i10) {
        int[] iArr = this.f11025b;
        if (i10 > iArr.length) {
            int i11 = this.f11024a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f11025b = Arrays.copyOf(iArr, i10);
            this.f11026c = Arrays.copyOf(this.f11026c, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public int m14384d() {
        int iM14135X;
        int i10 = this.f11027d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f11024a; i12++) {
            int i13 = this.f11025b[i12];
            int iM14536a = C2820s1.m14536a(i13);
            int iM14537b = C2820s1.m14537b(i13);
            if (iM14537b == 0) {
                iM14135X = AbstractC2794k.m14135X(iM14536a, ((Long) this.f11026c[i12]).longValue());
            } else if (iM14537b == 1) {
                iM14135X = AbstractC2794k.m14154o(iM14536a, ((Long) this.f11026c[i12]).longValue());
            } else if (iM14537b == 2) {
                iM14135X = AbstractC2794k.m14145g(iM14536a, (AbstractC2785h) this.f11026c[i12]);
            } else if (iM14537b == 3) {
                iM14135X = (AbstractC2794k.m14132U(iM14536a) * 2) + ((C2808o1) this.f11026c[i12]).m14384d();
            } else {
                if (iM14537b != 5) {
                    throw new IllegalStateException(C2768b0.m13757e());
                }
                iM14135X = AbstractC2794k.m14152m(iM14536a, ((Integer) this.f11026c[i12]).intValue());
            }
            i11 += iM14135X;
        }
        this.f11027d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public int m14385e() {
        int i10 = this.f11027d;
        if (i10 != -1) {
            return i10;
        }
        int iM14121J = 0;
        for (int i11 = 0; i11 < this.f11024a; i11++) {
            iM14121J += AbstractC2794k.m14121J(C2820s1.m14536a(this.f11025b[i11]), (AbstractC2785h) this.f11026c[i11]);
        }
        this.f11027d = iM14121J;
        return iM14121J;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2808o1)) {
            return false;
        }
        C2808o1 c2808o1 = (C2808o1) obj;
        int i10 = this.f11024a;
        return i10 == c2808o1.f11024a && m14380o(this.f11025b, c2808o1.f11025b, i10) && m14379l(this.f11026c, c2808o1.f11026c, this.f11024a);
    }

    /* JADX INFO: renamed from: h */
    public void m14386h() {
        if (this.f11028e) {
            this.f11028e = false;
        }
    }

    public int hashCode() {
        int i10 = this.f11024a;
        return ((((527 + i10) * 31) + m14375f(this.f11025b, i10)) * 31) + m14376g(this.f11026c, this.f11024a);
    }

    /* JADX INFO: renamed from: i */
    public C2808o1 m14387i(C2808o1 c2808o1) {
        if (c2808o1.equals(m14374c())) {
            return this;
        }
        m14382a();
        int i10 = this.f11024a + c2808o1.f11024a;
        m14383b(i10);
        System.arraycopy(c2808o1.f11025b, 0, this.f11025b, this.f11024a, c2808o1.f11024a);
        System.arraycopy(c2808o1.f11026c, 0, this.f11026c, this.f11024a, c2808o1.f11024a);
        this.f11024a = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final void m14388m(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f11024a; i11++) {
            C2825u0.m14573d(sb2, i10, String.valueOf(C2820s1.m14536a(this.f11025b[i11])), this.f11026c[i11]);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m14389n(int i10, Object obj) {
        m14382a();
        m14383b(this.f11024a + 1);
        int[] iArr = this.f11025b;
        int i11 = this.f11024a;
        iArr[i11] = i10;
        this.f11026c[i11] = obj;
        this.f11024a = i11 + 1;
    }

    /* JADX INFO: renamed from: p */
    public void m14390p(InterfaceC2823t1 interfaceC2823t1) {
        if (interfaceC2823t1.mo14301t() == InterfaceC2823t1.a.DESCENDING) {
            for (int i10 = this.f11024a - 1; i10 >= 0; i10--) {
                interfaceC2823t1.mo14265b(C2820s1.m14536a(this.f11025b[i10]), this.f11026c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f11024a; i11++) {
            interfaceC2823t1.mo14265b(C2820s1.m14536a(this.f11025b[i11]), this.f11026c[i11]);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m14391r(InterfaceC2823t1 interfaceC2823t1) {
        if (this.f11024a == 0) {
            return;
        }
        if (interfaceC2823t1.mo14301t() == InterfaceC2823t1.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f11024a; i10++) {
                m14381q(this.f11025b[i10], this.f11026c[i10], interfaceC2823t1);
            }
            return;
        }
        for (int i11 = this.f11024a - 1; i11 >= 0; i11--) {
            m14381q(this.f11025b[i11], this.f11026c[i11], interfaceC2823t1);
        }
    }

    public C2808o1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f11027d = -1;
        this.f11024a = i10;
        this.f11025b = iArr;
        this.f11026c = objArr;
        this.f11028e = z10;
    }
}
