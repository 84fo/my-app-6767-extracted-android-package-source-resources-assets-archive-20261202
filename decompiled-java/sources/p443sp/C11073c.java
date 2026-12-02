package p443sp;

import android.content.Context;
import p019av.AbstractC1003l0;
import p033bq.C1386e;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: sp.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C11073c implements InterfaceC12697d<C11071a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f41075a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C1386e.a> f41076b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC11076f> f41077c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<AbstractC1003l0> f41078d;

    public C11073c(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C1386e.a> interfaceC12702i2, InterfaceC12702i<InterfaceC11076f> interfaceC12702i3, InterfaceC12702i<AbstractC1003l0> interfaceC12702i4) {
        this.f41075a = interfaceC12702i;
        this.f41076b = interfaceC12702i2;
        this.f41077c = interfaceC12702i3;
        this.f41078d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C11073c m43604a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C1386e.a> interfaceC12702i2, InterfaceC12702i<InterfaceC11076f> interfaceC12702i3, InterfaceC12702i<AbstractC1003l0> interfaceC12702i4) {
        return new C11073c(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C11071a m43605c(Context context, C1386e.a aVar, InterfaceC11076f interfaceC11076f, AbstractC1003l0 abstractC1003l0) {
        return new C11071a(context, aVar, interfaceC11076f, abstractC1003l0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11071a get() {
        return m43605c(this.f41075a.get(), this.f41076b.get(), this.f41077c.get(), this.f41078d.get());
    }
}
