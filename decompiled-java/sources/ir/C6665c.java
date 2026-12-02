package ir;

import p019av.InterfaceC1021p0;
import p083dr.InterfaceC3890e;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import to.C11430e;

/* JADX INFO: renamed from: ir.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C6665c implements InterfaceC12697d<C6664b> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC3890e> f25592a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11430e> f25593b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC1021p0> f25594c;

    public C6665c(InterfaceC12702i<InterfaceC3890e> interfaceC12702i, InterfaceC12702i<C11430e> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3) {
        this.f25592a = interfaceC12702i;
        this.f25593b = interfaceC12702i2;
        this.f25594c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C6665c m28165a(InterfaceC12702i<InterfaceC3890e> interfaceC12702i, InterfaceC12702i<C11430e> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3) {
        return new C6665c(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C6664b m28166c(InterfaceC3890e interfaceC3890e, C11430e c11430e, InterfaceC1021p0 interfaceC1021p0) {
        return new C6664b(interfaceC3890e, c11430e, interfaceC1021p0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6664b get() {
        return m28166c(this.f25592a.get(), this.f25593b.get(), this.f25594c.get());
    }
}
