package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C11441p implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42056a;

    public C11441p(C11432g c11432g) {
        this.f42056a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11441p m44644a(C11432g c11432g) {
        return new C11441p(c11432g);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC11429d m44645c(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44616i());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44645c(this.f42056a);
    }
}
