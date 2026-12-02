package p083dr;

import p019av.InterfaceC1021p0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: dr.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C3889d implements InterfaceC12697d<C3888c> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC3890e> f16392a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC1021p0> f16393b;

    public C3889d(InterfaceC12702i<InterfaceC3890e> interfaceC12702i, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i2) {
        this.f16392a = interfaceC12702i;
        this.f16393b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C3889d m19867a(InterfaceC12702i<InterfaceC3890e> interfaceC12702i, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i2) {
        return new C3889d(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C3888c m19868c(InterfaceC3890e interfaceC3890e, InterfaceC1021p0 interfaceC1021p0) {
        return new C3888c(interfaceC3890e, interfaceC1021p0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3888c get() {
        return m19868c(this.f16392a.get(), this.f16393b.get());
    }
}
