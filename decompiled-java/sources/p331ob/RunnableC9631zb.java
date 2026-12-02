package p331ob;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: renamed from: ob.zb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9631zb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9317gb f36231a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9616yc f36232b;

    public RunnableC9631zb(C9616yc c9616yc, C9317gb c9317gb) {
        this.f36231a = c9317gb;
        Objects.requireNonNull(c9616yc);
        this.f36232b = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f36232b;
        InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
        if (interfaceC9345i5M38505N == null) {
            c9616yc.f35744a.mo38001a().m37621o().m38561a("Failed to send current screen to service");
            return;
        }
        try {
            C9317gb c9317gb = this.f36231a;
            if (c9317gb == null) {
                interfaceC9345i5M38505N.mo37732d1(0L, null, null, c9616yc.f35744a.mo38004d().getPackageName());
            } else {
                interfaceC9345i5M38505N.mo37732d1(c9317gb.f35368c, c9317gb.f35366a, c9317gb.f35367b, c9616yc.f35744a.mo38004d().getPackageName());
            }
            c9616yc.m38501J();
        } catch (RemoteException e10) {
            this.f36232b.f35744a.mo38001a().m37621o().m38562b("Failed to send current screen to the service", e10);
        }
    }
}
