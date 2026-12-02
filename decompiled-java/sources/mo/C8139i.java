package mo;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C8139i implements InterfaceC12697d<InterfaceC8133d> {

    /* JADX INFO: renamed from: a */
    public final C8135e f30418a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C8150t> f30419b;

    public C8139i(C8135e c8135e, InterfaceC12702i<C8150t> interfaceC12702i) {
        this.f30418a = c8135e;
        this.f30419b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8139i m33089a(C8135e c8135e, InterfaceC12702i<C8150t> interfaceC12702i) {
        return new C8139i(c8135e, interfaceC12702i);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8133d m33090b(C8135e c8135e, C8150t c8150t) {
        return (InterfaceC8133d) C12701h.m48415e(c8135e.m33078d(c8150t));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8133d get() {
        return m33090b(this.f30418a, this.f30419b.get());
    }
}
