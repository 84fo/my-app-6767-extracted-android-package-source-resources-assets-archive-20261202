package sn;

import p087dv.InterfaceC3909b0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import p634zt.C13946n;

/* JADX INFO: renamed from: sn.i0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C11032i0 implements InterfaceC12697d<C11029h0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC3909b0<C13946n<InterfaceC11063w0>>> f40854a;

    public C11032i0(InterfaceC12702i<InterfaceC3909b0<C13946n<InterfaceC11063w0>>> interfaceC12702i) {
        this.f40854a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11032i0 m43468a(InterfaceC12702i<InterfaceC3909b0<C13946n<InterfaceC11063w0>>> interfaceC12702i) {
        return new C11032i0(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C11029h0 m43469c(InterfaceC3909b0<C13946n<InterfaceC11063w0>> interfaceC3909b0) {
        return new C11029h0(interfaceC3909b0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11029h0 get() {
        return m43469c(this.f40854a.get());
    }
}
