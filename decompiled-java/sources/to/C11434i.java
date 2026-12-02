package to;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: to.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C11434i implements InterfaceC12697d<InterfaceC11429d> {

    /* JADX INFO: renamed from: a */
    public final C11432g f42049a;

    public C11434i(C11432g c11432g) {
        this.f42049a = c11432g;
    }

    /* JADX INFO: renamed from: a */
    public static C11434i m44623a(C11432g c11432g) {
        return new C11434i(c11432g);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC11429d m44624b(C11432g c11432g) {
        return (InterfaceC11429d) C12701h.m48415e(c11432g.m44609b());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC11429d get() {
        return m44624b(this.f42049a);
    }
}
