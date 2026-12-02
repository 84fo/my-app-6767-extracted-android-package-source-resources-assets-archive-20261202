package gs;

import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: gs.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C5998b implements InterfaceC12697d<C5997a.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC5999c> f23249a;

    public C5998b(InterfaceC12702i<InterfaceC5999c> interfaceC12702i) {
        this.f23249a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C5998b m26344a(InterfaceC12702i<InterfaceC5999c> interfaceC12702i) {
        return new C5998b(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C5997a.a m26345c(InterfaceC5999c interfaceC5999c) {
        return new C5997a.a(interfaceC5999c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5997a.a get() {
        return m26345c(this.f23249a.get());
    }
}
