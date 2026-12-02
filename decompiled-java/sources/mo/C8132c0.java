package mo;

import android.content.Context;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8132c0 implements InterfaceC12697d<C8130b0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f30405a;

    public C8132c0(InterfaceC12702i<Context> interfaceC12702i) {
        this.f30405a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8132c0 m33059a(InterfaceC12702i<Context> interfaceC12702i) {
        return new C8132c0(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C8130b0 m33060c(Context context) {
        return new C8130b0(context);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8130b0 get() {
        return m33060c(this.f30405a.get());
    }
}
