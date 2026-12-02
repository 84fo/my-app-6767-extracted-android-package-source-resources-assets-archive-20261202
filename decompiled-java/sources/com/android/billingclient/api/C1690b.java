package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.C1690b;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.play_billing.AbstractC2329c0;
import com.google.android.gms.internal.play_billing.AbstractC2450n0;
import com.google.android.gms.internal.play_billing.AbstractC2505s0;
import com.google.android.gms.internal.play_billing.C2306a;
import com.google.android.gms.internal.play_billing.C2342d2;
import com.google.android.gms.internal.play_billing.C2359e8;
import com.google.android.gms.internal.play_billing.C2392h8;
import com.google.android.gms.internal.play_billing.C2413j7;
import com.google.android.gms.internal.play_billing.C2435l7;
import com.google.android.gms.internal.play_billing.C2436l8;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.C2457n7;
import com.google.android.gms.internal.play_billing.C2459n9;
import com.google.android.gms.internal.play_billing.C2469o8;
import com.google.android.gms.internal.play_billing.C2479p7;
import com.google.android.gms.internal.play_billing.C2481p9;
import com.google.android.gms.internal.play_billing.C2490q7;
import com.google.android.gms.internal.play_billing.C2493r;
import com.google.android.gms.internal.play_billing.C2516t0;
import com.google.android.gms.internal.play_billing.C2525t9;
import com.google.android.gms.internal.play_billing.C2534u7;
import com.google.android.gms.internal.play_billing.C2580y9;
import com.google.android.gms.internal.play_billing.C2581z;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import com.google.android.gms.internal.play_billing.EnumC2589z7;
import com.google.android.gms.internal.play_billing.InterfaceC2361f;
import com.google.android.gms.internal.play_billing.InterfaceC2547v9;
import com.google.android.gms.internal.play_billing.InterfaceFutureC2397i2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import p500v7.C11994a;
import p524w7.C12428b;
import p524w7.C12440e;
import p524w7.C12451g2;
import p524w7.C12454h1;
import p524w7.C12456i;
import p524w7.C12462k;
import p524w7.C12467l1;
import p524w7.C12469m0;
import p524w7.C12470m1;
import p524w7.C12471n;
import p524w7.C12474o;
import p524w7.C12477p;
import p524w7.C12484r0;
import p524w7.C12489t;
import p524w7.C12503x1;
import p524w7.CallableC12460j0;
import p524w7.InterfaceC12432c;
import p524w7.InterfaceC12433c0;
import p524w7.InterfaceC12436d;
import p524w7.InterfaceC12444f;
import p524w7.InterfaceC12458i1;
import p524w7.InterfaceC12459j;
import p524w7.InterfaceC12465l;
import p524w7.InterfaceC12468m;
import p524w7.InterfaceC12479p1;
import p524w7.ServiceConnectionC12478p0;
import p524w7.ThreadFactoryC12457i0;

/* JADX INFO: renamed from: com.android.billingclient.api.b */
/* JADX INFO: loaded from: classes.dex */
public class C1690b extends AbstractC1689a {

    /* JADX INFO: renamed from: A */
    public boolean f7334A;

    /* JADX INFO: renamed from: B */
    public boolean f7335B;

    /* JADX INFO: renamed from: C */
    public boolean f7336C;

    /* JADX INFO: renamed from: D */
    public boolean f7337D;

    /* JADX INFO: renamed from: E */
    public boolean f7338E;

    /* JADX INFO: renamed from: F */
    public C12456i f7339F;

    /* JADX INFO: renamed from: G */
    public boolean f7340G;

    /* JADX INFO: renamed from: H */
    public boolean f7341H;

    /* JADX INFO: renamed from: I */
    public AbstractC2505s0 f7342I;

    /* JADX INFO: renamed from: J */
    public volatile InterfaceC12436d f7343J;

    /* JADX INFO: renamed from: K */
    public ExecutorService f7344K;

    /* JADX INFO: renamed from: L */
    public final Long f7345L;

    /* JADX INFO: renamed from: M */
    public final AbstractC2329c0 f7346M;

    /* JADX INFO: renamed from: a */
    public final Object f7347a;

    /* JADX INFO: renamed from: b */
    public volatile int f7348b;

    /* JADX INFO: renamed from: c */
    public final String f7349c;

    /* JADX INFO: renamed from: d */
    public final String f7350d;

    /* JADX INFO: renamed from: e */
    public final Handler f7351e;

    /* JADX INFO: renamed from: f */
    public volatile C12489t f7352f;

    /* JADX INFO: renamed from: g */
    public Context f7353g;

    /* JADX INFO: renamed from: h */
    public InterfaceC12458i1 f7354h;

    /* JADX INFO: renamed from: i */
    public volatile InterfaceC2361f f7355i;

    /* JADX INFO: renamed from: j */
    public volatile ServiceConnectionC12478p0 f7356j;

    /* JADX INFO: renamed from: k */
    public boolean f7357k;

    /* JADX INFO: renamed from: l */
    public boolean f7358l;

    /* JADX INFO: renamed from: m */
    public int f7359m;

    /* JADX INFO: renamed from: n */
    public boolean f7360n;

    /* JADX INFO: renamed from: o */
    public boolean f7361o;

    /* JADX INFO: renamed from: p */
    public boolean f7362p;

    /* JADX INFO: renamed from: q */
    public boolean f7363q;

    /* JADX INFO: renamed from: r */
    public boolean f7364r;

    /* JADX INFO: renamed from: s */
    public boolean f7365s;

    /* JADX INFO: renamed from: t */
    public boolean f7366t;

    /* JADX INFO: renamed from: u */
    public boolean f7367u;

    /* JADX INFO: renamed from: v */
    public boolean f7368v;

    /* JADX INFO: renamed from: w */
    public boolean f7369w;

    /* JADX INFO: renamed from: x */
    public boolean f7370x;

    /* JADX INFO: renamed from: y */
    public boolean f7371y;

    /* JADX INFO: renamed from: z */
    public boolean f7372z;

    public C1690b(String str, Context context, InterfaceC12458i1 interfaceC12458i1, ExecutorService executorService, AbstractC1689a.a aVar) {
        this.f7347a = new Object();
        this.f7348b = 0;
        this.f7351e = new Handler(Looper.getMainLooper());
        this.f7359m = 0;
        this.f7342I = AbstractC2505s0.m12086j();
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f7345L = lValueOf;
        this.f7346M = C2493r.m12073a();
        this.f7349c = C11994a.f44007a;
        String strM9193B = m9193B();
        this.f7350d = strM9193B;
        this.f7353g = context.getApplicationContext();
        C2359e8 c2359e8M11838L = C2392h8.m11838L();
        c2359e8M11838L.m11765G(C11994a.f44007a);
        if (strM9193B != null) {
            c2359e8M11838L.m11766H(strM9193B);
        }
        c2359e8M11838L.m11773x(this.f7353g.getPackageName());
        c2359e8M11838L.m11770t(lValueOf.longValue());
        c2359e8M11838L.m11764F(aVar.f7333j);
        c2359e8M11838L.m11767q(Build.VERSION.SDK_INT);
        c2359e8M11838L.m11772v(912213584L);
        m9228m0(c2359e8M11838L, context);
        try {
            c2359e8M11838L.m11768r(this.f7353g.getPackageManager().getPackageInfo(this.f7353g.getPackageName(), 0).versionCode);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Error getting app version code.", th2);
        }
        this.f7354h = new C12470m1(this.f7353g, (C2392h8) c2359e8M11838L.m12024k());
        this.f7353g.getPackageName();
        this.f7340G = aVar.f7333j;
    }

    @SuppressLint({"PrivateApi"})
    /* JADX INFO: renamed from: B */
    public static String m9193B() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: F0 */
    public static /* bridge */ /* synthetic */ C1692d m9198F0(Exception exc) {
        return exc instanceof DeadObjectException ? C1696h.f7487j : C1696h.f7485h;
    }

    /* JADX INFO: renamed from: M0 */
    public static /* synthetic */ Object m9211M0(C1690b c1690b, int i10, C2525t9 c2525t9) {
        c1690b.m9258g0(new C12469m0(c1690b, c2525t9), i10);
        return "reconnectIfNeeded";
    }

    /* JADX INFO: renamed from: N */
    public static /* bridge */ /* synthetic */ void m9212N(C1690b c1690b, int i10) {
        c1690b.f7359m = i10;
        c1690b.f7338E = i10 >= 28;
        c1690b.f7337D = i10 >= 27;
        c1690b.f7336C = i10 >= 26;
        c1690b.f7335B = i10 >= 24;
        c1690b.f7334A = i10 >= 23;
        c1690b.f7372z = i10 >= 22;
        c1690b.f7371y = i10 >= 21;
        c1690b.f7370x = i10 >= 20;
        c1690b.f7369w = i10 >= 19;
        c1690b.f7368v = i10 >= 18;
        c1690b.f7367u = i10 >= 17;
        c1690b.f7366t = i10 >= 16;
        c1690b.f7365s = i10 >= 15;
        c1690b.f7364r = i10 >= 14;
        c1690b.f7363q = i10 >= 12;
        c1690b.f7362p = i10 >= 9;
        c1690b.f7361o = i10 >= 8;
        c1690b.f7360n = i10 >= 6;
    }

