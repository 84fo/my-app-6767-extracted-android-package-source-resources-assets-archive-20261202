package p136fp;

import ir.C6664b;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: fp.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C5307k implements InterfaceC12697d<C5301i> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C6664b> f20914a;

    public C5307k(InterfaceC12702i<C6664b> interfaceC12702i) {
        this.f20914a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C5307k m24469a(InterfaceC12702i<C6664b> interfaceC12702i) {
        return new C5307k(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C5301i m24470c(C6664b c6664b) {
        return new C5301i(c6664b);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5301i get() {
        return m24470c(this.f20914a.get());
    }
}
