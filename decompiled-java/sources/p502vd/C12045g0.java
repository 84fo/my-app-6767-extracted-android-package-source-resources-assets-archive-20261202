package p502vd;

import android.os.RemoteException;
import ge.InterfaceC5898l0;
import p457tb.C11292k;

/* JADX INFO: renamed from: vd.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12045g0 extends AbstractC12063m0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f44052c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C11292k f44053d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C12066n0 f44054e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12045g0(C12066n0 c12066n0, C11292k c11292k, int i10, long j10, C11292k c11292k2) {
        super(c12066n0, c11292k);
        this.f44052c = j10;
        this.f44053d = c11292k2;
        this.f44054e = c12066n0;
    }

    @Override // ge.AbstractRunnableC5916u0
    /* JADX INFO: renamed from: b */
    public final void mo26076b() {
        if (C12066n0.m46636j(this.f44054e)) {
            super.mo26148a(new C12029b(-2, null));
            return;
        }
        if (C12066n0.m46635i(this.f44054e, 0)) {
            super.mo26148a(new C12029b(-14, null));
            return;
        }
        try {
            C12066n0 c12066n0 = this.f44054e;
            ((InterfaceC5898l0) c12066n0.f44098f.m26097e()).mo26116c0(C12066n0.m46630b(c12066n0, this.f44052c, 0), new BinderC12060l0(this.f44054e, this.f44053d));
        } catch (RemoteException e10) {
            this.f44054e.f44093a.m26145b(e10, "warmUpIntegrityToken(%s)", Long.valueOf(this.f44052c));
            this.f44053d.m44265d(new C12029b(-100, e10));
        }
    }
}
