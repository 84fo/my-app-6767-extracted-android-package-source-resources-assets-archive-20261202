package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C11435j implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42050a;

    public C11435j(C11432g c11432g) {
        this.f42050a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11435j m44626a(C11432g c11432g) {
        return new C11435j(c11432g);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC11429d m44627b(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44610c());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44627b(this.f42050a);
    }
}
