package np;

import p019av.InterfaceC1021p0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: np.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C8962r implements InterfaceC12697d<InterfaceC1021p0> {

    /* JADX INFO: renamed from: a */
    public final C8954n f34220a;

    public C8962r(C8954n c8954n) {
        this.f34220a = c8954n;
    }

    /* JADX INFO: renamed from: a */
    public static C8962r m36706a(C8954n c8954n) {
        return new C8962r(c8954n);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC1021p0 m36707c(C8954n c8954n) {
        return (InterfaceC1021p0) C12701h.m48415e(c8954n.getLifecycleCoroutineScope());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1021p0 get() {
        return m36707c(this.f34220a);
    }
}
