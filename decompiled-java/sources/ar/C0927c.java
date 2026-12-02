package ar;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: ar.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C0927c implements InterfaceC12697d<InterfaceC0925a> {

    /* JADX INFO: renamed from: a */
    public final C0926b f4247a;

    public C0927c(C0926b c0926b) {
        this.f4247a = c0926b;
    }

    /* JADX INFO: renamed from: a */
    public static C0927c m5430a(C0926b c0926b) {
        return new C0927c(c0926b);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC0925a m5431b(C0926b c0926b) {
        return (InterfaceC0925a) C12701h.m48415e(c0926b.getDataCollector());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC0925a get() {
        return m5431b(this.f4247a);
    }
}
