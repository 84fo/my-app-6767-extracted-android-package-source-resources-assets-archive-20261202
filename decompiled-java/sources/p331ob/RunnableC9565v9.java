package p331ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.v9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9565v9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f36021a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f36022b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f36023c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f36024d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9566va f36025e;

    public RunnableC9565v9(C9566va c9566va, AtomicReference atomicReference, String str, String str2, String str3, boolean z10) {
        this.f36021a = atomicReference;
        this.f36022b = str2;
        this.f36023c = str3;
        this.f36024d = z10;
        Objects.requireNonNull(c9566va);
        this.f36025e = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f36025e.f35744a.m37995J().m38523g0(this.f36021a, null, this.f36022b, this.f36023c, this.f36024d);
    }
}
