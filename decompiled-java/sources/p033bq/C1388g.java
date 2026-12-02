package p033bq;

import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: bq.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C1388g implements C1386e.a {

    /* JADX INFO: renamed from: a */
    public final C1387f f5870a;

    public C1388g(C1387f c1387f) {
        this.f5870a = c1387f;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC12702i<C1386e.a> m7604a(C1387f c1387f) {
        return C12698e.m48403a(new C1388g(c1387f));
    }

    @Override // p033bq.C1386e.a
    public C1386e create(String str) {
        return this.f5870a.m7603b(str);
    }
}
