package p047ce;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: ce.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1584y0 implements InterfaceC1552i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1543e f6504a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f6505b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f6506c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1535a1 f6507d;

    public C1584y0(C1535a1 c1535a1, AbstractC1543e abstractC1543e, Intent intent, Context context) {
        this.f6507d = c1535a1;
        this.f6504a = abstractC1543e;
        this.f6505b = intent;
        this.f6506c = context;
    }

    @Override // p047ce.InterfaceC1552i0
    /* JADX INFO: renamed from: a */
    public final void mo8311a(int i10) {
        C1535a1 c1535a1 = this.f6507d;
        c1535a1.f6425g.post(new RunnableC1586z0(c1535a1, this.f6504a, 6, i10));
    }

    @Override // p047ce.InterfaceC1552i0
    public final void zza() {
        C1535a1 c1535a1 = this.f6507d;
        c1535a1.f6425g.post(new RunnableC1586z0(c1535a1, this.f6504a, 5, 0));
    }

    @Override // p047ce.InterfaceC1552i0
    public final void zzc() {
        if (this.f6505b.getBooleanExtra("triggered_from_app_after_verification", false)) {
            this.f6507d.f15867a.m19367b("Splits copied and verified more than once.", new Object[0]);
        } else {
            this.f6505b.putExtra("triggered_from_app_after_verification", true);
            this.f6506c.sendBroadcast(this.f6505b);
        }
    }
}
