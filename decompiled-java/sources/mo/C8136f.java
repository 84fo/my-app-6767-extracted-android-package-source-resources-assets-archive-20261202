package mo;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C8136f implements InterfaceC12697d<InterfaceC8141k> {

    /* JADX INFO: renamed from: a */
    public final C8135e f30412a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C8156z> f30413b;

    public C8136f(C8135e c8135e, InterfaceC12702i<C8156z> interfaceC12702i) {
        this.f30412a = c8135e;
        this.f30413b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8141k m33080a(C8135e c8135e, C8156z c8156z) {
        return (InterfaceC8141k) C12701h.m48415e(c8135e.m33075a(c8156z));
    }

    /* JADX INFO: renamed from: b */
    public static C8136f m33081b(C8135e c8135e, InterfaceC12702i<C8156z> interfaceC12702i) {
        return new C8136f(c8135e, interfaceC12702i);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8141k get() {
        return m33080a(this.f30412a, this.f30413b.get());
    }
}
