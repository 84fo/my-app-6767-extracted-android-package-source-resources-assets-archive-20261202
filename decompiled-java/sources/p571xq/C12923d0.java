package p571xq;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: xq.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C12923d0 implements InterfaceC12697d<InterfaceC12936k> {

    /* JADX INFO: renamed from: a */
    public final C12921c0 f47446a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C12955x> f47447b;

    public C12923d0(C12921c0 c12921c0, InterfaceC12702i<C12955x> interfaceC12702i) {
        this.f47446a = c12921c0;
        this.f47447b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C12923d0 m49455a(C12921c0 c12921c0, InterfaceC12702i<C12955x> interfaceC12702i) {
        return new C12923d0(c12921c0, interfaceC12702i);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12936k m49456b(C12921c0 c12921c0, C12955x c12955x) {
        return (InterfaceC12936k) C12701h.m48415e(c12921c0.m49452a(c12955x));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC12936k get() {
        return m49456b(this.f47446a, this.f47447b.get());
    }
}
