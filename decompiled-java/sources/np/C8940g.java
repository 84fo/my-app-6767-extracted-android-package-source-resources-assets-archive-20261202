package np;

import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import mo.InterfaceC8133d;
import p019av.AbstractC1003l0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C8940g implements InterfaceC12697d<C8938f> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC8133d> f34095a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C3266e> f34096b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<AbstractC1003l0> f34097c;

    public C8940g(InterfaceC12702i<InterfaceC8133d> interfaceC12702i, InterfaceC12702i<C3266e> interfaceC12702i2, InterfaceC12702i<AbstractC1003l0> interfaceC12702i3) {
        this.f34095a = interfaceC12702i;
        this.f34096b = interfaceC12702i2;
        this.f34097c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C8940g m36637a(InterfaceC12702i<InterfaceC8133d> interfaceC12702i, InterfaceC12702i<C3266e> interfaceC12702i2, InterfaceC12702i<AbstractC1003l0> interfaceC12702i3) {
        return new C8940g(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C8938f m36638c(InterfaceC8133d interfaceC8133d, C3266e c3266e, AbstractC1003l0 abstractC1003l0) {
        return new C8938f(interfaceC8133d, c3266e, abstractC1003l0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8938f get() {
        return m36638c(this.f34095a.get(), this.f34096b.get(), this.f34097c.get());
    }
}
