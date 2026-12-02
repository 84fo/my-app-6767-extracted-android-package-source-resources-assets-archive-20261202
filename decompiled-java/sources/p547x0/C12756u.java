package p547x0;

import p549x2.InterfaceC12772a;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x0.u */
/* JADX INFO: loaded from: classes.dex */
public class C12756u<T> implements InterfaceC12772a<T> {

    /* JADX INFO: renamed from: a */
    public InterfaceC12772a<T> f46387a;

    /* JADX INFO: renamed from: a */
    public void m48516a(InterfaceC12772a<T> interfaceC12772a) {
        this.f46387a = interfaceC12772a;
    }

    @Override // p549x2.InterfaceC12772a
    public void accept(T t8) {
        Intrinsics.m30302d(this.f46387a, "Listener is not set.");
        this.f46387a.accept(t8);
    }
}
