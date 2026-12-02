package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.ld */
/* JADX INFO: loaded from: classes.dex */
public final class C9403ld {

    /* JADX INFO: renamed from: a */
    public RunnableC9386kd f35651a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9488qd f35652b;

    public C9403ld(C9488qd c9488qd) {
        Objects.requireNonNull(c9488qd);
        this.f35652b = c9488qd;
    }

    /* JADX INFO: renamed from: a */
    public final void m38022a() {
        C9488qd c9488qd = this.f35652b;
        c9488qd.mo37719h();
        RunnableC9386kd runnableC9386kd = this.f35651a;
        if (runnableC9386kd != null) {
            c9488qd.m38157t().removeCallbacks(runnableC9386kd);
        }
        C9397l7 c9397l7 = c9488qd.f35744a;
        c9397l7.m38019x().f35807t.m37977b(false);
        c9488qd.m38152o(false);
        if (c9397l7.m38018w().m38036H(null, C9277e5.f35206U0)) {
            C9397l7 c9397l8 = c9488qd.f35744a;
            if (c9397l8.m37987B().m38293v0()) {
                c9397l7.mo38001a().m37629w().m38561a("Retrying trigger URI registration in foreground");
                c9397l8.m37987B().m38297x0();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m38023b(long j10) {
        C9488qd c9488qd = this.f35652b;
        this.f35651a = new RunnableC9386kd(this, c9488qd.f35744a.mo38005e().mo46534a(), j10);
        c9488qd.m38157t().postDelayed(this.f35651a, 2000L);
    }
}
