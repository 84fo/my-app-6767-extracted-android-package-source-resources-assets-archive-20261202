package p331ob;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.ac */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9216ac implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f34996a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f34997b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9306g0 f34998c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Bundle f34999d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9616yc f35000e;

    public RunnableC9216ac(C9616yc c9616yc, boolean z10, C9338hf c9338hf, boolean z11, C9306g0 c9306g0, Bundle bundle) {
        this.f34996a = c9338hf;
        this.f34997b = z11;
        this.f34998c = c9306g0;
        this.f34999d = bundle;
        Objects.requireNonNull(c9616yc);
        this.f35000e = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f35000e;
        InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
        if (interfaceC9345i5M38505N == null) {
            c9616yc.f35744a.mo38001a().m37621o().m38561a("Failed to send default event parameters to service");
            return;
        }
        if (c9616yc.f35744a.m38018w().m38036H(null, C9277e5.f35225c1)) {
            C9338hf c9338hf = this.f34996a;
            C9177s.m37507l(c9338hf);
            this.f35000e.m38518b0(interfaceC9345i5M38505N, this.f34997b ? null : this.f34998c, c9338hf);
            return;
        }
        try {
            C9338hf c9338hf2 = this.f34996a;
            C9177s.m37507l(c9338hf2);
            interfaceC9345i5M38505N.mo37726L1(this.f34999d, c9338hf2);
            c9616yc.m38501J();
        } catch (RemoteException e10) {
            this.f35000e.f35744a.mo38001a().m37621o().m38562b("Failed to send default event parameters to service", e10);
        }
    }
}
