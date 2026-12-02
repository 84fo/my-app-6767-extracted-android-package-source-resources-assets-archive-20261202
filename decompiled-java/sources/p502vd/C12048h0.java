package p502vd;

import android.os.RemoteException;
import ge.InterfaceC5898l0;
import p457tb.C11292k;

/* JADX INFO: renamed from: vd.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12048h0 extends AbstractC12063m0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC12032c.d f44056c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f44057d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f44058e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C11292k f44059f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C12066n0 f44060g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12048h0(C12066n0 c12066n0, C11292k c11292k, int i10, InterfaceC12032c.d dVar, long j10, long j11, C11292k c11292k2) {
        super(c12066n0, c11292k);
        this.f44056c = dVar;
        this.f44057d = j10;
        this.f44058e = j11;
        this.f44059f = c11292k2;
        this.f44060g = c12066n0;
    }

    @Override // ge.AbstractRunnableC5916u0
    /* JADX INFO: renamed from: b */
    public final void mo26076b() {
        if (C12066n0.m46636j(this.f44060g)) {
            super.mo26148a(new C12029b(-2, null));
            return;
        }
        if (C12066n0.m46635i(this.f44060g, 0)) {
            super.mo26148a(new C12029b(-14, null));
            return;
        }
        try {
            C12066n0 c12066n0 = this.f44060g;
            ((InterfaceC5898l0) c12066n0.f44098f.m26097e()).mo26117p0(C12066n0.m46629a(c12066n0, this.f44056c, this.f44057d, this.f44058e, 0), new BinderC12057k0(this.f44060g, this.f44059f, this.f44057d));
        } catch (RemoteException e10) {
            this.f44060g.f44093a.m26145b(e10, "requestExpressIntegrityToken(%s, %s, %s)", this.f44056c.mo46600b(), this.f44056c.mo46601c(), Long.valueOf(this.f44057d));
            this.f44059f.m44265d(new C12029b(-100, e10));
        }
    }
}
