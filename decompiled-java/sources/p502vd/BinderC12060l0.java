package p502vd;

import android.os.Bundle;
import ge.C5914t0;
import p268l9.C7481b;
import p457tb.C11292k;

/* JADX INFO: renamed from: vd.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class BinderC12060l0 extends BinderC12051i0 {

    /* JADX INFO: renamed from: c */
    public final C5914t0 f44078c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C12066n0 f44079d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC12060l0(C12066n0 c12066n0, C11292k c11292k) {
        super(c12066n0, c11292k);
        this.f44079d = c12066n0;
        this.f44078c = new C5914t0("OnWarmUpIntegrityTokenCallback");
    }

    @Override // p502vd.BinderC12051i0, ge.InterfaceC5902n0
    /* JADX INFO: renamed from: E1 */
    public final void mo26125E1(Bundle bundle) {
        super.mo26125E1(bundle);
        this.f44078c.m26146c("onWarmUpExpressIntegrityToken", new Object[0]);
        C7481b c7481bMo46602a = this.f44079d.f44097e.mo46602a(bundle);
        if (c7481bMo46602a != null) {
            this.f44061a.m44265d(c7481bMo46602a);
        } else {
            this.f44061a.m44266e(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
