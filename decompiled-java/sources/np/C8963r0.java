package np;

import android.content.Context;
import p019av.InterfaceC1021p0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.r0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8963r0 implements InterfaceC12697d<C8961q0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f34221a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC1021p0> f34222b;

    public C8963r0(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i2) {
        this.f34221a = interfaceC12702i;
        this.f34222b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C8963r0 m36709a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i2) {
        return new C8963r0(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C8961q0 m36710c(Context context, InterfaceC1021p0 interfaceC1021p0) {
        return new C8961q0(context, interfaceC1021p0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8961q0 get() {
        return m36710c(this.f34221a.get(), this.f34222b.get());
    }
}
