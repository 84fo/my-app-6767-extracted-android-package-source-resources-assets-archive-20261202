package p331ob;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.r9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9501r9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f35885a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35886b;

    public RunnableC9501r9(C9566va c9566va, long j10) {
        this.f35885a = j10;
        Objects.requireNonNull(c9566va);
        this.f35886b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9566va c9566va = this.f35886b;
        c9566va.mo37719h();
        c9566va.m37820j();
        C9397l7 c9397l7 = c9566va.f35744a;
        c9397l7.mo38001a().m37628v().m38561a("Resetting analytics data (FE)");
        C9397l7 c9397l8 = c9566va.f35744a;
        C9488qd c9488qdM38021z = c9397l8.m38021z();
        c9488qdM38021z.mo37719h();
        c9488qdM38021z.f35863f.m38111c();
        c9397l8.m37997L().m38120p();
        boolean z10 = !c9566va.f35744a.m38007g();
        C9464p6 c9464p6M38019x = c9397l7.m38019x();
        c9464p6M38019x.f35793f.m38062b(this.f35885a);
        C9397l7 c9397l9 = c9464p6M38019x.f35744a;
        if (!TextUtils.isEmpty(c9397l9.m38019x().f35810w.m38088a())) {
            c9464p6M38019x.f35810w.m38089b(null);
        }
        c9464p6M38019x.f35804q.m38062b(0L);
        c9464p6M38019x.f35805r.m38062b(0L);
        if (!c9397l9.m38018w().m38040L()) {
            c9464p6M38019x.m38140y(z10);
        }
        c9464p6M38019x.f35811x.m38089b(null);
        c9464p6M38019x.f35812y.m38062b(0L);
        c9464p6M38019x.f35813z.m37979b(null);
        c9397l8.m37995J().m38530p();
        c9397l8.m38021z().f35862e.m38146a();
        c9566va.f36042s = z10;
        c9397l8.m37995J().m38531q(new AtomicReference());
    }
}
