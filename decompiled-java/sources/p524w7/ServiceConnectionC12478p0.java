package p524w7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.android.billingclient.api.C1690b;
import com.android.billingclient.api.C1692d;
import com.android.billingclient.api.C1696h;
import com.google.android.gms.internal.play_billing.AbstractBinderC2350e;
import com.google.android.gms.internal.play_billing.C2371f9;
import com.google.android.gms.internal.play_billing.C2404i9;
import com.google.android.gms.internal.play_billing.C2413j7;
import com.google.android.gms.internal.play_billing.C2435l7;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.C2448m9;
import com.google.android.gms.internal.play_billing.C2457n7;
import com.google.android.gms.internal.play_billing.C2459n9;
import com.google.android.gms.internal.play_billing.C2479p7;
import com.google.android.gms.internal.play_billing.C2481p9;
import com.google.android.gms.internal.play_billing.C2490q7;
import com.google.android.gms.internal.play_billing.C2534u7;
import com.google.android.gms.internal.play_billing.C2567x7;
import com.google.android.gms.internal.play_billing.C2581z;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import com.google.android.gms.internal.play_billing.InterfaceC2361f;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: w7.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC12478p0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12436d f45785a;

    /* JADX INFO: renamed from: b */
    public final C2581z f45786b;

    /* JADX INFO: renamed from: c */
    public final C2581z f45787c;

    /* JADX INFO: renamed from: d */
    public final int f45788d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1690b f45789e;

    public /* synthetic */ ServiceConnectionC12478p0(C1690b c1690b, InterfaceC12436d interfaceC12436d, int i10, C12487s0 c12487s0) {
        Objects.requireNonNull(c1690b);
        this.f45789e = c1690b;
        this.f45786b = C2581z.m12229c(c1690b.f7346M);
        this.f45787c = C2581z.m12229c(c1690b.f7346M);
        this.f45785a = interfaceC12436d;
        this.f45788d = i10;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x017f A[EDGE_INSN: B:152:0x017f->B:77:0x017f BREAK  A[LOOP:0: B:29:0x00a9->B:74:0x015e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0140  */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0140, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m48044a(ServiceConnectionC12478p0 serviceConnectionC12478p0) {
        Bundle bundle;
        InterfaceC2361f interfaceC2361f;
        int i10;
        long j10;
        long j11;
        C1690b c1690b = serviceConnectionC12478p0.f45789e;
        synchronized (c1690b.f7347a) {
            try {
                if (c1690b.f7348b != 3) {
                    int i11 = 0;
                    boolean z10 = true;
                    boolean z11 = c1690b.f7348b == 1;
                    if (TextUtils.isEmpty(null)) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("accountName", null);
                        C2439m0.m11934c(bundle, c1690b.f7349c, c1690b.f7350d, c1690b.f7345L.longValue());
                    }
                    EnumC2512s7 enumC2512s7 = EnumC2512s7.REASON_UNSPECIFIED;
                    synchronized (c1690b.f7347a) {
                        interfaceC2361f = c1690b.f7355i;
                    }
                    if (interfaceC2361f != null) {
                        String packageName = serviceConnectionC12478p0.f45789e.f7353g.getPackageName();
                        try {
                            if (interfaceC2361f.mo11723S(25, packageName, "inapp") != 0) {
                                Bundle bundle2 = bundle;
                                boolean z12 = z11;
                                int iMo11723S = 3;
                                int i12 = 28;
                                while (true) {
                                    if (i12 < 3) {
                                        i12 = 0;
                                        break;
                                    }
                                    try {
                                        C2439m0.m11943l("BillingClient", "trying subs apiVersion: " + i12);
                                        iMo11723S = bundle2 == null ? interfaceC2361f.mo11723S(i12, packageName, "subs") : interfaceC2361f.mo11726a2(i12, packageName, "subs", bundle2);
                                        if (iMo11723S == 0) {
                                            C2439m0.m11943l("BillingClient", "highestLevelSupportedForSubs: " + i12);
                                            break;
                                        }
                                        i12--;
                                    } catch (Exception e10) {
                                        serviceConnectionC12478p0.m48056m(e10, z12);
                                        return null;
                                    }
                                }
                                C1690b c1690b2 = serviceConnectionC12478p0.f45789e;
                                c1690b2.f7358l = i12 >= 5;
                                if (i12 < 3) {
                                    z10 = false;
                                }
                                c1690b2.f7357k = z10;
                                if (i12 < 3) {
                                    enumC2512s7 = EnumC2512s7.SUBSCRIPTIONS_NOT_SUPPORTED;
                                    C2439m0.m11943l("BillingClient", "In-app billing API does not support subscription on this device.");
                                }
                                for (int i13 = 28; i13 >= 3; i13--) {
                                    C2439m0.m11943l("BillingClient", "trying inapp apiVersion: " + i13);
                                    iMo11723S = bundle2 == null ? interfaceC2361f.mo11723S(i13, packageName, "inapp") : interfaceC2361f.mo11726a2(i13, packageName, "inapp", bundle2);
                                    if (iMo11723S == 0) {
                                        c1690b2.f7359m = i13;
                                        C2439m0.m11943l("BillingClient", "mHighestLevelSupportedForInApp: " + c1690b2.f7359m);
                                        break;
                                    }
                                }
                                C1690b.m9212N(c1690b2, c1690b2.f7359m);
                                if (c1690b2.f7359m < 3) {
                                    enumC2512s7 = EnumC2512s7.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                    C2439m0.m11944m("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                }
                                C1690b.m9216P(c1690b2, iMo11723S);
                                if (iMo11723S == 0) {
                                    serviceConnectionC12478p0.m48053j(z12, 0);
                                    serviceConnectionC12478p0.m48054k(C1696h.f7486i);
                                    return null;
                                }
                                C1692d c1692d = C1696h.f7479b;
                                serviceConnectionC12478p0.m48052i(c1692d, enumC2512s7, null, z12, 0);
                                serviceConnectionC12478p0.m48054k(c1692d);
                                return null;
                            }
                            C1690b c1690b3 = serviceConnectionC12478p0.f45789e;
                            long jM47989b = C12447f2.m47989b(c1690b3.f7353g);
                            long jM47990c = C12447f2.m47990c(c1690b3.f7353g);
                            double dM47988a = C12447f2.m47988a(c1690b3.f7353g);
                            boolean z13 = z11;
                            long jM47991d = C12447f2.m47991d(c1690b3.f7353g);
                            Exception e11 = null;
                            while (true) {
                                long j12 = i11;
                                if (j12 > jM47989b) {
                                    i10 = i11;
                                    break;
                                }
                                j10 = jM47990c;
                                try {
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(z13);
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putString("callingPackage", c1690b3.f7353g.getPackageName());
                                        j11 = jM47991d;
                                        try {
                                            C2439m0.m11934c(bundle3, c1690b3.f7349c, c1690b3.f7350d, c1690b3.f7345L.longValue());
                                            if (c1690b3.f7339F != null && c1690b3.f7339F.m47997a()) {
                                                bundle3.putBoolean("enablePendingPurchases", true);
                                            }
                                            if (c1690b3.f7339F != null) {
                                                try {
                                                    if (c1690b3.f7339F.m47998b()) {
                                                        try {
                                                            bundle3.putBoolean("enablePendingPurchaseForSubscriptions", true);
                                                        } catch (Exception e12) {
                                                            e11 = e12;
                                                            i10 = i11;
                                                            if (j12 == jM47989b) {
                                                                serviceConnectionC12478p0.m48055l(e11, z13, i10);
                                                                return null;
                                                            }
                                                            C2439m0.m11945n("BillingClient", "Transient error during initialize(), retrying in " + j10 + "ms", e11);
                                                            try {
                                                                Thread.sleep(j10);
                                                                long j13 = j11;
                                                                i11 = i10 + 1;
                                                                jM47990c = (long) Math.min(j10 * dM47988a, j13);
                                                                jM47991d = j13;
                                                                interfaceC2361f = interfaceC2361f;
                                                            } catch (InterruptedException e13) {
                                                                Thread.currentThread().interrupt();
                                                                serviceConnectionC12478p0.m48055l(e13, z13, i10);
                                                                return null;
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e14) {
                                                    e11 = e14;
                                                }
                                            }
                                            i10 = i11;
                                            try {
                                                try {
                                                    try {
                                                        interfaceC2361f.mo11722G1(25, c1690b3.f7353g.getPackageName(), bundle3, new BinderC12481q0(c1690b3, serviceConnectionC12478p0, boolValueOf, i10, null));
                                                        return null;
                                                    } catch (Exception e15) {
                                                        e11 = e15;
                                                        if (j12 == jM47989b) {
                                                            serviceConnectionC12478p0.m48055l(e11, z13, i10);
                                                            return null;
                                                        }
                                                        C2439m0.m11945n("BillingClient", "Transient error during initialize(), retrying in " + j10 + "ms", e11);
                                                        Thread.sleep(j10);
                                                        long j14 = j11;
                                                        i11 = i10 + 1;
                                                        jM47990c = (long) Math.min(j10 * dM47988a, j14);
                                                        jM47991d = j14;
                                                        interfaceC2361f = interfaceC2361f;
                                                    }
                                                } catch (Exception e16) {
                                                    e11 = e16;
                                                    if (j12 == jM47989b) {
                                                        serviceConnectionC12478p0.m48055l(e11, z13, i10);
                                                        return null;
                                                    }
                                                    C2439m0.m11945n("BillingClient", "Transient error during initialize(), retrying in " + j10 + "ms", e11);
                                                    Thread.sleep(j10);
                                                    long j15 = j11;
                                                    i11 = i10 + 1;
                                                    jM47990c = (long) Math.min(j10 * dM47988a, j15);
                                                    jM47991d = j15;
                                                    interfaceC2361f = interfaceC2361f;
                                                }
                                            } catch (SecurityException e17) {
                                                e = e17;
                                                serviceConnectionC12478p0.m48055l(e, z13, i10);
                                                return null;
                                            }
                                        } catch (Exception e18) {
                                            e11 = e18;
                                            i10 = i11;
                                        }
                                    } catch (SecurityException e19) {
                                        e = e19;
                                        i10 = i11;
                                    }
                                } catch (Exception e20) {
                                    e11 = e20;
                                    i10 = i11;
                                    j11 = jM47991d;
                                }
                                long j16 = j11;
                                i11 = i10 + 1;
                                jM47990c = (long) Math.min(j10 * dM47988a, j16);
                                jM47991d = j16;
                                interfaceC2361f = interfaceC2361f;
                            }
                            serviceConnectionC12478p0.m48055l(e11, z13, i10);
                            return null;
                        } catch (Exception e21) {
                            serviceConnectionC12478p0.m48056m(e21, z11);
                            return null;
                        }
                    }
                    C1690b c1690b4 = serviceConnectionC12478p0.f45789e;
                    c1690b4.m9257f0(0);
                    int i14 = serviceConnectionC12478p0.f45788d;
                    EnumC2512s7 enumC2512s8 = EnumC2512s7.SERVICE_RESET_TO_NULL;
                    C1692d c1692d2 = C1696h.f7487j;
                    c1690b4.m9256e0(enumC2512s8, c1692d2, i14);
                    serviceConnectionC12478p0.m48054k(c1692d2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m48045b(ServiceConnectionC12478p0 serviceConnectionC12478p0) {
        C1690b c1690b = serviceConnectionC12478p0.f45789e;
        c1690b.m9257f0(0);
        EnumC2512s7 enumC2512s7 = EnumC2512s7.EXECUTE_ASYNC_TIMEOUT;
        C1692d c1692d = C1696h.f7488k;
        c1690b.m9256e0(enumC2512s7, c1692d, serviceConnectionC12478p0.f45788d);
        serviceConnectionC12478p0.m48054k(c1692d);
    }

    /* JADX INFO: renamed from: f */
    public final void m48049f() {
        synchronized (this.f45789e.f7347a) {
            C2581z c2581z = this.f45786b;
            c2581z.m12231d();
            c2581z.m12232e();
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m48050g() {
        return this.f45788d > 0;
    }

    /* JADX INFO: renamed from: h */
    public final Long m48051h(boolean z10) {
        try {
            if (z10) {
                synchronized (this.f45789e.f7347a) {
                    try {
                        C2581z c2581z = this.f45786b;
                        if (!c2581z.m12234g()) {
                            return null;
                        }
                        c2581z.m12233f();
                        return Long.valueOf(c2581z.m12230a(TimeUnit.MILLISECONDS));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            synchronized (this.f45789e.f7347a) {
                try {
                    C2581z c2581z2 = this.f45787c;
                    if (!c2581z2.m12234g()) {
                        return null;
                    }
                    c2581z2.m12233f();
                    return Long.valueOf(c2581z2.m12230a(TimeUnit.MILLISECONDS));
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            C2439m0.m11945n("BillingClient", "Exception getting connection establishment duration.", th4);
        }
        C2439m0.m11945n("BillingClient", "Exception getting connection establishment duration.", th4);
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m48052i(C1692d c1692d, EnumC2512s7 enumC2512s7, String str, boolean z10, int i10) {
        try {
            C2490q7 c2490q7M12169C = C2534u7.m12169C();
            c2490q7M12169C.m12072v(c1692d.m9330c());
            c2490q7M12169C.m12068r(c1692d.m9328a());
            c2490q7M12169C.m12071u(enumC2512s7);
            c2490q7M12169C.m12069s(i10);
            if (str != null) {
                c2490q7M12169C.m12067q(str);
            }
            Long lM48051h = m48051h(z10);
            if (!z10) {
                C2371f9 c2371f9M11881B = C2404i9.m11881B();
                c2371f9M11881B.m11792q(c2490q7M12169C);
                if (lM48051h != null) {
                    c2371f9M11881B.m11793r(lM48051h.longValue());
                }
                this.f45789e.f7354h.mo48010i((C2404i9) c2371f9M11881B.m12024k());
                return;
            }
            C2459n9 c2459n9M12051B = C2481p9.m12051B();
            int i11 = this.f45788d;
            c2459n9M12051B.m12004q(i11 > 0);
            c2459n9M12051B.m12005r(i11);
            c2459n9M12051B.m12007t(i10);
            if (lM48051h != null) {
                c2459n9M12051B.m12006s(lM48051h.longValue());
            }
            C1690b c1690b = this.f45789e;
            C2413j7 c2413j7M11924E = C2435l7.m11924E();
            c2413j7M11924E.m11890r(c2490q7M12169C);
            c2413j7M11924E.m11894v(6);
            c2413j7M11924E.m11893u(c2459n9M12051B);
            c1690b.m9253b0((C2435l7) c2413j7M11924E.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m48053j(boolean z10, int i10) {
        try {
            Long lM48051h = m48051h(z10);
            if (!z10) {
                C2371f9 c2371f9M11881B = C2404i9.m11881B();
                C2490q7 c2490q7M12169C = C2534u7.m12169C();
                c2490q7M12169C.m12072v(0);
                c2490q7M12169C.m12069s(i10);
                c2371f9M11881B.m11792q(c2490q7M12169C);
                if (lM48051h != null) {
                    c2371f9M11881B.m11793r(lM48051h.longValue());
                }
                this.f45789e.f7354h.mo48010i((C2404i9) c2371f9M11881B.m12024k());
                return;
            }
            C2457n7 c2457n7M12043C = C2479p7.m12043C();
            c2457n7M12043C.m12003u(6);
            C2459n9 c2459n9M12051B = C2481p9.m12051B();
            int i11 = this.f45788d;
            c2459n9M12051B.m12004q(i11 > 0);
            c2459n9M12051B.m12005r(i11);
            c2459n9M12051B.m12007t(i10);
            if (lM48051h != null) {
                c2459n9M12051B.m12006s(lM48051h.longValue());
            }
            C1690b c1690b = this.f45789e;
            c2457n7M12043C.m12002t(c2459n9M12051B);
            c1690b.m9255d0((C2479p7) c2457n7M12043C.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m48054k(C1692d c1692d) {
        C1690b c1690b = this.f45789e;
        synchronized (c1690b.f7347a) {
            try {
                if (c1690b.f7348b == 3) {
                    return;
                }
                try {
                    this.f45785a.mo35829a(c1692d);
                } catch (Throwable th2) {
                    C2439m0.m11945n("BillingClient", "Exception while calling onBillingSetupFinished.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m48055l(Exception exc, boolean z10, int i10) {
        EnumC2512s7 enumC2512s7;
        C2439m0.m11945n("BillingClient", "Exception while invoking initialize AIDL method", exc);
        if (exc instanceof DeadObjectException) {
            enumC2512s7 = EnumC2512s7.INITIALIZE_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            enumC2512s7 = EnumC2512s7.INITIALIZE_REMOTE_EXCEPTION;
        } else {
            enumC2512s7 = exc instanceof SecurityException ? EnumC2512s7.INITIALIZE_SECURITY_EXCEPTION : EnumC2512s7.INITIALIZE_SERVICE_CALL_EXCEPTION;
        }
        EnumC2512s7 enumC2512s8 = enumC2512s7;
        String strM47993a = C12454h1.m47993a(exc);
        this.f45789e.m9257f0(0);
        m48052i(C1690b.m9198F0(exc), enumC2512s8, strM47993a, z10, i10);
        m48054k(C1690b.m9198F0(exc));
    }

    /* JADX INFO: renamed from: m */
    public final void m48056m(Exception exc, boolean z10) {
        EnumC2512s7 enumC2512s7;
        C2439m0.m11945n("BillingClient", "Exception while checking if billing is supported; try to reconnect", exc);
        if (exc instanceof DeadObjectException) {
            enumC2512s7 = EnumC2512s7.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            enumC2512s7 = EnumC2512s7.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
        } else {
            enumC2512s7 = exc instanceof SecurityException ? EnumC2512s7.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : EnumC2512s7.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
        }
        EnumC2512s7 enumC2512s8 = enumC2512s7;
        String strM47993a = enumC2512s8.equals(EnumC2512s7.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? C12454h1.m47993a(exc) : null;
        this.f45789e.m9257f0(0);
        m48052i(C1690b.m9198F0(exc), enumC2512s8, strM47993a, z10, 0);
        m48054k(C1690b.m9198F0(exc));
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C2439m0.m11944m("BillingClient", "Billing service died.");
        try {
            C1690b c1690b = this.f45789e;
            if (C1690b.m9220T(c1690b)) {
                InterfaceC12458i1 interfaceC12458i1 = c1690b.f7354h;
                C2413j7 c2413j7M11924E = C2435l7.m11924E();
                c2413j7M11924E.m11894v(6);
                C2490q7 c2490q7M12169C = C2534u7.m12169C();
                c2490q7M12169C.m12071u(EnumC2512s7.BINDING_DIED);
                c2413j7M11924E.m11890r(c2490q7M12169C);
                C2459n9 c2459n9M12051B = C2481p9.m12051B();
                int i10 = this.f45788d;
                c2459n9M12051B.m12004q(i10 > 0);
                c2459n9M12051B.m12005r(i10);
                c2413j7M11924E.m11893u(c2459n9M12051B);
                interfaceC12458i1.mo48011j((C2435l7) c2413j7M11924E.m12024k());
            } else {
                c1690b.f7354h.mo48014m(C2567x7.m12213C());
            }
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
        C1690b c1690b2 = this.f45789e;
        synchronized (c1690b2.f7347a) {
            if (c1690b2.f7348b != 3 && c1690b2.f7348b != 0) {
                c1690b2.m9257f0(0);
                c1690b2.m9259h0();
                try {
                    this.f45785a.mo35830b();
                } catch (Throwable th3) {
                    C2439m0.m11945n("BillingClient", "Exception while calling onBillingServiceDisconnected.", th3);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C2439m0.m11943l("BillingClient", "Billing service connected.");
        C1690b c1690b = this.f45789e;
        synchronized (c1690b.f7347a) {
            try {
                if (c1690b.f7348b == 3) {
                    return;
                }
                c1690b.f7355i = AbstractBinderC2350e.m11753u2(iBinder);
                if (C1690b.m9229o(new Callable() { // from class: w7.n0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ServiceConnectionC12478p0.m48044a(this.f45772a);
                        return null;
                    }
                }, 30000L, new Runnable() { // from class: w7.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ServiceConnectionC12478p0.m48045b(this.f45777a);
                    }
                }, c1690b.m9251Y(), c1690b.m9264n()) == null) {
                    int i10 = this.f45788d;
                    C1692d c1692dM9275x = c1690b.m9275x();
                    c1690b.m9256e0(EnumC2512s7.MISSING_RESULT_FROM_EXECUTE_ASYNC, c1692dM9275x, i10);
                    m48054k(c1692dM9275x);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C2439m0.m11944m("BillingClient", "Billing service disconnected.");
        try {
            C1690b c1690b = this.f45789e;
            if (C1690b.m9220T(c1690b)) {
                InterfaceC12458i1 interfaceC12458i1 = c1690b.f7354h;
                C2413j7 c2413j7M11924E = C2435l7.m11924E();
                c2413j7M11924E.m11894v(6);
                C2490q7 c2490q7M12169C = C2534u7.m12169C();
                c2490q7M12169C.m12071u(EnumC2512s7.SERVICE_DISCONNECTED);
                c2413j7M11924E.m11890r(c2490q7M12169C);
                C2459n9 c2459n9M12051B = C2481p9.m12051B();
                int i10 = this.f45788d;
                c2459n9M12051B.m12004q(i10 > 0);
                c2459n9M12051B.m12005r(i10);
                c2413j7M11924E.m11893u(c2459n9M12051B);
                interfaceC12458i1.mo48011j((C2435l7) c2413j7M11924E.m12024k());
            } else {
                c1690b.f7354h.mo48002a(C2448m9.m11975C());
            }
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
        C1690b c1690b2 = this.f45789e;
        synchronized (c1690b2.f7347a) {
            try {
                C2581z c2581z = this.f45787c;
                c2581z.m12231d();
                c2581z.m12232e();
                if (c1690b2.f7348b == 3) {
                    return;
                }
                c1690b2.m9257f0(0);
                try {
                    this.f45785a.mo35830b();
                } catch (Throwable th3) {
                    C2439m0.m11945n("BillingClient", "Exception while calling onBillingServiceDisconnected.", th3);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
