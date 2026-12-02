package aq;

import p143g.AbstractC5477d;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: aq.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C0924z implements InterfaceC12697d<AbstractC5477d<String>> {

    /* JADX INFO: renamed from: a */
    public final C0921w f4245a;

    public C0924z(C0921w c0921w) {
        this.f4245a = c0921w;
    }

    /* JADX INFO: renamed from: a */
    public static C0924z m5424a(C0921w c0921w) {
        return new C0924z(c0921w);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5477d<String> m5425c(C0921w c0921w) {
        return (AbstractC5477d) C12701h.m48415e(c0921w.m5420a());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC5477d<String> get() {
        return m5425c(this.f4245a);
    }
}
