package p631zq;

import p019av.AbstractC1003l0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: zq.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13910b implements InterfaceC12697d<C13909a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<AbstractC1003l0> f50497a;

    public C13910b(InterfaceC12702i<AbstractC1003l0> interfaceC12702i) {
        this.f50497a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C13910b m52607a(InterfaceC12702i<AbstractC1003l0> interfaceC12702i) {
        return new C13910b(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C13909a m52608c(AbstractC1003l0 abstractC1003l0) {
        return new C13909a(abstractC1003l0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13909a get() {
        return m52608c(this.f50497a.get());
    }
}
