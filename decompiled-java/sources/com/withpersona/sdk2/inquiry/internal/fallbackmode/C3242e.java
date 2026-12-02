package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import hn.C6249w;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C3242e implements InterfaceC12697d<C3241d> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<FallbackModeService> f13693a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C6249w> f13694b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C3246i.a> f13695c;

    public C3242e(InterfaceC12702i<FallbackModeService> interfaceC12702i, InterfaceC12702i<C6249w> interfaceC12702i2, InterfaceC12702i<C3246i.a> interfaceC12702i3) {
        this.f13693a = interfaceC12702i;
        this.f13694b = interfaceC12702i2;
        this.f13695c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C3242e m16994a(InterfaceC12702i<FallbackModeService> interfaceC12702i, InterfaceC12702i<C6249w> interfaceC12702i2, InterfaceC12702i<C3246i.a> interfaceC12702i3) {
        return new C3242e(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C3241d m16995c(FallbackModeService fallbackModeService, C6249w c6249w, C3246i.a aVar) {
        return new C3241d(fallbackModeService, c6249w, aVar);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3241d get() {
        return m16995c(this.f13693a.get(), this.f13694b.get(), this.f13695c.get());
    }
}
