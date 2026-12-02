package sn;

import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import to.C11430e;

/* JADX INFO: renamed from: sn.g1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C11027g1 implements InterfaceC12697d<C11024f1> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C11430e> f40818a;

    public C11027g1(InterfaceC12702i<C11430e> interfaceC12702i) {
        this.f40818a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11027g1 m43456a(InterfaceC12702i<C11430e> interfaceC12702i) {
        return new C11027g1(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C11024f1 m43457c(C11430e c11430e) {
        return new C11024f1(c11430e);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11024f1 get() {
        return m43457c(this.f40818a.get());
    }
}
