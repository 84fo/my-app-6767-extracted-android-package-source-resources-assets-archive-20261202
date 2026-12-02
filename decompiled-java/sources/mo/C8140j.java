package mo;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C8140j implements InterfaceC12697d<InterfaceC8143m> {

    /* JADX INFO: renamed from: a */
    public final C8135e f30420a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C8130b0> f30421b;

    public C8140j(C8135e c8135e, InterfaceC12702i<C8130b0> interfaceC12702i) {
        this.f30420a = c8135e;
        this.f30421b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8140j m33092a(C8135e c8135e, InterfaceC12702i<C8130b0> interfaceC12702i) {
        return new C8140j(c8135e, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC8143m m33093c(C8135e c8135e, C8130b0 c8130b0) {
        return (InterfaceC8143m) C12701h.m48415e(c8135e.m33079e(c8130b0));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC8143m get() {
        return m33093c(this.f30420a, this.f30421b.get());
    }
}
