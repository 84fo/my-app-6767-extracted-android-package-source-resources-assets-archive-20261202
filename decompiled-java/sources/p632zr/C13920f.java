package p632zr;

import android.app.Application;
import mv.C8393d0;
import p019av.InterfaceC1021p0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: zr.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C13920f implements InterfaceC12697d<C13917c> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C8393d0> f50538a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Application> f50539b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC1021p0> f50540c;

    public C13920f(InterfaceC12702i<C8393d0> interfaceC12702i, InterfaceC12702i<Application> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3) {
        this.f50538a = interfaceC12702i;
        this.f50539b = interfaceC12702i2;
        this.f50540c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C13920f m52647a(InterfaceC12702i<C8393d0> interfaceC12702i, InterfaceC12702i<Application> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3) {
        return new C13920f(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C13917c m52648c(C8393d0 c8393d0, Application application, InterfaceC1021p0 interfaceC1021p0) {
        return new C13917c(c8393d0, application, interfaceC1021p0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13917c get() {
        return m52648c(this.f50538a.get(), this.f50539b.get(), this.f50540c.get());
    }
}
