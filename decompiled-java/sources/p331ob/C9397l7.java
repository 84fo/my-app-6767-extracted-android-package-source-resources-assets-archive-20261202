package p331ob;

import android.app.Application;
import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import backtraceio.library.anr.BacktraceANRSettings;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.AbstractC2115p9;
import com.google.android.gms.internal.measurement.C1960h2;
import com.google.android.gms.internal.measurement.C2301zf;
import com.google.android.gms.internal.measurement.EnumC2095o7;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import p261l2.C7418b;
import p329o9.C9177s;
import p501v9.C12002h;
import p501v9.InterfaceC11999e;
import p555x9.C12811c;

/* JADX INFO: renamed from: ob.l7 */
/* JADX INFO: loaded from: classes.dex */
public final class C9397l7 implements InterfaceC9483q8 {

    /* JADX INFO: renamed from: E */
    public static volatile C9397l7 f35607E;

    /* JADX INFO: renamed from: A */
    public int f35608A;

    /* JADX INFO: renamed from: B */
    public int f35609B;

    /* JADX INFO: renamed from: D */
    public final long f35611D;

    /* JADX INFO: renamed from: a */
    public final Context f35612a;

    /* JADX INFO: renamed from: b */
    public final boolean f35613b;

    /* JADX INFO: renamed from: c */
    public final C9288f f35614c;

    /* JADX INFO: renamed from: d */
    public final C9406m f35615d;

    /* JADX INFO: renamed from: e */
    public final C9464p6 f35616e;

    /* JADX INFO: renamed from: f */
    public final C9227b6 f35617f;

    /* JADX INFO: renamed from: g */
    public final C9330h7 f35618g;

    /* JADX INFO: renamed from: h */
    public final C9488qd f35619h;

    /* JADX INFO: renamed from: i */
    public final C9304ff f35620i;

    /* JADX INFO: renamed from: j */
    public final C9545u5 f35621j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC11999e f35622k;

    /* JADX INFO: renamed from: l */
    public final C9452ob f35623l;

    /* JADX INFO: renamed from: m */
    public final C9566va f35624m;

    /* JADX INFO: renamed from: n */
    public final C9257d2 f35625n;

    /* JADX INFO: renamed from: o */
    public final C9215ab f35626o;

    /* JADX INFO: renamed from: p */
    public final String f35627p;

    /* JADX INFO: renamed from: q */
    public C9513s5 f35628q;

    /* JADX INFO: renamed from: r */
    public C9616yc f35629r;

    /* JADX INFO: renamed from: s */
    public C9238c0 f35630s;

    /* JADX INFO: renamed from: t */
    public C9463p5 f35631t;

    /* JADX INFO: renamed from: u */
    public C9249cb f35632u;

    /* JADX INFO: renamed from: w */
    public Boolean f35634w;

    /* JADX INFO: renamed from: x */
    public long f35635x;

    /* JADX INFO: renamed from: y */
    public volatile Boolean f35636y;

    /* JADX INFO: renamed from: z */
    public volatile boolean f35637z;

    /* JADX INFO: renamed from: v */
    public boolean f35633v = false;

    /* JADX INFO: renamed from: C */
    public final AtomicInteger f35610C = new AtomicInteger(0);

    public C9397l7(C9247c9 c9247c9) {
        C9177s.m37507l(c9247c9);
        Context context = c9247c9.f35090a;
        C9288f c9288f = new C9288f(context);
        this.f35614c = c9288f;
        C9592x4.f36133a = c9288f;
        this.f35612a = context;
        this.f35613b = c9247c9.f35094e;
        this.f35636y = c9247c9.f35091b;
        this.f35627p = c9247c9.f35096g;
        this.f35637z = true;
        AbstractC2115p9.m11075b(context);
        InterfaceC11999e interfaceC11999eM46540d = C12002h.m46540d();
        this.f35622k = interfaceC11999eM46540d;
        Long l10 = c9247c9.f35095f;
        this.f35611D = l10 != null ? l10.longValue() : interfaceC11999eM46540d.mo46534a();
        this.f35615d = new C9406m(this);
        C9464p6 c9464p6 = new C9464p6(this);
        c9464p6.m38144m();
        this.f35616e = c9464p6;
        C9227b6 c9227b6 = new C9227b6(this);
        c9227b6.m38144m();
        this.f35617f = c9227b6;
        C9304ff c9304ff = new C9304ff(this);
        c9304ff.m38144m();
        this.f35620i = c9304ff;
        this.f35621j = new C9545u5(new C9230b9(c9247c9, this));
        this.f35625n = new C9257d2(this);
        C9452ob c9452ob = new C9452ob(this);
        c9452ob.m37821k();
        this.f35623l = c9452ob;
        C9566va c9566va = new C9566va(this);
        c9566va.m37821k();
        this.f35624m = c9566va;
        C9488qd c9488qd = new C9488qd(this);
        c9488qd.m37821k();
        this.f35619h = c9488qd;
        C9215ab c9215ab = new C9215ab(this);
        c9215ab.m38144m();
        this.f35626o = c9215ab;
        C9330h7 c9330h7 = new C9330h7(this);
        c9330h7.m38144m();
        this.f35618g = c9330h7;
        C1960h2 c1960h2 = c9247c9.f35093d;
        boolean z10 = c1960h2 == null || c1960h2.f8482g == 0;
        if (context.getApplicationContext() instanceof Application) {
            m37984t(c9566va);
            if (c9566va.f35744a.f35612a.getApplicationContext() instanceof Application) {
                Application application = (Application) c9566va.f35744a.f35612a.getApplicationContext();
                if (c9566va.f36026c == null) {
                    c9566va.f36026c = new C9350ia(c9566va);
                }
                if (z10) {
                    application.unregisterActivityLifecycleCallbacks(c9566va.f36026c);
                    application.registerActivityLifecycleCallbacks(c9566va.f36026c);
                    C9227b6 c9227b7 = c9566va.f35744a.f35617f;
                    m37985u(c9227b7);
                    c9227b7.m37629w().m38561a("Registered activity lifecycle callback");
                }
            }
        } else {
            m37985u(c9227b6);
            c9227b6.m37624r().m38561a("Application context is not an Application");
        }
        c9330h7.m37951t(new RunnableC9363j7(this, c9247c9));
    }

