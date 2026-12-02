package com.withpersona.sdk2.inquiry.p056ui.network;

import gs.InterfaceC5999c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.ui.network.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C3429c implements InterfaceC12697d<C3428b.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC5999c> f14992a;

    public C3429c(InterfaceC12702i<InterfaceC5999c> interfaceC12702i) {
        this.f14992a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C3429c m18255a(InterfaceC12702i<InterfaceC5999c> interfaceC12702i) {
        return new C3429c(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3428b.a m18256c(InterfaceC5999c interfaceC5999c) {
        return new C3428b.a(interfaceC5999c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3428b.a get() {
        return m18256c(this.f14992a.get());
    }
}
