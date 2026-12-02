package com.withpersona.sdk2.inquiry.governmentid.network;

import fr.InterfaceC5419a;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.governmentid.network.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C3223a implements InterfaceC12697d<AutoClassifyWorker.C3220b> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC3224b> f13182a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC5419a> f13183b;

    public C3223a(InterfaceC12702i<InterfaceC3224b> interfaceC12702i, InterfaceC12702i<InterfaceC5419a> interfaceC12702i2) {
        this.f13182a = interfaceC12702i;
        this.f13183b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C3223a m16796a(InterfaceC12702i<InterfaceC3224b> interfaceC12702i, InterfaceC12702i<InterfaceC5419a> interfaceC12702i2) {
        return new C3223a(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static AutoClassifyWorker.C3220b m16797c(InterfaceC3224b interfaceC3224b, InterfaceC5419a interfaceC5419a) {
        return new AutoClassifyWorker.C3220b(interfaceC3224b, interfaceC5419a);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AutoClassifyWorker.C3220b get() {
        return m16797c(this.f13182a.get(), this.f13183b.get());
    }
}
