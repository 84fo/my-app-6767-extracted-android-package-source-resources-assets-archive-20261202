package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.i9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9349i9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f35523a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35524b;

    public RunnableC9349i9(C9566va c9566va, boolean z10) {
        this.f35523a = z10;
        Objects.requireNonNull(c9566va);
        this.f35524b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9566va c9566va = this.f35524b;
        C9397l7 c9397l7 = c9566va.f35744a;
        boolean zM38007g = c9397l7.m38007g();
        boolean zM38006f = c9397l7.m38006f();
        boolean z10 = this.f35523a;
        c9397l7.m38000P(z10);
        if (zM38006f == z10) {
            c9397l7.mo38001a().m37629w().m38562b("Default data collection state already set to", Boolean.valueOf(z10));
        }
        if (c9397l7.m38007g() == zM38007g || c9397l7.m38007g() != c9397l7.m38006f()) {
            c9397l7.mo38001a().m37626t().m38563c("Default data collection is different than actual status", Boolean.valueOf(z10), Boolean.valueOf(zM38007g));
        }
        c9566va.m38262Y();
    }
}
