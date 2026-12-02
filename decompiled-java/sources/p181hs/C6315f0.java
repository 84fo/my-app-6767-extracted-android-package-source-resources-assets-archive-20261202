package p181hs;

import android.content.Context;
import com.withpersona.sdk2.inquiry.p056ui.network.C3428b;
import es.C4554k4;
import gs.C5997a;
import nr.C9019b;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: hs.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6315f0 implements InterfaceC12697d<C6312e0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f24062a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C3428b.a> f24063b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C5997a.a> f24064c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C9019b.a> f24065d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C4554k4.a> f24066e;

    public C6315f0(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C3428b.a> interfaceC12702i2, InterfaceC12702i<C5997a.a> interfaceC12702i3, InterfaceC12702i<C9019b.a> interfaceC12702i4, InterfaceC12702i<C4554k4.a> interfaceC12702i5) {
        this.f24062a = interfaceC12702i;
        this.f24063b = interfaceC12702i2;
        this.f24064c = interfaceC12702i3;
        this.f24065d = interfaceC12702i4;
        this.f24066e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C6315f0 m27288a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C3428b.a> interfaceC12702i2, InterfaceC12702i<C5997a.a> interfaceC12702i3, InterfaceC12702i<C9019b.a> interfaceC12702i4, InterfaceC12702i<C4554k4.a> interfaceC12702i5) {
        return new C6315f0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C6312e0 m27289c(Context context, C3428b.a aVar, C5997a.a aVar2, C9019b.a aVar3, C4554k4.a aVar4) {
        return new C6312e0(context, aVar, aVar2, aVar3, aVar4);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6312e0 get() {
        return m27289c(this.f24062a.get(), this.f24063b.get(), this.f24064c.get(), this.f24065d.get(), this.f24066e.get());
    }
}
