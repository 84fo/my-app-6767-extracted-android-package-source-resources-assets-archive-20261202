package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.kd */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9386kd implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f35591a;

    /* JADX INFO: renamed from: b */
    public final long f35592b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9403ld f35593c;

    public RunnableC9386kd(C9403ld c9403ld, long j10, long j11) {
        Objects.requireNonNull(c9403ld);
        this.f35593c = c9403ld;
        this.f35591a = j10;
        this.f35592b = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35593c.f35652b.f35744a.mo38002b().m37951t(new Runnable() { // from class: ob.jd
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                RunnableC9386kd runnableC9386kd = this.f35562a;
                C9488qd c9488qd = runnableC9386kd.f35593c.f35652b;
                c9488qd.mo37719h();
                C9397l7 c9397l7 = c9488qd.f35744a;
                c9397l7.mo38001a().m37628v().m38561a("Application going to the background");
                c9397l7.m38019x().f35807t.m37977b(true);
                c9488qd.m38152o(true);
                if (!c9397l7.m38018w().m38042N()) {
                    long j10 = runnableC9386kd.f35592b;
                    C9454od c9454od = c9488qd.f35863f;
                    c9454od.m38112d(false, false, j10);
                    c9454od.m38110b(j10);
                }
                c9397l7.mo38001a().m37627u().m38562b("Application backgrounded at: timestamp_millis", Long.valueOf(runnableC9386kd.f35591a));
                C9397l7 c9397l8 = c9488qd.f35744a;
                C9566va c9566vaM37987B = c9397l8.m37987B();
                c9566vaM37987B.mo37719h();
                C9397l7 c9397l9 = c9566vaM37987B.f35744a;
                c9566vaM37987B.m37820j();
                C9616yc c9616ycM37995J = c9397l9.m37995J();
                c9616ycM37995J.mo37719h();
                c9616ycM37995J.m37820j();
                if (!c9616ycM37995J.m38539y() || c9616ycM37995J.f35744a.m37988C().m37775W() >= 242600) {
                    c9397l9.m37995J().m38534t();
                }
                if (c9397l7.m38018w().m38036H(null, C9277e5.f35194O0)) {
                    long jM38032D = c9397l7.m37988C().m37769P(c9397l7.mo38004d().getPackageName(), c9397l7.m38018w().m38046R()) ? 1000L : c9397l7.m38018w().m38032D(c9397l7.mo38004d().getPackageName(), C9277e5.f35173E);
                    c9397l7.mo38001a().m37629w().m38562b("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(jM38032D));
                    c9397l8.m37999N().m37681o(jM38032D);
                }
            }
        });
    }
}
