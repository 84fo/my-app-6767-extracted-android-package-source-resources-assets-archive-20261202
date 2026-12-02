package p524w7;

import android.content.Context;
import com.android.billingclient.api.C1692d;
import com.google.android.gms.internal.play_billing.C2315a8;
import com.google.android.gms.internal.play_billing.C2348d8;
import com.google.android.gms.internal.play_billing.C2359e8;
import com.google.android.gms.internal.play_billing.C2360e9;
import com.google.android.gms.internal.play_billing.C2392h8;
import com.google.android.gms.internal.play_billing.C2404i9;
import com.google.android.gms.internal.play_billing.C2413j7;
import com.google.android.gms.internal.play_billing.C2435l7;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.C2448m9;
import com.google.android.gms.internal.play_billing.C2457n7;
import com.google.android.gms.internal.play_billing.C2479p7;
import com.google.android.gms.internal.play_billing.C2480p8;
import com.google.android.gms.internal.play_billing.C2490q7;
import com.google.android.gms.internal.play_billing.C2534u7;
import com.google.android.gms.internal.play_billing.C2546v8;
import com.google.android.gms.internal.play_billing.C2567x7;
import com.google.android.gms.internal.play_billing.C2568x8;
import com.google.android.gms.internal.play_billing.EnumC2589z7;

