package p137fq;

import android.content.Context;
import p143g.AbstractC5477d;
import p143g.C5482i;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: fq.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C5371k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<AbstractC5477d<C5482i>> f21107a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Context> f21108b;

    public C5371k(InterfaceC12702i<AbstractC5477d<C5482i>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2) {
        this.f21107a = interfaceC12702i;
        this.f21108b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C5371k m24587a(InterfaceC12702i<AbstractC5477d<C5482i>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2) {
        return new C5371k(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C5368j m24588c(AbstractC5477d<C5482i> abstractC5477d, Context context) {
        return new C5368j(abstractC5477d, context);
    }

    /* JADX INFO: renamed from: b */
    public C5368j m24589b() {
        return m24588c(this.f21107a.get(), this.f21108b.get());
    }
}
