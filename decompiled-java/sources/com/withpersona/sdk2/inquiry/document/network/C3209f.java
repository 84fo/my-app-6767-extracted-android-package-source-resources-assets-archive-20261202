package com.withpersona.sdk2.inquiry.document.network;

import p366po.InterfaceC10092c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C3209f implements InterfaceC12697d<C3208e.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC10092c> f13086a;

    public C3209f(InterfaceC12702i<InterfaceC10092c> interfaceC12702i) {
        this.f13086a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C3209f m16712a(InterfaceC12702i<InterfaceC10092c> interfaceC12702i) {
        return new C3209f(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3208e.a m16713c(InterfaceC10092c interfaceC10092c) {
        return new C3208e.a(interfaceC10092c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3208e.a get() {
        return m16713c(this.f13086a.get());
    }
}
