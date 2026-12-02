package np;

import com.withpersona.sdk2.inquiry.internal.C3277t;
import p019av.AbstractC1003l0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.l0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8951l0 implements InterfaceC12697d<C3277t> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C8953m0> f34153a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<AbstractC1003l0> f34154b;

    public C8951l0(InterfaceC12702i<C8953m0> interfaceC12702i, InterfaceC12702i<AbstractC1003l0> interfaceC12702i2) {
        this.f34153a = interfaceC12702i;
        this.f34154b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C8951l0 m36662a(InterfaceC12702i<C8953m0> interfaceC12702i, InterfaceC12702i<AbstractC1003l0> interfaceC12702i2) {
        return new C8951l0(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C3277t m36663c(C8953m0 c8953m0, AbstractC1003l0 abstractC1003l0) {
        return new C3277t(c8953m0, abstractC1003l0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3277t get() {
        return m36663c(this.f34153a.get(), this.f34154b.get());
    }
}
