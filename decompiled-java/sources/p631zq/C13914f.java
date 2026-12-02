package p631zq;

import p019av.AbstractC1003l0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: zq.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C13914f implements InterfaceC12697d<AbstractC1003l0> {

    /* JADX INFO: renamed from: a */
    public final C13911c f50501a;

    public C13914f(C13911c c13911c) {
        this.f50501a = c13911c;
    }

    /* JADX INFO: renamed from: a */
    public static C13914f m52619a(C13911c c13911c) {
        return new C13914f(c13911c);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1003l0 m52620c(C13911c c13911c) {
        return (AbstractC1003l0) C12701h.m48415e(c13911c.m52612c());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC1003l0 get() {
        return m52620c(this.f50501a);
    }
}
