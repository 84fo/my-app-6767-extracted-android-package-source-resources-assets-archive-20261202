package p509vo;

import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: vo.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C12223q implements GovernmentIdAnalyzeWorker.a {

    /* JADX INFO: renamed from: a */
    public final C12218p f44914a;

    public C12223q(C12218p c12218p) {
        this.f44914a = c12218p;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<GovernmentIdAnalyzeWorker.a> m47371b(C12218p c12218p) {
        return C12698e.m48403a(new C12223q(c12218p));
    }

    @Override // p509vo.GovernmentIdAnalyzeWorker.a
    /* JADX INFO: renamed from: a */
    public GovernmentIdAnalyzeWorker mo47355a(IdConfig.e eVar, String str) {
        return this.f44914a.m47370b(eVar, str);
    }
}
