package p253kq;

import mv.InterfaceC8387a0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: kq.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C7338g implements InterfaceC12697d<InterfaceC8387a0> {

    /* JADX INFO: renamed from: a */
    public final C7337f f28370a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C7334c> f28371b;

    public C7338g(C7337f c7337f, InterfaceC12702i<C7334c> interfaceC12702i) {
        this.f28370a = c7337f;
        this.f28371b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C7338g m30769a(C7337f c7337f, InterfaceC12702i<C7334c> interfaceC12702i) {
        return new C7338g(c7337f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC8387a0 m30770c(C7337f c7337f, C7334c c7334c) {
        return (InterfaceC8387a0) C12701h.m48415e(c7337f.m30767b(c7334c));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC8387a0 get() {
        return m30770c(this.f28370a, this.f28371b.get());
    }
}
