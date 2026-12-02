package p524w7;

import android.content.Context;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.C2568x8;
import p009a8.C0108a;
import p044c8.C1514t;
import p615z7.AbstractC13746d;
import p615z7.C13745c;
import p615z7.InterfaceC13749g;
import p615z7.InterfaceC13750h;

/* JADX INFO: renamed from: w7.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C12476o1 {

    /* JADX INFO: renamed from: a */
    public boolean f45778a;

    /* JADX INFO: renamed from: b */
    public InterfaceC13750h f45779b;

    public C12476o1(Context context) {
        try {
            C1514t.m8230f(context);
            this.f45779b = C1514t.m8228c().m8233g(C0108a.f380g).mo8222a("PLAY_BILLING_LIBRARY", C2568x8.class, C13745c.m52282b("proto"), new InterfaceC13749g() { // from class: w7.n1
                @Override // p615z7.InterfaceC13749g
                public final Object apply(Object obj) {
                    return ((C2568x8) obj).m11710b();
                }
            });
        } catch (Throwable unused) {
            this.f45778a = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m48043a(C2568x8 c2568x8) {
        if (this.f45778a) {
            C2439m0.m11944m("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f45779b.mo8225a(AbstractC13746d.m52284e(c2568x8));
        } catch (Throwable unused) {
            C2439m0.m11944m("BillingLogger", "logging failed.");
        }
    }
}
