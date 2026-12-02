package aq;

import p143g.AbstractC5477d;
import p143g.C5483j;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: aq.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C0913o implements InterfaceC12697d<AbstractC5477d<C5483j>> {

    /* JADX INFO: renamed from: a */
    public final C0906i f4234a;

    public C0913o(C0906i c0906i) {
        this.f4234a = c0906i;
    }

    /* JADX INFO: renamed from: a */
    public static C0913o m5405a(C0906i c0906i) {
        return new C0913o(c0906i);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5477d<C5483j> m5406c(C0906i c0906i) {
        return (AbstractC5477d) C12701h.m48415e(c0906i.m5390b());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC5477d<C5483j> get() {
        return m5406c(this.f4234a);
    }
}
