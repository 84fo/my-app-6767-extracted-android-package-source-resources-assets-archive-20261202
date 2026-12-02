package p331ob;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import java.util.ArrayList;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.ic */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9352ic implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35531a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35532b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9338hf f35533c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC2251x1 f35534d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9616yc f35535e;

    public RunnableC9352ic(C9616yc c9616yc, String str, String str2, C9338hf c9338hf, InterfaceC2251x1 interfaceC2251x1) {
        this.f35531a = str;
        this.f35532b = str2;
        this.f35533c = c9338hf;
        this.f35534d = interfaceC2251x1;
        Objects.requireNonNull(c9616yc);
        this.f35535e = c9616yc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2251x1 interfaceC2251x1;
        C9304ff c9304ffM37988C;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                C9616yc c9616yc = this.f35535e;
                InterfaceC9345i5 interfaceC9345i5M38505N = c9616yc.m38505N();
                if (interfaceC9345i5M38505N == null) {
                    C9397l7 c9397l7 = c9616yc.f35744a;
                    c9397l7.mo38001a().m37621o().m38563c("Failed to get conditional properties; not connected to service", this.f35531a, this.f35532b);
                    c9304ffM37988C = c9397l7.m37988C();
                    interfaceC2251x1 = this.f35534d;
                } else {
                    C9338hf c9338hf = this.f35533c;
                    C9177s.m37507l(c9338hf);
                    arrayList = C9304ff.m37751h0(interfaceC9345i5M38505N.mo37734l1(this.f35531a, this.f35532b, c9338hf));
                    c9616yc.m38501J();
                    C9616yc c9616yc2 = this.f35535e;
                    interfaceC2251x1 = this.f35534d;
                    c9304ffM37988C = c9616yc2.f35744a.m37988C();
                }
            } catch (RemoteException e10) {
                this.f35535e.f35744a.mo38001a().m37621o().m38564d("Failed to get conditional properties; remote exception", this.f35531a, this.f35532b, e10);
            }
            c9304ffM37988C.m37785g0(interfaceC2251x1, arrayList);
        } catch (Throwable th2) {
            C9616yc c9616yc3 = this.f35535e;
            c9616yc3.f35744a.m37988C().m37785g0(this.f35534d, arrayList);
            throw th2;
        }
    }
}
