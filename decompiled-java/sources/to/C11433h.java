package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C11433h implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42048a;

    public C11433h(C11432g c11432g) {
        this.f42048a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC11429d m44620a(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44608a());
    }

    /* JADX INFO: renamed from: b */
    public static C11433h m44621b(C11432g c11432g) {
        return new C11433h(c11432g);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44620a(this.f42048a);
    }
}
