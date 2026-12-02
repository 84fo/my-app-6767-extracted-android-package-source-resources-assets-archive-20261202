package p057cp;

import p509vo.IdConfig;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: cp.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C3432c implements GovernmentIdHintWorker.b {

    /* JADX INFO: renamed from: a */
    public final C3431b f15019a;

    public C3432c(C3431b c3431b) {
        this.f15019a = c3431b;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<GovernmentIdHintWorker.b> m18275b(C3431b c3431b) {
        return C12698e.m48403a(new C3432c(c3431b));
    }

    @Override // p057cp.GovernmentIdHintWorker.b
    /* JADX INFO: renamed from: a */
    public GovernmentIdHintWorker mo18266a(IdConfig.e eVar) {
        return this.f15019a.m18274b(eVar);
    }
}
