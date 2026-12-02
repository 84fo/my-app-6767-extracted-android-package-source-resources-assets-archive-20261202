package aq;

import p143g.AbstractC5477d;
import p143g.C5482i;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: aq.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0901f0 implements InterfaceC12697d<AbstractC5477d<C5482i>> {

    /* JADX INFO: renamed from: a */
    public final C0895c0 f4219a;

    public C0901f0(C0895c0 c0895c0) {
        this.f4219a = c0895c0;
    }

    /* JADX INFO: renamed from: a */
    public static C0901f0 m5377a(C0895c0 c0895c0) {
        return new C0901f0(c0895c0);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5477d<C5482i> m5378c(C0895c0 c0895c0) {
        return (AbstractC5477d) C12701h.m48415e(c0895c0.m5366a());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC5477d<C5482i> get() {
        return m5378c(this.f4219a);
    }
}
