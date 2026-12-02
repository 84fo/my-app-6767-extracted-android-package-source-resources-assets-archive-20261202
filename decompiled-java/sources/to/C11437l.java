package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C11437l implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42052a;

    public C11437l(C11432g c11432g) {
        this.f42052a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11437l m44632a(C11432g c11432g) {
        return new C11437l(c11432g);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC11429d m44633b(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44612e());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44633b(this.f42052a);
    }
}
