package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C11440o implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42055a;

    public C11440o(C11432g c11432g) {
        this.f42055a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11440o m44641a(C11432g c11432g) {
        return new C11440o(c11432g);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC11429d m44642c(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44615h());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44642c(this.f42055a);
    }
}
