package com.withpersona.sdk2.inquiry.document.network;

import p366po.InterfaceC10092c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import p571xq.InterfaceC12936k;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C3207d implements InterfaceC12697d<C3206c.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC10092c> f13068a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC12936k> f13069b;

    public C3207d(InterfaceC12702i<InterfaceC10092c> interfaceC12702i, InterfaceC12702i<InterfaceC12936k> interfaceC12702i2) {
        this.f13068a = interfaceC12702i;
        this.f13069b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C3207d m16701a(InterfaceC12702i<InterfaceC10092c> interfaceC12702i, InterfaceC12702i<InterfaceC12936k> interfaceC12702i2) {
        return new C3207d(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C3206c.a m16702c(InterfaceC10092c interfaceC10092c, InterfaceC12936k interfaceC12936k) {
        return new C3206c.a(interfaceC10092c, interfaceC12936k);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3206c.a get() {
        return m16702c(this.f13068a.get(), this.f13069b.get());
    }
}
