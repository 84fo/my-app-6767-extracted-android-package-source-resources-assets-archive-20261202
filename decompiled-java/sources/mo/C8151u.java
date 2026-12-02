package mo;

import android.content.Context;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C8151u implements InterfaceC12697d<C8150t> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f30437a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC8143m> f30438b;

    public C8151u(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC8143m> interfaceC12702i2) {
        this.f30437a = interfaceC12702i;
        this.f30438b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C8151u m33110a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC8143m> interfaceC12702i2) {
        return new C8151u(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C8150t m33111c(Context context, InterfaceC8143m interfaceC8143m) {
        return new C8150t(context, interfaceC8143m);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8150t get() {
        return m33111c(this.f30437a.get(), this.f30438b.get());
    }
}