    /* JADX INFO: renamed from: N0 */
    public static /* synthetic */ Object m9213N0(C1690b c1690b, InterfaceC12444f interfaceC12444f, C12440e c12440e) throws Throwable {
        if (c1690b.m9262j0(C12467l1.m48027b())) {
            c1690b.m9243C(c12440e, interfaceC12444f);
            return null;
        }
        EnumC2512s7 enumC2512s7 = EnumC2512s7.SERVICE_CONNECTION_NOT_READY;
        C1692d c1692d = C1696h.f7487j;
        c1690b.m9268q0(enumC2512s7, 4, c1692d);
        interfaceC12444f.mo36037a(c1692d, c12440e.m47985a());
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public static /* synthetic */ Object m9215O0(C1690b c1690b, InterfaceC12459j interfaceC12459j, C1694f c1694f) {
        if (!c1690b.m9262j0(C12467l1.m48027b())) {
            EnumC2512s7 enumC2512s7 = EnumC2512s7.SERVICE_CONNECTION_NOT_READY;
            C1692d c1692d = C1696h.f7487j;
            c1690b.m9268q0(enumC2512s7, 7, c1692d);
            interfaceC12459j.mo35874a(c1692d, new C12471n(AbstractC2450n0.m11978j(), AbstractC2450n0.m11978j()));
            return null;
        }
        if (c1690b.f7367u) {
            C12484r0 c12484r0M9242A0 = c1690b.m9242A0(c1694f);
            interfaceC12459j.mo35874a(C1696h.m9395a(c12484r0M9242A0.m48058a(), c12484r0M9242A0.m48059b()), new C12471n(c12484r0M9242A0.m48060c(), c12484r0M9242A0.m48061d()));
            return null;
        }
        C2439m0.m11944m("BillingClient", "Querying product details is not supported.");
        EnumC2512s7 enumC2512s8 = EnumC2512s7.PRODUCT_DETAILS_NOT_SUPPORTED;
        C1692d c1692d2 = C1696h.f7496s;
        c1690b.m9268q0(enumC2512s8, 7, c1692d2);
        interfaceC12459j.mo35874a(c1692d2, new C12471n(AbstractC2450n0.m11978j(), AbstractC2450n0.m11978j()));
        return null;
    }

    /* JADX INFO: renamed from: P */
    public static /* bridge */ /* synthetic */ void m9216P(C1690b c1690b, int i10) {
        if (i10 != 0) {
            c1690b.m9257f0(0);
            return;
        }
        synchronized (c1690b.f7347a) {
            try {
                if (c1690b.f7348b == 3) {
                    return;
                }
                c1690b.m9257f0(2);
                C12489t c12489t = c1690b.f7352f != null ? c1690b.f7352f : null;
                if (c12489t != null) {
                    c12489t.m48072h(c1690b.f7371y);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    public static /* synthetic */ Object m9217P0(C1690b c1690b, InterfaceC12432c interfaceC12432c, C12428b c12428b) {
        c1690b.m9277z(interfaceC12432c, c12428b);
        return null;
    }

    /* JADX INFO: renamed from: T */
    public static /* bridge */ /* synthetic */ boolean m9220T(C1690b c1690b) {
        boolean z10;
        synchronized (c1690b.f7347a) {
            z10 = true;
            if (c1690b.f7348b != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: l0 */
    public static final String m9226l0(int i10) {
        if (i10 == 0) {
            return "DISCONNECTED";
        }
        if (i10 != 1) {
            return i10 != 2 ? "CLOSED" : "CONNECTED";
        }
        return "CONNECTING";
    }

    /* JADX INFO: renamed from: m0 */
    public static final void m9228m0(C2359e8 c2359e8, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                c2359e8.m11763D((int) (memoryInfo.totalMem / 1048576));
                c2359e8.m11774y(Build.BRAND);
                c2359e8.m11762C(Build.MODEL);
                c2359e8.m11761B(Build.MANUFACTURER);
                c2359e8.m11775z(Build.FINGERPRINT);
            }
        } catch (RuntimeException e10) {
            C2439m0.m11945n("BillingClient", "Runtime error while populating device info.", e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public static Future m9229o(Callable callable, long j10, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: w7.d0
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    C2439m0.m11944m("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j10 * 0.95d));
            return futureSubmit;
        } catch (Exception e10) {
            C2439m0.m11945n("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m9230p(C1690b c1690b, InterfaceC12444f interfaceC12444f, C12440e c12440e) {
        EnumC2512s7 enumC2512s7 = EnumC2512s7.EXECUTE_ASYNC_TIMEOUT;
        C1692d c1692d = C1696h.f7488k;
        c1690b.m9268q0(enumC2512s7, 4, c1692d);
        interfaceC12444f.mo36037a(c1692d, c12440e.m47985a());
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m9231q(C1690b c1690b, InterfaceC12465l interfaceC12465l) {
        EnumC2512s7 enumC2512s7 = EnumC2512s7.EXECUTE_ASYNC_TIMEOUT;
        C1692d c1692d = C1696h.f7488k;
        c1690b.m9268q0(enumC2512s7, 9, c1692d);
        interfaceC12465l.mo35879a(c1692d, AbstractC2450n0.m11978j());
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m9232r(C1690b c1690b, InterfaceC12432c interfaceC12432c) {
        EnumC2512s7 enumC2512s7 = EnumC2512s7.EXECUTE_ASYNC_TIMEOUT;
        C1692d c1692d = C1696h.f7488k;
        c1690b.m9268q0(enumC2512s7, 3, c1692d);
        interfaceC12432c.mo36036a(c1692d);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m9233s(C1690b c1690b, InterfaceC12459j interfaceC12459j) {
        EnumC2512s7 enumC2512s7 = EnumC2512s7.EXECUTE_ASYNC_TIMEOUT;
        C1692d c1692d = C1696h.f7488k;
        c1690b.m9268q0(enumC2512s7, 7, c1692d);
        interfaceC12459j.mo35874a(c1692d, new C12471n(AbstractC2450n0.m11978j(), AbstractC2450n0.m11978j()));
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m9234t(C1690b c1690b, C1692d c1692d) {
        if (c1690b.f7352f.m48071e() != null) {
            c1690b.f7352f.m48071e().mo35831a(c1692d, null);
        } else {
            C2439m0.m11944m("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    /* JADX INFO: renamed from: A */
    public final String m9241A(C1694f c1694f) {
        if (TextUtils.isEmpty(null)) {
            return this.f7353g.getPackageName();
        }
        return null;
    }

    /* JADX INFO: renamed from: A0 */
    public final C12484r0 m9242A0(C1694f c1694f) {
        InterfaceC2361f interfaceC2361f;
        int i10;
        int i11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strM9359c = c1694f.m9359c();
        AbstractC2450n0 abstractC2450n0M9358b = c1694f.m9358b();
        int size = abstractC2450n0M9358b.size();
        int i12 = 0;
        while (i12 < size) {
            int i13 = i12 + 20;
            ArrayList arrayList3 = new ArrayList(abstractC2450n0M9358b.subList(i12, i13 > size ? size : i13));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i14 = 0; i14 < size2; i14++) {
                arrayList4.add(((C1694f.b) arrayList3.get(i14)).m9365c());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.f7349c;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.f7347a) {
                    interfaceC2361f = this.f7355i;
                }
                if (interfaceC2361f == null) {
                    return m9273v(C1696h.f7487j, EnumC2512s7.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                }
                boolean z10 = this.f7369w && this.f7339F.m47998b();
                m9241A(c1694f);
                m9241A(c1694f);
                m9241A(c1694f);
                m9241A(c1694f);
                Bundle bundleMo11727b2 = interfaceC2361f.mo11727b2(true != this.f7370x ? 17 : 20, this.f7353g.getPackageName(), strM9359c, bundle, C2439m0.m11938g(str, this.f7350d, arrayList3, null, null, C2306a.m11542a(z10, true, true, true, false, true), this.f7345L.longValue()));
                if (bundleMo11727b2 == null) {
                    return m9273v(C1696h.f7470B, EnumC2512s7.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!bundleMo11727b2.containsKey("DETAILS_LIST")) {
                    int iM11933b = C2439m0.m11933b(bundleMo11727b2, "BillingClient");
                    String strM11940i = C2439m0.m11940i(bundleMo11727b2, "BillingClient");
                    if (iM11933b == 0) {
                        return m9273v(C1696h.m9395a(6, strM11940i), EnumC2512s7.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                    return m9273v(C1696h.m9395a(iM11933b, strM11940i), EnumC2512s7.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + iM11933b, null);
                }
                ArrayList<String> stringArrayList = bundleMo11727b2.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return m9273v(C1696h.f7470B, EnumC2512s7.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i15 = 0; i15 < size3; i15++) {
                    try {
                        C1693e c1693e = new C1693e(stringArrayList.get(i15));
                        C2439m0.m11943l("BillingClient", "Got product details: ".concat(c1693e.toString()));
                        arrayList5.add(c1693e);
                    } catch (JSONException e10) {
                        return m9273v(C1696h.m9395a(6, "Error trying to decode SkuDetails."), EnumC2512s7.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e10);
                    }
                }
                ArrayList<String> stringArrayList2 = bundleMo11727b2.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 != null) {
                        int size4 = stringArrayList2.size();
                        int i16 = 0;
                        while (i16 < size4) {
                            String str2 = stringArrayList2.get(i16);
                            i16++;
                            C12477p c12477p = new C12477p(str2);
                            C2439m0.m11943l("BillingClient", "Got unfetchedProduct: ".concat(c12477p.toString()));
                            arrayList6.add(c12477p);
                        }
                    } else {
                        int size5 = arrayList3.size();
                        int i17 = 0;
                        while (i17 < size5) {
                            Object obj = arrayList3.get(i17);
                            int i18 = i17 + 1;
                            C1694f.b bVar = (C1694f.b) obj;
                            int size6 = arrayList5.size();
                            int i19 = 0;
                            while (true) {
                                if (i19 >= size6) {
                                    i10 = size5;
                                    i11 = i18;
                                    arrayList6.add(new C12477p(new JSONObject().put("productId", bVar.m9365c()).put(Payload.TYPE, bVar.m9366d()).put("statusCode", 0).toString()));
                                    break;
                                }
                                Object obj2 = arrayList5.get(i19);
                                i19++;
                                C1693e c1693e2 = (C1693e) obj2;
                                i10 = size5;
                                i11 = i18;
                                if (bVar.m9365c().equals(c1693e2.m9338d()) && bVar.m9366d().equals(c1693e2.m9339e())) {
                                    break;
                                }
                                size5 = i10;
                                i18 = i11;
                            }
                            size5 = i10;
                            i17 = i11;
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i12 = i13;
                } catch (JSONException e11) {
                    return m9273v(C1696h.m9395a(6, "Error trying to decode SkuDetails."), EnumC2512s7.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e11);
                }
            } catch (DeadObjectException e12) {
                return m9273v(C1696h.f7487j, EnumC2512s7.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e12);
            } catch (Exception e13) {
                return m9273v(C1696h.f7485h, EnumC2512s7.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e13);
            }
        }
        return new C12484r0(0, BuildConfig.FLAVOR, arrayList, arrayList2);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00b1 */
    /* JADX INFO: renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9243C(C12440e c12440e, InterfaceC12444f interfaceC12444f) throws Throwable {
        InterfaceC2361f interfaceC2361f;
        int iMo11731w;
        String strM11940i;
        String strM47985a = c12440e.m47985a();
        try {
            C2439m0.m11943l("BillingClient", "Consuming purchase with token: " + strM47985a);
            synchronized (this.f7347a) {
                try {
                    try {
                        interfaceC2361f = this.f7355i;
                    } catch (Throwable th2) {
                        th = th2;
                        while (true) {
                            throw th;
                        }
                    }
                } catch (DeadObjectException e10) {
                    e = e10;
                    m9246E(interfaceC12444f, strM47985a, C1696h.f7487j, EnumC2512s7.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                } catch (Exception e11) {
                    e = e11;
                    m9246E(interfaceC12444f, strM47985a, C1696h.f7485h, EnumC2512s7.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                }
            }
            if (interfaceC2361f == null) {
                try {
                    m9246E(interfaceC12444f, strM47985a, C1696h.f7487j, EnumC2512s7.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                    return;
                } catch (DeadObjectException e12) {
                    e = e12;
                    m9246E(interfaceC12444f, strM47985a, C1696h.f7487j, EnumC2512s7.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                } catch (Exception e13) {
                    e = e13;
                    m9246E(interfaceC12444f, strM47985a, C1696h.f7485h, EnumC2512s7.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                }
            }
            if (this.f7362p) {
                String packageName = this.f7353g.getPackageName();
                boolean z10 = this.f7362p;
                String str = this.f7350d;
                long jLongValue = this.f7345L.longValue();
                Bundle bundle = new Bundle();
                if (z10) {
                    C2439m0.m11934c(bundle, C11994a.f44007a, str, jLongValue);
                }
                Bundle bundleMo11725U0 = interfaceC2361f.mo11725U0(9, packageName, strM47985a, bundle);
                iMo11731w = bundleMo11725U0.getInt("RESPONSE_CODE");
                strM11940i = C2439m0.m11940i(bundleMo11725U0, "BillingClient");
            } else {
                iMo11731w = interfaceC2361f.mo11731w(3, this.f7353g.getPackageName(), strM47985a);
                strM11940i = BuildConfig.FLAVOR;
            }
            C1692d c1692dM9395a = C1696h.m9395a(iMo11731w, strM11940i);
            if (iMo11731w == 0) {
                C2439m0.m11943l("BillingClient", "Successfully consumed purchase.");
                interfaceC12444f.mo36037a(c1692dM9395a, strM47985a);
                return;
            }
            m9246E(interfaceC12444f, strM47985a, c1692dM9395a, EnumC2512s7.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "Error consuming purchase with token. Response code: " + iMo11731w, null);
        } catch (DeadObjectException e14) {
            e = e14;
        } catch (Exception e15) {
            e = e15;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m9244D(InterfaceC12432c interfaceC12432c, C1692d c1692d, EnumC2512s7 enumC2512s7, Exception exc) {
        C2439m0.m11945n("BillingClient", "Error in acknowledge purchase!", exc);
        m9270s0(enumC2512s7, 3, c1692d, C12454h1.m47993a(exc));
        interfaceC12432c.mo36036a(c1692d);
    }

    /* JADX INFO: renamed from: D0 */
    public final InterfaceC12458i1 m9245D0() {
        return this.f7354h;
    }

    /* JADX INFO: renamed from: E */
    public final void m9246E(InterfaceC12444f interfaceC12444f, String str, C1692d c1692d, EnumC2512s7 enumC2512s7, String str2, Exception exc) {
        C2439m0.m11945n("BillingClient", str2, exc);
        m9270s0(enumC2512s7, 4, c1692d, C12454h1.m47993a(exc));
        interfaceC12444f.mo36037a(c1692d, str);
    }

    /* JADX INFO: renamed from: G0 */
    public final C1692d m9247G0(final C1692d c1692d) {
        if (Thread.interrupted()) {
            return c1692d;
        }
        this.f7351e.post(new Runnable() { // from class: w7.a0
            @Override // java.lang.Runnable
            public final void run() {
                C1690b.m9234t(this.f45705a, c1692d);
            }
        });
        return c1692d;
    }

    /* JADX INFO: renamed from: R */
    public final void m9248R(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f7351e.post(runnable);
        }
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ Bundle m9249W(int i10, String str, String str2, C1691c c1691c, Bundle bundle) {
        InterfaceC2361f interfaceC2361f;
        try {
            synchronized (this.f7347a) {
                interfaceC2361f = this.f7355i;
            }
            return interfaceC2361f == null ? C2439m0.m11935d(C1696h.f7487j, EnumC2512s7.SERVICE_RESET_TO_NULL) : interfaceC2361f.mo11728m0(i10, this.f7353g.getPackageName(), str, str2, null, bundle);
        } catch (DeadObjectException e10) {
            return C2439m0.m11936e(C1696h.f7487j, EnumC2512s7.LAUNCH_BILLING_FLOW_EXCEPTION, C12454h1.m47993a(e10));
        } catch (Exception e11) {
            return C2439m0.m11936e(C1696h.f7485h, EnumC2512s7.LAUNCH_BILLING_FLOW_EXCEPTION, C12454h1.m47993a(e11));
        }
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Bundle m9250X(String str, String str2) {
        InterfaceC2361f interfaceC2361f;
        try {
            synchronized (this.f7347a) {
                interfaceC2361f = this.f7355i;
            }
            return interfaceC2361f == null ? C2439m0.m11935d(C1696h.f7487j, EnumC2512s7.SERVICE_RESET_TO_NULL) : interfaceC2361f.mo11729n1(3, this.f7353g.getPackageName(), str, str2, null);
        } catch (DeadObjectException e10) {
            return C2439m0.m11936e(C1696h.f7487j, EnumC2512s7.LAUNCH_BILLING_FLOW_EXCEPTION, C12454h1.m47993a(e10));
        } catch (Exception e11) {
            return C2439m0.m11936e(C1696h.f7485h, EnumC2512s7.LAUNCH_BILLING_FLOW_EXCEPTION, C12454h1.m47993a(e11));
        }
    }

    /* JADX INFO: renamed from: Y */
    public final Handler m9251Y() {
        return Looper.myLooper() == null ? this.f7351e : new Handler(Looper.myLooper());
    }

    @Override // com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: a */
    public void mo9181a(final C12428b c12428b, final InterfaceC12432c interfaceC12432c) {
        if (m9229o(new Callable() { // from class: w7.z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1690b.m9217P0(this.f45841a, interfaceC12432c, c12428b);
                return null;
            }
        }, 30000L, new Runnable() { // from class: w7.b0
            @Override // java.lang.Runnable
            public final void run() {
                C1690b.m9232r(this.f45710a, interfaceC12432c);
            }
        }, m9251Y(), m9264n()) == null) {
            C1692d c1692dM9275x = m9275x();
            m9268q0(EnumC2512s7.MISSING_RESULT_FROM_EXECUTE_ASYNC, 3, c1692dM9275x);
            interfaceC12432c.mo36036a(c1692dM9275x);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m9252a0(int i10) {
        try {
            int i11 = C12454h1.f45736a;
            m9255d0(C12454h1.m47995c(i10, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    @Override // com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: b */
    public void mo9182b(final C12440e c12440e, final InterfaceC12444f interfaceC12444f) {
        if (m9229o(new Callable() { // from class: w7.e0
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                C1690b.m9213N0(this.f45724a, interfaceC12444f, c12440e);
                return null;
            }
        }, 30000L, new Runnable() { // from class: w7.f0
            @Override // java.lang.Runnable
            public final void run() {
                C1690b.m9230p(this.f45728a, interfaceC12444f, c12440e);
            }
        }, m9251Y(), m9264n()) == null) {
            C1692d c1692dM9275x = m9275x();
            m9268q0(EnumC2512s7.MISSING_RESULT_FROM_EXECUTE_ASYNC, 4, c1692dM9275x);
            interfaceC12444f.mo36037a(c1692dM9275x, c12440e.m47985a());
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m9253b0(C2435l7 c2435l7) {
        try {
            this.f7354h.mo48012k(c2435l7, this.f7359m);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: c */
    public final C1692d mo9183c(String str) {
        if (!m9260i0(C12467l1.m48028c())) {
            C1692d c1692d = C1696h.f7487j;
            EnumC2512s7 enumC2512s7 = EnumC2512s7.SERVICE_CONNECTION_NOT_READY;
            if (c1692d.m9330c() != 0) {
                m9268q0(enumC2512s7, 5, c1692d);
                return c1692d;
            }
            m9252a0(5);
            return c1692d;
        }
        C1692d c1692d2 = C1696h.f7478a;
        switch (str.hashCode()) {
            case -422092961:
                if (str.equals("subscriptionsUpdate")) {
                    C1692d c1692d3 = this.f7358l ? C1696h.f7486i : C1696h.f7490m;
                    m9267p0(c1692d3, EnumC2512s7.SUBSCRIPTIONS_UPDATE_NOT_SUPPORTED, 3);
                    return c1692d3;
                }
                break;
            case 96321:
                if (str.equals("aaa")) {
                    C1692d c1692d4 = this.f7365s ? C1696h.f7486i : C1696h.f7492o;
                    m9267p0(c1692d4, EnumC2512s7.CROSS_APP_NOT_SUPPORTED, 6);
                    return c1692d4;
                }
                break;
            case 97314:
                if (str.equals("bbb")) {
                    C1692d c1692d5 = this.f7363q ? C1696h.f7486i : C1696h.f7497t;
                    m9267p0(c1692d5, EnumC2512s7.IN_APP_MESSAGE_NOT_SUPPORTED, 5);
                    return c1692d5;
                }
                break;
            case 98307:
                if (str.equals("ccc")) {
                    C1692d c1692d6 = this.f7366t ? C1696h.f7486i : C1696h.f7493p;
                    m9267p0(c1692d6, EnumC2512s7.MULTI_ITEM_NOT_SUPPORTED, 8);
                    return c1692d6;
                }
                break;
            case 99300:
                if (str.equals("ddd")) {
                    C1692d c1692d7 = this.f7364r ? C1696h.f7486i : C1696h.f7494q;
                    m9267p0(c1692d7, EnumC2512s7.OFFER_ID_TOKEN_NOT_SUPPORTED, 7);
                    return c1692d7;
                }
                break;
            case 100293:
                if (str.equals("eee")) {
                    C1692d c1692d8 = this.f7366t ? C1696h.f7486i : C1696h.f7493p;
                    m9267p0(c1692d8, EnumC2512s7.PBL_FOR_PAYMENTS_GATEWAY_BUYFLOW_NOT_SUPPORTED, 9);
                    return c1692d8;
                }
                break;
            case 101286:
                if (str.equals("fff")) {
                    C1692d c1692d9 = this.f7367u ? C1696h.f7486i : C1696h.f7496s;
                    m9267p0(c1692d9, EnumC2512s7.PRODUCT_DETAILS_NOT_SUPPORTED, 10);
                    return c1692d9;
                }
                break;
            case 102279:
                if (str.equals("ggg")) {
                    C1692d c1692d10 = this.f7368v ? C1696h.f7486i : C1696h.f7503z;
                    m9267p0(c1692d10, EnumC2512s7.GET_BILLING_CONFIG_NOT_SUPPORTED, 11);
                    return c1692d10;
                }
                break;
            case 103272:
                if (str.equals("hhh")) {
                    C1692d c1692d11 = this.f7368v ? C1696h.f7486i : C1696h.f7469A;
                    m9267p0(c1692d11, EnumC2512s7.QUERY_PRODUCT_DETAILS_WITH_SERIALIZED_DOCID_NOT_SUPPORTED, 12);
                    return c1692d11;
                }
                break;
            case 104265:
                if (str.equals("iii")) {
                    C1692d c1692d12 = this.f7370x ? C1696h.f7486i : C1696h.f7471C;
                    m9267p0(c1692d12, EnumC2512s7.QUERY_PRODUCT_DETAILS_WITH_DEVELOPER_SPECIFIED_ACCOUNT_NOT_SUPPORTED, 13);
                    return c1692d12;
                }
                break;
            case 105258:
                if (str.equals("jjj")) {
                    C1692d c1692d13 = this.f7371y ? C1696h.f7486i : C1696h.f7472D;
                    m9267p0(c1692d13, EnumC2512s7.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, 14);
                    return c1692d13;
                }
                break;
            case 106251:
                if (str.equals("kkk")) {
                    C1692d c1692d14 = this.f7335B ? C1696h.f7486i : C1696h.f7498u;
                    m9267p0(c1692d14, EnumC2512s7.EXTERNAL_OFFER_NOT_SUPPORTED, 18);
                    return c1692d14;
                }
                break;
            case 107244:
                if (str.equals("lll")) {
                    C1692d c1692d15 = this.f7334A ? C1696h.f7486i : C1696h.f7499v;
                    m9267p0(c1692d15, EnumC2512s7.MULTI_ITEM_WITH_SEASON_PASS_NOT_SUPPORTED, 19);
                    return c1692d15;
                }
                break;
            case 108237:
                if (str.equals("mmm")) {
                    C1692d c1692d16 = this.f7335B ? C1696h.f7486i : C1696h.f7500w;
                    m9267p0(c1692d16, EnumC2512s7.AUTO_PAY_NOT_SUPPORTED, 20);
                    return c1692d16;
                }
                break;
            case 109230:
                if (str.equals("nnn")) {
                    C1692d c1692d17 = this.f7336C ? C1696h.f7486i : C1696h.f7501x;
                    m9267p0(c1692d17, EnumC2512s7.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, 21);
                    return c1692d17;
                }
                break;
            case 110223:
                if (str.equals("ooo")) {
                    C1692d c1692d18 = this.f7338E ? C1696h.f7486i : C1696h.f7495r;
                    m9267p0(c1692d18, EnumC2512s7.GIFT_CODE_PURCHASE_NOT_SUPPORTED, 22);
                    return c1692d18;
                }
                break;
            case 207616302:
                if (str.equals("priceChangeConfirmation")) {
                    C1692d c1692d19 = this.f7361o ? C1696h.f7486i : C1696h.f7491n;
                    m9267p0(c1692d19, EnumC2512s7.PRICE_CHANGE_CONFIRMATION_NOT_SUPPORTED, 4);
                    return c1692d19;
                }
                break;
            case 1987365622:
                if (str.equals("subscriptions")) {
                    C1692d c1692d20 = this.f7357k ? C1696h.f7486i : C1696h.f7489l;
                    m9267p0(c1692d20, EnumC2512s7.SUBSCRIPTIONS_NOT_SUPPORTED, 2);
                    return c1692d20;
                }
                break;
        }
        C2439m0.m11944m("BillingClient", "Unsupported feature: ".concat(str));
        C1692d c1692d21 = C1696h.f7502y;
        m9267p0(c1692d21, EnumC2512s7.UNKNOWN_FEATURE, 1);
        return c1692d21;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m9254c0(C2435l7 c2435l7, long j10, boolean z10) {
        try {
            this.f7354h.mo48003b(c2435l7, this.f7359m, j10, z10);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    @Override // com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: d */
    public final boolean mo9184d() {
        if (this.f7340G) {
            return true;
        }
        return m9263k0();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m9255d0(C2479p7 c2479p7) {
        try {
            this.f7354h.mo48006e(c2479p7, this.f7359m);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.android.billingclient.api.b] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v0, types: [long] */
    /* JADX WARN: Type inference failed for: r6v1, types: [long] */
    @Override // com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: e */
    public C1692d mo9185e(Activity activity, C1691c c1691c) {
        boolean zM48050g;
        long j10;
        Future futureM9229o;
        ?? r10;
        ?? r11;
        ?? r12;
        EnumC2512s7 enumC2512s7M12103a;
        String string;
        Object obj;
        boolean z10;
        int i10;
        long jNextLong = new Random().nextLong();
        if (this.f7352f == null || this.f7352f.m48071e() == null) {
            EnumC2512s7 enumC2512s7 = EnumC2512s7.MISSING_LISTENER;
            C1692d c1692d = C1696h.f7473E;
            m9269r0(enumC2512s7, 2, c1692d, jNextLong);
            return c1692d;
        }
        c1691c.m9287a();
        if (!m9260i0(C12467l1.m48028c())) {
            EnumC2512s7 enumC2512s8 = EnumC2512s7.SERVICE_CONNECTION_NOT_READY;
            C1692d c1692d2 = C1696h.f7487j;
            m9269r0(enumC2512s8, 2, c1692d2, jNextLong);
            m9247G0(c1692d2);
            return c1692d2;
        }
        synchronized (this.f7347a) {
            try {
                zM48050g = this.f7356j != null ? this.f7356j.m48050g() : false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayListM9297l = c1691c.m9297l();
        List listM9298m = c1691c.m9298m();
        C12451g2 c12451g2 = (C12451g2) C2516t0.m12113a(arrayListM9297l, null);
        C1691c.b bVar = (C1691c.b) C2516t0.m12113a(listM9298m, null);
        if (c12451g2 != null) {
            throw null;
        }
        final String strM9338d = bVar.m9307c().m9338d();
        final String strM9339e = bVar.m9307c().m9339e();
        if (strM9339e.equals("subs") && !this.f7357k) {
            C2439m0.m11944m("BillingClient", "Current client doesn't support subscriptions.");
            EnumC2512s7 enumC2512s9 = EnumC2512s7.SUBSCRIPTIONS_NOT_SUPPORTED;
            C1692d c1692d3 = C1696h.f7489l;
            m9271t0(enumC2512s9, 2, c1692d3, jNextLong, zM48050g);
            m9247G0(c1692d3);
            return c1692d3;
        }
        if (c1691c.m9300w() && !this.f7360n) {
            C2439m0.m11944m("BillingClient", "Current client doesn't support extra params for buy intent.");
            EnumC2512s7 enumC2512s10 = EnumC2512s7.EXTRA_PARAMS_NOT_SUPPORTED;
            C1692d c1692d4 = C1696h.f7483f;
            m9271t0(enumC2512s10, 2, c1692d4, jNextLong, zM48050g);
            m9247G0(c1692d4);
            return c1692d4;
        }
        if (arrayListM9297l.size() > 1 && !this.f7366t) {
            C2439m0.m11944m("BillingClient", "Current client doesn't support multi-item purchases.");
            EnumC2512s7 enumC2512s11 = EnumC2512s7.MULTI_ITEM_NOT_SUPPORTED;
            C1692d c1692d5 = C1696h.f7493p;
            m9271t0(enumC2512s11, 2, c1692d5, jNextLong, zM48050g);
            m9247G0(c1692d5);
            return c1692d5;
        }
        if (!listM9298m.isEmpty() && !this.f7367u) {
            C2439m0.m11944m("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            EnumC2512s7 enumC2512s12 = EnumC2512s7.PRODUCT_DETAILS_NOT_SUPPORTED;
            C1692d c1692d6 = C1696h.f7496s;
            m9271t0(enumC2512s12, 2, c1692d6, jNextLong, zM48050g);
            m9247G0(c1692d6);
            return c1692d6;
        }
        Iterator it = listM9298m.iterator();
        while (it.hasNext()) {
            String strM9308d = ((C1691c.b) it.next()).m9308d();
            if (strM9308d != null && strM9308d.contains(":") && !this.f7338E) {
                C2439m0.m11944m("BillingClient", "Current Play Store version doesn't support gift code purchase.");
                EnumC2512s7 enumC2512s13 = EnumC2512s7.GIFT_CODE_PURCHASE_NOT_SUPPORTED;
                C1692d c1692d7 = C1696h.f7495r;
                m9271t0(enumC2512s13, 2, c1692d7, jNextLong, zM48050g);
                m9247G0(c1692d7);
                return c1692d7;
            }
        }
        C1692d c1692dM9291f = c1691c.m9291f();
        if (c1692dM9291f != C1696h.f7486i) {
            m9271t0(EnumC2512s7.INVALID_BILLING_FLOW_PARAMS, 2, c1692dM9291f, jNextLong, zM48050g);
            m9247G0(c1692dM9291f);
            return c1692dM9291f;
        }
        boolean z11 = zM48050g;
        if (this.f7360n) {
            long j11 = jNextLong;
            final Bundle bundleM11937f = C2439m0.m11937f(c1691c, this.f7362p, this.f7369w, this.f7339F.m47997a(), this.f7339F.m47998b(), this.f7341H, this.f7349c, this.f7350d, this.f7345L.longValue(), this.f7353g.getPackageName(), j11);
            if (arrayListM9297l.isEmpty()) {
                ArrayList<String> arrayList = new ArrayList<>(listM9298m.size() - 1);
                ArrayList<String> arrayList2 = new ArrayList<>(listM9298m.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>();
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<Integer> arrayList6 = new ArrayList<>();
                for (int i11 = 0; i11 < listM9298m.size(); i11++) {
                    C1691c.b bVar2 = (C1691c.b) listM9298m.get(i11);
                    C1693e c1693eM9307c = bVar2.m9307c();
                    if (!c1693eM9307c.m9342h().isEmpty()) {
                        arrayList3.add(c1693eM9307c.m9342h());
                    }
                    String strM9308d2 = bVar2.m9308d();
                    arrayList4.add(strM9308d2);
                    String strM9343i = c1693eM9307c.m9343i(strM9308d2);
                    if (!TextUtils.isEmpty(strM9343i)) {
                        arrayList5.add(strM9343i);
                    }
                    if (i11 > 0) {
                        arrayList.add(((C1691c.b) listM9298m.get(i11)).m9307c().m9338d());
                        arrayList2.add(((C1691c.b) listM9298m.get(i11)).m9307c().m9339e());
                    }
                }
                bundleM11937f.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                if (!arrayList6.isEmpty()) {
                    bundleM11937f.putIntegerArrayList("autoPayBalanceThresholdList", arrayList6);
                }
                if (!arrayList3.isEmpty()) {
                    bundleM11937f.putStringArrayList("skuDetailsTokens", arrayList3);
                }
                if (!arrayList5.isEmpty()) {
                    bundleM11937f.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                }
                if (!arrayList.isEmpty()) {
                    bundleM11937f.putStringArrayList("additionalSkus", arrayList);
                    bundleM11937f.putStringArrayList("additionalSkuTypes", arrayList2);
                }
            } else {
                ArrayList<String> arrayList7 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it2 = arrayListM9297l.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
                if (!arrayList7.isEmpty()) {
                    bundleM11937f.putStringArrayList("skuDetailsTokens", arrayList7);
                }
                if (arrayListM9297l.size() > 1) {
                    ArrayList<String> arrayList8 = new ArrayList<>(arrayListM9297l.size() - 1);
                    ArrayList<String> arrayList9 = new ArrayList<>(arrayListM9297l.size() - 1);
                    if (arrayListM9297l.size() > 1) {
                        throw null;
                    }
                    bundleM11937f.putStringArrayList("additionalSkus", arrayList8);
                    bundleM11937f.putStringArrayList("additionalSkuTypes", arrayList9);
                }
            }
            if (bundleM11937f.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f7364r) {
                EnumC2512s7 enumC2512s14 = EnumC2512s7.OFFER_ID_TOKEN_NOT_SUPPORTED;
                C1692d c1692d8 = C1696h.f7494q;
                m9271t0(enumC2512s14, 2, c1692d8, j11, z11);
                m9247G0(c1692d8);
                return c1692d8;
            }
            if (TextUtils.isEmpty(bVar.m9307c().m9341g())) {
                z10 = false;
            } else {
                bundleM11937f.putString("skuPackageName", bVar.m9307c().m9341g());
                z10 = true;
            }
            if (!TextUtils.isEmpty(null)) {
                bundleM11937f.putString("accountName", null);
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                C2439m0.m11944m("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundleM11937f.putString("proxyPackage", stringExtra);
                try {
                    bundleM11937f.putString("proxyPackageVersion", this.f7353g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundleM11937f.putString("proxyPackageVersion", "package not found");
                }
            }
            if (this.f7338E) {
                i10 = 28;
            } else if (this.f7367u && !listM9298m.isEmpty()) {
                i10 = 17;
            } else if (this.f7365s && z10) {
                i10 = 15;
            } else {
                i10 = this.f7362p ? 9 : 6;
            }
            final int i12 = i10;
            final C1691c c1691c2 = c1691c;
            futureM9229o = m9229o(new Callable() { // from class: w7.x
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f45827a.m9249W(i12, strM9338d, strM9339e, c1691c2, bundleM11937f);
                }
            }, 5000L, null, this.f7351e, m9264n());
            r10 = c1691c2;
            j10 = j11;
        } else {
            j10 = jNextLong;
            futureM9229o = m9229o(new Callable() { // from class: w7.y
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f45837a.m9250X(strM9338d, strM9339e);
                }
            }, 5000L, null, this.f7351e, m9264n());
            r10 = jNextLong;
        }
        try {
            if (futureM9229o == null) {
                try {
                    EnumC2512s7 enumC2512s15 = EnumC2512s7.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                    C1692d c1692d9 = C1696h.f7480c;
                    m9271t0(enumC2512s15, 2, c1692d9, j10, z11);
                    m9247G0(c1692d9);
                    return c1692d9;
                } catch (CancellationException e10) {
                    e = e10;
                    r12 = j10;
                    C2439m0.m11945n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    EnumC2512s7 enumC2512s16 = EnumC2512s7.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C1692d c1692d10 = C1696h.f7488k;
                    m9272u0(enumC2512s16, 2, c1692d10, C12454h1.m47993a(e), r12, z11);
                    m9247G0(c1692d10);
                    return c1692d10;
                } catch (TimeoutException e11) {
                    e = e11;
                    r12 = j10;
                    C2439m0.m11945n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    EnumC2512s7 enumC2512s17 = EnumC2512s7.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C1692d c1692d11 = C1696h.f7488k;
                    m9272u0(enumC2512s17, 2, c1692d11, C12454h1.m47993a(e), r12, z11);
                    m9247G0(c1692d11);
                    return c1692d11;
                } catch (Exception e12) {
                    e = e12;
                    r11 = j10;
                    C2439m0.m11945n("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    EnumC2512s7 enumC2512s18 = EnumC2512s7.LAUNCH_BILLING_FLOW_EXCEPTION;
                    C1692d c1692d12 = C1696h.f7487j;
                    m9272u0(enumC2512s18, 2, c1692d12, C12454h1.m47993a(e), r11, z11);
                    m9247G0(c1692d12);
                    return c1692d12;
                }
            }
            long j12 = j10;
            Bundle bundle = (Bundle) futureM9229o.get(5000L, TimeUnit.MILLISECONDS);
            int iM11933b = C2439m0.m11933b(bundle, "BillingClient");
            String strM11940i = C2439m0.m11940i(bundle, "BillingClient");
            if (iM11933b == 0) {
                Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                intent2.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                intent2.putExtra("billingClientTransactionId", j12);
                intent2.putExtra("wasServiceAutoReconnected", z11);
                activity.startActivity(intent2);
                return C1696h.f7486i;
            }
            C2439m0.m11944m("BillingClient", "Unable to buy item, Error response code: " + iM11933b);
            C1692d c1692dM9395a = C1696h.m9395a(iM11933b, strM11940i);
            try {
                if (bundle == null || (obj = bundle.get("LOG_REASON")) == null) {
                    enumC2512s7M12103a = EnumC2512s7.REASON_UNSPECIFIED;
                } else if (obj instanceof Integer) {
                    enumC2512s7M12103a = EnumC2512s7.m12103a(((Integer) obj).intValue());
                } else {
                    C2439m0.m11944m("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                    enumC2512s7M12103a = EnumC2512s7.REASON_UNSPECIFIED;
                }
            } catch (Throwable th3) {
                C2439m0.m11944m("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th3.getMessage())));
                enumC2512s7M12103a = EnumC2512s7.REASON_UNSPECIFIED;
            }
            if (enumC2512s7M12103a == EnumC2512s7.REASON_UNSPECIFIED) {
                enumC2512s7M12103a = EnumC2512s7.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            }
            EnumC2512s7 enumC2512s19 = enumC2512s7M12103a;
            if (bundle == null) {
                string = null;
            } else {
                try {
                    string = bundle.getString("ADDITIONAL_LOG_DETAILS");
                } catch (Throwable th4) {
                    C2439m0.m11944m("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th4.getMessage())));
                    string = null;
                }
            }
            try {
                m9272u0(enumC2512s19, 2, c1692dM9395a, string, j12, z11);
                m9247G0(c1692dM9395a);
                return c1692dM9395a;
            } catch (CancellationException e13) {
                e = e13;
                r12 = j12;
                z11 = z11;
                C2439m0.m11945n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                EnumC2512s7 enumC2512s110 = EnumC2512s7.LAUNCH_BILLING_FLOW_TIMEOUT;
                C1692d c1692d13 = C1696h.f7488k;
                m9272u0(enumC2512s110, 2, c1692d13, C12454h1.m47993a(e), r12, z11);
                m9247G0(c1692d13);
                return c1692d13;
            } catch (TimeoutException e14) {
                e = e14;
                r12 = j12;
                z11 = z11;
                C2439m0.m11945n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                EnumC2512s7 enumC2512s111 = EnumC2512s7.LAUNCH_BILLING_FLOW_TIMEOUT;
                C1692d c1692d14 = C1696h.f7488k;
                m9272u0(enumC2512s111, 2, c1692d14, C12454h1.m47993a(e), r12, z11);
                m9247G0(c1692d14);
                return c1692d14;
            } catch (Exception e15) {
                e = e15;
                r11 = j12;
                z11 = z11;
                C2439m0.m11945n("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                EnumC2512s7 enumC2512s112 = EnumC2512s7.LAUNCH_BILLING_FLOW_EXCEPTION;
                C1692d c1692d15 = C1696h.f7487j;
                m9272u0(enumC2512s112, 2, c1692d15, C12454h1.m47993a(e), r11, z11);
                m9247G0(c1692d15);
                return c1692d15;
            }
        } catch (CancellationException e16) {
            e = e16;
            r12 = r10;
        } catch (TimeoutException e17) {
            e = e17;
            r12 = r10;
        } catch (Exception e18) {
            e = e18;
            r11 = r10;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m9256e0(EnumC2512s7 enumC2512s7, C1692d c1692d, int i10) {
        try {
            int i11 = C12454h1.f45736a;
            C2413j7 c2413j7 = (C2413j7) C12454h1.m47994b(enumC2512s7, 6, c1692d, null, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED).m12136s();
            C2459n9 c2459n9M12051B = C2481p9.m12051B();
            c2459n9M12051B.m12004q(i10 > 0);
            c2459n9M12051B.m12005r(i10);
            c2413j7.m11893u(c2459n9M12051B);
            m9253b0((C2435l7) c2413j7.m12024k());
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m9257f0(int i10) {
        synchronized (this.f7347a) {
            try {
                if (this.f7348b == 3) {
                    return;
                }
                C2439m0.m11943l("BillingClient", "Setting clientState from " + m9226l0(this.f7348b) + " to " + m9226l0(i10));
                this.f7348b = i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: g */
    public void mo9186g(final C1694f c1694f, final InterfaceC12459j interfaceC12459j) {
        if (m9229o(new Callable() { // from class: w7.g0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1690b.m9215O0(this.f45731a, interfaceC12459j, c1694f);
                return null;
            }
        }, 30000L, new Runnable() { // from class: w7.h0
            @Override // java.lang.Runnable
            public final void run() {
                C1690b.m9233s(this.f45734a, interfaceC12459j);
            }
        }, m9251Y(), m9264n()) == null) {
            C1692d c1692dM9275x = m9275x();
            m9268q0(EnumC2512s7.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, c1692dM9275x);
            interfaceC12459j.mo35874a(c1692dM9275x, new C12471n(AbstractC2450n0.m11978j(), AbstractC2450n0.m11978j()));
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m9258g0(InterfaceC12436d interfaceC12436d, int i10) {
        EnumC2512s7 enumC2512s7;
        C1692d c1692dM9274w;
        C1692d c1692d;
        synchronized (this.f7347a) {
            try {
                if (m9263k0()) {
                    c1692dM9274w = m9274w(i10);
                } else {
                    if (this.f7348b == 1) {
                        C2439m0.m11944m("BillingClient", "Client is already in the process of connecting to billing service.");
                        EnumC2512s7 enumC2512s8 = EnumC2512s7.BILLING_CLIENT_CONNECTING;
                        c1692d = C1696h.f7481d;
                        m9256e0(enumC2512s8, c1692d, i10);
                    } else if (this.f7348b == 3) {
                        C2439m0.m11944m("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        EnumC2512s7 enumC2512s9 = EnumC2512s7.BILLING_CLIENT_CLOSED;
                        c1692d = C1696h.f7487j;
                        m9256e0(enumC2512s9, c1692d, i10);
                    } else {
                        m9257f0(1);
                        if (i10 == 0) {
                            this.f7343J = interfaceC12436d;
                            i10 = 0;
                        }
                        m9259h0();
                        C2439m0.m11943l("BillingClient", "Starting in-app billing setup.");
                        this.f7356j = new ServiceConnectionC12478p0(this, interfaceC12436d, i10, null);
                        this.f7356j.m48049f();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f7353g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            enumC2512s7 = EnumC2512s7.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    enumC2512s7 = EnumC2512s7.INVALID_PHONESKY_PACKAGE;
                                    C2439m0.m11944m("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f7349c);
                                    synchronized (this.f7347a) {
                                        try {
                                            if (this.f7348b == 2) {
                                                c1692dM9274w = m9274w(i10);
                                            } else if (this.f7348b != 1) {
                                                C2439m0.m11944m("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                EnumC2512s7 enumC2512s10 = EnumC2512s7.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                c1692d = C1696h.f7487j;
                                                m9256e0(enumC2512s10, c1692d, i10);
                                            } else {
                                                ServiceConnectionC12478p0 serviceConnectionC12478p0 = this.f7356j;
                                                if ((i10 <= 0 || Build.VERSION.SDK_INT < 29) ? this.f7353g.bindService(intent2, serviceConnectionC12478p0, 1) : this.f7353g.bindService(intent2, 1, m9264n(), serviceConnectionC12478p0)) {
                                                    C2439m0.m11943l("BillingClient", "Service was bonded successfully.");
                                                    c1692dM9274w = null;
                                                } else {
                                                    enumC2512s7 = EnumC2512s7.BILLING_SERVICE_BLOCKED;
                                                    C2439m0.m11944m("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            } else {
                                enumC2512s7 = EnumC2512s7.INVALID_PHONESKY_PACKAGE;
                                C2439m0.m11944m("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        m9257f0(0);
                        C2439m0.m11943l("BillingClient", "Billing service unavailable on device.");
                        C1692d c1692d2 = C1696h.f7479b;
                        m9256e0(enumC2512s7, c1692d2, i10);
                        c1692dM9274w = c1692d2;
                    }
                    c1692dM9274w = c1692d;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (c1692dM9274w != null) {
            interfaceC12436d.mo35829a(c1692dM9274w);
        }
    }

    @Override // com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: h */
    public final void mo9187h(C12474o c12474o, final InterfaceC12465l interfaceC12465l) {
        if (m9229o(new CallableC12460j0(this, interfaceC12465l, c12474o.m48038c(), c12474o.m48037a()), 30000L, new Runnable() { // from class: w7.w
            @Override // java.lang.Runnable
            public final void run() {
                C1690b.m9231q(this.f45821a, interfaceC12465l);
            }
        }, m9251Y(), m9264n()) == null) {
            C1692d c1692dM9275x = m9275x();
            m9268q0(EnumC2512s7.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, c1692dM9275x);
            interfaceC12465l.mo35879a(c1692dM9275x, AbstractC2450n0.m11978j());
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m9259h0() {
        synchronized (this.f7347a) {
            if (this.f7356j != null) {
                try {
                    this.f7353g.unbindService(this.f7356j);
                    this.f7355i = null;
                    this.f7356j = null;
                } catch (Throwable th2) {
                    try {
                        C2439m0.m11945n("BillingClient", "There was an exception while unbinding service!", th2);
                        this.f7355i = null;
                        this.f7356j = null;
                    } catch (Throwable th3) {
                        this.f7355i = null;
                        this.f7356j = null;
                        throw th3;
                    }
                }
            }
        }
    }

    @Override // com.android.billingclient.api.AbstractC1689a
    /* JADX INFO: renamed from: i */
    public void mo9188i(InterfaceC12436d interfaceC12436d) {
        m9258g0(interfaceC12436d, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i0 */
    public final boolean m9260i0(long j10) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                j10 = 0;
            }
            C1692d c1692d = (C1692d) m9276y(1).get(j10, TimeUnit.MILLISECONDS);
            if (c1692d.m9330c() == 0) {
                C2439m0.m11943l("BillingClient", "Reconnection succeeded with result: " + c1692d.m9330c());
            } else {
                C2439m0.m11944m("BillingClient", "Reconnection failed with result: " + c1692d.m9330c());
            }
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            C2439m0.m11945n("BillingClient", "Error during reconnection attempt: ", e10);
        }
        return m9263k0();
    }

    /* JADX INFO: renamed from: j */
    public final void m9261j(Context context, InterfaceC12468m interfaceC12468m, C12456i c12456i, InterfaceC12433c0 interfaceC12433c0, String str, InterfaceC12458i1 interfaceC12458i1, AbstractC1689a.a aVar) {
        this.f7353g = context.getApplicationContext();
        C2359e8 c2359e8M11838L = C2392h8.m11838L();
        c2359e8M11838L.m11765G(str);
        String str2 = this.f7350d;
        if (str2 != null) {
            c2359e8M11838L.m11766H(str2);
        }
        c2359e8M11838L.m11773x(this.f7353g.getPackageName());
        c2359e8M11838L.m11770t(this.f7345L.longValue());
        c2359e8M11838L.m11764F(aVar.f7333j);
        c2359e8M11838L.m11767q(Build.VERSION.SDK_INT);
        c2359e8M11838L.m11772v(912213584L);
        m9228m0(c2359e8M11838L, context);
        try {
            c2359e8M11838L.m11768r(this.f7353g.getPackageManager().getPackageInfo(this.f7353g.getPackageName(), 0).versionCode);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Error getting app version code.", th2);
        }
        if (interfaceC12458i1 != null) {
            this.f7354h = interfaceC12458i1;
        } else {
            this.f7354h = new C12470m1(this.f7353g, (C2392h8) c2359e8M11838L.m12024k());
        }
        if (interfaceC12468m == null) {
            C2439m0.m11944m("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f7352f = new C12489t(this.f7353g, interfaceC12468m, null, interfaceC12433c0, null, null, this.f7354h);
        this.f7339F = c12456i;
        this.f7341H = interfaceC12433c0 != null;
        this.f7353g.getPackageName();
        this.f7340G = aVar.f7333j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j0 */
    public final boolean m9262j0(long j10) {
        C2581z c2581zM12228b = C2581z.m12228b(this.f7346M);
        int iM48026a = C12467l1.m48026a();
        long jM12230a = j10;
        for (int i10 = 1; i10 <= iM48026a; i10++) {
            try {
                long jMax = Math.max(0L, jM12230a);
                if (jMax <= 0) {
                    C2439m0.m11944m("BillingClient", "No time remaining for reconnection attempt.");
                    return m9263k0();
                }
                C1692d c1692d = (C1692d) m9276y(i10).get(jMax, TimeUnit.MILLISECONDS);
                if (c1692d.m9330c() == 0) {
                    C2439m0.m11943l("BillingClient", "Reconnection succeeded with result: " + c1692d.m9330c());
                    return m9263k0();
                }
                C2439m0.m11944m("BillingClient", "Reconnection failed with result: " + c1692d.m9330c());
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jM12230a = j10 - c2581zM12228b.m12230a(timeUnit);
                long jPow = ((long) Math.pow(2.0d, i10 - 1)) * 1000;
                if (jM12230a < jPow) {
                    C2439m0.m11944m("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return m9263k0();
                }
                if (i10 < iM48026a && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jM12230a = j10 - c2581zM12228b.m12230a(timeUnit);
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        C2439m0.m11945n("BillingClient", "Error sleeping during reconnection attempt: ", e10);
                    }
                }
            } catch (Exception e11) {
                if (e11 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                C2439m0.m11945n("BillingClient", "Error during reconnection attempt: ", e11);
            }
        }
        C2439m0.m11944m("BillingClient", "Max retries reached.");
        return m9263k0();
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m9263k0() {
        boolean z10;
        synchronized (this.f7347a) {
            try {
                z10 = false;
                if (this.f7348b == 2 && this.f7355i != null && this.f7356j != null) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public final synchronized ExecutorService m9264n() {
        try {
            if (this.f7344K == null) {
                this.f7344K = Executors.newFixedThreadPool(C2439m0.f9322a, new ThreadFactoryC12457i0(this));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f7344K;
    }

    /* JADX INFO: renamed from: n0 */
    public final C12503x1 m9265n0(int i10, C1692d c1692d, EnumC2512s7 enumC2512s7, String str, Exception exc) {
        m9270s0(enumC2512s7, 9, c1692d, C12454h1.m47993a(exc));
        C2439m0.m11945n("BillingClient", str, exc);
        return new C12503x1(c1692d, null);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fc  */
    /* JADX INFO: renamed from: o0 */
    public final C12503x1 m9266o0(String str, boolean z10, int i10) {
        InterfaceC2361f interfaceC2361f;
        int i11;
        int i12;
        Bundle bundleMo11732z0;
        C1692d c1692dM9331a;
        EnumC2512s7 enumC2512s7;
        ArrayList<String> stringArrayList;
        ArrayList<String> stringArrayList2;
        ArrayList<String> stringArrayList3;
        int i13;
        boolean z11;
        C12462k c12462k;
        C2439m0.m11943l("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z12 = this.f7362p;
        boolean z13 = this.f7369w;
        boolean zM47997a = this.f7339F.m47997a();
        boolean zM47998b = this.f7339F.m47998b();
        long jLongValue = this.f7345L.longValue();
        Bundle bundle = new Bundle();
        C2439m0.m11934c(bundle, C11994a.f44007a, this.f7350d, jLongValue);
        if (z12 && zM47997a) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z13 && zM47998b) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        if (z10) {
            bundle.putBoolean("includeSuspendedSubscriptions", true);
        }
        String string = null;
        do {
            try {
                synchronized (this.f7347a) {
                    interfaceC2361f = this.f7355i;
                }
                if (interfaceC2361f == null) {
                    return m9265n0(9, C1696h.f7487j, EnumC2512s7.SERVICE_RESET_TO_NULL, "Service has been reset to null", null);
                }
                if (z10 && !this.f7336C) {
                    return m9265n0(9, C1696h.f7501x, EnumC2512s7.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, "Include suspended subscriptions is not supported", null);
                }
                if (this.f7362p) {
                    if (this.f7336C) {
                        i12 = 26;
                    } else if (this.f7335B) {
                        i12 = 24;
                    } else {
                        if (this.f7369w) {
                            i12 = 19;
                        } else {
                            i11 = 9;
                        }
                        bundleMo11732z0 = interfaceC2361f.mo11732z0(i11, this.f7353g.getPackageName(), str, string, bundle);
                    }
                    i11 = i12;
                    bundleMo11732z0 = interfaceC2361f.mo11732z0(i11, this.f7353g.getPackageName(), str, string, bundle);
                } else {
                    bundleMo11732z0 = interfaceC2361f.mo11724U(3, this.f7353g.getPackageName(), str, string);
                }
                C1692d c1692d = C1696h.f7485h;
                if (bundleMo11732z0 == null) {
                    C2439m0.m11944m("BillingClient", String.format("%s got null owned items list", "getPurchase()"));
                    enumC2512s7 = EnumC2512s7.NULL_OWNED_ITEMS_LIST;
                } else {
                    int iM11933b = C2439m0.m11933b(bundleMo11732z0, "BillingClient");
                    String strM11940i = C2439m0.m11940i(bundleMo11732z0, "BillingClient");
                    C1692d.a aVarM9324d = C1692d.m9324d();
                    aVarM9324d.m9334d(iM11933b);
                    aVarM9324d.m9332b(strM11940i);
                    c1692dM9331a = aVarM9324d.m9331a();
                    if (iM11933b != 0) {
                        C2439m0.m11944m("BillingClient", String.format("%s failed. Response code: %s", "getPurchase()", Integer.valueOf(iM11933b)));
                        enumC2512s7 = EnumC2512s7.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                    } else if (bundleMo11732z0.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleMo11732z0.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleMo11732z0.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList4 = bundleMo11732z0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList5 = bundleMo11732z0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList6 = bundleMo11732z0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList4 == null) {
                            C2439m0.m11944m("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", "getPurchase()"));
                            enumC2512s7 = EnumC2512s7.NULL_SKUS_LIST;
                        } else if (stringArrayList5 == null) {
                            C2439m0.m11944m("BillingClient", String.format("Bundle returned from %s contains null purchases list.", "getPurchase()"));
                            enumC2512s7 = EnumC2512s7.NULL_PURCHASES_LIST;
                        } else if (stringArrayList6 == null) {
                            C2439m0.m11944m("BillingClient", String.format("Bundle returned from %s contains null signatures list.", "getPurchase()"));
                            enumC2512s7 = EnumC2512s7.NULL_SIGNATURES_LIST;
                        } else {
                            c1692dM9331a = C1696h.f7486i;
                            enumC2512s7 = EnumC2512s7.REASON_UNSPECIFIED;
                        }
                    } else {
                        C2439m0.m11944m("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", "getPurchase()"));
                        enumC2512s7 = EnumC2512s7.MISSING_REQUIRED_PURCHASE_KEY;
                    }
                    if (c1692dM9331a != C1696h.f7486i) {
                        return m9265n0(9, c1692dM9331a, enumC2512s7, "Purchase bundle invalid", null);
                    }
                    stringArrayList = bundleMo11732z0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    stringArrayList2 = bundleMo11732z0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    stringArrayList3 = bundleMo11732z0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    z11 = false;
                    for (i13 = 0; i13 < stringArrayList2.size(); i13++) {
                        String str2 = stringArrayList2.get(i13);
                        String str3 = stringArrayList3.get(i13);
                        C2439m0.m11943l("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i13))));
                        try {
                            c12462k = new C12462k(str2, str3);
                            this.f7342I.isEmpty();
                            if (TextUtils.isEmpty(c12462k.m48022g())) {
                                C2439m0.m11944m("BillingClient", "BUG: empty/null token!");
                                z11 = true;
                            }
                            arrayList.add(c12462k);
                        } catch (JSONException e10) {
                            return m9265n0(9, C1696h.f7485h, EnumC2512s7.ERROR_DECODING_PURCHASE_DATA, "Got an exception trying to decode the purchase!", e10);
                        }
                    }
                    if (z11) {
                        m9268q0(EnumC2512s7.EMPTY_PURCHASE_TOKEN, 9, c1692d);
                    }
                    string = bundleMo11732z0.getString("INAPP_CONTINUATION_TOKEN");
                    C2439m0.m11943l("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                }
                c1692dM9331a = c1692d;
                if (c1692dM9331a != C1696h.f7486i) {
                    return m9265n0(9, c1692dM9331a, enumC2512s7, "Purchase bundle invalid", null);
                }
                stringArrayList = bundleMo11732z0.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                stringArrayList2 = bundleMo11732z0.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                stringArrayList3 = bundleMo11732z0.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                z11 = false;
                while (i13 < stringArrayList2.size()) {
                    String str4 = stringArrayList2.get(i13);
                    String str5 = stringArrayList3.get(i13);
                    C2439m0.m11943l("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i13))));
                    c12462k = new C12462k(str4, str5);
                    this.f7342I.isEmpty();
                    if (TextUtils.isEmpty(c12462k.m48022g())) {
                        C2439m0.m11944m("BillingClient", "BUG: empty/null token!");
                        z11 = true;
                    }
                    arrayList.add(c12462k);
                }
                if (z11) {
                    m9268q0(EnumC2512s7.EMPTY_PURCHASE_TOKEN, 9, c1692d);
                }
                string = bundleMo11732z0.getString("INAPP_CONTINUATION_TOKEN");
                C2439m0.m11943l("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
            } catch (DeadObjectException e11) {
                return m9265n0(9, C1696h.f7487j, EnumC2512s7.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e11);
            } catch (Exception e12) {
                return m9265n0(9, C1696h.f7485h, EnumC2512s7.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e12);
            }
        } while (!TextUtils.isEmpty(string));
        return new C12503x1(C1696h.f7486i, arrayList);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m9267p0(C1692d c1692d, EnumC2512s7 enumC2512s7, int i10) {
        C2479p7 c2479p7 = null;
        C2435l7 c2435l7 = null;
        if (c1692d.m9330c() == 0) {
            int i11 = C12454h1.f45736a;
            try {
                C2457n7 c2457n7M12043C = C2479p7.m12043C();
                c2457n7M12043C.m12003u(5);
                C2436l8 c2436l8M12014B = C2469o8.m12014B();
                c2436l8M12014B.m11931q(i10);
                c2457n7M12043C.m12000r((C2469o8) c2436l8M12014B.m12024k());
                c2479p7 = (C2479p7) c2457n7M12043C.m12024k();
            } catch (Exception e10) {
                C2439m0.m11945n("BillingLogger", "Unable to create logging payload", e10);
            }
            m9255d0(c2479p7);
            return;
        }
        int i12 = C12454h1.f45736a;
        try {
            C2413j7 c2413j7M11924E = C2435l7.m11924E();
            C2490q7 c2490q7M12169C = C2534u7.m12169C();
            c2490q7M12169C.m12072v(c1692d.m9330c());
            c2490q7M12169C.m12068r(c1692d.m9328a());
            c2490q7M12169C.m12071u(enumC2512s7);
            c2413j7M11924E.m11890r(c2490q7M12169C);
            c2413j7M11924E.m11894v(5);
            C2436l8 c2436l8M12014B2 = C2469o8.m12014B();
            c2436l8M12014B2.m11931q(i10);
            c2413j7M11924E.m11891s((C2469o8) c2436l8M12014B2.m12024k());
            c2435l7 = (C2435l7) c2413j7M11924E.m12024k();
        } catch (Exception e11) {
            C2439m0.m11945n("BillingLogger", "Unable to create logging payload", e11);
        }
        m9253b0(c2435l7);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m9268q0(EnumC2512s7 enumC2512s7, int i10, C1692d c1692d) {
        try {
            int i11 = C12454h1.f45736a;
            m9253b0(C12454h1.m47994b(enumC2512s7, i10, c1692d, null, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m9269r0(EnumC2512s7 enumC2512s7, int i10, C1692d c1692d, long j10) {
        try {
            int i11 = C12454h1.f45736a;
            try {
                this.f7354h.mo48015n(C12454h1.m47994b(enumC2512s7, 2, c1692d, null, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED), this.f7359m, j10);
            } catch (Throwable th2) {
                C2439m0.m11945n("BillingClient", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th3);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m9270s0(EnumC2512s7 enumC2512s7, int i10, C1692d c1692d, String str) {
        try {
            int i11 = C12454h1.f45736a;
            m9253b0(C12454h1.m47994b(enumC2512s7, i10, c1692d, str, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m9271t0(EnumC2512s7 enumC2512s7, int i10, C1692d c1692d, long j10, boolean z10) {
        try {
            int i11 = C12454h1.f45736a;
            m9254c0(C12454h1.m47994b(enumC2512s7, 2, c1692d, null, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED), j10, z10);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m9272u0(EnumC2512s7 enumC2512s7, int i10, C1692d c1692d, String str, long j10, boolean z10) {
        try {
            int i11 = C12454h1.f45736a;
            m9254c0(C12454h1.m47994b(enumC2512s7, 2, c1692d, str, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED), j10, z10);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: v */
    public final C12484r0 m9273v(C1692d c1692d, EnumC2512s7 enumC2512s7, String str, Exception exc) {
        C2439m0.m11945n("BillingClient", str, exc);
        m9270s0(enumC2512s7, 7, c1692d, C12454h1.m47993a(exc));
        return new C12484r0(c1692d.m9330c(), c1692d.m9328a(), new ArrayList(), new ArrayList());
    }

    /* JADX INFO: renamed from: w */
    public final C1692d m9274w(int i10) {
        C2439m0.m11943l("BillingClient", "Service connection is valid. No need to re-initialize.");
        C2457n7 c2457n7M12043C = C2479p7.m12043C();
        c2457n7M12043C.m12003u(6);
        C2459n9 c2459n9M12051B = C2481p9.m12051B();
        c2459n9M12051B.m12008u(true);
        c2459n9M12051B.m12004q(i10 > 0);
        c2459n9M12051B.m12005r(i10);
        c2457n7M12043C.m12002t(c2459n9M12051B);
        m9255d0((C2479p7) c2457n7M12043C.m12024k());
        return C1696h.f7486i;
    }

    /* JADX INFO: renamed from: x */
    public final C1692d m9275x() {
        int[] iArr = {0, 3};
        synchronized (this.f7347a) {
            for (int i10 = 0; i10 < 2; i10++) {
                if (this.f7348b == iArr[i10]) {
                    return C1696h.f7487j;
                }
            }
            return C1696h.f7485h;
        }
    }

    /* JADX INFO: renamed from: y */
    public final InterfaceFutureC2397i2 m9276y(final int i10) {
        if (this.f7340G && !m9263k0()) {
            return C2580y9.m12227a(new InterfaceC2547v9() { // from class: w7.v
                @Override // com.google.android.gms.internal.play_billing.InterfaceC2547v9
                /* JADX INFO: renamed from: a */
                public final Object mo12190a(C2525t9 c2525t9) {
                    return C1690b.m9211M0(this.f45816a, i10, c2525t9);
                }
            });
        }
        C2439m0.m11943l("BillingClient", "Already connected or not opted into auto reconnection.");
        return C2342d2.m11734a(C1696h.f7486i);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ Object m9277z(InterfaceC12432c interfaceC12432c, C12428b c12428b) {
        InterfaceC2361f interfaceC2361f;
        try {
            if (!m9262j0(C12467l1.m48027b())) {
                EnumC2512s7 enumC2512s7 = EnumC2512s7.SERVICE_CONNECTION_NOT_READY;
                C1692d c1692d = C1696h.f7487j;
                m9268q0(enumC2512s7, 3, c1692d);
                interfaceC12432c.mo36036a(c1692d);
            } else if (TextUtils.isEmpty(c12428b.m47980a())) {
                C2439m0.m11944m("BillingClient", "Please provide a valid purchase token.");
                EnumC2512s7 enumC2512s8 = EnumC2512s7.EMPTY_PURCHASE_TOKEN;
                C1692d c1692d2 = C1696h.f7484g;
                m9268q0(enumC2512s8, 3, c1692d2);
                interfaceC12432c.mo36036a(c1692d2);
            } else if (this.f7362p) {
                synchronized (this.f7347a) {
                    interfaceC2361f = this.f7355i;
                }
                if (interfaceC2361f != null) {
                    String packageName = this.f7353g.getPackageName();
                    String strM47980a = c12428b.m47980a();
                    String str = this.f7350d;
                    long jLongValue = this.f7345L.longValue();
                    int i10 = C2439m0.f9322a;
                    Bundle bundle = new Bundle();
                    C2439m0.m11934c(bundle, C11994a.f44007a, str, jLongValue);
                    Bundle bundleMo11730o2 = interfaceC2361f.mo11730o2(9, packageName, strM47980a, bundle);
                    interfaceC12432c.mo36036a(C1696h.m9395a(C2439m0.m11933b(bundleMo11730o2, "BillingClient"), C2439m0.m11940i(bundleMo11730o2, "BillingClient")));
                    return null;
                }
                m9244D(interfaceC12432c, C1696h.f7487j, EnumC2512s7.SERVICE_RESET_TO_NULL, null);
            } else {
                EnumC2512s7 enumC2512s9 = EnumC2512s7.API_VERSION_NOT_V9;
                C1692d c1692d3 = C1696h.f7478a;
                m9268q0(enumC2512s9, 3, c1692d3);
                interfaceC12432c.mo36036a(c1692d3);
            }
            return null;
        } catch (DeadObjectException e10) {
            m9244D(interfaceC12432c, C1696h.f7487j, EnumC2512s7.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e10);
            return null;
        } catch (Exception e11) {
            m9244D(interfaceC12432c, C1696h.f7485h, EnumC2512s7.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e11);
            return null;
        }
    }

    public C1690b(String str, C12456i c12456i, Context context, InterfaceC12479p1 interfaceC12479p1, InterfaceC12458i1 interfaceC12458i1, ExecutorService executorService, AbstractC1689a.a aVar) {
        this.f7347a = new Object();
        this.f7348b = 0;
        this.f7351e = new Handler(Looper.getMainLooper());
        this.f7359m = 0;
        this.f7342I = AbstractC2505s0.m12086j();
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f7345L = lValueOf;
        this.f7346M = C2493r.m12073a();
        this.f7349c = C11994a.f44007a;
        String strM9193B = m9193B();
        this.f7350d = strM9193B;
        this.f7353g = context.getApplicationContext();
        C2359e8 c2359e8M11838L = C2392h8.m11838L();
        c2359e8M11838L.m11765G(C11994a.f44007a);
        if (strM9193B != null) {
            c2359e8M11838L.m11766H(strM9193B);
        }
        c2359e8M11838L.m11773x(this.f7353g.getPackageName());
        c2359e8M11838L.m11770t(lValueOf.longValue());
        c2359e8M11838L.m11764F(aVar.f7333j);
        c2359e8M11838L.m11767q(Build.VERSION.SDK_INT);
        c2359e8M11838L.m11772v(912213584L);
        m9228m0(c2359e8M11838L, context);
        try {
            c2359e8M11838L.m11768r(this.f7353g.getPackageManager().getPackageInfo(this.f7353g.getPackageName(), 0).versionCode);
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingClient", "Error getting app version code.", th2);
        }
        this.f7354h = new C12470m1(this.f7353g, (C2392h8) c2359e8M11838L.m12024k());
        C2439m0.m11944m("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f7352f = new C12489t(this.f7353g, null, null, null, null, null, this.f7354h);
        this.f7339F = c12456i;
        this.f7353g.getPackageName();
        this.f7340G = aVar.f7333j;
    }

    public C1690b(String str, C12456i c12456i, Context context, InterfaceC12468m interfaceC12468m, InterfaceC12433c0 interfaceC12433c0, InterfaceC12458i1 interfaceC12458i1, ExecutorService executorService, AbstractC1689a.a aVar) {
        this.f7347a = new Object();
        this.f7348b = 0;
        this.f7351e = new Handler(Looper.getMainLooper());
        this.f7359m = 0;
        this.f7342I = AbstractC2505s0.m12086j();
        this.f7345L = Long.valueOf(new Random().nextLong());
        this.f7346M = C2493r.m12073a();
        this.f7349c = C11994a.f44007a;
        this.f7350d = m9193B();
        m9261j(context, interfaceC12468m, c12456i, null, C11994a.f44007a, null, aVar);
    }
}
