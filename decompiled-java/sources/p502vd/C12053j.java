package p502vd;

import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import ge.AbstractRunnableC5916u0;
import ge.C5887g;
import ge.InterfaceC5908q0;
import p457tb.C11292k;

/* JADX INFO: renamed from: vd.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C12053j extends AbstractRunnableC5916u0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte[] f44063b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Long f44064c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Parcelable f44065d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C11292k f44066e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ IntegrityTokenRequest f44067f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C12062m f44068g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12053j(C12062m c12062m, C11292k c11292k, byte[] bArr, Long l10, Parcelable parcelable, C11292k c11292k2, IntegrityTokenRequest integrityTokenRequest) {
        super(c11292k);
        this.f44063b = bArr;
        this.f44064c = l10;
        this.f44065d = parcelable;
        this.f44066e = c11292k2;
        this.f44067f = integrityTokenRequest;
        this.f44068g = c12062m;
    }

    @Override // ge.AbstractRunnableC5916u0
    /* JADX INFO: renamed from: a */
    public final void mo26148a(Exception exc) {
        if (exc instanceof C5887g) {
            super.mo26148a(new C12026a(-9, exc));
        } else {
            super.mo26148a(exc);
        }
    }

    @Override // ge.AbstractRunnableC5916u0
    /* JADX INFO: renamed from: b */
    public final void mo26076b() {
        try {
            ((InterfaceC5908q0) this.f44068g.f44090f.m26097e()).mo26130e1(C12062m.m46624a(this.f44068g, this.f44063b, this.f44064c, this.f44065d), new BinderC12059l(this.f44068g, this.f44066e));
        } catch (RemoteException e10) {
            this.f44068g.f44085a.m26145b(e10, "requestIntegrityToken(%s)", this.f44067f);
            this.f44066e.m44265d(new C12026a(-100, e10));
        }
    }
}
