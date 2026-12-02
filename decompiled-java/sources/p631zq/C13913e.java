package p631zq;

import p019av.AbstractC1003l0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: zq.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C13913e implements InterfaceC12697d<AbstractC1003l0> {

    /* JADX INFO: renamed from: a */
    public final C13911c f50500a;

    public C13913e(C13911c c13911c) {
        this.f50500a = c13911c;
    }

    /* JADX INFO: renamed from: a */
    public static C13913e m52616a(C13911c c13911c) {
        return new C13913e(c13911c);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1003l0 m52617c(C13911c c13911c) {
        return (AbstractC1003l0) C12701h.m48415e(c13911c.m52611b());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC1003l0 get() {
        return m52617c(this.f50500a);
    }
}
