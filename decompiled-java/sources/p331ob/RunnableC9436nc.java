package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.nc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9436nc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC9345i5 f35725a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ServiceConnectionC9520sc f35726b;

    public RunnableC9436nc(ServiceConnectionC9520sc serviceConnectionC9520sc, InterfaceC9345i5 interfaceC9345i5) {
        this.f35725a = interfaceC9345i5;
        Objects.requireNonNull(serviceConnectionC9520sc);
        this.f35726b = serviceConnectionC9520sc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC9520sc serviceConnectionC9520sc = this.f35726b;
        synchronized (serviceConnectionC9520sc) {
            try {
                serviceConnectionC9520sc.m38188d(false);
                C9616yc c9616yc = serviceConnectionC9520sc.f35934c;
                if (!c9616yc.m38513W()) {
                    c9616yc.f35744a.mo38001a().m37628v().m38561a("Connected to remote service");
                    c9616yc.m38540z(this.f35725a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C9616yc c9616yc2 = this.f35726b.f35934c;
        if (c9616yc2.m38507P() != null) {
            c9616yc2.m38507P().shutdownNow();
            c9616yc2.m38508Q(null);
        }
    }
}
