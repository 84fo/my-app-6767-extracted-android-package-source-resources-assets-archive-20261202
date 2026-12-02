package p228js;

import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: js.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C6918c implements InterfaceC12697d<C6917b.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC6916a> f27314a;

    public C6918c(InterfaceC12702i<InterfaceC6916a> interfaceC12702i) {
        this.f27314a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C6918c m29028a(InterfaceC12702i<InterfaceC6916a> interfaceC12702i) {
        return new C6918c(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C6917b.a m29029c(InterfaceC6916a interfaceC6916a) {
        return new C6917b.a(interfaceC6916a);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6917b.a get() {
        return m29029c(this.f27314a.get());
    }
}
