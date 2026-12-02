package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C11439n implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42054a;

    public C11439n(C11432g c11432g) {
        this.f42054a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11439n m44638a(C11432g c11432g) {
        return new C11439n(c11432g);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC11429d m44639c(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44614g());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44639c(this.f42054a);
    }
}
