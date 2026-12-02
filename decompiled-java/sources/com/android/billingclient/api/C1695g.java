package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.android.billingclient.api.C1692d;
import com.android.billingclient.api.C1695g;
import com.google.android.gms.internal.play_billing.C2342d2;
import com.google.android.gms.internal.play_billing.C2435l7;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.C2479p7;
import com.google.android.gms.internal.play_billing.C2525t9;
import com.google.android.gms.internal.play_billing.C2580y9;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import com.google.android.gms.internal.play_billing.EnumC2589z7;
import com.google.android.gms.internal.play_billing.InterfaceC2438m;
import com.google.android.gms.internal.play_billing.InterfaceC2547v9;
import com.google.android.gms.internal.play_billing.InterfaceFutureC2397i2;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p524w7.BinderC12438d1;
import p524w7.C12428b;
import p524w7.C12434c1;
import p524w7.C12440e;
import p524w7.C12454h1;
import p524w7.C12456i;
import p524w7.InterfaceC12432c;
import p524w7.InterfaceC12433c0;
import p524w7.InterfaceC12436d;
import p524w7.InterfaceC12444f;
import p524w7.InterfaceC12458i1;
import p524w7.InterfaceC12459j;
import p524w7.InterfaceC12468m;
import p524w7.InterfaceC12479p1;
import p524w7.ServiceConnectionC12442e1;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: com.android.billingclient.api.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1695g extends C1690b {

    /* JADX INFO: renamed from: N */
    public final Context f7464N;

    /* JADX INFO: renamed from: O */
    public volatile int f7465O;

    /* JADX INFO: renamed from: P */
    public volatile InterfaceC2438m f7466P;

    /* JADX INFO: renamed from: Q */
    public volatile ServiceConnectionC12442e1 f7467Q;

    /* JADX INFO: renamed from: R */
    public volatile ScheduledExecutorService f7468R;

    public C1695g(String str, Context context, InterfaceC12458i1 interfaceC12458i1, ExecutorService executorService, AbstractC1689a.a aVar) {
        super(null, context, null, null, aVar);
        this.f7465O = 0;
        this.f7464N = context;
    }

    /* JADX INFO: renamed from: X0 */
    public static /* synthetic */ Object m9379X0(C1695g c1695g, int i10, C2525t9 c2525t9) {
        String str;
        try {
            if (c1695g.f7466P == null) {
                throw null;
            }
            InterfaceC2438m interfaceC2438m = c1695g.f7466P;
            String packageName = c1695g.f7464N.getPackageName();
            if (i10 == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i10 == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i10 == 4) {
                str = "CONSUME_ASYNC";
            } else if (i10 != 5) {
                str = i10 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            interfaceC2438m.mo11885o1(packageName, str, new BinderC12438d1(c2525t9));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e10) {
            c1695g.m9392g1(EnumC2512s7.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, C1696h.f7474F);
            C2439m0.m11945n("BillingClientTesting", "An error occurred while retrieving billing override.", e10);
            c2525t9.m12142b(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    /* JADX INFO: renamed from: d1 */
    public static final boolean m9382d1(int i10) {
        return i10 > 0;
    }

    /* JADX INFO: renamed from: V0 */
    public final synchronized boolean m9386V0() {
        return (this.f7465O != 2 || this.f7466P == null || this.f7467Q == null) ? false : true;
    }

    @Override // com.android.billingclient.api.C1690b, com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: a */
    public final void mo9181a(final C12428b c12428b, final InterfaceC12432c interfaceC12432c) {
        Objects.requireNonNull(interfaceC12432c);
        m9394i1(3, new InterfaceC12772a() { // from class: w7.y0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                interfaceC12432c.mo36036a((C1692d) obj);
            }
        }, new Runnable() { // from class: w7.z0
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.mo9181a(c12428b, interfaceC12432c);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a1 */
    public final int m9387a1(InterfaceFutureC2397i2 interfaceFutureC2397i2) {
        try {
            return ((Integer) interfaceFutureC2397i2.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e10) {
            m9392g1(EnumC2512s7.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, C1696h.f7474F);
            C2439m0.m11945n("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e10);
            return 0;
        } catch (Exception e11) {
            if (e11 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            m9392g1(EnumC2512s7.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, C1696h.f7474F);
            C2439m0.m11945n("BillingClientTesting", "An error occurred while retrieving billing override.", e11);
            return 0;
        }
    }

    @Override // com.android.billingclient.api.C1690b, com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: b */
    public final void mo9182b(final C12440e c12440e, final InterfaceC12444f interfaceC12444f) {
        m9394i1(4, new InterfaceC12772a() { // from class: w7.v0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                interfaceC12444f.mo36037a((C1692d) obj, c12440e.m47985a());
            }
        }, new Runnable() { // from class: w7.w0
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.mo9182b(c12440e, interfaceC12444f);
            }
        });
    }

    /* JADX INFO: renamed from: b1 */
    public final synchronized ScheduledExecutorService m9388b1() {
        try {
            if (this.f7468R == null) {
                this.f7468R = Executors.newSingleThreadScheduledExecutor();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f7468R;
    }

    /* JADX INFO: renamed from: c1 */
    public final synchronized void m9389c1() {
        if (m9386V0()) {
            C2439m0.m11943l("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
            m9393h1(26);
            return;
        }
        if (this.f7465O == 1) {
            C2439m0.m11944m("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            return;
        }
        if (this.f7465O == 3) {
            C2439m0.m11944m("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
            m9392g1(EnumC2512s7.BILLING_CLIENT_CLOSED, 26, C1696h.m9395a(-1, "Billing Override Service connection is disconnected."));
            return;
        }
        this.f7465O = 1;
        C2439m0.m11943l("BillingClientTesting", "Starting Billing Override Service setup.");
        this.f7467Q = new ServiceConnectionC12442e1(this, null);
        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
        Context context = this.f7464N;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        EnumC2512s7 enumC2512s7 = EnumC2512s7.REASON_UNSPECIFIED;
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            enumC2512s7 = EnumC2512s7.INTENT_SERVICE_NOT_FOUND;
        } else {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            if (serviceInfo != null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                    enumC2512s7 = EnumC2512s7.BILLING_SERVICE_BLOCKED;
                    C2439m0.m11944m("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                } else {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    if (context.bindService(intent2, this.f7467Q, 1)) {
                        C2439m0.m11943l("BillingClientTesting", "Billing Override Service was bonded successfully.");
                        return;
                    } else {
                        enumC2512s7 = EnumC2512s7.BILLING_SERVICE_BLOCKED;
                        C2439m0.m11944m("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                    }
                }
            }
        }
        this.f7465O = 0;
        C2439m0.m11943l("BillingClientTesting", "Billing Override Service unavailable on device.");
        m9392g1(enumC2512s7, 26, C1696h.m9395a(2, "Billing Override Service unavailable on device."));
    }

    @Override // com.android.billingclient.api.C1690b, com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: e */
    public final C1692d mo9185e(final Activity activity, final C1691c c1691c) {
        InterfaceC12772a interfaceC12772a = new InterfaceC12772a() { // from class: w7.a1
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                super/*com.android.billingclient.api.b*/.m9247G0((C1692d) obj);
            }
        };
        Callable callable = new Callable() { // from class: w7.b1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.b*/.mo9185e(activity, c1691c);
            }
        };
        int iM9387a1 = m9387a1(m9391f1(2));
        if (m9382d1(iM9387a1)) {
            C1692d c1692dM9390e1 = m9390e1(2, iM9387a1);
            interfaceC12772a.accept(c1692dM9390e1);
            return c1692dM9390e1;
        }
        try {
            return (C1692d) callable.call();
        } catch (Exception e10) {
            EnumC2512s7 enumC2512s7 = EnumC2512s7.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            C1692d c1692d = C1696h.f7485h;
            m9392g1(enumC2512s7, 2, c1692d);
            C2439m0.m11945n("BillingClientTesting", "An internal error occurred.", e10);
            return c1692d;
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final C1692d m9390e1(int i10, int i11) {
        C1692d c1692dM9395a = C1696h.m9395a(i11, "Billing override value was set by a license tester.");
        m9392g1(EnumC2512s7.LICENSE_TESTER_BILLING_OVERRIDE, i10, c1692dM9395a);
        return c1692dM9395a;
    }

    /* JADX INFO: renamed from: f1 */
    public final InterfaceFutureC2397i2 m9391f1(final int i10) {
        if (m9386V0()) {
            return C2580y9.m12227a(new InterfaceC2547v9() { // from class: w7.x0
                @Override // com.google.android.gms.internal.play_billing.InterfaceC2547v9
                /* JADX INFO: renamed from: a */
                public final Object mo12190a(C2525t9 c2525t9) {
                    return C1695g.m9379X0(this.f45833a, i10, c2525t9);
                }
            });
        }
        C2439m0.m11944m("BillingClientTesting", "Billing Override Service is not ready.");
        m9392g1(EnumC2512s7.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY, 28, C1696h.m9395a(-1, "Billing Override Service connection is disconnected."));
        return C2342d2.m11734a(0);
    }

    @Override // com.android.billingclient.api.C1690b, com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: g */
    public final void mo9186g(final C1694f c1694f, final InterfaceC12459j interfaceC12459j) {
        m9394i1(7, new InterfaceC12772a() { // from class: w7.t0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C12471n c12471n = new C12471n(new ArrayList(), new ArrayList());
                interfaceC12459j.mo35874a((C1692d) obj, c12471n);
            }
        }, new Runnable() { // from class: w7.u0
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.mo9186g(c1694f, interfaceC12459j);
            }
        });
    }

    /* JADX INFO: renamed from: g1 */
    public final void m9392g1(EnumC2512s7 enumC2512s7, int i10, C1692d c1692d) {
        int i11 = C12454h1.f45736a;
        C2435l7 c2435l7M47994b = C12454h1.m47994b(enumC2512s7, i10, c1692d, null, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(c2435l7M47994b, "ApiFailure should not be null");
        m9245D0().mo48011j(c2435l7M47994b);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m9393h1(int i10) {
        int i11 = C12454h1.f45736a;
        C2479p7 c2479p7M47995c = C12454h1.m47995c(i10, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(c2479p7M47995c, "ApiSuccess should not be null");
        m9245D0().mo48004c(c2479p7M47995c);
    }

    @Override // com.android.billingclient.api.C1690b, com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: i */
    public final void mo9188i(InterfaceC12436d interfaceC12436d) {
        m9389c1();
        super.mo9188i(interfaceC12436d);
    }

    /* JADX INFO: renamed from: i1 */
    public final void m9394i1(int i10, InterfaceC12772a interfaceC12772a, Runnable runnable) {
        C2342d2.m11736c(C2342d2.m11735b(m9391f1(i10), 28500L, TimeUnit.MILLISECONDS, m9388b1()), new C12434c1(this, i10, interfaceC12772a, runnable), m9264n());
    }

    public C1695g(String str, C12456i c12456i, Context context, InterfaceC12479p1 interfaceC12479p1, InterfaceC12458i1 interfaceC12458i1, ExecutorService executorService, AbstractC1689a.a aVar) {
        super(null, c12456i, context, null, null, null, aVar);
        this.f7465O = 0;
        this.f7464N = context;
    }

    public C1695g(String str, C12456i c12456i, Context context, InterfaceC12468m interfaceC12468m, InterfaceC12433c0 interfaceC12433c0, InterfaceC12458i1 interfaceC12458i1, ExecutorService executorService, AbstractC1689a.a aVar) {
        super(null, c12456i, context, interfaceC12468m, null, null, null, aVar);
        this.f7465O = 0;
        this.f7464N = context;
    }
}
