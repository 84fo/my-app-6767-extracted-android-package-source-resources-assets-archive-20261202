package p331ob;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.HandlerC2125q1;

/* JADX INFO: renamed from: ob.qd */
/* JADX INFO: loaded from: classes.dex */
public final class C9488qd extends AbstractC9311g5 {

    /* JADX INFO: renamed from: c */
    public Handler f35860c;

    /* JADX INFO: renamed from: d */
    public boolean f35861d;

    /* JADX INFO: renamed from: e */
    public final C9471pd f35862e;

    /* JADX INFO: renamed from: f */
    public final C9454od f35863f;

    /* JADX INFO: renamed from: g */
    public final C9403ld f35864g;

    public C9488qd(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35861d = true;
        this.f35862e = new C9471pd(this);
        this.f35863f = new C9454od(this);
        this.f35864g = new C9403ld(this);
    }

    @Override // p331ob.AbstractC9311g5
    /* JADX INFO: renamed from: m */
    public final boolean mo37679m() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final void m38152o(boolean z10) {
        mo37719h();
        this.f35861d = z10;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m38153p() {
        mo37719h();
        return this.f35861d;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m38155r(long j10) {
        mo37719h();
        m38154q();
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38001a().m37629w().m38562b("Activity resumed, time", Long.valueOf(j10));
        if (c9397l7.m38018w().m38036H(null, C9277e5.f35208V0)) {
            if (c9397l7.m38018w().m38042N() || this.f35861d) {
                this.f35863f.m38109a(j10);
            }
        } else if (c9397l7.m38018w().m38042N() || c9397l7.m38019x().f35807t.m37976a()) {
            this.f35863f.m38109a(j10);
        }
        this.f35864g.m38022a();
        C9471pd c9471pd = this.f35862e;
        C9488qd c9488qd = c9471pd.f35830a;
        c9488qd.mo37719h();
        if (c9488qd.f35744a.m38007g()) {
            c9471pd.m38147b(c9488qd.f35744a.mo38005e().mo46534a(), false);
        }
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m38156s(long j10) {
        mo37719h();
        m38154q();
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38001a().m37629w().m38562b("Activity paused, time", Long.valueOf(j10));
        this.f35864g.m38023b(j10);
        if (c9397l7.m38018w().m38042N()) {
            this.f35863f.m38110b(j10);
        }
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Handler m38157t() {
        return this.f35860c;
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void m38154q() {
        mo37719h();
        if (this.f35860c == null) {
            this.f35860c = new HandlerC2125q1(Looper.getMainLooper());
        }
    }
}