/* JADX INFO: renamed from: w7.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class C12470m1 implements InterfaceC12458i1 {

    /* JADX INFO: renamed from: b */
    public C2392h8 f45768b;

    /* JADX INFO: renamed from: c */
    public final C12476o1 f45769c;

    public C12470m1(Context context, C2392h8 c2392h8) {
        this.f45769c = new C12476o1(context);
        this.f45768b = c2392h8;
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: a */
    public final void mo48002a(C2448m9 c2448m9) {
        if (c2448m9 == null) {
            return;
        }
        try {
            C2546v8 c2546v8M12216D = C2568x8.m12216D();
            c2546v8M12216D.m12187v(this.f45768b);
            c2546v8M12216D.m12189y(c2448m9);
            this.f45769c.m48043a((C2568x8) c2546v8M12216D.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: b */
    public final void mo48003b(C2435l7 c2435l7, int i10, long j10, boolean z10) {
        C2392h8 c2392h8;
        try {
            C2359e8 c2359e8 = (C2359e8) this.f45768b.m12136s();
            c2359e8.m11769s(i10);
            this.f45768b = (C2392h8) c2359e8.m12024k();
            C2413j7 c2413j7 = (C2413j7) c2435l7.m12136s();
            C2480p8 c2480p8 = (C2480p8) c2435l7.m11930H().m12136s();
            c2480p8.m12050q(z10);
            c2413j7.m11892t(c2480p8);
            C2435l7 c2435l8 = (C2435l7) c2413j7.m12024k();
            if (j10 == 0) {
                c2392h8 = this.f45768b;
            } else {
                C2359e8 c2359e9 = (C2359e8) this.f45768b.m12136s();
                c2359e9.m11771u(j10);
                c2392h8 = (C2392h8) c2359e9.m12024k();
            }
            m48033o(c2435l8, c2392h8);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: c */
    public final void mo48004c(C2479p7 c2479p7) {
        try {
            m48034p(c2479p7, this.f45768b);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: d */
    public final void mo48005d(C2360e9 c2360e9) {
        try {
            C2546v8 c2546v8M12216D = C2568x8.m12216D();
            c2546v8M12216D.m12187v(this.f45768b);
            C2315a8 c2315a8M11746B = C2348d8.m11746B();
            c2315a8M11746B.m11644s("ProxyBillingBroadcastReceiver");
            c2315a8M11746B.m11646u(2);
            c2315a8M11746B.m11645t(c2360e9);
            c2546v8M12216D.m12185t(c2315a8M11746B);
            this.f45769c.m48043a((C2568x8) c2546v8M12216D.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: e */
    public final void mo48006e(C2479p7 c2479p7, int i10) {
        try {
            C2359e8 c2359e8 = (C2359e8) this.f45768b.m12136s();
            c2359e8.m11769s(i10);
            this.f45768b = (C2392h8) c2359e8.m12024k();
            mo48004c(c2479p7);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: f */
    public final void mo48007f(C1692d c1692d, long j10) {
        C2392h8 c2392h8;
        try {
            C2315a8 c2315a8M11746B = C2348d8.m11746B();
            c2315a8M11746B.m11646u(4);
            c2315a8M11746B.m11642q(EnumC2589z7.IN_APP_BILLING_RESULT_UPDATE_ACTION);
            if (c1692d != null) {
                C2490q7 c2490q7M12169C = C2534u7.m12169C();
                c2490q7M12169C.m12072v(c1692d.m9330c());
                c2490q7M12169C.m12068r(c1692d.m9328a());
                c2315a8M11746B.m11643r(c2490q7M12169C);
            }
            C2546v8 c2546v8M12216D = C2568x8.m12216D();
            if (j10 == 0) {
                c2392h8 = this.f45768b;
            } else {
                C2359e8 c2359e8 = (C2359e8) this.f45768b.m12136s();
                c2359e8.m11771u(j10);
                c2392h8 = (C2392h8) c2359e8.m12024k();
            }
            c2546v8M12216D.m12187v(c2392h8);
            c2546v8M12216D.m12185t(c2315a8M11746B);
            this.f45769c.m48043a((C2568x8) c2546v8M12216D.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: g */
    public final void mo48008g(C2479p7 c2479p7, long j10, boolean z10) {
        C2392h8 c2392h8;
        try {
            C2457n7 c2457n7 = (C2457n7) c2479p7.m12136s();
            C2480p8 c2480p8 = (C2480p8) c2479p7.m12049E().m12136s();
            c2480p8.m12050q(z10);
            c2457n7.m12001s(c2480p8);
            C2479p7 c2479p8 = (C2479p7) c2457n7.m12024k();
            if (j10 == 0) {
                c2392h8 = this.f45768b;
            } else {
                C2359e8 c2359e8 = (C2359e8) this.f45768b.m12136s();
                c2359e8.m11771u(j10);
                c2392h8 = (C2392h8) c2359e8.m12024k();
            }
            m48034p(c2479p8, c2392h8);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: h */
    public final void mo48009h(long j10) {
        C2392h8 c2392h8;
        try {
            C2315a8 c2315a8M11746B = C2348d8.m11746B();
            c2315a8M11746B.m11646u(4);
            c2315a8M11746B.m11642q(EnumC2589z7.PLAY_BILLING_ACTIVITY_CREATED_ACTION);
            C2348d8 c2348d8 = (C2348d8) c2315a8M11746B.m12024k();
            C2546v8 c2546v8M12216D = C2568x8.m12216D();
            if (j10 == 0) {
                c2392h8 = this.f45768b;
            } else {
                C2359e8 c2359e8 = (C2359e8) this.f45768b.m12136s();
                c2359e8.m11771u(j10);
                c2392h8 = (C2392h8) c2359e8.m12024k();
            }
            c2546v8M12216D.m12187v(c2392h8);
            c2546v8M12216D.m12186u(c2348d8);
            this.f45769c.m48043a((C2568x8) c2546v8M12216D.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: i */
    public final void mo48010i(C2404i9 c2404i9) {
        try {
            C12476o1 c12476o1 = this.f45769c;
            C2546v8 c2546v8M12216D = C2568x8.m12216D();
            c2546v8M12216D.m12187v(this.f45768b);
            c2546v8M12216D.m12188x(c2404i9);
            c12476o1.m48043a((C2568x8) c2546v8M12216D.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: j */
    public final void mo48011j(C2435l7 c2435l7) {
        try {
            m48033o(c2435l7, this.f45768b);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: k */
    public final void mo48012k(C2435l7 c2435l7, int i10) {
        try {
            C2359e8 c2359e8 = (C2359e8) this.f45768b.m12136s();
            c2359e8.m11769s(i10);
            this.f45768b = (C2392h8) c2359e8.m12024k();
            mo48011j(c2435l7);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: l */
    public final void mo48013l(C2435l7 c2435l7, long j10, boolean z10) {
        C2392h8 c2392h8;
        try {
            C2413j7 c2413j7 = (C2413j7) c2435l7.m12136s();
            C2480p8 c2480p8 = (C2480p8) c2435l7.m11930H().m12136s();
            c2480p8.m12050q(z10);
            c2413j7.m11892t(c2480p8);
            C2435l7 c2435l8 = (C2435l7) c2413j7.m12024k();
            if (j10 == 0) {
                c2392h8 = this.f45768b;
            } else {
                C2359e8 c2359e8 = (C2359e8) this.f45768b.m12136s();
                c2359e8.m11771u(j10);
                c2392h8 = (C2392h8) c2359e8.m12024k();
            }
            m48033o(c2435l8, c2392h8);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: m */
    public final void mo48014m(C2567x7 c2567x7) {
        try {
            C2546v8 c2546v8M12216D = C2568x8.m12216D();
            c2546v8M12216D.m12187v(this.f45768b);
            c2546v8M12216D.m12184s(c2567x7);
            this.f45769c.m48043a((C2568x8) c2546v8M12216D.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // p524w7.InterfaceC12458i1
    /* JADX INFO: renamed from: n */
    public final void mo48015n(C2435l7 c2435l7, int i10, long j10) {
        try {
            C2359e8 c2359e8 = (C2359e8) this.f45768b.m12136s();
            c2359e8.m11769s(i10);
            C2392h8 c2392h8 = (C2392h8) c2359e8.m12024k();
            this.f45768b = c2392h8;
            if (j10 != 0) {
                C2359e8 c2359e9 = (C2359e8) c2392h8.m12136s();
                c2359e9.m11771u(j10);
                c2392h8 = (C2392h8) c2359e9.m12024k();
            }
            m48033o(c2435l7, c2392h8);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m48033o(C2435l7 c2435l7, C2392h8 c2392h8) {
        if (c2435l7 == null) {
            return;
        }
        try {
            C2546v8 c2546v8M12216D = C2568x8.m12216D();
            c2546v8M12216D.m12187v(c2392h8);
            c2546v8M12216D.m12182q(c2435l7);
            this.f45769c.m48043a((C2568x8) c2546v8M12216D.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m48034p(C2479p7 c2479p7, C2392h8 c2392h8) {
        if (c2479p7 == null) {
            return;
        }
        try {
            C2546v8 c2546v8M12216D = C2568x8.m12216D();
            c2546v8M12216D.m12187v(c2392h8);
            c2546v8M12216D.m12183r(c2479p7);
            this.f45769c.m48043a((C2568x8) c2546v8M12216D.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to log.", th2);
        }
    }
}
