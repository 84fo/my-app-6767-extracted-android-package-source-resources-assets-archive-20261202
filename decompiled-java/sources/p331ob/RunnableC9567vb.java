package p331ob;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.vb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9567vb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f36047a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2251x1 f36048b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9616yc f36049c;

    public RunnableC9567vb(C9616yc c9616yc, C9338hf c9338hf, InterfaceC2251x1 interfaceC2251x1) {
        this.f36047a = c9338hf;
        this.f36048b = interfaceC2251x1;
        Objects.requireNonNull(c9616yc);
        this.f36049c = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2251x1 interfaceC2251x1;
        C9304ff c9304ffM37988C;
        String strMo37730Y0 = null;
        try {
            try {
                C9616yc c9616yc = this.f36049c;
                C9397l7 c9397l7 = c9616yc.f35744a;
                if (c9397l7.m38019x().m38138w().m38232o(EnumC9548u8.ANALYTICS_STORAGE)) {
                    InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
                    if (interfaceC9345i5M38505N != null) {
                        C9338hf c9338hf = this.f36047a;
                        C9177s.m37507l(c9338hf);
                        strMo37730Y0 = interfaceC9345i5M38505N.mo37730Y0(c9338hf);
                        if (strMo37730Y0 != null) {
                            c9616yc.f35744a.m37987B().m38242E(strMo37730Y0);
                            c9397l7.m38019x().f35795h.m38089b(strMo37730Y0);
                        }
                        c9616yc.m38501J();
                        C9616yc c9616yc2 = this.f36049c;
                        interfaceC2251x1 = this.f36048b;
                        c9304ffM37988C = c9616yc2.f35744a.m37988C();
                        c9304ffM37988C.m37779a0(interfaceC2251x1, strMo37730Y0);
                    }
                    c9397l7.mo38001a().m37621o().m38561a("Failed to get app instance id");
                } else {
                    c9397l7.mo38001a().m37626t().m38561a("Analytics storage consent denied; will not get app instance id");
                    c9616yc.f35744a.m37987B().m38242E(null);
                    c9397l7.m38019x().f35795h.m38089b(null);
                }
                c9304ffM37988C = c9397l7.m37988C();
                interfaceC2251x1 = this.f36048b;
            } catch (RemoteException e10) {
                this.f36049c.f35744a.mo38001a().m37621o().m38562b("Failed to get app instance id", e10);
            }
            c9304ffM37988C.m37779a0(interfaceC2251x1, strMo37730Y0);
        } catch (Throwable th2) {
            C9616yc c9616yc3 = this.f36049c;
            c9616yc3.f35744a.m37988C().m37779a0(this.f36048b, null);
            throw th2;
        }
    }
}
