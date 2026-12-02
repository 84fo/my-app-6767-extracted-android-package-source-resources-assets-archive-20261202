package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.l9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9399l9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f35642a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35643b;

    public RunnableC9399l9(C9566va c9566va, long j10) {
        this.f35642a = j10;
        Objects.requireNonNull(c9566va);
        this.f35643b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9397l7 c9397l7 = this.f35643b.f35744a;
        C9413m6 c9413m6 = c9397l7.m38019x().f35799l;
        long j10 = this.f35642a;
        c9413m6.m38062b(j10);
        c9397l7.mo38001a().m37628v().m38562b("Session timeout duration set", Long.valueOf(j10));
    }
}
