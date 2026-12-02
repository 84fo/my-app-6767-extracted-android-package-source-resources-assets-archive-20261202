package aq;

import p143g.AbstractC5477d;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: aq.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C0912n implements InterfaceC12697d<AbstractC5477d<String[]>> {

    /* JADX INFO: renamed from: a */
    public final C0906i f4233a;

    public C0912n(C0906i c0906i) {
        this.f4233a = c0906i;
    }

    /* JADX INFO: renamed from: a */
    public static C0912n m5402a(C0906i c0906i) {
        return new C0912n(c0906i);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5477d<String[]> m5403c(C0906i c0906i) {
        return (AbstractC5477d) C12701h.m48415e(c0906i.m5389a());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC5477d<String[]> get() {
        return m5403c(this.f4233a);
    }
}
