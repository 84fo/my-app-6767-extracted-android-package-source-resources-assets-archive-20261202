package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C11438m implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42053a;

    public C11438m(C11432g c11432g) {
        this.f42053a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11438m m44635a(C11432g c11432g) {
        return new C11438m(c11432g);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC11429d m44636c(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44613f());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44636c(this.f42053a);
    }
}
