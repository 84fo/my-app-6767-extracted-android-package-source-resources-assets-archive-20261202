package aq;

import p143g.AbstractC5477d;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: aq.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C0902g implements InterfaceC12697d<AbstractC5477d<InterfaceC0892b>> {

    /* JADX INFO: renamed from: a */
    public final C0896d f4220a;

    public C0902g(C0896d c0896d) {
        this.f4220a = c0896d;
    }

    /* JADX INFO: renamed from: a */
    public static C0902g m5380a(C0896d c0896d) {
        return new C0902g(c0896d);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC5477d<InterfaceC0892b> m5381b(C0896d c0896d) {
        return (AbstractC5477d) C12701h.m48415e(c0896d.m5367a());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC5477d<InterfaceC0892b> get() {
        return m5381b(this.f4220a);
    }
}
