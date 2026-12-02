package p427rp;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import so.InterfaceC11070a;

/* JADX INFO: renamed from: rp.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C10792f implements InterfaceC12697d<InterfaceC11070a> {

    /* JADX INFO: renamed from: a */
    public final C10789c f39908a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C10795i> f39909b;

    public C10792f(C10789c c10789c, InterfaceC12702i<C10795i> interfaceC12702i) {
        this.f39908a = c10789c;
        this.f39909b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C10792f m42445a(C10789c c10789c, InterfaceC12702i<C10795i> interfaceC12702i) {
        return new C10792f(c10789c, interfaceC12702i);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC11070a m42446b(C10789c c10789c, C10795i c10795i) {
        return (InterfaceC11070a) C12701h.m48415e(c10789c.m42437c(c10795i));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC11070a get() {
        return m42446b(this.f39908a, this.f39909b.get());
    }
}
