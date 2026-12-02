package es;

import aq.InterfaceC0892b;
import gs.InterfaceC5999c;
import mo.InterfaceC8127a;
import p143g.AbstractC5477d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: es.p1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4591p1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC5999c> f18536a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC8127a> f18537b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<AbstractC5477d<InterfaceC0892b>> f18538c;

    public C4591p1(InterfaceC12702i<InterfaceC5999c> interfaceC12702i, InterfaceC12702i<InterfaceC8127a> interfaceC12702i2, InterfaceC12702i<AbstractC5477d<InterfaceC0892b>> interfaceC12702i3) {
        this.f18536a = interfaceC12702i;
        this.f18537b = interfaceC12702i2;
        this.f18538c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C4591p1 m22007a(InterfaceC12702i<InterfaceC5999c> interfaceC12702i, InterfaceC12702i<InterfaceC8127a> interfaceC12702i2, InterfaceC12702i<AbstractC5477d<InterfaceC0892b>> interfaceC12702i3) {
        return new C4591p1(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C4583o1 m22008c(InterfaceC5999c interfaceC5999c, InterfaceC8127a interfaceC8127a, AbstractC5477d<InterfaceC0892b> abstractC5477d, String str, String str2, String str3, String str4) {
        return new C4583o1(interfaceC5999c, interfaceC8127a, abstractC5477d, str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: b */
    public C4583o1 m22009b(String str, String str2, String str3, String str4) {
        return m22008c(this.f18536a.get(), this.f18537b.get(), this.f18538c.get(), str, str2, str3, str4);
    }
}
