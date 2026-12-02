package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p1 */
/* JADX INFO: loaded from: classes.dex */
public class C0639p1 extends AbstractC0633n1<C0636o1, C0636o1> {
    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C0636o1 mo3136g(Object obj) {
        return ((AbstractC0658x) obj).unknownFields;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int mo3137h(C0636o1 c0636o1) {
        return c0636o1.m3165d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo3138i(C0636o1 c0636o1) {
        return c0636o1.m3166e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public C0636o1 mo3140k(C0636o1 c0636o1, C0636o1 c0636o2) {
        if (C0636o1.m3155c().equals(c0636o2)) {
            return c0636o1;
        }
        return C0636o1.m3155c().equals(c0636o1) ? C0636o1.m3158j(c0636o1, c0636o2) : c0636o1.m3168i(c0636o2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C0636o1 mo3143n() {
        return C0636o1.m3159k();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo3144o(Object obj, C0636o1 c0636o1) {
        mo3145p(obj, c0636o1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo3145p(Object obj, C0636o1 c0636o1) {
        ((AbstractC0658x) obj).unknownFields = c0636o1;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public C0636o1 mo3147r(C0636o1 c0636o1) {
        c0636o1.m3167h();
        return c0636o1;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo3148s(C0636o1 c0636o1, InterfaceC0651t1 interfaceC0651t1) {
        c0636o1.m3171p(interfaceC0651t1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo3149t(C0636o1 c0636o1, InterfaceC0651t1 interfaceC0651t1) {
        c0636o1.m3172r(interfaceC0651t1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: j */
    public void mo3139j(Object obj) {
        mo3136g(obj).m3167h();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: q */
    public boolean mo3146q(InterfaceC0609f1 interfaceC0609f1) {
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo3130a(C0636o1 c0636o1, int i10, int i11) {
        c0636o1.m3170n(C0648s1.m3299c(i10, 5), Integer.valueOf(i11));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo3131b(C0636o1 c0636o1, int i10, long j10) {
        c0636o1.m3170n(C0648s1.m3299c(i10, 1), Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo3132c(C0636o1 c0636o1, int i10, C0636o1 c0636o2) {
        c0636o1.m3170n(C0648s1.m3299c(i10, 3), c0636o2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo3133d(C0636o1 c0636o1, int i10, AbstractC0610g abstractC0610g) {
        c0636o1.m3170n(C0648s1.m3299c(i10, 2), abstractC0610g);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo3134e(C0636o1 c0636o1, int i10, long j10) {
        c0636o1.m3170n(C0648s1.m3299c(i10, 0), Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0633n1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C0636o1 mo3135f(Object obj) {
        C0636o1 c0636o1Mo3136g = mo3136g(obj);
        if (c0636o1Mo3136g != C0636o1.m3155c()) {
            return c0636o1Mo3136g;
        }
        C0636o1 c0636o1M3159k = C0636o1.m3159k();
        mo3145p(obj, c0636o1M3159k);
        return c0636o1M3159k;
    }
}
