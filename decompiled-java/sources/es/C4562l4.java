package es;

import android.content.Context;
import p143g.AbstractC5477d;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: es.l4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4562l4 implements InterfaceC12697d<C4554k4.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<AbstractC5477d<String[]>> f18450a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<AbstractC5477d<String[]>> f18451b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<Context> f18452c;

    public C4562l4(InterfaceC12702i<AbstractC5477d<String[]>> interfaceC12702i, InterfaceC12702i<AbstractC5477d<String[]>> interfaceC12702i2, InterfaceC12702i<Context> interfaceC12702i3) {
        this.f18450a = interfaceC12702i;
        this.f18451b = interfaceC12702i2;
        this.f18452c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C4562l4 m21986a(InterfaceC12702i<AbstractC5477d<String[]>> interfaceC12702i, InterfaceC12702i<AbstractC5477d<String[]>> interfaceC12702i2, InterfaceC12702i<Context> interfaceC12702i3) {
        return new C4562l4(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C4554k4.a m21987c(AbstractC5477d<String[]> abstractC5477d, AbstractC5477d<String[]> abstractC5477d2, Context context) {
        return new C4554k4.a(abstractC5477d, abstractC5477d2, context);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4554k4.a get() {
        return m21987c(this.f18450a.get(), this.f18451b.get(), this.f18452c.get());
    }
}
