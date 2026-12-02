package p502vd;

import android.os.Bundle;
import ge.AbstractBinderC5910r0;
import ge.C5914t0;
import p268l9.C7481b;
import p457tb.C11292k;

/* JADX INFO: renamed from: vd.l */
/* JADX INFO: loaded from: classes2.dex */
public final class BinderC12059l extends AbstractBinderC5910r0 {

    /* JADX INFO: renamed from: a */
    public final C5914t0 f44075a = new C5914t0("OnRequestIntegrityTokenCallback");

    /* JADX INFO: renamed from: b */
    public final C11292k f44076b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12062m f44077c;

    public BinderC12059l(C12062m c12062m, C11292k c11292k) {
        this.f44077c = c12062m;
        this.f44076b = c11292k;
    }

    @Override // ge.InterfaceC5912s0
    /* JADX INFO: renamed from: d */
    public final void mo26138d(Bundle bundle) {
        this.f44077c.f44090f.m26100v(this.f44076b);
        this.f44075a.m26146c("onRequestIntegrityToken", new Object[0]);
        C7481b c7481bMo46602a = this.f44077c.f44089e.mo46602a(bundle);
        if (c7481bMo46602a != null) {
            this.f44076b.m44265d(c7481bMo46602a);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f44076b.m44265d(new C12026a(-100, null));
            return;
        }
        C12056k c12056k = new C12056k(this, this.f44077c.f44086b, bundle.getLong("request.token.sid"));
        C11292k c11292k = this.f44076b;
        C12035d c12035d = new C12035d();
        c12035d.mo46616b(string);
        c12035d.mo46615a(c12056k);
        c11292k.m44266e(c12035d.mo46617c());
    }
}
