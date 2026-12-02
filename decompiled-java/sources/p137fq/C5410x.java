package p137fq;

import android.content.Context;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: fq.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C5410x implements InterfaceC12697d<C5401u> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f21261a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C5368j.a> f21262b;

    public C5410x(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C5368j.a> interfaceC12702i2) {
        this.f21261a = interfaceC12702i;
        this.f21262b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C5410x m24778a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C5368j.a> interfaceC12702i2) {
        return new C5410x(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C5401u m24779c(Context context, C5368j.a aVar) {
        return new C5401u(context, aVar);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5401u get() {
        return m24779c(this.f21261a.get(), this.f21262b.get());
    }
}
