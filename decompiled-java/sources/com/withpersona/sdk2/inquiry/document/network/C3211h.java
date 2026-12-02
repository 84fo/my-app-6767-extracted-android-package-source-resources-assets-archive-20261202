package com.withpersona.sdk2.inquiry.document.network;

import ar.InterfaceC0925a;
import p366po.InterfaceC10092c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import so.InterfaceC11070a;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C3211h implements InterfaceC12697d<C3210g.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC10092c> f13109a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC11070a> f13110b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC0925a> f13111c;

    public C3211h(InterfaceC12702i<InterfaceC10092c> interfaceC12702i, InterfaceC12702i<InterfaceC11070a> interfaceC12702i2, InterfaceC12702i<InterfaceC0925a> interfaceC12702i3) {
        this.f13109a = interfaceC12702i;
        this.f13110b = interfaceC12702i2;
        this.f13111c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C3211h m16727a(InterfaceC12702i<InterfaceC10092c> interfaceC12702i, InterfaceC12702i<InterfaceC11070a> interfaceC12702i2, InterfaceC12702i<InterfaceC0925a> interfaceC12702i3) {
        return new C3211h(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C3210g.a m16728c(InterfaceC10092c interfaceC10092c, InterfaceC11070a interfaceC11070a, InterfaceC0925a interfaceC0925a) {
        return new C3210g.a(interfaceC10092c, interfaceC11070a, interfaceC0925a);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3210g.a get() {
        return m16728c(this.f13109a.get(), this.f13110b.get(), this.f13111c.get());
    }
}
