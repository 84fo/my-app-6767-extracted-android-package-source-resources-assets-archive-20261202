package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C11443r implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42058a;

    public C11443r(C11432g c11432g) {
        this.f42058a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11443r m44650a(C11432g c11432g) {
        return new C11443r(c11432g);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC11429d m44651c(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44618k());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44651c(this.f42058a);
    }
}
