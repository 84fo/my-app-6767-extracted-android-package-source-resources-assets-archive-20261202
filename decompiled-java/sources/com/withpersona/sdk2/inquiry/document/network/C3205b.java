package com.withpersona.sdk2.inquiry.document.network;

import p366po.InterfaceC10092c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C3205b implements InterfaceC12697d<C3204a.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC10092c> f13011a;

    public C3205b(InterfaceC12702i<InterfaceC10092c> interfaceC12702i) {
        this.f13011a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C3205b m16672a(InterfaceC12702i<InterfaceC10092c> interfaceC12702i) {
        return new C3205b(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3204a.a m16673c(InterfaceC10092c interfaceC10092c) {
        return new C3204a.a(interfaceC10092c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3204a.a get() {
        return m16673c(this.f13011a.get());
    }
}
