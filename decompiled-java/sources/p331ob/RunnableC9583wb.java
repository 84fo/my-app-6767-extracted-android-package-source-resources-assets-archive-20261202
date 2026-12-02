package p331ob;

import android.os.RemoteException;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.wb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9583wb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f36123a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9616yc f36124b;

    public RunnableC9583wb(C9616yc c9616yc, C9338hf c9338hf, boolean z10) {
        this.f36123a = c9338hf;
        Objects.requireNonNull(c9616yc);
        this.f36124b = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f36124b;
        InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
        if (interfaceC9345i5M38505N == null) {
            c9616yc.f35744a.mo38001a().m37621o().m38561a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            C9338hf c9338hf = this.f36123a;
            C9177s.m37507l(c9338hf);
            C9397l7 c9397l7 = c9616yc.f35744a;
            C9406m c9406mM38018w = c9397l7.m38018w();
            C9260d5 c9260d5 = C9277e5.f35225c1;
            if (c9406mM38018w.m38036H(null, c9260d5)) {
                c9616yc.m38518b0(interfaceC9345i5M38505N, null, c9338hf);
            }
            interfaceC9345i5M38505N.mo37733i0(c9338hf);
            c9616yc.f35744a.m37990E().m38180v();
            c9397l7.m38018w().m38036H(null, c9260d5);
            c9616yc.m38518b0(interfaceC9345i5M38505N, null, c9338hf);
            c9616yc.m38501J();
        } catch (RemoteException e10) {
            this.f36124b.f35744a.mo38001a().m37621o().m38562b("Failed to send app launch to the service", e10);
        }
    }
}
