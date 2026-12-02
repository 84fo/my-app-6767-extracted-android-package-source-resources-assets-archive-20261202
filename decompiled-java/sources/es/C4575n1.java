package es;

import android.content.Context;
import com.withpersona.sdk2.inquiry.p056ui.network.C3428b;
import gs.C5997a;
import nr.C9019b;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: es.n1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4575n1 implements InterfaceC12697d<C4551k1> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f18478a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C3428b.a> f18479b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C5997a.a> f18480c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C9019b.a> f18481d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C4554k4.a> f18482e;

    public C4575n1(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C3428b.a> interfaceC12702i2, InterfaceC12702i<C5997a.a> interfaceC12702i3, InterfaceC12702i<C9019b.a> interfaceC12702i4, InterfaceC12702i<C4554k4.a> interfaceC12702i5) {
        this.f18478a = interfaceC12702i;
        this.f18479b = interfaceC12702i2;
        this.f18480c = interfaceC12702i3;
        this.f18481d = interfaceC12702i4;
        this.f18482e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C4575n1 m21995a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C3428b.a> interfaceC12702i2, InterfaceC12702i<C5997a.a> interfaceC12702i3, InterfaceC12702i<C9019b.a> interfaceC12702i4, InterfaceC12702i<C4554k4.a> interfaceC12702i5) {
        return new C4575n1(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C4551k1 m21996c(Context context, C3428b.a aVar, C5997a.a aVar2, C9019b.a aVar3, C4554k4.a aVar4) {
        return new C4551k1(context, aVar, aVar2, aVar3, aVar4);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4551k1 get() {
        return m21996c(this.f18478a.get(), this.f18479b.get(), this.f18480c.get(), this.f18481d.get(), this.f18482e.get());
    }
}
