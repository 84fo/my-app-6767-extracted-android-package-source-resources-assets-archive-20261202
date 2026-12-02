package sn;

import p087dv.InterfaceC3909b0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p568xn.C12884d;

/* JADX INFO: renamed from: sn.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C11050q implements InterfaceC12697d<InterfaceC3909b0<C12884d>> {

    /* JADX INFO: renamed from: a */
    public final C11044n f40891a;

    public C11050q(C11044n c11044n) {
        this.f40891a = c11044n;
    }

    /* JADX INFO: renamed from: a */
    public static C11050q m43513a(C11044n c11044n) {
        return new C11050q(c11044n);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC3909b0<C12884d> m43514c(C11044n c11044n) {
        return (InterfaceC3909b0) C12701h.m48415e(c11044n.m43496c());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC3909b0<C12884d> get() {
        return m43514c(this.f40891a);
    }
}
