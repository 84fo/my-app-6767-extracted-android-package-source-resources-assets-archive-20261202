package p484uo;

import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: uo.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C11845e implements C11843c.a {

    /* JADX INFO: renamed from: a */
    public final C11844d f43453a;

    public C11845e(C11844d c11844d) {
        this.f43453a = c11844d;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC12702i<C11843c.a> m45830a(C11844d c11844d) {
        return C12698e.m48403a(new C11845e(c11844d));
    }

    @Override // p484uo.C11843c.a
    public C11843c create(String str) {
        return this.f43453a.m45829b(str);
    }
}
