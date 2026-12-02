package p524w7;

import com.android.billingclient.api.C1695g;
import com.android.billingclient.api.C1696h;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import com.google.android.gms.internal.play_billing.InterfaceC2320b2;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: w7.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C12434c1 implements InterfaceC2320b2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC12772a f45715a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Runnable f45716b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1695g f45717c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f45718d;

    public C12434c1(C1695g c1695g, int i10, InterfaceC12772a interfaceC12772a, Runnable runnable) {
        this.f45718d = i10;
        this.f45715a = interfaceC12772a;
        this.f45716b = runnable;
        Objects.requireNonNull(c1695g);
        this.f45717c = c1695g;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2320b2
    public final void zza(Throwable th2) {
        if (th2 instanceof TimeoutException) {
            this.f45717c.m9392g1(EnumC2512s7.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, C1696h.f7474F);
            C2439m0.m11945n("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th2);
        } else {
            this.f45717c.m9392g1(EnumC2512s7.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, C1696h.f7474F);
            C2439m0.m11945n("BillingClientTesting", "An error occurred while retrieving billing override.", th2);
        }
        this.f45716b.run();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2320b2
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        C1695g c1695g = this.f45717c;
        if (!C1695g.m9382d1(iIntValue)) {
            this.f45716b.run();
        } else {
            this.f45715a.accept(c1695g.m9390e1(this.f45718d, num.intValue()));
        }
    }
}