    /* JADX INFO: renamed from: O */
    public static C9397l7 m37980O(Context context, C1960h2 c1960h2, Long l10) {
        Bundle bundle;
        if (c1960h2 != null) {
            Bundle bundle2 = c1960h2.f8484i;
            c1960h2 = new C1960h2(c1960h2.f8481f, c1960h2.f8482g, c1960h2.f8483h, bundle2, null);
        }
        C9177s.m37507l(context);
        C9177s.m37507l(context.getApplicationContext());
        if (f35607E == null) {
            synchronized (C9397l7.class) {
                try {
                    if (f35607E == null) {
                        f35607E = new C9397l7(new C9247c9(context, c1960h2, l10));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (c1960h2 != null && (bundle = c1960h2.f8484i) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            C9177s.m37507l(f35607E);
            f35607E.f35636y = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        C9177s.m37507l(f35607E);
        return f35607E;
    }

    /* JADX INFO: renamed from: q */
    public static final void m37981q() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    /* JADX INFO: renamed from: r */
    public static final void m37982r(C9293f4 c9293f4) {
        if (c9293f4 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m37983s(C9449o8 c9449o8) {
        if (c9449o8 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m37984t(AbstractC9311g5 abstractC9311g5) {
        if (abstractC9311g5 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC9311g5.m37819i()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC9311g5.getClass())));
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m37985u(AbstractC9466p8 abstractC9466p8) {
        if (abstractC9466p8 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC9466p8.m38142k()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC9466p8.getClass())));
        }
    }

    /* JADX INFO: renamed from: A */
    public final C9330h7 m37986A() {
        return this.f35618g;
    }

    /* JADX INFO: renamed from: B */
    public final C9566va m37987B() {
        C9566va c9566va = this.f35624m;
        m37984t(c9566va);
        return c9566va;
    }

    /* JADX INFO: renamed from: C */
    public final C9304ff m37988C() {
        C9304ff c9304ff = this.f35620i;
        m37983s(c9304ff);
        return c9304ff;
    }

    /* JADX INFO: renamed from: D */
    public final C9545u5 m37989D() {
        return this.f35621j;
    }

    /* JADX INFO: renamed from: E */
    public final C9513s5 m37990E() {
        m37984t(this.f35628q);
        return this.f35628q;
    }

    /* JADX INFO: renamed from: F */
    public final C9215ab m37991F() {
        C9215ab c9215ab = this.f35626o;
        m37985u(c9215ab);
        return c9215ab;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m37992G() {
        return this.f35613b;
    }

    /* JADX INFO: renamed from: H */
    public final String m37993H() {
        return this.f35627p;
    }

    /* JADX INFO: renamed from: I */
    public final C9452ob m37994I() {
        C9452ob c9452ob = this.f35623l;
        m37984t(c9452ob);
        return c9452ob;
    }

    /* JADX INFO: renamed from: J */
    public final C9616yc m37995J() {
        m37984t(this.f35629r);
        return this.f35629r;
    }

    /* JADX INFO: renamed from: K */
    public final C9238c0 m37996K() {
        m37985u(this.f35630s);
        return this.f35630s;
    }

    /* JADX INFO: renamed from: L */
    public final C9463p5 m37997L() {
        m37984t(this.f35631t);
        return this.f35631t;
    }

    /* JADX INFO: renamed from: M */
    public final C9257d2 m37998M() {
        C9257d2 c9257d2 = this.f35625n;
        m37982r(c9257d2);
        return c9257d2;
    }

    /* JADX INFO: renamed from: N */
    public final C9249cb m37999N() {
        m37982r(this.f35632u);
        return this.f35632u;
    }

    /* JADX INFO: renamed from: P */
    public final void m38000P(boolean z10) {
        this.f35636y = Boolean.valueOf(z10);
    }

    @Override // p331ob.InterfaceC9483q8
    /* JADX INFO: renamed from: a */
    public final C9227b6 mo38001a() {
        C9227b6 c9227b6 = this.f35617f;
        m37985u(c9227b6);
        return c9227b6;
    }

    @Override // p331ob.InterfaceC9483q8
    /* JADX INFO: renamed from: b */
    public final C9330h7 mo38002b() {
        C9330h7 c9330h7 = this.f35618g;
        m37985u(c9330h7);
        return c9330h7;
    }

    @Override // p331ob.InterfaceC9483q8
    /* JADX INFO: renamed from: c */
    public final C9288f mo38003c() {
        return this.f35614c;
    }

    @Override // p331ob.InterfaceC9483q8
    /* JADX INFO: renamed from: d */
    public final Context mo38004d() {
        return this.f35612a;
    }

    @Override // p331ob.InterfaceC9483q8
    /* JADX INFO: renamed from: e */
    public final InterfaceC11999e mo38005e() {
        return this.f35622k;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m38006f() {
        return this.f35636y != null && this.f35636y.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m38007g() {
        return m38008h() == 0;
    }

    /* JADX INFO: renamed from: h */
    public final int m38008h() {
        C9330h7 c9330h7 = this.f35618g;
        m37985u(c9330h7);
        c9330h7.mo37719h();
        C9406m c9406m = this.f35615d;
        if (c9406m.m38040L()) {
            return 1;
        }
        m37985u(c9330h7);
        c9330h7.mo37719h();
        if (!this.f35637z) {
            return 8;
        }
        C9464p6 c9464p6 = this.f35616e;
        m37983s(c9464p6);
        Boolean boolM38135t = c9464p6.m38135t();
        if (boolM38135t != null) {
            return boolM38135t.booleanValue() ? 0 : 3;
        }
        C9288f c9288f = c9406m.f35744a.f35614c;
        Boolean boolM38038J = c9406m.m38038J("firebase_analytics_collection_enabled");
        if (boolM38038J != null) {
            return boolM38038J.booleanValue() ? 0 : 4;
        }
        return (this.f35636y == null || this.f35636y.booleanValue()) ? 0 : 7;
    }

    /* JADX INFO: renamed from: i */
    public final void m38009i(boolean z10) {
        C9330h7 c9330h7 = this.f35618g;
        m37985u(c9330h7);
        c9330h7.mo37719h();
        this.f35637z = z10;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m38010j() {
        C9330h7 c9330h7 = this.f35618g;
        m37985u(c9330h7);
        c9330h7.mo37719h();
        return this.f35637z;
    }

    /* JADX INFO: renamed from: k */
    public final void m38011k() {
        this.f35608A++;
    }

    /* JADX INFO: renamed from: l */
    public final void m38012l() {
        this.f35610C.incrementAndGet();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m38013m() {
        if (!this.f35633v) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        C9330h7 c9330h7 = this.f35618g;
        m37985u(c9330h7);
        c9330h7.mo37719h();
        Boolean bool = this.f35634w;
        if (bool == null || this.f35635x == 0 || (!bool.booleanValue() && Math.abs(this.f35622k.mo46535b() - this.f35635x) > 1000)) {
            this.f35635x = this.f35622k.mo46535b();
            C9304ff c9304ff = this.f35620i;
            m37983s(c9304ff);
            boolean z10 = false;
            if (c9304ff.m37768M("android.permission.INTERNET")) {
                m37983s(c9304ff);
                if (c9304ff.m37768M("android.permission.ACCESS_NETWORK_STATE")) {
                    Context context = this.f35612a;
                    if (C12811c.m49091a(context).m49089f() || this.f35615d.m38051m() || (C9304ff.m37752j0(context) && C9304ff.m37746E(context, false))) {
                        z10 = true;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z10);
            this.f35634w = boolValueOf;
            if (boolValueOf.booleanValue()) {
                m37983s(c9304ff);
                this.f35634w = Boolean.valueOf(c9304ff.m37790o(m37997L().m38122r()));
            }
        }
        return this.f35634w.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:38:0x0116  */
    /* JADX INFO: renamed from: n */
    public final boolean m38014n() {
        NetworkInfo activeNetworkInfo;
        Bundle bundle;
        C9204a0 c9204a0M37552h;
        int i10;
        String str;
        C9330h7 c9330h7 = this.f35618g;
        m37985u(c9330h7);
        c9330h7.mo37719h();
        C9215ab c9215ab = this.f35626o;
        m37985u(c9215ab);
        m37985u(c9215ab);
        String strM38121q = m37997L().m38121q();
        if (!this.f35615d.m38041M()) {
            C9227b6 c9227b6 = this.f35617f;
            m37985u(c9227b6);
            c9227b6.m37629w().m38561a("ADID collection is disabled from Manifest. Skipping");
            return false;
        }
        C9464p6 c9464p6 = this.f35616e;
        m37983s(c9464p6);
        Pair pairM38130o = c9464p6.m38130o(strM38121q);
        if (((Boolean) pairM38130o.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairM38130o.first)) {
            C9227b6 c9227b7 = this.f35617f;
            m37985u(c9227b7);
            c9227b7.m37629w().m38561a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return false;
        }
        m37985u(c9215ab);
        c9215ab.m38143l();
        ConnectivityManager connectivityManager = (ConnectivityManager) c9215ab.f35744a.f35612a.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
                activeNetworkInfo = null;
            }
        } else {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            C9227b6 c9227b8 = this.f35617f;
            m37985u(c9227b8);
            c9227b8.m37624r().m38561a("Network is not available for Deferred Deep Link request. Skipping");
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        C9616yc c9616ycM37995J = m37995J();
        c9616ycM37995J.mo37719h();
        c9616ycM37995J.m37820j();
        if (c9616ycM37995J.m38539y()) {
            C9304ff c9304ff = c9616ycM37995J.f35744a.f35620i;
            m37983s(c9304ff);
            if (c9304ff.m37775W() >= 234200) {
                C9566va c9566va = this.f35624m;
                m37984t(c9566va);
                C9397l7 c9397l7 = c9566va.f35744a;
                c9566va.mo37719h();
                C9457p c9457pM38528l0 = c9397l7.m37995J().m38528l0();
                if (c9457pM38528l0 != null) {
                }
                if (bundle == null) {
                    i10 = this.f35609B;
                    this.f35609B = i10 + 1;
                    if (i10 < 10) {
                    }
                    C9227b6 c9227b9 = this.f35617f;
                    m37985u(c9227b9);
                    if (i10 < 10) {
                        str = "Retrying.";
                    } else {
                        str = "Skipping.";
                    }
                    C9625z5 c9625z5M37628v = c9227b9.m37628v();
                    StringBuilder sb3 = new StringBuilder(str.length() + 60);
                    sb3.append("Failed to retrieve DMA consent from the service, ");
                    sb3.append(str);
                    sb3.append(" retryCount");
                    c9625z5M37628v.m38562b(sb3.toString(), Integer.valueOf(this.f35609B));
                    return z;
                }
                C9564v8 c9564v8M38219e = C9564v8.m38219e(bundle, 100);
                sb2.append("&gcs=");
                sb2.append(c9564v8M38219e.m38229k());
                c9204a0M37552h = C9204a0.m37552h(bundle, 100);
                sb2.append("&dma=");
                sb2.append(!Objects.equals(c9204a0M37552h.m37559j(), Boolean.FALSE) ? 1 : 0);
                if (!TextUtils.isEmpty(c9204a0M37552h.m37560k())) {
                    sb2.append("&dma_cps=");
                    sb2.append(c9204a0M37552h.m37560k());
                }
                int i11 = !Objects.equals(C9204a0.m37553i(bundle), Boolean.TRUE) ? 1 : 0;
                sb2.append("&npa=");
                sb2.append(i11);
                C9227b6 c9227b10 = this.f35617f;
                m37985u(c9227b10);
                c9227b10.m37629w().m38562b("Consent query parameters to Bow", sb2);
            }
        } else {
            C9566va c9566va2 = this.f35624m;
            m37984t(c9566va2);
            C9397l7 c9397l8 = c9566va2.f35744a;
            c9566va2.mo37719h();
            C9457p c9457pM38528l1 = c9397l8.m37995J().m38528l0();
            bundle = c9457pM38528l1 != null ? c9457pM38528l1.f35769f : null;
            if (bundle == null) {
                i10 = this.f35609B;
                this.f35609B = i10 + 1;
                boolean z10 = i10 < 10;
                C9227b6 c9227b11 = this.f35617f;
                m37985u(c9227b11);
                if (i10 < 10) {
                    str = "Retrying.";
                } else {
                    str = "Skipping.";
                }
                C9625z5 c9625z5M37628v2 = c9227b11.m37628v();
                StringBuilder sb4 = new StringBuilder(str.length() + 60);
                sb4.append("Failed to retrieve DMA consent from the service, ");
                sb4.append(str);
                sb4.append(" retryCount");
                c9625z5M37628v2.m38562b(sb4.toString(), Integer.valueOf(this.f35609B));
                return z10;
            }
            C9564v8 c9564v8M38219e2 = C9564v8.m38219e(bundle, 100);
            sb2.append("&gcs=");
            sb2.append(c9564v8M38219e2.m38229k());
            c9204a0M37552h = C9204a0.m37552h(bundle, 100);
            sb2.append("&dma=");
            sb2.append(!Objects.equals(c9204a0M37552h.m37559j(), Boolean.FALSE) ? 1 : 0);
            if (!TextUtils.isEmpty(c9204a0M37552h.m37560k())) {
                sb2.append("&dma_cps=");
                sb2.append(c9204a0M37552h.m37560k());
            }
            int i12 = !Objects.equals(C9204a0.m37553i(bundle), Boolean.TRUE) ? 1 : 0;
            sb2.append("&npa=");
            sb2.append(i12);
            C9227b6 c9227b12 = this.f35617f;
            m37985u(c9227b12);
            c9227b12.m37629w().m38562b("Consent query parameters to Bow", sb2);
        }
        C9304ff c9304ff2 = this.f35620i;
        m37983s(c9304ff2);
        m37997L().f35744a.f35615d.m38029A();
        String str2 = (String) pairM38130o.first;
        C9464p6 c9464p7 = this.f35616e;
        m37983s(c9464p7);
        URL urlM37786i0 = c9304ff2.m37786i0(133005L, strM38121q, str2, c9464p7.f35809v.m38061a() - 1, sb2.toString());
        if (urlM37786i0 != null) {
            C9215ab c9215ab2 = this.f35626o;
            m37985u(c9215ab2);
            InterfaceC9598xa interfaceC9598xa = new InterfaceC9598xa() { // from class: ob.k7
                @Override // p331ob.InterfaceC9598xa
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo37975a(String str3, int i13, Throwable th2, byte[] bArr, Map map) {
                    this.f35576a.m38015o(str3, i13, th2, bArr, map);
                }
            };
            c9215ab2.m38143l();
            C9177s.m37507l(urlM37786i0);
            C9177s.m37507l(interfaceC9598xa);
            C9330h7 c9330h8 = c9215ab2.f35744a.f35618g;
            m37985u(c9330h8);
            c9330h8.m37954w(new RunnableC9630za(c9215ab2, strM38121q, urlM37786i0, null, null, interfaceC9598xa));
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m38015o(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        int i11;
        if (i10 != 200 && i10 != 204) {
            i11 = 304;
            if (i10 != 304) {
                i11 = i10;
            }
            C9227b6 c9227b6 = this.f35617f;
            m37985u(c9227b6);
            c9227b6.m37624r().m38563c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i11), th2);
        }
        i11 = i10;
        if (th2 == null) {
            C9464p6 c9464p6 = this.f35616e;
            m37983s(c9464p6);
            c9464p6.f35808u.m37977b(true);
            if (bArr == null || bArr.length == 0) {
                C9227b6 c9227b7 = this.f35617f;
                m37985u(c9227b7);
                c9227b7.m37628v().m38561a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String strOptString = jSONObject.optString("deeplink", BuildConfig.FLAVOR);
                if (TextUtils.isEmpty(strOptString)) {
                    C9227b6 c9227b8 = this.f35617f;
                    m37985u(c9227b8);
                    c9227b8.m37628v().m38561a("Deferred Deep Link is empty.");
                    return;
                }
                String strOptString2 = jSONObject.optString("gclid", BuildConfig.FLAVOR);
                String strOptString3 = jSONObject.optString("gbraid", BuildConfig.FLAVOR);
                String strOptString4 = jSONObject.optString("gad_source", BuildConfig.FLAVOR);
                double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle = new Bundle();
                C9304ff c9304ff = this.f35620i;
                m37983s(c9304ff);
                C9397l7 c9397l7 = c9304ff.f35744a;
                if (!TextUtils.isEmpty(strOptString)) {
                    Context context = c9397l7.f35612a;
                    List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                    if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                        if (!TextUtils.isEmpty(strOptString3)) {
                            bundle.putString("gbraid", strOptString3);
                        }
                        if (!TextUtils.isEmpty(strOptString4)) {
                            bundle.putString("gad_source", strOptString4);
                        }
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.f35624m.m38288t("auto", "_cmp", bundle);
                        m37983s(c9304ff);
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                Context context2 = c9304ff.f35744a.f35612a;
                                if (Build.VERSION.SDK_INT < 34) {
                                    context2.sendBroadcast(intent);
                                    return;
                                } else {
                                    context2.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                    return;
                                }
                            }
                            return;
                        } catch (RuntimeException e10) {
                            C9227b6 c9227b9 = c9304ff.f35744a.f35617f;
                            m37985u(c9227b9);
                            c9227b9.m37621o().m38562b("Failed to persist Deferred Deep Link. exception", e10);
                            return;
                        }
                    }
                }
                C9227b6 c9227b10 = this.f35617f;
                m37985u(c9227b10);
                c9227b10.m37624r().m38564d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                return;
            } catch (JSONException e11) {
                C9227b6 c9227b11 = this.f35617f;
                m37985u(c9227b11);
                c9227b11.m37621o().m38562b("Failed to parse the Deferred Deep Link response. exception", e11);
                return;
            }
        }
        C9227b6 c9227b12 = this.f35617f;
        m37985u(c9227b12);
        c9227b12.m37624r().m38563c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i11), th2);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m38016p(C9247c9 c9247c9) {
        C9330h7 c9330h7 = this.f35618g;
        m37985u(c9330h7);
        c9330h7.mo37719h();
        C9406m c9406m = this.f35615d;
        c9406m.m38054u();
        C9238c0 c9238c0 = new C9238c0(this);
        c9238c0.m38144m();
        this.f35630s = c9238c0;
        C1960h2 c1960h2 = c9247c9.f35093d;
        C9463p5 c9463p5 = new C9463p5(this, c9247c9.f35092c, c1960h2 == null ? 0L : c1960h2.f8481f);
        c9463p5.m37821k();
        this.f35631t = c9463p5;
        C9513s5 c9513s5 = new C9513s5(this);
        c9513s5.m37821k();
        this.f35628q = c9513s5;
        C9616yc c9616yc = new C9616yc(this);
        c9616yc.m37821k();
        this.f35629r = c9616yc;
        C9304ff c9304ff = this.f35620i;
        c9304ff.m38145n();
        this.f35616e.m38145n();
        this.f35631t.m37822l();
        C9249cb c9249cb = new C9249cb(this);
        c9249cb.m37821k();
        this.f35632u = c9249cb;
        c9249cb.m37822l();
        C9227b6 c9227b6 = this.f35617f;
        m37985u(c9227b6);
        C9625z5 c9625z5M37627u = c9227b6.m37627u();
        c9406m.m38029A();
        c9625z5M37627u.m38562b("App measurement initialized, version", 133005L);
        m37985u(c9227b6);
        c9227b6.m37627u().m38561a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strM38121q = c9463p5.m38121q();
        m37983s(c9304ff);
        if (c9304ff.m37769P(strM38121q, c9406m.m38046R())) {
            m37985u(c9227b6);
            c9227b6.m37627u().m38561a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        } else {
            m37985u(c9227b6);
            c9227b6.m37627u().m38561a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM38121q)));
        }
        m37985u(c9227b6);
        c9227b6.m37628v().m38561a("Debug-level message logging enabled");
        int i10 = this.f35608A;
        AtomicInteger atomicInteger = this.f35610C;
        if (i10 != atomicInteger.get()) {
            m37985u(c9227b6);
            c9227b6.m37621o().m38563c("Not all components initialized", Integer.valueOf(this.f35608A), Integer.valueOf(atomicInteger.get()));
        }
        this.f35633v = true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x006b  */
    /* JADX WARN: Code duplicated, block: B:20:0x00af  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032 A[DONT_INVERT] */
    /* JADX INFO: renamed from: v */
    public final void m38017v(C1960h2 c1960h2) {
        C9564v8 c9564v8M38217a;
        Bundle bundle;
        C9330h7 c9330h7 = this.f35618g;
        m37985u(c9330h7);
        c9330h7.mo37719h();
        EnumC2095o7 enumC2095o7M37683q = m37999N().m37683q();
        EnumC2095o7 enumC2095o7 = EnumC2095o7.CLIENT_UPLOAD_ELIGIBLE;
        C2301zf.m11531a();
        C9260d5 c9260d5 = C9277e5.f35200R0;
        C9406m c9406m = this.f35615d;
        boolean zM38036H = c9406m.m38036H(null, c9260d5);
        boolean z10 = enumC2095o7M37683q == enumC2095o7;
        if (zM38036H) {
            C9304ff c9304ff = this.f35620i;
            m37983s(c9304ff);
            if (c9304ff.m37762G()) {
                C9304ff c9304ff2 = this.f35620i;
                m37983s(c9304ff2);
                c9304ff2.mo37719h();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                C9439nf c9439nf = new C9439nf(c9304ff2.f35744a);
                C9397l7 c9397l7 = c9304ff2.f35744a;
                C7418b.m30993m(c9397l7.f35612a, c9439nf, intentFilter, 2);
                C9227b6 c9227b6 = c9397l7.f35617f;
                m37985u(c9227b6);
                c9227b6.m37628v().m38561a("Registered app receiver");
                if (z10) {
                    m37999N().m37681o(((Long) C9277e5.f35169C.m37699b(null)).longValue());
                }
            } else if (z10) {
                z10 = true;
                C9304ff c9304ff3 = this.f35620i;
                m37983s(c9304ff3);
                c9304ff3.mo37719h();
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intentFilter2.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                C9439nf c9439nf2 = new C9439nf(c9304ff3.f35744a);
                C9397l7 c9397l8 = c9304ff3.f35744a;
                C7418b.m30993m(c9397l8.f35612a, c9439nf2, intentFilter2, 2);
                C9227b6 c9227b7 = c9397l8.f35617f;
                m37985u(c9227b7);
                c9227b7.m37628v().m38561a("Registered app receiver");
                if (z10) {
                    m37999N().m37681o(((Long) C9277e5.f35169C.m37699b(null)).longValue());
                }
            }
        } else if (z10) {
            z10 = true;
            C9304ff c9304ff4 = this.f35620i;
            m37983s(c9304ff4);
            c9304ff4.mo37719h();
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intentFilter3.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
            C9439nf c9439nf3 = new C9439nf(c9304ff4.f35744a);
            C9397l7 c9397l9 = c9304ff4.f35744a;
            C7418b.m30993m(c9397l9.f35612a, c9439nf3, intentFilter3, 2);
            C9227b6 c9227b8 = c9397l9.f35617f;
            m37985u(c9227b8);
            c9227b8.m37628v().m38561a("Registered app receiver");
            if (z10) {
                m37999N().m37681o(((Long) C9277e5.f35169C.m37699b(null)).longValue());
            }
        }
        C9464p6 c9464p6 = this.f35616e;
        m37983s(c9464p6);
        C9564v8 c9564v8M38138w = c9464p6.m38138w();
        int iM38227b = c9564v8M38138w.m38227b();
        EnumC9516s8 enumC9516s8M38043O = c9406m.m38043O("google_analytics_default_allow_ad_storage", false);
        EnumC9516s8 enumC9516s8M38043O2 = c9406m.m38043O("google_analytics_default_allow_analytics_storage", false);
        EnumC9516s8 enumC9516s8 = EnumC9516s8.UNINITIALIZED;
        if (enumC9516s8M38043O == enumC9516s8 && enumC9516s8M38043O2 == enumC9516s8) {
            if (!TextUtils.isEmpty(m37997L().m38122r())) {
                C9566va c9566va = this.f35624m;
                m37984t(c9566va);
                c9566va.m38283q0(new C9564v8(null, null, -10), false);
            }
            c9564v8M38217a = null;
        } else {
            m37983s(c9464p6);
            if (c9464p6.m38137v(-10)) {
                c9564v8M38217a = C9564v8.m38217a(enumC9516s8M38043O, enumC9516s8M38043O2, -10);
            } else {
                if (!TextUtils.isEmpty(m37997L().m38122r()) && (iM38227b == 0 || iM38227b == 30 || iM38227b == 10 || iM38227b == 40)) {
                    C9566va c9566va2 = this.f35624m;
                    m37984t(c9566va2);
                    c9566va2.m38283q0(new C9564v8(null, null, -10), false);
                }
                c9564v8M38217a = null;
            }
        }
        if (c9564v8M38217a != null) {
            C9566va c9566va3 = this.f35624m;
            m37984t(c9566va3);
            c9566va3.m38283q0(c9564v8M38217a, true);
            c9564v8M38138w = c9564v8M38217a;
        }
        C9566va c9566va4 = this.f35624m;
        m37984t(c9566va4);
        c9566va4.m38278o(c9564v8M38138w);
        m37983s(c9464p6);
        int iM37554b = c9464p6.m38136u().m37554b();
        EnumC9516s8 enumC9516s8M38043O3 = c9406m.m38043O("google_analytics_default_allow_ad_personalization_signals", true);
        if (enumC9516s8M38043O3 != enumC9516s8) {
            C9227b6 c9227b9 = this.f35617f;
            m37985u(c9227b9);
            c9227b9.m37629w().m38562b("Default ad personalization consent from Manifest", enumC9516s8M38043O3);
        }
        EnumC9516s8 enumC9516s8M38043O4 = c9406m.m38043O("google_analytics_default_allow_ad_user_data", true);
        if (enumC9516s8M38043O4 != enumC9516s8 && C9564v8.m38226u(-10, iM37554b)) {
            m37984t(c9566va4);
            c9566va4.m38281p0(C9204a0.m37550a(enumC9516s8M38043O4, -10), true);
        } else if (!TextUtils.isEmpty(m37997L().m38122r()) && (iM37554b == 0 || iM37554b == 30)) {
            m37984t(c9566va4);
            c9566va4.m38281p0(new C9204a0((Boolean) null, -10, (Boolean) null, (String) null), true);
        } else if (TextUtils.isEmpty(m37997L().m38122r()) && c1960h2 != null && (bundle = c1960h2.f8484i) != null && C9564v8.m38226u(30, iM37554b)) {
            C9204a0 c9204a0M37552h = C9204a0.m37552h(bundle, 30);
            if (c9204a0M37552h.m37556d()) {
                m37984t(c9566va4);
                c9566va4.m38281p0(c9204a0M37552h, true);
            }
        }
        Boolean boolM38038J = c9406m.m38038J("google_analytics_tcf_data_enabled");
        if (boolM38038J == null || boolM38038J.booleanValue()) {
            C9227b6 c9227b10 = this.f35617f;
            m37985u(c9227b10);
            c9227b10.m37628v().m38561a("TCF client enabled.");
            m37984t(c9566va4);
            c9566va4.m38286s();
            m37984t(c9566va4);
            c9566va4.m38284r();
        }
        m37983s(c9464p6);
        C9413m6 c9413m6 = c9464p6.f35793f;
        if (c9413m6.m38061a() == 0) {
            C9227b6 c9227b11 = this.f35617f;
            m37985u(c9227b11);
            long j10 = this.f35611D;
            c9227b11.m37629w().m38562b("Persisting first open", Long.valueOf(j10));
            m37983s(c9464p6);
            c9413m6.m38062b(j10);
        }
        m37984t(c9566va4);
        c9566va4.f36041r.m38116c();
        if (m38013m()) {
            if (!TextUtils.isEmpty(m37997L().m38122r())) {
                C9304ff c9304ff5 = this.f35620i;
                m37983s(c9304ff5);
                String strM38122r = m37997L().m38122r();
                m37983s(c9464p6);
                c9464p6.mo37719h();
                if (c9304ff5.m37792p(strM38122r, c9464p6.m38131p().getString("gmp_app_id", null))) {
                    C9227b6 c9227b12 = this.f35617f;
                    m37985u(c9227b12);
                    c9227b12.m37627u().m38561a("Rechecking which service to use due to a GMP App Id change");
                    m37983s(c9464p6);
                    c9464p6.mo37719h();
                    Boolean boolM38135t = c9464p6.m38135t();
                    SharedPreferences.Editor editorEdit = c9464p6.m38131p().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolM38135t != null) {
                        c9464p6.m38134s(boolM38135t);
                    }
                    m37990E().m38173o();
                    this.f35629r.m38492A();
                    this.f35629r.m38537w();
                    m37983s(c9464p6);
                    c9413m6.m38062b(this.f35611D);
                    m37983s(c9464p6);
                    c9464p6.f35795h.m38089b(null);
                }
                m37983s(c9464p6);
                String strM38122r2 = m37997L().m38122r();
                c9464p6.mo37719h();
                SharedPreferences.Editor editorEdit2 = c9464p6.m38131p().edit();
                editorEdit2.putString("gmp_app_id", strM38122r2);
                editorEdit2.apply();
            }
            m37983s(c9464p6);
            if (!c9464p6.m38138w().m38232o(EnumC9548u8.ANALYTICS_STORAGE)) {
                m37983s(c9464p6);
                c9464p6.f35795h.m38089b(null);
            }
            m37984t(c9566va4);
            m37983s(c9464p6);
            c9566va4.m38242E(c9464p6.f35795h.m38088a());
            C9304ff c9304ff6 = this.f35620i;
            m37983s(c9304ff6);
            try {
                c9304ff6.f35744a.f35612a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            } catch (ClassNotFoundException unused) {
                C9464p6 c9464p7 = this.f35616e;
                m37983s(c9464p7);
                C9447o6 c9447o6 = c9464p7.f35810w;
                if (!TextUtils.isEmpty(c9447o6.m38088a())) {
                    C9227b6 c9227b13 = this.f35617f;
                    m37985u(c9227b13);
                    c9227b13.m37624r().m38561a("Remote config removed with active feature rollouts");
                    m37983s(c9464p7);
                    c9447o6.m38089b(null);
                }
            }
            if (!TextUtils.isEmpty(m37997L().m38122r())) {
                boolean zM38007g = m38007g();
                C9464p6 c9464p8 = this.f35616e;
                m37983s(c9464p8);
                if (!c9464p8.m38141z() && !this.f35615d.m38040L()) {
                    m37983s(c9464p8);
                    c9464p8.m38140y(!zM38007g);
                }
                if (zM38007g) {
                    C9566va c9566va5 = this.f35624m;
                    m37984t(c9566va5);
                    c9566va5.m38245H();
                }
                C9488qd c9488qd = this.f35619h;
                m37984t(c9488qd);
                c9488qd.f35862e.m38146a();
                m37995J().m38531q(new AtomicReference());
                C9616yc c9616ycM37995J = m37995J();
                m37983s(c9464p8);
                c9616ycM37995J.m38536v(c9464p8.f35813z.m37978a());
            }
        } else if (m38007g()) {
            C9304ff c9304ff7 = this.f35620i;
            m37983s(c9304ff7);
            if (!c9304ff7.m37768M("android.permission.INTERNET")) {
                C9227b6 c9227b14 = this.f35617f;
                m37985u(c9227b14);
                c9227b14.m37621o().m38561a("App is missing INTERNET permission");
            }
            m37983s(c9304ff7);
            if (!c9304ff7.m37768M("android.permission.ACCESS_NETWORK_STATE")) {
                C9227b6 c9227b15 = this.f35617f;
                m37985u(c9227b15);
                c9227b15.m37621o().m38561a("App is missing ACCESS_NETWORK_STATE permission");
            }
            Context context = this.f35612a;
            if (!C12811c.m49091a(context).m49089f() && !this.f35615d.m38051m()) {
                if (!C9304ff.m37752j0(context)) {
                    C9227b6 c9227b16 = this.f35617f;
                    m37985u(c9227b16);
                    c9227b16.m37621o().m38561a("AppMeasurementReceiver not registered/enabled");
                }
                if (!C9304ff.m37746E(context, false)) {
                    C9227b6 c9227b17 = this.f35617f;
                    m37985u(c9227b17);
                    c9227b17.m37621o().m38561a("AppMeasurementService not registered/enabled");
                }
            }
            C9227b6 c9227b18 = this.f35617f;
            m37985u(c9227b18);
            c9227b18.m37621o().m38561a("Uploading is not possible. App measurement disabled");
        }
        C2301zf.m11531a();
        if (this.f35615d.m38036H(null, C9277e5.f35200R0)) {
            C9304ff c9304ff8 = this.f35620i;
            m37983s(c9304ff8);
            if (c9304ff8.m37762G()) {
                long jMax = Math.max(500L, ((((long) ((Integer) C9277e5.f35278y0.m37699b(null)).intValue()) * 1000) + ((long) new Random().nextInt(BacktraceANRSettings.DEFAULT_ANR_TIMEOUT))) - this.f35622k.mo46535b());
                if (jMax > 500) {
                    C9227b6 c9227b19 = this.f35617f;
                    m37985u(c9227b19);
                    c9227b19.m37629w().m38562b("Waiting to fetch trigger URIs until some time after boot. Delay in millis", Long.valueOf(jMax));
                }
                C9566va c9566va6 = this.f35624m;
                m37984t(c9566va6);
                c9566va6.m38287s0(jMax);
            }
        }
        C9464p6 c9464p9 = this.f35616e;
        m37983s(c9464p9);
        c9464p9.f35803p.m37977b(true);
    }

    /* JADX INFO: renamed from: w */
    public final C9406m m38018w() {
        return this.f35615d;
    }

    /* JADX INFO: renamed from: x */
    public final C9464p6 m38019x() {
        C9464p6 c9464p6 = this.f35616e;
        m37983s(c9464p6);
        return c9464p6;
    }

    /* JADX INFO: renamed from: y */
    public final C9227b6 m38020y() {
        C9227b6 c9227b6 = this.f35617f;
        if (c9227b6 == null || !c9227b6.m38142k()) {
            return null;
        }
        return c9227b6;
    }

    /* JADX INFO: renamed from: z */
    public final C9488qd m38021z() {
        C9488qd c9488qd = this.f35619h;
        m37984t(c9488qd);
        return c9488qd;
    }
}
