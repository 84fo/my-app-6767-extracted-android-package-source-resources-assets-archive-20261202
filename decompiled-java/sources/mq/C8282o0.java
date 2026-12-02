package mq;

import java.util.Set;
import p313nn.InterfaceC8784b0;
import p314nq.C9004p0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mq.o0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8282o0 implements InterfaceC12697d<Set<InterfaceC8784b0<?>>> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C8288p> f30852a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C9004p0> f30853b;

    public C8282o0(InterfaceC12702i<C8288p> interfaceC12702i, InterfaceC12702i<C9004p0> interfaceC12702i2) {
        this.f30852a = interfaceC12702i;
        this.f30853b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C8282o0 m33361a(InterfaceC12702i<C8288p> interfaceC12702i, InterfaceC12702i<C9004p0> interfaceC12702i2) {
        return new C8282o0(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static Set<InterfaceC8784b0<?>> m33362c(C8288p c8288p, C9004p0 c9004p0) {
        return (Set) C12701h.m48415e(InterfaceC8275n0.m33359a(c8288p, c9004p0));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<InterfaceC8784b0<?>> get() {
        return m33362c(this.f30852a.get(), this.f30853b.get());
    }
}
