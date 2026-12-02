package p524w7;

import com.android.billingclient.api.C1690b;
import com.android.billingclient.api.C1692d;
import com.android.billingclient.api.C1696h;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.C2525t9;
import java.util.Objects;

/* JADX INFO: renamed from: w7.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12469m0 implements InterfaceC12436d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2525t9 f45766a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1690b f45767b;

    public C12469m0(C1690b c1690b, C2525t9 c2525t9) {
        this.f45766a = c2525t9;
        Objects.requireNonNull(c1690b);
        this.f45767b = c1690b;
    }

    @Override // p524w7.InterfaceC12436d
    /* JADX INFO: renamed from: a */
    public final void mo35829a(final C1692d c1692d) {
        C2439m0.m11943l("BillingClient", "Reconnection finished with result: " + c1692d.m9330c());
        try {
            this.f45766a.m12142b(c1692d);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Exception setting completer.", th2);
        }
        C1690b c1690b = this.f45767b;
        if (c1690b.f7343J != null) {
            c1690b.m9248R(new Runnable() { // from class: w7.l0
                @Override // java.lang.Runnable
                public final void run() {
                    C12469m0 c12469m0 = this.f45760a;
                    try {
                        c12469m0.f45767b.f7343J.mo35829a(c1692d);
                    } catch (Throwable th3) {
                        C2439m0.m11945n("BillingClient", "Exception calling onBillingSetupFinished.", th3);
                    }
                }
            });
        }
    }

    @Override // p524w7.InterfaceC12436d
    /* JADX INFO: renamed from: b */
    public final void mo35830b() {
        C2439m0.m11943l("BillingClient", "Reconnection attempt failed.");
        try {
            this.f45766a.m12142b(C1696h.f7487j);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Exception setting completer.", th2);
        }
        C1690b c1690b = this.f45767b;
        if (c1690b.f7343J != null) {
            c1690b.m9248R(new Runnable() { // from class: w7.k0
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f45759a.f45767b.f7343J.mo35830b();
                    } catch (Throwable th3) {
                        C2439m0.m11945n("BillingClient", "Exception calling onBillingServiceDisconnected.", th3);
                    }
                }
            });
        }
    }
}
