package p331ob;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: ob.od */
/* JADX INFO: loaded from: classes.dex */
public final class C9454od {

    /* JADX INFO: renamed from: a */
    public long f35762a;

    /* JADX INFO: renamed from: b */
    public long f35763b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9619z f35764c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9488qd f35765d;

    public C9454od(C9488qd c9488qd) {
        Objects.requireNonNull(c9488qd);
        this.f35765d = c9488qd;
        this.f35764c = new C9420md(this, c9488qd.f35744a);
        long jMo46535b = c9488qd.f35744a.mo38005e().mo46535b();
        this.f35762a = jMo46535b;
        this.f35763b = jMo46535b;
    }

    /* JADX INFO: renamed from: a */
    public final void m38109a(long j10) {
        this.f35765d.mo37719h();
        this.f35764c.m38558d();
        this.f35762a = j10;
        this.f35763b = j10;
    }

    /* JADX INFO: renamed from: b */
    public final void m38110b(long j10) {
        this.f35764c.m38558d();
    }

    /* JADX INFO: renamed from: c */
    public final void m38111c() {
        this.f35764c.m38558d();
        long jMo46535b = this.f35765d.f35744a.mo38005e().mo46535b();
        this.f35762a = jMo46535b;
        this.f35763b = jMo46535b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m38112d(boolean z10, boolean z11, long j10) {
        C9488qd c9488qd = this.f35765d;
        c9488qd.mo37719h();
        c9488qd.m37820j();
        if (c9488qd.f35744a.m38007g()) {
            C9397l7 c9397l7 = c9488qd.f35744a;
            c9397l7.m38019x().f35804q.m38062b(c9397l7.mo38005e().mo46534a());
        }
        long j11 = j10 - this.f35762a;
        if (!z10 && j11 < 1000) {
            c9488qd.f35744a.mo38001a().m37629w().m38562b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j11));
            return false;
        }
        if (!z11) {
            j11 = j10 - this.f35763b;
            this.f35763b = j10;
        }
        C9397l7 c9397l8 = c9488qd.f35744a;
        c9397l8.mo38001a().m37629w().m38562b("Recording user engagement, ms", Long.valueOf(j11));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j11);
        boolean z12 = !c9397l8.m38018w().m38042N();
        C9397l7 c9397l9 = c9488qd.f35744a;
        C9304ff.m37753k0(c9397l9.m37994I().m38099q(z12), bundle, true);
        if (!z11) {
            c9397l9.m37987B().m38288t("auto", "_e", bundle);
        }
        this.f35762a = j10;
        AbstractC9619z abstractC9619z = this.f35764c;
        abstractC9619z.m38558d();
        abstractC9619z.m38556b(((Long) C9277e5.f35264r0.m37699b(null)).longValue());
        return true;
    }
}
