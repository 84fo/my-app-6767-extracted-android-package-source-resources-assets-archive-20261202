package np;

import android.content.Context;
import nr.C9019b;
import p485up.InterfaceC11868w;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.n0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8955n0 implements InterfaceC12697d<C8953m0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f34182a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C9019b.a> f34183b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC11868w> f34184c;

    public C8955n0(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C9019b.a> interfaceC12702i2, InterfaceC12702i<InterfaceC11868w> interfaceC12702i3) {
        this.f34182a = interfaceC12702i;
        this.f34183b = interfaceC12702i2;
        this.f34184c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C8955n0 m36676a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C9019b.a> interfaceC12702i2, InterfaceC12702i<InterfaceC11868w> interfaceC12702i3) {
        return new C8955n0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C8953m0 m36677c(Context context, C9019b.a aVar, InterfaceC11868w interfaceC11868w) {
        return new C8953m0(context, aVar, interfaceC11868w);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8953m0 get() {
        return m36677c(this.f34182a.get(), this.f34183b.get(), this.f34184c.get());
    }
}
