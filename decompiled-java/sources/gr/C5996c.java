package gr;

import androidx.p637lifecycle.C0703l0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: gr.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C5996c implements InterfaceC12697d<C5995b> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C0703l0> f23232a;

    public C5996c(InterfaceC12702i<C0703l0> interfaceC12702i) {
        this.f23232a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C5996c m26333a(InterfaceC12702i<C0703l0> interfaceC12702i) {
        return new C5996c(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C5995b m26334c(C0703l0 c0703l0) {
        return new C5995b(c0703l0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5995b get() {
        return m26334c(this.f23232a.get());
    }
}
