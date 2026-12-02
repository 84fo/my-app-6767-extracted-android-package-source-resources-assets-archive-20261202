package p539wo;

import ir.C6664b;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: wo.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C12657q implements InterfaceC12697d<C12655o> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C6664b> f46167a;

    public C12657q(InterfaceC12702i<C6664b> interfaceC12702i) {
        this.f46167a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C12657q m48347a(InterfaceC12702i<C6664b> interfaceC12702i) {
        return new C12657q(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C12655o m48348c(C6664b c6664b) {
        return new C12655o(c6664b);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12655o get() {
        return m48348c(this.f46167a.get());
    }
}
