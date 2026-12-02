package p331ob;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import java.util.Objects;

/* JADX INFO: renamed from: ob.bc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9233bc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9340i0 f35045a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35046b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC2251x1 f35047c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9616yc f35048d;

    public RunnableC9233bc(C9616yc c9616yc, C9340i0 c9340i0, String str, InterfaceC2251x1 interfaceC2251x1) {
        this.f35045a = c9340i0;
        this.f35046b = str;
        this.f35047c = interfaceC2251x1;
        Objects.requireNonNull(c9616yc);
        this.f35048d = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2251x1 interfaceC2251x1;
        C9304ff c9304ffM37988C;
        byte[] bArrMo37728V1 = null;
        try {
            try {
                C9616yc c9616yc = this.f35048d;
                InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
                if (interfaceC9345i5M38505N == null) {
                    C9397l7 c9397l7 = c9616yc.f35744a;
                    c9397l7.mo38001a().m37621o().m38561a("Discarding data. Failed to send event to service to bundle");
                    c9304ffM37988C = c9397l7.m37988C();
                    interfaceC2251x1 = this.f35047c;
                } else {
                    bArrMo37728V1 = interfaceC9345i5M38505N.mo37728V1(this.f35045a, this.f35046b);
                    c9616yc.m38501J();
                    C9616yc c9616yc2 = this.f35048d;
                    interfaceC2251x1 = this.f35047c;
                    c9304ffM37988C = c9616yc2.f35744a.m37988C();
                }
            } catch (RemoteException e10) {
                this.f35048d.f35744a.mo38001a().m37621o().m38562b("Failed to send event to the service to bundle", e10);
            }
            c9304ffM37988C.m37782d0(interfaceC2251x1, bArrMo37728V1);
        } catch (Throwable th2) {
            C9616yc c9616yc3 = this.f35048d;
            c9616yc3.f35744a.m37988C().m37782d0(this.f35047c, null);
            throw th2;
        }
    }
}
