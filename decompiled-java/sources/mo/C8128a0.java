package mo;

import android.content.Context;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8128a0 implements InterfaceC12697d<C8156z> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f30399a;

    public C8128a0(InterfaceC12702i<Context> interfaceC12702i) {
        this.f30399a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8128a0 m33045a(InterfaceC12702i<Context> interfaceC12702i) {
        return new C8128a0(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C8156z m33046c(Context context) {
        return new C8156z(context);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8156z get() {
        return m33046c(this.f30399a.get());
    }
}
