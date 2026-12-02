package p331ob;

import android.os.RemoteException;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.ec */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9284ec implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f35305a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9616yc f35306b;

    public RunnableC9284ec(C9616yc c9616yc, C9338hf c9338hf) {
        this.f35305a = c9338hf;
        Objects.requireNonNull(c9616yc);
        this.f35306b = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f35306b;
        InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
        if (interfaceC9345i5M38505N == null) {
            c9616yc.f35744a.mo38001a().m37621o().m38561a("Failed to send consent settings to service");
            return;
        }
        try {
            C9338hf c9338hf = this.f35305a;
            C9177s.m37507l(c9338hf);
            interfaceC9345i5M38505N.mo37727O(c9338hf);
            c9616yc.m38501J();
        } catch (RemoteException e10) {
            this.f35306b.f35744a.mo38001a().m37621o().m38562b("Failed to send consent settings to the service", e10);
        }
    }
}
