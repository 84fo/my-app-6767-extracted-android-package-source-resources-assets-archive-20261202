package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import p427rp.InterfaceC10787a;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C3239b implements InterfaceC12697d<InterfaceC10787a> {

    /* JADX INFO: renamed from: a */
    public final C3238a f13639a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C3241d> f13640b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C3243f.a> f13641c;

    public C3239b(C3238a c3238a, InterfaceC12702i<C3241d> interfaceC12702i, InterfaceC12702i<C3243f.a> interfaceC12702i2) {
        this.f13639a = c3238a;
        this.f13640b = interfaceC12702i;
        this.f13641c = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10787a m16978a(C3238a c3238a, C3241d c3241d, C3243f.a aVar) {
        return (InterfaceC10787a) C12701h.m48415e(c3238a.m16977a(c3241d, aVar));
    }

    /* JADX INFO: renamed from: b */
    public static C3239b m16979b(C3238a c3238a, InterfaceC12702i<C3241d> interfaceC12702i, InterfaceC12702i<C3243f.a> interfaceC12702i2) {
        return new C3239b(c3238a, interfaceC12702i, interfaceC12702i2);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC10787a get() {
        return m16978a(this.f13639a, this.f13640b.get(), this.f13641c.get());
    }
}
