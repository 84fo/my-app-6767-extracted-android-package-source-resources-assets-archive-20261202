package p331ob;

import android.os.RemoteException;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.tb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9535tb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f35963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9616yc f35964b;

    public RunnableC9535tb(C9616yc c9616yc, C9338hf c9338hf) {
        this.f35963a = c9338hf;
        Objects.requireNonNull(c9616yc);
        this.f35964b = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f35964b;
        InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
        if (interfaceC9345i5M38505N == null) {
            c9616yc.f35744a.mo38001a().m37621o().m38561a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            C9338hf c9338hf = this.f35963a;
            C9177s.m37507l(c9338hf);
            interfaceC9345i5M38505N.mo37738v(c9338hf);
        } catch (RemoteException e10) {
            this.f35964b.f35744a.mo38001a().m37621o().m38562b("Failed to reset data on the service: remote exception", e10);
        }
        this.f35964b.m38501J();
    }
}
