package mo;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C8137g implements InterfaceC12697d<InterfaceC8127a> {

    /* JADX INFO: renamed from: a */
    public final C8135e f30414a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C8146p> f30415b;

    public C8137g(C8135e c8135e, InterfaceC12702i<C8146p> interfaceC12702i) {
        this.f30414a = c8135e;
        this.f30415b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8137g m33083a(C8135e c8135e, InterfaceC12702i<C8146p> interfaceC12702i) {
        return new C8137g(c8135e, interfaceC12702i);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8127a m33084b(C8135e c8135e, C8146p c8146p) {
        return (InterfaceC8127a) C12701h.m48415e(c8135e.m33076b(c8146p));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8127a get() {
        return m33084b(this.f30414a, this.f30415b.get());
    }
}
