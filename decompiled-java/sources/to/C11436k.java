package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C11436k implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42051a;

    public C11436k(C11432g c11432g) {
        this.f42051a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11436k m44629a(C11432g c11432g) {
        return new C11436k(c11432g);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC11429d m44630b(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44611d());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44630b(this.f42051a);
    }
}
