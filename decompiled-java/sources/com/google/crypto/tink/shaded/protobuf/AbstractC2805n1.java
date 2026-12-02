package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.n1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2805n1<T, B> {

    /* JADX INFO: renamed from: a */
    public static volatile int f11021a = 100;

    /* JADX INFO: renamed from: a */
    public abstract void mo14349a(B b, int i10, int i11);

    /* JADX INFO: renamed from: b */
    public abstract void mo14350b(B b, int i10, long j10);

    /* JADX INFO: renamed from: c */
    public abstract void mo14351c(B b, int i10, T t8);

    /* JADX INFO: renamed from: d */
    public abstract void mo14352d(B b, int i10, AbstractC2785h abstractC2785h);

    /* JADX INFO: renamed from: e */
    public abstract void mo14353e(B b, int i10, long j10);

    /* JADX INFO: renamed from: f */
    public abstract B mo14354f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract T mo14355g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract int mo14356h(T t8);

    /* JADX INFO: renamed from: i */
    public abstract int mo14357i(T t8);

    /* JADX INFO: renamed from: j */
    public abstract void mo14358j(Object obj);

    /* JADX INFO: renamed from: k */
    public abstract T mo14359k(T t8, T t10);

    /* JADX INFO: renamed from: l */
    public final void m14360l(B b, InterfaceC2781f1 interfaceC2781f1, int i10) {
        while (interfaceC2781f1.mo13851A() != Integer.MAX_VALUE && m14361m(b, interfaceC2781f1, i10)) {
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m14361m(B b, InterfaceC2781f1 interfaceC2781f1, int i10) throws C2768b0 {
        int iMo13867a = interfaceC2781f1.mo13867a();
        int iM14536a = C2820s1.m14536a(iMo13867a);
        int iM14537b = C2820s1.m14537b(iMo13867a);
        if (iM14537b == 0) {
            mo14353e(b, iM14536a, interfaceC2781f1.mo13858H());
            return true;
        }
        if (iM14537b == 1) {
            mo14350b(b, iM14536a, interfaceC2781f1.mo13868b());
            return true;
        }
        if (iM14537b == 2) {
            mo14352d(b, iM14536a, interfaceC2781f1.mo13881o());
            return true;
        }
        if (iM14537b != 3) {
            if (iM14537b == 4) {
                return false;
            }
            if (iM14537b != 5) {
                throw C2768b0.m13757e();
            }
            mo14349a(b, iM14536a, interfaceC2781f1.mo13887u());
            return true;
        }
        B bMo14362n = mo14362n();
        int iM14538c = C2820s1.m14538c(iM14536a, 4);
        int i11 = i10 + 1;
        if (i11 >= f11021a) {
            throw C2768b0.m13761i();
        }
        m14360l(bMo14362n, interfaceC2781f1, i11);
        if (iM14538c != interfaceC2781f1.mo13867a()) {
            throw C2768b0.m13754b();
        }
        mo14351c(b, iM14536a, mo14366r(bMo14362n));
        return true;
    }

    /* JADX INFO: renamed from: n */
    public abstract B mo14362n();

    /* JADX INFO: renamed from: o */
    public abstract void mo14363o(Object obj, B b);

    /* JADX INFO: renamed from: p */
    public abstract void mo14364p(Object obj, T t8);

    /* JADX INFO: renamed from: q */
    public abstract boolean mo14365q(InterfaceC2781f1 interfaceC2781f1);

    /* JADX INFO: renamed from: r */
    public abstract T mo14366r(B b);

    /* JADX INFO: renamed from: s */
    public abstract void mo14367s(T t8, InterfaceC2823t1 interfaceC2823t1);

    /* JADX INFO: renamed from: t */
    public abstract void mo14368t(T t8, InterfaceC2823t1 interfaceC2823t1);
}
