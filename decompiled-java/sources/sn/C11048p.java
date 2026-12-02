package sn;

import p087dv.InterfaceC3909b0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p634zt.C13946n;

/* JADX INFO: renamed from: sn.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C11048p implements InterfaceC12697d<InterfaceC3909b0<C13946n<InterfaceC11063w0>>> {

    /* JADX INFO: renamed from: a */
    public final C11044n f40890a;

    public C11048p(C11044n c11044n) {
        this.f40890a = c11044n;
    }

    /* JADX INFO: renamed from: a */
    public static C11048p m43510a(C11044n c11044n) {
        return new C11048p(c11044n);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC3909b0<C13946n<InterfaceC11063w0>> m43511c(C11044n c11044n) {
        return (InterfaceC3909b0) C12701h.m48415e(c11044n.m43495b());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC3909b0<C13946n<InterfaceC11063w0>> get() {
        return m43511c(this.f40890a);
    }
}
