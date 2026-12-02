package aq;

import p143g.AbstractC5477d;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: aq.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C0918t implements InterfaceC12697d<AbstractC5477d<String[]>> {

    /* JADX INFO: renamed from: a */
    public final C0915q f4237a;

    public C0918t(C0915q c0915q) {
        this.f4237a = c0915q;
    }

    /* JADX INFO: renamed from: a */
    public static C0918t m5415a(C0915q c0915q) {
        return new C0918t(c0915q);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5477d<String[]> m5416c(C0915q c0915q) {
        return (AbstractC5477d) C12701h.m48415e(c0915q.m5411a());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC5477d<String[]> get() {
        return m5416c(this.f4237a);
    }
}
