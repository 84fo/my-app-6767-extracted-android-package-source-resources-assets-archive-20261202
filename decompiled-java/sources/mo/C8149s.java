package mo;

import android.content.Context;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C8149s implements InterfaceC12697d<C8148r> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f30434a;

    public C8149s(InterfaceC12702i<Context> interfaceC12702i) {
        this.f30434a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8149s m33106a(InterfaceC12702i<Context> interfaceC12702i) {
        return new C8149s(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C8148r m33107c(Context context) {
        return new C8148r(context);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8148r get() {
        return m33107c(this.f30434a.get());
    }
}
