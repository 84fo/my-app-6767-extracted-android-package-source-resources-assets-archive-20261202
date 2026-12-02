package p502vd;

import android.os.Bundle;
import ge.C5914t0;
import p268l9.C7481b;
import p457tb.C11292k;

/* JADX INFO: renamed from: vd.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class BinderC12057k0 extends BinderC12051i0 {

    /* JADX INFO: renamed from: c */
    public final C5914t0 f44072c;

    /* JADX INFO: renamed from: d */
    public final long f44073d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C12066n0 f44074e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC12057k0(C12066n0 c12066n0, C11292k c11292k, long j10) {
        super(c12066n0, c11292k);
        this.f44074e = c12066n0;
        this.f44072c = new C5914t0("OnRequestIntegrityTokenCallback");
        this.f44073d = j10;
    }

    @Override // p502vd.BinderC12051i0, ge.InterfaceC5902n0
    /* JADX INFO: renamed from: b */
    public final void mo26127b(Bundle bundle) {
        super.mo26127b(bundle);
        this.f44072c.m26146c("onRequestExpressIntegrityToken", new Object[0]);
        C7481b c7481bMo46602a = this.f44074e.f44097e.mo46602a(bundle);
        if (c7481bMo46602a != null) {
            this.f44061a.m44265d(c7481bMo46602a);
            return;
        }
        C12054j0 c12054j0 = new C12054j0(this, this.f44074e.f44094b, bundle.getLong("request.token.sid"));
        C11292k c11292k = this.f44061a;
        C12027a0 c12027a0 = new C12027a0();
        c12027a0.mo46598b(bundle.getString("token"));
        c12027a0.mo46597a(c12054j0);
        c11292k.m44266e(c12027a0.mo46599c());
    }
}
