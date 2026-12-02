package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0633n1<T, B> {

    /* JADX INFO: renamed from: a */
    public static volatile int f2643a = 100;

    /* JADX INFO: renamed from: a */
    public abstract void mo3130a(B b, int i10, int i11);

    /* JADX INFO: renamed from: b */
    public abstract void mo3131b(B b, int i10, long j10);

    /* JADX INFO: renamed from: c */
    public abstract void mo3132c(B b, int i10, T t8);

    /* JADX INFO: renamed from: d */
    public abstract void mo3133d(B b, int i10, AbstractC0610g abstractC0610g);

    /* JADX INFO: renamed from: e */
    public abstract void mo3134e(B b, int i10, long j10);

    /* JADX INFO: renamed from: f */
    public abstract B mo3135f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract T mo3136g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract int mo3137h(T t8);

    /* JADX INFO: renamed from: i */
    public abstract int mo3138i(T t8);

    /* JADX INFO: renamed from: j */
    public abstract void mo3139j(Object obj);

    /* JADX INFO: renamed from: k */
    public abstract T mo3140k(T t8, T t10);

    /* JADX INFO: renamed from: l */
    public final void m3141l(B b, InterfaceC0609f1 interfaceC0609f1, int i10) {
        while (interfaceC0609f1.mo2635A() != Integer.MAX_VALUE && m3142m(b, interfaceC0609f1, i10)) {
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m3142m(B b, InterfaceC0609f1 interfaceC0609f1, int i10) throws C0593a0 {
        int iMo2651a = interfaceC0609f1.mo2651a();
        int iM3297a = C0648s1.m3297a(iMo2651a);
        int iM3298b = C0648s1.m3298b(iMo2651a);
        if (iM3298b == 0) {
            mo3134e(b, iM3297a, interfaceC0609f1.mo2642H());
            return true;
        }
        if (iM3298b == 1) {
            mo3131b(b, iM3297a, interfaceC0609f1.mo2652b());
            return true;
        }
        if (iM3298b == 2) {
            mo3133d(b, iM3297a, interfaceC0609f1.mo2665o());
            return true;
        }
        if (iM3298b != 3) {
            if (iM3298b == 4) {
                return false;
            }
            if (iM3298b != 5) {
                throw C0593a0.m2581e();
            }
            mo3130a(b, iM3297a, interfaceC0609f1.mo2671u());
            return true;
        }
        B bMo3143n = mo3143n();
        int iM3299c = C0648s1.m3299c(iM3297a, 4);
        int i11 = i10 + 1;
        if (i11 >= f2643a) {
            throw C0593a0.m2585i();
        }
        m3141l(bMo3143n, interfaceC0609f1, i11);
        if (iM3299c != interfaceC0609f1.mo2651a()) {
            throw C0593a0.m2578b();
        }
        mo3132c(b, iM3297a, mo3147r(bMo3143n));
        return true;
    }

    /* JADX INFO: renamed from: n */
    public abstract B mo3143n();

    /* JADX INFO: renamed from: o */
    public abstract void mo3144o(Object obj, B b);

    /* JADX INFO: renamed from: p */
    public abstract void mo3145p(Object obj, T t8);

    /* JADX INFO: renamed from: q */
    public abstract boolean mo3146q(InterfaceC0609f1 interfaceC0609f1);

    /* JADX INFO: renamed from: r */
    public abstract T mo3147r(B b);

    /* JADX INFO: renamed from: s */
    public abstract void mo3148s(T t8, InterfaceC0651t1 interfaceC0651t1);

    /* JADX INFO: renamed from: t */
    public abstract void mo3149t(T t8, InterfaceC0651t1 interfaceC0651t1);
}
