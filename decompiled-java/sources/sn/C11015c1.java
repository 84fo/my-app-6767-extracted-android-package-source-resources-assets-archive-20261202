package sn;

import p087dv.InterfaceC3909b0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import p568xn.C12884d;

/* JADX INFO: renamed from: sn.c1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C11015c1 implements InterfaceC12697d<C11012b1> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C11024f1> f40768a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC3909b0<C12884d>> f40769b;

    public C11015c1(InterfaceC12702i<C11024f1> interfaceC12702i, InterfaceC12702i<InterfaceC3909b0<C12884d>> interfaceC12702i2) {
        this.f40768a = interfaceC12702i;
        this.f40769b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C11015c1 m43399a(InterfaceC12702i<C11024f1> interfaceC12702i, InterfaceC12702i<InterfaceC3909b0<C12884d>> interfaceC12702i2) {
        return new C11015c1(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C11012b1 m43400c(C11024f1 c11024f1, InterfaceC3909b0<C12884d> interfaceC3909b0) {
        return new C11012b1(c11024f1, interfaceC3909b0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11012b1 get() {
        return m43400c(this.f40768a.get(), this.f40769b.get());
    }
}
