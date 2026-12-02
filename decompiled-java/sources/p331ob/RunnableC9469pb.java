package p331ob;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import java.util.List;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.pb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9469pb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35823a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35824b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9338hf f35825c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f35826d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC2251x1 f35827e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9616yc f35828f;

    public RunnableC9469pb(C9616yc c9616yc, String str, String str2, C9338hf c9338hf, boolean z10, InterfaceC2251x1 interfaceC2251x1) {
        this.f35823a = str;
        this.f35824b = str2;
        this.f35825c = c9338hf;
        this.f35826d = z10;
        this.f35827e = interfaceC2251x1;
        Objects.requireNonNull(c9616yc);
        this.f35828f = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e10;
        Bundle bundle2 = new Bundle();
        try {
            C9616yc c9616yc = this.f35828f;
            InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
            if (interfaceC9345i5M38505N == null) {
                C9397l7 c9397l7 = c9616yc.f35744a;
                c9397l7.mo38001a().m37621o().m38563c("Failed to get user properties; not connected to service", this.f35823a, this.f35824b);
                c9397l7.m37988C().m37784f0(this.f35827e, bundle2);
                return;
            }
            C9338hf c9338hf = this.f35825c;
            C9177s.m37507l(c9338hf);
            List<C9236bf> listMo37739x1 = interfaceC9345i5M38505N.mo37739x1(this.f35823a, this.f35824b, this.f35826d, c9338hf);
            String[] strArr = C9304ff.f35341i;
            bundle = new Bundle();
            if (listMo37739x1 != null) {
                for (C9236bf c9236bf : listMo37739x1) {
                    String str = c9236bf.f35055j;
                    if (str != null) {
                        bundle.putString(c9236bf.f35052g, str);
                    } else {
                        Long l10 = c9236bf.f35054i;
                        if (l10 != null) {
                            bundle.putLong(c9236bf.f35052g, l10.longValue());
                        } else {
                            Double d10 = c9236bf.f35057l;
                            if (d10 != null) {
                                bundle.putDouble(c9236bf.f35052g, d10.doubleValue());
                            }
                        }
                    }
                }
            }
            try {
                try {
                    c9616yc.m38501J();
                    C9397l7 c9397l8 = c9616yc.f35744a;
                    c9397l8.m37988C().m37784f0(this.f35827e, bundle);
                } catch (RemoteException e11) {
                    e10 = e11;
                    this.f35828f.f35744a.mo38001a().m37621o().m38563c("Failed to get user properties; remote exception", this.f35823a, e10);
                    C9616yc c9616yc2 = this.f35828f;
                    c9616yc2.f35744a.m37988C().m37784f0(this.f35827e, bundle);
                }
            } catch (Throwable th2) {
                th = th2;
                bundle2 = bundle;
                C9616yc c9616yc3 = this.f35828f;
                c9616yc3.f35744a.m37988C().m37784f0(this.f35827e, bundle2);
                throw th;
            }
        } catch (RemoteException e12) {
            bundle = bundle2;
            e10 = e12;
        } catch (Throwable th3) {
            th = th3;
            C9616yc c9616yc4 = this.f35828f;
            c9616yc4.f35744a.m37988C().m37784f0(this.f35827e, bundle2);
            throw th;
        }
    }
}
