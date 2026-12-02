package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C11444s implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42059a;

    public C11444s(C11432g c11432g) {
        this.f42059a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11444s m44653a(C11432g c11432g) {
        return new C11444s(c11432g);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC11429d m44654c(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44619l());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44654c(this.f42059a);
    }
}
