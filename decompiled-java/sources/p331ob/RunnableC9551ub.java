package p331ob;

import android.os.RemoteException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.ub */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9551ub implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f35997a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9338hf f35998b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9616yc f35999c;

    public RunnableC9551ub(C9616yc c9616yc, AtomicReference atomicReference, C9338hf c9338hf) {
        this.f35997a = atomicReference;
        this.f35998b = c9338hf;
        Objects.requireNonNull(c9616yc);
        this.f35999c = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f35997a;
        synchronized (atomicReference2) {
            try {
                try {
                    C9616yc c9616yc = this.f35999c;
                    C9397l7 c9397l7 = c9616yc.f35744a;
                    if (c9397l7.m38019x().m38138w().m38232o(EnumC9548u8.ANALYTICS_STORAGE)) {
                        InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
                        if (interfaceC9345i5M38505N != null) {
                            C9338hf c9338hf = this.f35998b;
                            C9177s.m37507l(c9338hf);
                            atomicReference2.set(interfaceC9345i5M38505N.mo37730Y0(c9338hf));
                            String str = (String) atomicReference2.get();
                            if (str != null) {
                                c9616yc.f35744a.m37987B().m38242E(str);
                                c9397l7.m38019x().f35795h.m38089b(str);
                            }
                            c9616yc.m38501J();
                            atomicReference = this.f35997a;
                            atomicReference.notify();
                            return;
                        }
                        c9397l7.mo38001a().m37621o().m38561a("Failed to get app instance id");
                    } else {
                        c9397l7.mo38001a().m37626t().m38561a("Analytics storage consent denied; will not get app instance id");
                        c9616yc.f35744a.m37987B().m38242E(null);
                        c9397l7.m38019x().f35795h.m38089b(null);
                        atomicReference2.set(null);
                    }
                    atomicReference2.notify();
                } catch (RemoteException e10) {
                    this.f35999c.f35744a.mo38001a().m37621o().m38562b("Failed to get app instance id", e10);
                    atomicReference = this.f35997a;
                }
            } catch (Throwable th2) {
                this.f35997a.notify();
                throw th2;
            }
        }
    }
}
