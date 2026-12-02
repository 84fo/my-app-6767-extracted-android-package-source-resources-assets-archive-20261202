package p484uo;

import p543wt.InterfaceC12702i;
import to.C11430e;

/* JADX INFO: renamed from: uo.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C11844d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C11430e> f43451a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC11842b> f43452b;

    public C11844d(InterfaceC12702i<C11430e> interfaceC12702i, InterfaceC12702i<InterfaceC11842b> interfaceC12702i2) {
        this.f43451a = interfaceC12702i;
        this.f43452b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C11844d m45827a(InterfaceC12702i<C11430e> interfaceC12702i, InterfaceC12702i<InterfaceC11842b> interfaceC12702i2) {
        return new C11844d(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C11843c m45828c(String str, C11430e c11430e, InterfaceC11842b interfaceC11842b) {
        return new C11843c(str, c11430e, interfaceC11842b);
    }

    /* JADX INFO: renamed from: b */
    public C11843c m45829b(String str) {
        return m45828c(str, this.f43451a.get(), this.f43452b.get());
    }
}
