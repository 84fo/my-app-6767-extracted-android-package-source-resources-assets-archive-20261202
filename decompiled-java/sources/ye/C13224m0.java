package ye;

import cf.C1606h0;
import gf.C5927a;

/* JADX INFO: renamed from: ye.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C13224m0 implements InterfaceC13230p0 {

    /* JADX INFO: renamed from: a */
    public final C5927a f48464a;

    /* JADX INFO: renamed from: b */
    public final C1606h0 f48465b;

    public C13224m0(C1606h0 c1606h0, C5927a c5927a) {
        this.f48465b = c1606h0;
        this.f48464a = c5927a;
    }

    /* JADX INFO: renamed from: b */
    public static C13224m0 m50580b(C1606h0 c1606h0) {
        return new C13224m0(c1606h0, C13236s0.m50627b(c1606h0.m8550f0()));
    }

    /* JADX INFO: renamed from: c */
    public static C13224m0 m50581c(C1606h0 c1606h0) {
        return new C13224m0(c1606h0, C13236s0.m50633h(c1606h0.m8550f0()));
    }

    @Override // ye.InterfaceC13230p0
    /* JADX INFO: renamed from: a */
    public C5927a mo50570a() {
        return this.f48464a;
    }

    /* JADX INFO: renamed from: d */
    public C1606h0 m50582d() {
        return this.f48465b;
    }
}
