package p631zq;

import p019av.InterfaceC1021p0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: zq.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C13912d implements InterfaceC12697d<InterfaceC1021p0> {

    /* JADX INFO: renamed from: a */
    public final C13911c f50498a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C13909a> f50499b;

    public C13912d(C13911c c13911c, InterfaceC12702i<C13909a> interfaceC12702i) {
        this.f50498a = c13911c;
        this.f50499b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC1021p0 m52613a(C13911c c13911c, C13909a c13909a) {
        return (InterfaceC1021p0) C12701h.m48415e(c13911c.m52610a(c13909a));
    }

    /* JADX INFO: renamed from: b */
    public static C13912d m52614b(C13911c c13911c, InterfaceC12702i<C13909a> interfaceC12702i) {
        return new C13912d(c13911c, interfaceC12702i);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1021p0 get() {
        return m52613a(this.f50498a, this.f50499b.get());
    }
}
