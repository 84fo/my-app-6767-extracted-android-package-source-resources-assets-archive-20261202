package p331ob;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.C2301zf;
import com.google.android.gms.internal.measurement.EnumC2169s9;
import com.google.android.gms.internal.measurement.EnumC2187t9;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import ke.AbstractC7148t;
import ke.AbstractC7150u;
import ke.AbstractC7154w;
import ke.AbstractC7159y0;
import p329o9.C9177s;
import p437s4.AbstractC10879a;
import p501v9.C12000f;
import p501v9.C12009o;
import p519w1.C12396a;
import p638kotlin.Unit;
import pe.C10012s;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: ob.va */
/* JADX INFO: loaded from: classes.dex */
public final class C9566va extends AbstractC9311g5 {

    /* JADX INFO: renamed from: c */
    public C9350ia f36026c;

    /* JADX INFO: renamed from: d */
    public InterfaceC9628z8 f36027d;

    /* JADX INFO: renamed from: e */
    public final Set f36028e;

    /* JADX INFO: renamed from: f */
    public boolean f36029f;

    /* JADX INFO: renamed from: g */
    public final AtomicReference f36030g;

    /* JADX INFO: renamed from: h */
    public final Object f36031h;

    /* JADX INFO: renamed from: i */
    public boolean f36032i;

    /* JADX INFO: renamed from: j */
    public int f36033j;

    /* JADX INFO: renamed from: k */
    public AbstractC9619z f36034k;

    /* JADX INFO: renamed from: l */
    public AbstractC9619z f36035l;

    /* JADX INFO: renamed from: m */
    public PriorityQueue f36036m;

    /* JADX INFO: renamed from: n */
    public boolean f36037n;

    /* JADX INFO: renamed from: o */
    public C9564v8 f36038o;

    /* JADX INFO: renamed from: p */
    public final AtomicLong f36039p;

    /* JADX INFO: renamed from: q */
    public long f36040q;

    /* JADX INFO: renamed from: r */
    public final C9456of f36041r;

    /* JADX INFO: renamed from: s */
    public boolean f36042s;

    /* JADX INFO: renamed from: t */
    public AbstractC9619z f36043t;

    /* JADX INFO: renamed from: u */
    public SharedPreferences.OnSharedPreferenceChangeListener f36044u;

    /* JADX INFO: renamed from: v */
    public AbstractC9619z f36045v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC9287ef f36046w;

    public C9566va(C9397l7 c9397l7) {
        super(c9397l7);
        this.f36028e = new CopyOnWriteArraySet();
        this.f36031h = new Object();
        this.f36032i = false;
        this.f36033j = 1;
        this.f36042s = true;
        this.f36046w = new C9597x9(this);
        this.f36030g = new AtomicReference();
        this.f36038o = C9564v8.f36018c;
        this.f36040q = -1L;
        this.f36039p = new AtomicLong(0L);
        this.f36041r = new C9456of(c9397l7);
    }

    /* JADX INFO: renamed from: A */
    public final void m38238A(String str, String str2, long j10, Object obj) {
        this.f35744a.mo38002b().m37951t(new RunnableC9450o9(this, str, str2, obj, j10));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX INFO: renamed from: B */
    public final void m38239B(String str, String str2, Object obj, long j10) {
        C9177s.m37501f(str);
        C9177s.m37501f(str2);
        mo37719h();
        m37820j();
        Object obj2 = obj;
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    long j11 = true != "false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    C9397l7 c9397l7 = this.f35744a;
                    Long lValueOf = Long.valueOf(j11);
                    c9397l7.m38019x().f35801n.m38089b(lValueOf.longValue() == 1 ? "true" : "false");
                    obj = lValueOf;
                } else if (obj == null) {
                    this.f35744a.m38019x().f35801n.m38089b("unset");
                    obj = obj;
                }
                str2 = "_npa";
            } else if (obj == null) {
                this.f35744a.m38019x().f35801n.m38089b("unset");
                obj = obj;
                str2 = "_npa";
            }
            this.f35744a.mo38001a().m37629w().m38563c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
            obj2 = obj;
        }
        String str4 = str2;
        Object obj3 = obj2;
        C9397l7 c9397l8 = this.f35744a;
        if (!c9397l8.m38007g()) {
            this.f35744a.mo38001a().m37629w().m38561a("User property not set since app measurement is disabled");
        } else if (c9397l8.m38013m()) {
            this.f35744a.m37995J().m38529o(new C9236bf(str4, j10, obj3, str));
        }
    }

    /* JADX INFO: renamed from: C */
    public final Map m38240C(String str, String str2, boolean z10) {
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.mo38002b().m37947p()) {
            c9397l7.mo38001a().m37621o().m38561a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        c9397l7.mo38003c();
        if (C9288f.m37717a()) {
            c9397l7.mo38001a().m37621o().m38561a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f35744a.mo38002b().m37952u(atomicReference, 5000L, "get user properties", new RunnableC9565v9(this, atomicReference, null, str, str2, z10));
        List<C9236bf> list = (List) atomicReference.get();
        if (list == null) {
            c9397l7.mo38001a().m37621o().m38562b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z10));
            return Collections.EMPTY_MAP;
        }
        C12396a c12396a = new C12396a(list.size());
        for (C9236bf c9236bf : list) {
            Object objZza = c9236bf.zza();
            if (objZza != null) {
                c12396a.put(c9236bf.f35052g, objZza);
            }
        }
        return c12396a;
    }

    /* JADX INFO: renamed from: D */
    public final String m38241D() {
        return (String) this.f36030g.get();
    }

    /* JADX INFO: renamed from: E */
    public final void m38242E(String str) {
        this.f36030g.set(str);
    }

    /* JADX INFO: renamed from: F */
    public final void m38243F() {
        mo37719h();
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.m38019x().f35808u.m37976a()) {
            c9397l7.mo38001a().m37628v().m38561a("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jM38061a = c9397l7.m38019x().f35809v.m38061a();
        c9397l7.m38019x().f35809v.m38062b(1 + jM38061a);
        c9397l7.m38018w();
        if (jM38061a >= 5) {
            c9397l7.mo38001a().m37624r().m38561a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            c9397l7.m38019x().f35808u.m37977b(true);
        } else {
            if (this.f36043t == null) {
                this.f36043t = new C9484q9(this, this.f35744a);
            }
            this.f36043t.m38556b(0L);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m38244G(long j10) {
        this.f36030g.set(null);
        this.f35744a.mo38002b().m37951t(new RunnableC9501r9(this, j10));
    }

    /* JADX INFO: renamed from: H */
    public final void m38245H() {
        mo37719h();
        m37820j();
        if (this.f35744a.m38013m()) {
            C9397l7 c9397l7 = this.f35744a;
            C9406m c9406mM38018w = c9397l7.m38018w();
            c9406mM38018w.f35744a.mo38003c();
            Boolean boolM38038J = c9406mM38018w.m38038J("google_analytics_deferred_deep_link_enabled");
            if (boolM38038J != null && boolM38038J.booleanValue()) {
                c9397l7.mo38001a().m37628v().m38561a("Deferred Deep Link feature enabled.");
                c9397l7.mo38002b().m37951t(new Runnable() { // from class: ob.sa
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f35927a.m38243F();
                    }
                });
            }
            this.f35744a.m37995J().m38533s();
            this.f36042s = false;
            C9464p6 c9464p6M38019x = c9397l7.m38019x();
            c9464p6M38019x.mo37719h();
            String string = c9464p6M38019x.m38131p().getString("previous_os_version", null);
            c9464p6M38019x.f35744a.m37996K().m38143l();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = c9464p6M38019x.m38131p().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            c9397l7.m37996K().m38143l();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            m38288t("auto", "_ou", bundle);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m38246I(InterfaceC9628z8 interfaceC9628z8) {
        InterfaceC9628z8 interfaceC9628z9;
        mo37719h();
        m37820j();
        if (interfaceC9628z8 != null && interfaceC9628z8 != (interfaceC9628z9 = this.f36027d)) {
            C9177s.m37512q(interfaceC9628z9 == null, "EventInterceptor already set.");
        }
        this.f36027d = interfaceC9628z8;
    }

    /* JADX INFO: renamed from: J */
    public final void m38247J(InterfaceC9213a9 interfaceC9213a9) {
        m37820j();
        C9177s.m37507l(interfaceC9213a9);
        if (this.f36028e.add(interfaceC9213a9)) {
            return;
        }
        this.f35744a.mo38001a().m37624r().m38561a("OnEventListener already registered");
    }

    /* JADX INFO: renamed from: K */
    public final void m38248K(InterfaceC9213a9 interfaceC9213a9) {
        m37820j();
        C9177s.m37507l(interfaceC9213a9);
        if (this.f36028e.remove(interfaceC9213a9)) {
            return;
        }
        this.f35744a.mo38001a().m37624r().m38561a("OnEventListener had not been registered");
    }

    /* JADX INFO: renamed from: L */
    public final int m38249L(String str) {
        C9177s.m37501f(str);
        this.f35744a.m38018w();
        return 25;
    }

    /* JADX INFO: renamed from: M */
    public final void m38250M(Bundle bundle) {
        m38251N(bundle, this.f35744a.mo38005e().mo46534a());
    }

    /* JADX INFO: renamed from: N */
    public final void m38251N(Bundle bundle, long j10) {
        C9177s.m37507l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f35744a.mo38001a().m37624r().m38561a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        C9177s.m37507l(bundle2);
        C9500r8.m38162b(bundle2, "app_id", String.class, null);
        C9500r8.m38162b(bundle2, "origin", String.class, null);
        C9500r8.m38162b(bundle2, "name", String.class, null);
        C9500r8.m38162b(bundle2, "value", Object.class, null);
        C9500r8.m38162b(bundle2, "trigger_event_name", String.class, null);
        C9500r8.m38162b(bundle2, "trigger_timeout", Long.class, 0L);
        C9500r8.m38162b(bundle2, "timed_out_event_name", String.class, null);
        C9500r8.m38162b(bundle2, "timed_out_event_params", Bundle.class, null);
        C9500r8.m38162b(bundle2, "triggered_event_name", String.class, null);
        C9500r8.m38162b(bundle2, "triggered_event_params", Bundle.class, null);
        C9500r8.m38162b(bundle2, "time_to_live", Long.class, 0L);
        C9500r8.m38162b(bundle2, "expired_event_name", String.class, null);
        C9500r8.m38162b(bundle2, "expired_event_params", Bundle.class, null);
        C9177s.m37501f(bundle2.getString("name"));
        C9177s.m37501f(bundle2.getString("origin"));
        C9177s.m37507l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j10);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.m37988C().m37810y0(string) != 0) {
            c9397l7.mo38001a().m37621o().m38562b("Invalid conditional user property name", c9397l7.m37989D().m38208c(string));
            return;
        }
        if (c9397l7.m37988C().m37809y(string, obj) != 0) {
            c9397l7.mo38001a().m37621o().m38563c("Invalid conditional user property value", c9397l7.m37989D().m38208c(string), obj);
            return;
        }
        Object objM37811z = c9397l7.m37988C().m37811z(string, obj);
        if (objM37811z == null) {
            c9397l7.mo38001a().m37621o().m38563c("Unable to normalize conditional user property value", c9397l7.m37989D().m38208c(string), obj);
            return;
        }
        C9500r8.m38161a(bundle2, objM37811z);
        long j11 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            c9397l7.m38018w();
            if (j11 > 15552000000L || j11 < 1) {
                c9397l7.mo38001a().m37621o().m38563c("Invalid conditional user property timeout", c9397l7.m37989D().m38208c(string), Long.valueOf(j11));
                return;
            }
        }
        long j12 = bundle2.getLong("time_to_live");
        c9397l7.m38018w();
        if (j12 > 15552000000L || j12 < 1) {
            c9397l7.mo38001a().m37621o().m38563c("Invalid conditional user property time to live", c9397l7.m37989D().m38208c(string), Long.valueOf(j12));
        } else {
            c9397l7.mo38002b().m37951t(new RunnableC9517s9(this, bundle2));
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m38252O(String str, String str2, Bundle bundle) {
        C9397l7 c9397l7 = this.f35744a;
        long jMo46534a = c9397l7.mo38005e().mo46534a();
        C9177s.m37501f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jMo46534a);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        c9397l7.mo38002b().m37951t(new RunnableC9533t9(this, bundle2));
    }

    /* JADX INFO: renamed from: P */
    public final ArrayList m38253P(String str, String str2) {
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.mo38002b().m37947p()) {
            c9397l7.mo38001a().m37621o().m38561a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        c9397l7.mo38003c();
        if (C9288f.m37717a()) {
            c9397l7.mo38001a().m37621o().m38561a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f35744a.mo38002b().m37952u(atomicReference, 5000L, "get conditional user properties", new RunnableC9549u9(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return C9304ff.m37751h0(list);
        }
        c9397l7.mo38001a().m37621o().m38562b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    /* JADX INFO: renamed from: Q */
    public final String m38254Q() {
        C9317gb c9317gbM38103u = this.f35744a.m37994I().m38103u();
        if (c9317gbM38103u != null) {
            return c9317gbM38103u.f35366a;
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    public final String m38255R() {
        C9317gb c9317gbM38103u = this.f35744a.m37994I().m38103u();
        if (c9317gbM38103u != null) {
            return c9317gbM38103u.f35367b;
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public final String m38256S() {
        try {
            return C9300fb.m37742a(this.f35744a.mo38004d(), "google_app_id", this.f35744a.m37993H());
        } catch (IllegalStateException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("getGoogleAppId failed with exception", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ void m38257T(SharedPreferences sharedPreferences, String str) {
        C9397l7 c9397l7 = this.f35744a;
        if (!c9397l7.m38018w().m38036H(null, C9277e5.f35219a1)) {
            if (Objects.equals(str, "IABTCF_TCString")) {
                c9397l7.mo38001a().m37629w().m38561a("IABTCF_TCString change picked up in listener.");
                ((AbstractC9619z) C9177s.m37507l(this.f36045v)).m38556b(500L);
                return;
            }
            return;
        }
        if (Objects.equals(str, "IABTCF_TCString") || Objects.equals(str, "IABTCF_gdprApplies") || Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
            c9397l7.mo38001a().m37629w().m38561a("IABTCF_TCString change picked up in listener.");
            ((AbstractC9619z) C9177s.m37507l(this.f36045v)).m38556b(500L);
        }
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ void m38258U(Bundle bundle) {
        Bundle bundle2;
        int i10;
        if (bundle.isEmpty()) {
            bundle2 = bundle;
        } else {
            C9397l7 c9397l7 = this.f35744a;
            bundle2 = new Bundle(c9397l7.m38019x().f35813z.m37978a());
            Iterator<String> it = bundle.keySet().iterator();
            while (true) {
                i10 = 0;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Object obj = bundle.get(next);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    if (c9397l7.m37988C().m37759B0(obj)) {
                        c9397l7.m37988C().m37758B(this.f36046w, null, 27, null, null, 0);
                    }
                    c9397l7.mo38001a().m37626t().m38563c("Invalid default event parameter type. Name, value", next, obj);
                } else if (C9304ff.m37748N(next)) {
                    c9397l7.mo38001a().m37626t().m38562b("Invalid default event parameter name. Name", next);
                } else if (obj == null) {
                    bundle2.remove(next);
                } else if (c9397l7.m37988C().m37760C0("param", next, c9397l7.m38018w().m38057x(null, false), obj)) {
                    c9397l7.m37988C().m37756A(bundle2, next, obj);
                }
            }
            c9397l7.m37988C();
            int iM38055v = c9397l7.m38018w().m38055v();
            if (bundle2.size() > iM38055v) {
                for (String str : new TreeSet(bundle2.keySet())) {
                    i10++;
                    if (i10 > iM38055v) {
                        bundle2.remove(str);
                    }
                }
                c9397l7.m37988C().m37758B(this.f36046w, null, 26, null, null, 0);
                c9397l7.mo38001a().m37626t().m38561a("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        C9397l7 c9397l8 = this.f35744a;
        c9397l8.m38019x().f35813z.m37979b(bundle2);
        if (!bundle.isEmpty() || c9397l8.m38018w().m38036H(null, C9277e5.f35212X0)) {
            this.f35744a.m37995J().m38536v(bundle2);
        }
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m38259V(int i10) {
        if (this.f36034k == null) {
            this.f36034k = new C9332h9(this, this.f35744a);
        }
        this.f36034k.m38556b(((long) i10) * 1000);
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m38260W(Boolean bool, boolean z10) {
        m38269f0(bool, true);
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m38261X(C9564v8 c9564v8, long j10, boolean z10, boolean z11) {
        mo37719h();
        m37820j();
        C9397l7 c9397l7 = this.f35744a;
        C9564v8 c9564v8M38138w = c9397l7.m38019x().m38138w();
        if (j10 <= this.f36040q && C9564v8.m38226u(c9564v8M38138w.m38227b(), c9564v8.m38227b())) {
            c9397l7.mo38001a().m37627u().m38562b("Dropped out-of-date consent setting, proposed settings", c9564v8);
            return;
        }
        C9464p6 c9464p6M38019x = c9397l7.m38019x();
        C9397l7 c9397l8 = c9464p6M38019x.f35744a;
        c9464p6M38019x.mo37719h();
        int iM38227b = c9564v8.m38227b();
        if (!c9464p6M38019x.m38137v(iM38227b)) {
            c9397l7.mo38001a().m37627u().m38562b("Lower precedence consent source ignored, proposed source", Integer.valueOf(c9564v8.m38227b()));
            return;
        }
        C9397l7 c9397l9 = this.f35744a;
        SharedPreferences.Editor editorEdit = c9464p6M38019x.m38131p().edit();
        editorEdit.putString("consent_settings", c9564v8.m38230l());
        editorEdit.putInt("consent_source", iM38227b);
        editorEdit.apply();
        c9397l7.mo38001a().m37629w().m38562b("Setting storage consent(FE)", c9564v8);
        this.f36040q = j10;
        if (c9397l9.m37995J().m38495D()) {
            c9397l9.m37995J().m38516Z(z10);
        } else {
            c9397l9.m37995J().m38515Y(z10);
        }
        if (z11) {
            c9397l9.m37995J().m38531q(new AtomicReference());
        }
    }

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ void m38263Z(boolean z10) {
        this.f36032i = false;
    }

    /* JADX INFO: renamed from: a0 */
    public final /* synthetic */ int m38264a0() {
        return this.f36033j;
    }

    /* JADX INFO: renamed from: b0 */
    public final /* synthetic */ void m38265b0(int i10) {
        this.f36033j = i10;
    }

    /* JADX INFO: renamed from: c0 */
    public final /* synthetic */ AbstractC9619z m38266c0() {
        return this.f36043t;
    }

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ int m38267d0(Throwable th2) {
        String message = th2.getMessage();
        this.f36037n = false;
        if (message == null) {
            return 2;
        }
        if (!(th2 instanceof IllegalStateException) && !message.contains("garbage collected") && !th2.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th2 instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (!message.contains("Background")) {
            return 1;
        }
        this.f36037n = true;
        return 1;
    }

    /* JADX INFO: renamed from: e0 */
    public final EnumC9266db m38268e0(final C9218ae c9218ae) {
        try {
            URL url = new URI(c9218ae.f35010h).toURL();
            final AtomicReference atomicReference = new AtomicReference();
            String strM38123s = this.f35744a.m37997L().m38123s();
            C9397l7 c9397l7 = this.f35744a;
            C9625z5 c9625z5M37629w = c9397l7.mo38001a().m37629w();
            Long lValueOf = Long.valueOf(c9218ae.f35008f);
            c9625z5M37629w.m38564d("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, c9218ae.f35010h, Integer.valueOf(c9218ae.f35009g.length));
            if (!TextUtils.isEmpty(c9218ae.f35014l)) {
                c9397l7.mo38001a().m37629w().m38563c("[sgtm] Uploading data from app. row_id", lValueOf, c9218ae.f35014l);
            }
            HashMap map = new HashMap();
            Bundle bundle = c9218ae.f35011i;
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    map.put(str, string);
                }
            }
            C9215ab c9215abM37991F = c9397l7.m37991F();
            byte[] bArr = c9218ae.f35009g;
            InterfaceC9598xa interfaceC9598xa = new InterfaceC9598xa() { // from class: ob.ja
                /* JADX WARN: Code duplicated, block: B:10:0x0016  */
                /* JADX WARN: Code duplicated, block: B:11:0x002e A[PHI: r8
                  0x002e: PHI (r8v7 int) = (r8v1 int), (r8v0 int) binds: [B:9:0x0014, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:13:0x0064  */
                /* JADX WARN: Code duplicated, block: B:14:0x0067  */
                @Override // p331ob.InterfaceC9598xa
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo37975a(String str2, int i10, Throwable th2, byte[] bArr2, Map map2) {
                    EnumC9266db enumC9266db;
                    C9566va c9566va = this.f35552a;
                    c9566va.mo37719h();
                    C9218ae c9218ae2 = c9218ae;
                    if (i10 == 200 || i10 == 204) {
                        if (th2 == null) {
                            c9566va.f35744a.mo38001a().m37629w().m38562b("[sgtm] Upload succeeded for row_id", Long.valueOf(c9218ae2.f35008f));
                            enumC9266db = EnumC9266db.SUCCESS;
                        } else {
                            c9566va.f35744a.mo38001a().m37624r().m38564d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(c9218ae2.f35008f), Integer.valueOf(i10), th2);
                            if (Arrays.asList(((String) C9277e5.f35269u.m37699b(null)).split(",")).contains(String.valueOf(i10))) {
                                enumC9266db = EnumC9266db.BACKOFF;
                            } else {
                                enumC9266db = EnumC9266db.FAILURE;
                            }
                        }
                    } else if (i10 == 304) {
                        i10 = 304;
                        if (th2 == null) {
                            c9566va.f35744a.mo38001a().m37629w().m38562b("[sgtm] Upload succeeded for row_id", Long.valueOf(c9218ae2.f35008f));
                            enumC9266db = EnumC9266db.SUCCESS;
                        } else {
                            c9566va.f35744a.mo38001a().m37624r().m38564d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(c9218ae2.f35008f), Integer.valueOf(i10), th2);
                            if (Arrays.asList(((String) C9277e5.f35269u.m37699b(null)).split(",")).contains(String.valueOf(i10))) {
                                enumC9266db = EnumC9266db.BACKOFF;
                            } else {
                                enumC9266db = EnumC9266db.FAILURE;
                            }
                        }
                    } else {
                        c9566va.f35744a.mo38001a().m37624r().m38564d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(c9218ae2.f35008f), Integer.valueOf(i10), th2);
                        if (Arrays.asList(((String) C9277e5.f35269u.m37699b(null)).split(",")).contains(String.valueOf(i10))) {
                            enumC9266db = EnumC9266db.BACKOFF;
                        } else {
                            enumC9266db = EnumC9266db.FAILURE;
                        }
                    }
                    AtomicReference atomicReference2 = atomicReference;
                    C9616yc c9616ycM37995J = c9566va.f35744a.m37995J();
                    long j10 = c9218ae2.f35008f;
                    c9616ycM37995J.m38527k0(new C9305g(j10, enumC9266db.zza(), c9218ae2.f35013k));
                    c9566va.f35744a.mo38001a().m37629w().m38563c("[sgtm] Updated status for row_id", Long.valueOf(j10), enumC9266db);
                    synchronized (atomicReference2) {
                        atomicReference2.set(enumC9266db);
                        atomicReference2.notifyAll();
                    }
                }
            };
            c9215abM37991F.m38143l();
            C9177s.m37507l(url);
            C9177s.m37507l(bArr);
            C9177s.m37507l(interfaceC9598xa);
            c9215abM37991F.f35744a.mo38002b().m37954w(new RunnableC9630za(c9215abM37991F, strM38123s, url, bArr, map, interfaceC9598xa));
            try {
                C9397l7 c9397l8 = c9397l7.m37988C().f35744a;
                long jMo46534a = c9397l8.mo38005e().mo46534a() + 60000;
                synchronized (atomicReference) {
                    for (long jMo46534a2 = 60000; atomicReference.get() == null && jMo46534a2 > 0; jMo46534a2 = jMo46534a - c9397l8.mo38005e().mo46534a()) {
                        try {
                            atomicReference.wait(jMo46534a2);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (InterruptedException unused) {
                this.f35744a.mo38001a().m37624r().m38561a("[sgtm] Interrupted waiting for uploading batch");
            }
            return atomicReference.get() == null ? EnumC9266db.UNKNOWN : (EnumC9266db) atomicReference.get();
        } catch (MalformedURLException | URISyntaxException e10) {
            this.f35744a.mo38001a().m37621o().m38564d("[sgtm] Bad upload url for row_id", c9218ae.f35010h, Long.valueOf(c9218ae.f35008f), e10);
            return EnumC9266db.FAILURE;
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m38269f0(Boolean bool, boolean z10) {
        mo37719h();
        m37820j();
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38001a().m37628v().m38562b("Setting app measurement enabled (FE)", bool);
        c9397l7.m38019x().m38134s(bool);
        if (z10) {
            C9464p6 c9464p6M38019x = c9397l7.m38019x();
            C9397l7 c9397l8 = c9464p6M38019x.f35744a;
            c9464p6M38019x.mo37719h();
            SharedPreferences.Editor editorEdit = c9464p6M38019x.m38131p().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.f35744a.m38010j() || !(bool == null || bool.booleanValue())) {
            m38262Y();
        }
    }

    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final void m38262Y() {
        C9566va c9566va;
        mo37719h();
        C9397l7 c9397l7 = this.f35744a;
        String strM38088a = c9397l7.m38019x().f35801n.m38088a();
        if (strM38088a == null) {
            c9566va = this;
        } else if ("unset".equals(strM38088a)) {
            c9566va = this;
            c9566va.m38239B(Payload.TYPE_APP, "_npa", null, c9397l7.mo38005e().mo46534a());
        } else {
            m38239B(Payload.TYPE_APP, "_npa", Long.valueOf(true != "true".equals(strM38088a) ? 0L : 1L), c9397l7.mo38005e().mo46534a());
            c9566va = this;
        }
        if (!c9566va.f35744a.m38007g() || !c9566va.f36042s) {
            c9397l7.mo38001a().m37628v().m38561a("Updating Scion state (FE)");
            c9566va.f35744a.m37995J().m38514X();
        } else {
            c9397l7.mo38001a().m37628v().m38561a("Recording app launch after enabling measurement for the first time (FE)");
            m38245H();
            c9566va.f35744a.m38021z().f35862e.m38146a();
            c9397l7.mo38002b().m37951t(new RunnableC9365j9(this));
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m38271h0() {
        C9397l7 c9397l7 = this.f35744a;
        if (!(c9397l7.mo38004d().getApplicationContext() instanceof Application) || this.f36026c == null) {
            return;
        }
        ((Application) c9397l7.mo38004d().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f36026c);
    }

    /* JADX INFO: renamed from: i0 */
    public final Boolean m38272i0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f35744a.mo38002b().m37952u(atomicReference, 15000L, "boolean test flag value", new RunnableC9467p9(this, atomicReference));
    }

    /* JADX INFO: renamed from: j0 */
    public final String m38273j0() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f35744a.mo38002b().m37952u(atomicReference, 15000L, "String test flag value", new RunnableC9613y9(this, atomicReference));
    }

    /* JADX INFO: renamed from: k0 */
    public final Long m38274k0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f35744a.mo38002b().m37952u(atomicReference, 15000L, "long test flag value", new RunnableC9629z9(this, atomicReference));
    }

    /* JADX INFO: renamed from: l0 */
    public final Integer m38275l0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f35744a.mo38002b().m37952u(atomicReference, 15000L, "int test flag value", new RunnableC9214aa(this, atomicReference));
    }

    @Override // p331ob.AbstractC9311g5
    /* JADX INFO: renamed from: m */
    public final boolean mo37679m() {
        return false;
    }

    /* JADX INFO: renamed from: m0 */
    public final Double m38276m0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f35744a.mo38002b().m37952u(atomicReference, 15000L, "double test flag value", new RunnableC9231ba(this, atomicReference));
    }

    /* JADX INFO: renamed from: n0 */
    public final void m38277n0(Boolean bool) {
        m37820j();
        this.f35744a.mo38002b().m37951t(new RunnableC9248ca(this, bool));
    }

    /* JADX INFO: renamed from: o */
    public final void m38278o(C9564v8 c9564v8) {
        mo37719h();
        boolean z10 = (c9564v8.m38232o(EnumC9548u8.ANALYTICS_STORAGE) && c9564v8.m38232o(EnumC9548u8.AD_STORAGE)) || this.f35744a.m37995J().m38494C();
        C9397l7 c9397l7 = this.f35744a;
        if (z10 != c9397l7.m38010j()) {
            c9397l7.m38009i(z10);
            C9464p6 c9464p6M38019x = this.f35744a.m38019x();
            C9397l7 c9397l8 = c9464p6M38019x.f35744a;
            c9464p6M38019x.mo37719h();
            Boolean boolValueOf = c9464p6M38019x.m38131p().contains("measurement_enabled_from_api") ? Boolean.valueOf(c9464p6M38019x.m38131p().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z10 || boolValueOf == null || boolValueOf.booleanValue()) {
                m38269f0(Boolean.valueOf(z10), false);
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m38279o0(Bundle bundle, int i10, long j10) {
        Object obj;
        String string;
        m37820j();
        C9564v8 c9564v8 = C9564v8.f36018c;
        EnumC9548u8[] enumC9548u8ArrM38190b = EnumC9532t8.STORAGE.m38190b();
        int length = enumC9548u8ArrM38190b.length;
        int i11 = 0;
        while (true) {
            obj = null;
            if (i11 >= length) {
                break;
            }
            String str = enumC9548u8ArrM38190b[i11].f35992a;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i11++;
        }
        if (obj != null) {
            C9397l7 c9397l7 = this.f35744a;
            c9397l7.mo38001a().m37626t().m38562b("Ignoring invalid consent setting", obj);
            c9397l7.mo38001a().m37626t().m38561a("Valid consent values are 'granted', 'denied'");
        }
        boolean zM37947p = this.f35744a.mo38002b().m37947p();
        C9564v8 c9564v8M38219e = C9564v8.m38219e(bundle, i10);
        if (c9564v8M38219e.m38228c()) {
            m38283q0(c9564v8M38219e, zM37947p);
        }
        C9204a0 c9204a0M37552h = C9204a0.m37552h(bundle, i10);
        if (c9204a0M37552h.m37556d()) {
            m38281p0(c9204a0M37552h, zM37947p);
        }
        Boolean boolM37553i = C9204a0.m37553i(bundle);
        if (boolM37553i != null) {
            String str2 = i10 == -30 ? "tcf" : Payload.TYPE_APP;
            if (zM37947p) {
                m38239B(str2, "allow_personalized_ads", boolM37553i.toString(), j10);
            } else {
                m38299z(str2, "allow_personalized_ads", boolM37553i.toString(), false, j10);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m38280p(String str, String str2, Bundle bundle) {
        m38282q(str, str2, bundle, true, true, this.f35744a.mo38005e().mo46534a());
    }

    /* JADX INFO: renamed from: p0 */
    public final void m38281p0(C9204a0 c9204a0, boolean z10) {
        RunnableC9265da runnableC9265da = new RunnableC9265da(this, c9204a0);
        if (!z10) {
            this.f35744a.mo38002b().m37951t(runnableC9265da);
        } else {
            mo37719h();
            runnableC9265da.run();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m38282q(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            this.f35744a.m37994I().m38101s(bundle2, j10);
            return;
        }
        boolean z12 = true;
        if (z11 && this.f36027d != null && !C9304ff.m37748N(str2)) {
            z12 = false;
        }
        boolean z13 = z12;
        if (str == null) {
            str = Payload.TYPE_APP;
        }
        m38296x(str, str2, j10, bundle2, z11, z13, z10, null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:56:0x00d0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: q0 */
    public final void m38283q0(p331ob.C9564v8 r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p331ob.C9566va.m38283q0(ob.v8, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final void m38284r() {
        C9505rd c9505rd;
        C9505rd c9505rd2;
        EnumC2187t9 enumC2187t9;
        mo37719h();
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38001a().m37628v().m38561a("Handle tcf update.");
        SharedPreferences sharedPreferencesM38132q = c9397l7.m38019x().m38132q();
        HashMap map = new HashMap();
        C9260d5 c9260d5 = C9277e5.f35219a1;
        if (((Boolean) c9260d5.m37699b(null)).booleanValue()) {
            AbstractC7148t abstractC7148t = C9537td.f35966a;
            EnumC2169s9 enumC2169s9 = EnumC2169s9.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            EnumC9521sd enumC9521sd = EnumC9521sd.CONSENT;
            Map.Entry entryM38213a = C9550ua.m38213a(enumC2169s9, enumC9521sd);
            int i10 = 2;
            EnumC2169s9 enumC2169s10 = EnumC2169s9.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            int i11 = 1;
            EnumC9521sd enumC9521sd2 = EnumC9521sd.FLEXIBLE_LEGITIMATE_INTEREST;
            AbstractC7150u abstractC7150uM29883n = AbstractC7150u.m29883n(entryM38213a, C9550ua.m38213a(enumC2169s10, enumC9521sd2), C9550ua.m38213a(EnumC2169s9.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, enumC9521sd), C9550ua.m38213a(EnumC2169s9.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, enumC9521sd), C9550ua.m38213a(EnumC2169s9.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, enumC9521sd2), C9550ua.m38213a(EnumC2169s9.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, enumC9521sd2), C9550ua.m38213a(EnumC2169s9.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, enumC9521sd2));
            AbstractC7154w abstractC7154wM29902t = AbstractC7154w.m29902t("CH");
            char[] cArr = new char[5];
            boolean zContains = sharedPreferencesM38132q.contains("IABTCF_TCString");
            int iM38192b = C9537td.m38192b(sharedPreferencesM38132q, "IABTCF_CmpSdkID");
            int iM38192b2 = C9537td.m38192b(sharedPreferencesM38132q, "IABTCF_PolicyVersion");
            int iM38192b3 = C9537td.m38192b(sharedPreferencesM38132q, "IABTCF_gdprApplies");
            int iM38192b4 = C9537td.m38192b(sharedPreferencesM38132q, "IABTCF_PurposeOneTreatment");
            int iM38192b5 = C9537td.m38192b(sharedPreferencesM38132q, "IABTCF_EnableAdvertiserConsentMode");
            String strM38191a = C9537td.m38191a(sharedPreferencesM38132q, "IABTCF_PublisherCC");
            AbstractC7150u.a aVarM29875a = AbstractC7150u.m29875a();
            AbstractC7159y0 it = abstractC7150uM29883n.keySet().iterator();
            while (it.hasNext()) {
                EnumC2169s9 enumC2169s11 = (EnumC2169s9) it.next();
                int iZza = enumC2169s11.zza();
                StringBuilder sb2 = new StringBuilder(String.valueOf(iZza).length() + 28);
                sb2.append("IABTCF_PublisherRestrictions");
                sb2.append(iZza);
                String strM38191a2 = C9537td.m38191a(sharedPreferencesM38132q, sb2.toString());
                if (TextUtils.isEmpty(strM38191a2) || strM38191a2.length() < 755) {
                    enumC2187t9 = EnumC2187t9.PURPOSE_RESTRICTION_UNDEFINED;
                } else {
                    int iDigit = Character.digit(strM38191a2.charAt(754), 10);
                    if (iDigit < 0 || iDigit > EnumC2187t9.values().length || iDigit == 0) {
                        enumC2187t9 = EnumC2187t9.PURPOSE_RESTRICTION_NOT_ALLOWED;
                    } else if (iDigit != i11) {
                        enumC2187t9 = iDigit != i10 ? EnumC2187t9.PURPOSE_RESTRICTION_UNDEFINED : EnumC2187t9.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                    } else {
                        enumC2187t9 = EnumC2187t9.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    }
                }
                aVarM29875a.mo29804f(enumC2169s11, enumC2187t9);
                i10 = 2;
                i11 = 1;
            }
            AbstractC7150u abstractC7150uMo29803c = aVarM29875a.mo29803c();
            String strM38191a3 = C9537td.m38191a(sharedPreferencesM38132q, "IABTCF_PurposeConsents");
            String strM38191a4 = C9537td.m38191a(sharedPreferencesM38132q, "IABTCF_VendorConsents");
            boolean z10 = !TextUtils.isEmpty(strM38191a4) && strM38191a4.length() >= 755 && strM38191a4.charAt(754) == '1';
            String strM38191a5 = C9537td.m38191a(sharedPreferencesM38132q, "IABTCF_PurposeLegitimateInterests");
            String strM38191a6 = C9537td.m38191a(sharedPreferencesM38132q, "IABTCF_VendorLegitimateInterests");
            boolean z11 = !TextUtils.isEmpty(strM38191a6) && strM38191a6.length() >= 755 && strM38191a6.charAt(754) == '1';
            cArr[0] = '2';
            c9505rd = new C9505rd(C9537td.m38194d(abstractC7150uM29883n, abstractC7150uMo29803c, abstractC7154wM29902t, cArr, iM38192b, iM38192b5, iM38192b3, iM38192b2, iM38192b4, strM38191a, strM38191a3, strM38191a5, z10, z11, zContains));
        } else {
            String strM38191a7 = C9537td.m38191a(sharedPreferencesM38132q, "IABTCF_VendorConsents");
            if (!BuildConfig.FLAVOR.equals(strM38191a7) && strM38191a7.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strM38191a7.charAt(754)));
            }
            int iM38192b6 = C9537td.m38192b(sharedPreferencesM38132q, "IABTCF_gdprApplies");
            if (iM38192b6 != -1) {
                map.put("gdprApplies", String.valueOf(iM38192b6));
            }
            int iM38192b7 = C9537td.m38192b(sharedPreferencesM38132q, "IABTCF_EnableAdvertiserConsentMode");
            if (iM38192b7 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(iM38192b7));
            }
            int iM38192b8 = C9537td.m38192b(sharedPreferencesM38132q, "IABTCF_PolicyVersion");
            if (iM38192b8 != -1) {
                map.put("PolicyVersion", String.valueOf(iM38192b8));
            }
            String strM38191a8 = C9537td.m38191a(sharedPreferencesM38132q, "IABTCF_PurposeConsents");
            if (!BuildConfig.FLAVOR.equals(strM38191a8)) {
                map.put("PurposeConsents", strM38191a8);
            }
            int iM38192b9 = C9537td.m38192b(sharedPreferencesM38132q, "IABTCF_CmpSdkID");
            if (iM38192b9 != -1) {
                map.put("CmpSdkID", String.valueOf(iM38192b9));
            }
            c9505rd = new C9505rd(map);
        }
        c9397l7.mo38001a().m37629w().m38562b("Tcf preferences read", c9505rd);
        if (!c9397l7.m38018w().m38036H(null, c9260d5)) {
            if (c9397l7.m38019x().m38139x(c9505rd)) {
                Bundle bundleM38164b = c9505rd.m38164b();
                c9397l7.mo38001a().m37629w().m38562b("Consent generated from Tcf", bundleM38164b);
                if (bundleM38164b != Bundle.EMPTY) {
                    m38279o0(bundleM38164b, -30, c9397l7.mo38005e().mo46534a());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", c9505rd.m38167e());
                m38288t("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        C9464p6 c9464p6M38019x = c9397l7.m38019x();
        c9464p6M38019x.mo37719h();
        String string = c9464p6M38019x.m38131p().getString("stored_tcf_param", BuildConfig.FLAVOR);
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            c9505rd2 = new C9505rd(map2);
        } else {
            for (String str : string.split(";")) {
                String[] strArrSplit = str.split("=");
                if (strArrSplit.length >= 2 && C9537td.f35966a.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            c9505rd2 = new C9505rd(map2);
        }
        if (c9397l7.m38019x().m38139x(c9505rd)) {
            Bundle bundleM38164b2 = c9505rd.m38164b();
            c9397l7.mo38001a().m37629w().m38562b("Consent generated from Tcf", bundleM38164b2);
            if (bundleM38164b2 != Bundle.EMPTY) {
                m38279o0(bundleM38164b2, -30, c9397l7.mo38005e().mo46534a());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfm", c9505rd.m38166d(c9505rd2));
            bundle2.putString("_tcfd2", c9505rd.m38165c());
            bundle2.putString("_tcfd", c9505rd.m38167e());
            m38288t("auto", "_tcf", bundle2);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m38285r0(Runnable runnable) {
        m37820j();
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.mo38002b().m37947p()) {
            c9397l7.mo38001a().m37621o().m38561a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        if (c9397l7.mo38002b().m37948q()) {
            c9397l7.mo38001a().m37621o().m38561a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        c9397l7.mo38003c();
        if (C9288f.m37717a()) {
            c9397l7.mo38001a().m37621o().m38561a("Cannot retrieve and upload batches from main thread");
            return;
        }
        c9397l7.mo38001a().m37629w().m38561a("[sgtm] Started client-side batch upload work.");
        boolean z10 = false;
        int size = 0;
        int i10 = 0;
        while (!z10) {
            c9397l7.mo38001a().m37629w().m38561a("[sgtm] Getting upload batches from service (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            c9397l7.mo38002b().m37952u(atomicReference, 10000L, "[sgtm] Getting upload batches", new Runnable() { // from class: ob.ta
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f35961a.f35744a.m37995J().m38526j0(atomicReference, C9252ce.m37685a(EnumC9283eb.SGTM_CLIENT));
                }
            });
            C9286ee c9286ee = (C9286ee) atomicReference.get();
            if (c9286ee == null) {
                break;
            }
            List list = c9286ee.f35309f;
            if (!list.isEmpty()) {
                c9397l7.mo38001a().m37629w().m38562b("[sgtm] Retrieved upload batches. count", Integer.valueOf(list.size()));
                size += list.size();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    EnumC9266db enumC9266dbM38268e0 = m38268e0((C9218ae) it.next());
                    if (enumC9266dbM38268e0 == EnumC9266db.SUCCESS) {
                        i10++;
                    } else if (enumC9266dbM38268e0 == EnumC9266db.BACKOFF) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                break;
            }
        }
        c9397l7.mo38001a().m37629w().m38563c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(size), Integer.valueOf(i10));
        runnable.run();
    }

    /* JADX INFO: renamed from: s */
    public final void m38286s() {
        mo37719h();
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38001a().m37628v().m38561a("Register tcfPrefChangeListener.");
        if (this.f36044u == null) {
            this.f36045v = new C9416m9(this, this.f35744a);
            this.f36044u = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ob.pa
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    this.f35822a.m38257T(sharedPreferences, str);
                }
            };
        }
        c9397l7.m38019x().m38132q().registerOnSharedPreferenceChangeListener(this.f36044u);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m38287s0(long j10) {
        mo37719h();
        if (this.f36035l == null) {
            this.f36035l = new C9281e9(this, this.f35744a);
        }
        this.f36035l.m38556b(j10);
    }

    /* JADX INFO: renamed from: t */
    public final void m38288t(String str, String str2, Bundle bundle) {
        mo37719h();
        m38290u(str, str2, this.f35744a.mo38005e().mo46534a(), bundle);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m38289t0() {
        mo37719h();
        AbstractC9619z abstractC9619z = this.f36035l;
        if (abstractC9619z != null) {
            abstractC9619z.m38558d();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m38290u(String str, String str2, long j10, Bundle bundle) {
        mo37719h();
        boolean z10 = true;
        if (this.f36027d != null && !C9304ff.m37748N(str2)) {
            z10 = false;
        }
        m38292v(str, str2, j10, bundle, true, z10, true, null);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m38291u0() {
        C2301zf.m11531a();
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.m38018w().m38036H(null, C9277e5.f35200R0)) {
            if (c9397l7.mo38002b().m37947p()) {
                c9397l7.mo38001a().m37621o().m38561a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            c9397l7.mo38003c();
            if (C9288f.m37717a()) {
                c9397l7.mo38001a().m37621o().m38561a("Cannot get trigger URIs from main thread");
                return;
            }
            m37820j();
            c9397l7.mo38001a().m37629w().m38561a("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            c9397l7.mo38002b().m37952u(atomicReference, 10000L, "get trigger URIs", new Runnable() { // from class: ob.la
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    C9566va c9566va = this.f35644a;
                    c9566va.f35744a.m37995J().m38525i0(atomicReference, c9566va.f35744a.m38019x().f35802o.m37978a());
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                c9397l7.mo38001a().m37623q().m38561a("Timed out waiting for get trigger URIs");
            } else {
                c9397l7.mo38002b().m37951t(new Runnable() { // from class: ob.ma
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        C9566va c9566va = this.f35676a;
                        c9566va.mo37719h();
                        if (Build.VERSION.SDK_INT < 30) {
                            return;
                        }
                        List<C9569vd> list2 = list;
                        SparseArray sparseArrayM38133r = c9566va.f35744a.m38019x().m38133r();
                        for (C9569vd c9569vd : list2) {
                            int i10 = c9569vd.f36056h;
                            if (!sparseArrayM38133r.contains(i10) || ((Long) sparseArrayM38133r.get(i10)).longValue() < c9569vd.f36055g) {
                                c9566va.m38295w0().add(c9569vd);
                            }
                        }
                        c9566va.m38297x0();
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public final void m38292v(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        boolean z13;
        int i10;
        C9397l7 c9397l7;
        long j11;
        long j12;
        String str4;
        long j13;
        Bundle[] bundleArr;
        String str5 = str;
        C9177s.m37501f(str5);
        C9177s.m37507l(bundle);
        mo37719h();
        m37820j();
        C9397l7 c9397l8 = this.f35744a;
        if (!c9397l8.m38007g()) {
            this.f35744a.mo38001a().m37628v().m38561a("Event not sent since app measurement is disabled");
            return;
        }
        List listM38127w = this.f35744a.m37997L().m38127w();
        if (listM38127w != null && !listM38127w.contains(str2)) {
            this.f35744a.mo38001a().m37628v().m38563c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.f36029f) {
            this.f36029f = true;
            try {
                try {
                    (!c9397l8.m37992G() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f35744a.mo38004d().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f35744a.mo38004d());
                } catch (Exception e10) {
                    this.f35744a.mo38001a().m37624r().m38562b("Failed to invoke Tag Manager's initialize() method", e10);
                }
            } catch (ClassNotFoundException unused) {
                this.f35744a.mo38001a().m37627u().m38561a("Tag Manager is not found and thus will not be used");
            }
        }
        C9397l7 c9397l9 = this.f35744a;
        if (!c9397l9.m38018w().m38036H(null, C9277e5.f35237g1) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            c9397l9.mo38003c();
            m38239B("auto", "_lgclid", bundle.getString("gclid"), c9397l9.mo38005e().mo46534a());
        }
        C9566va c9566va = this;
        c9397l9.mo38003c();
        if (z10 && C9304ff.m37750U(str2)) {
            c9397l9.m37988C().m37805w(bundle, c9397l9.m38019x().f35813z.m37978a());
        }
        if (!z12) {
            c9397l9.mo38003c();
            if (!"_iap".equals(str2)) {
                C9397l7 c9397l10 = c9566va.f35744a;
                C9304ff c9304ffM37988C = c9397l10.m37988C();
                int i11 = 2;
                if (c9304ffM37988C.m37800t0("event", str2)) {
                    if (c9304ffM37988C.m37804v0("event", C9580w8.f36117a, C9580w8.f36118b, str2)) {
                        c9304ffM37988C.f35744a.m38018w();
                        if (c9304ffM37988C.m37806w0("event", 40, str2)) {
                            i11 = 0;
                        }
                    } else {
                        i11 = 13;
                    }
                }
                if (i11 != 0) {
                    c9397l9.mo38001a().m37623q().m38562b("Invalid public event name. Event will not be logged (FE)", c9397l9.m37989D().m38206a(str2));
                    C9304ff c9304ffM37988C2 = c9397l10.m37988C();
                    c9397l10.m38018w();
                    c9397l10.m37988C().m37758B(c9566va.f36046w, null, i11, "_ev", c9304ffM37988C2.m37794q(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        c9397l9.mo38003c();
        C9397l7 c9397l11 = c9566va.f35744a;
        C9317gb c9317gbM38099q = c9397l11.m37994I().m38099q(false);
        if (c9317gbM38099q != null && !bundle.containsKey("_sc")) {
            c9317gbM38099q.f35369d = true;
        }
        C9304ff.m37753k0(c9317gbM38099q, bundle, z10 && !z12);
        boolean zEquals = "am".equals(str5);
        boolean zM37748N = C9304ff.m37748N(str2);
        if (!z10 || c9566va.f36027d == null || zM37748N) {
            z13 = zEquals;
        } else {
            if (!zEquals) {
                c9397l9.mo38001a().m37628v().m38563c("Passing event to registered event handler (FE)", c9397l9.m37989D().m38206a(str2), c9397l9.m37989D().m38210e(bundle));
                C9177s.m37507l(c9566va.f36027d);
                c9566va.f36027d.mo38113a(str5, str2, bundle, j10);
                return;
            }
            z13 = true;
        }
        C9397l7 c9397l12 = c9566va.f35744a;
        if (c9397l12.m38013m()) {
            int iM37808x0 = c9397l9.m37988C().m37808x0(str2);
            if (iM37808x0 != 0) {
                c9397l9.mo38001a().m37623q().m38562b("Invalid event name. Event will not be logged (FE)", c9397l9.m37989D().m38206a(str2));
                C9304ff c9304ffM37988C3 = c9397l9.m37988C();
                c9397l9.m38018w();
                c9397l12.m37988C().m37758B(c9566va.f36046w, str3, iM37808x0, "_ev", c9304ffM37988C3.m37794q(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleM37799t = c9397l9.m37988C().m37799t(str3, str2, bundle, C12000f.m46538b("_o", "_sn", "_sc", "_si"), z12);
            C9177s.m37507l(bundleM37799t);
            c9397l9.mo38003c();
            if (c9397l11.m37994I().m38099q(false) == null || !"_ae".equals(str2)) {
                i10 = 0;
                c9397l7 = c9397l11;
                j11 = 0;
            } else {
                C9454od c9454od = c9397l11.m38021z().f35863f;
                j11 = 0;
                long jMo46535b = c9454od.f35765d.f35744a.mo38005e().mo46535b();
                i10 = 0;
                c9397l7 = c9397l11;
                long j14 = jMo46535b - c9454od.f35763b;
                c9454od.f35763b = jMo46535b;
                if (j14 > 0) {
                    c9397l9.m37988C().m37778Z(bundleM37799t, j14);
                }
            }
            if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                C9304ff c9304ffM37988C4 = c9397l9.m37988C();
                String string = bundleM37799t.getString("_ffr");
                if (C12009o.m46567a(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                C9397l7 c9397l13 = c9304ffM37988C4.f35744a;
                if (Objects.equals(string, c9397l13.m38019x().f35810w.m38088a())) {
                    c9397l13.mo38001a().m37628v().m38561a("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                c9397l13.m38019x().f35810w.m38089b(string);
            } else if ("_ae".equals(str2)) {
                String strM38088a = c9397l9.m37988C().f35744a.m38019x().f35810w.m38088a();
                if (!TextUtils.isEmpty(strM38088a)) {
                    bundleM37799t.putString("_ffr", strM38088a);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleM37799t);
            boolean zM38153p = c9397l9.m38018w().m38036H(null, C9277e5.f35208V0) ? c9397l7.m38021z().m38153p() : c9397l9.m38019x().f35807t.m37976a();
            if (c9397l9.m38019x().f35804q.m38061a() > j11 && c9397l9.m38019x().m38129A(j10) && zM38153p) {
                c9397l9.mo38001a().m37629w().m38561a("Current session is expired, remove the session number, ID, and engagement time");
                str4 = "_ae";
                j12 = j11;
                m38239B("auto", "_sid", null, c9397l9.mo38005e().mo46534a());
                m38239B("auto", "_sno", null, c9397l9.mo38005e().mo46534a());
                m38239B("auto", "_se", null, c9397l9.mo38005e().mo46534a());
                c9566va = this;
                c9397l9.m38019x().f35805r.m38062b(j12);
            } else {
                j12 = j11;
                str4 = "_ae";
            }
            if (bundleM37799t.getLong("extend_session", j12) == 1) {
                c9397l9.mo38001a().m37629w().m38561a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                j13 = j10;
                c9397l12.m38021z().f35862e.m38147b(j13, true);
            } else {
                j13 = j10;
            }
            ArrayList arrayList2 = new ArrayList(bundleM37799t.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i12 = i10; i12 < size; i12++) {
                String str6 = (String) arrayList2.get(i12);
                if (str6 != null) {
                    c9397l9.m37988C();
                    Object obj = bundleM37799t.get(str6);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[1];
                        bundleArr[i10] = (Bundle) obj;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleM37799t.putParcelableArray(str6, bundleArr);
                    }
                }
            }
            int i13 = i10;
            while (i13 < arrayList.size()) {
                Bundle bundleM37770Q = (Bundle) arrayList.get(i13);
                String str7 = i13 != 0 ? "_ep" : str2;
                bundleM37770Q.putString("_o", str5);
                if (z11) {
                    bundleM37770Q = c9397l9.m37988C().m37770Q(bundleM37770Q, null);
                }
                Bundle bundle2 = bundleM37770Q;
                c9397l7.m37995J().m38519c0(new C9340i0(str7, new C9306g0(bundle2), str5, j13), str3);
                if (!z13) {
                    Iterator it = c9566va.f36028e.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC9213a9) it.next()).mo37563a(str, str2, new Bundle(bundle2), j10);
                    }
                }
                i13++;
                str5 = str;
                j13 = j10;
            }
            c9397l9.mo38003c();
            if (c9397l7.m37994I().m38099q(i10) == null || !str4.equals(str2)) {
                return;
            }
            c9397l7.m38021z().f35863f.m38112d(true, true, c9397l9.mo38005e().mo46535b());
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m38293v0() {
        return this.f36037n;
    }

    /* JADX INFO: renamed from: w */
    public final void m38294w(String str, String str2, Bundle bundle, String str3) {
        C9397l7.m37981q();
        m38296x("auto", str2, this.f35744a.mo38005e().mo46534a(), bundle, false, true, true, str3);
    }

    @TargetApi(BacktraceMetrics.defaultTimeIntervalInMin)
    /* JADX INFO: renamed from: w0 */
    public final PriorityQueue m38295w0() {
        if (this.f36036m == null) {
            this.f36036m = new PriorityQueue(Comparator.comparing(new Function() { // from class: ob.na
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return Long.valueOf(((C9569vd) obj).f36055g);
                }
            }, new Comparator() { // from class: ob.oa
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Object obj, Object obj2) {
                    return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            }));
        }
        return this.f36036m;
    }

    /* JADX INFO: renamed from: x */
    public final void m38296x(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        String[] strArr = C9304ff.f35341i;
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i10 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i10 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i10];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i10] = new Bundle((Bundle) parcelable);
                        }
                        i10++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i10 < list.size()) {
                        Object obj2 = list.get(i10);
                        if (obj2 instanceof Bundle) {
                            list.set(i10, new Bundle((Bundle) obj2));
                        }
                        i10++;
                    }
                }
            }
        }
        this.f35744a.mo38002b().m37951t(new RunnableC9433n9(this, str, str2, j10, bundle2, z10, z11, z12, str3));
    }

    @TargetApi(BacktraceMetrics.defaultTimeIntervalInMin)
    /* JADX INFO: renamed from: x0 */
    public final void m38297x0() {
        C9569vd c9569vd;
        mo37719h();
        this.f36037n = false;
        if (m38295w0().isEmpty() || this.f36032i || (c9569vd = (C9569vd) m38295w0().poll()) == null) {
            return;
        }
        C9397l7 c9397l7 = this.f35744a;
        AbstractC10879a abstractC10879aM37763H = c9397l7.m37988C().m37763H();
        if (abstractC10879aM37763H != null) {
            this.f36032i = true;
            C9625z5 c9625z5M37629w = c9397l7.mo38001a().m37629w();
            String str = c9569vd.f36054f;
            c9625z5M37629w.m38562b("Registering trigger URI", str);
            InterfaceFutureC10017x<Unit> interfaceFutureC10017xMo42992c = abstractC10879aM37763H.mo42992c(Uri.parse(str));
            if (interfaceFutureC10017xMo42992c != null) {
                C10012s.m40062a(interfaceFutureC10017xMo42992c, new C9315g9(this, c9569vd), new ExecutorC9298f9(this));
            } else {
                this.f36032i = false;
                m38295w0().add(c9569vd);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m38298y(String str, String str2, Object obj, boolean z10) {
        m38299z("auto", "_ldl", obj, true, this.f35744a.mo38005e().mo46534a());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    /* JADX INFO: renamed from: z */
    public final void m38299z(String str, String str2, Object obj, boolean z10, long j10) {
        int i10;
        int iM37810y0;
        String str3;
        C9397l7 c9397l7;
        int iM37809y;
        Object objM37811z;
        if (!z10) {
            C9304ff c9304ffM37988C = this.f35744a.m37988C();
            if (!c9304ffM37988C.m37800t0("user property", str2)) {
                i10 = 6;
            } else if (c9304ffM37988C.m37804v0("user property", C9612y8.f36177a, null, str2)) {
                c9304ffM37988C.f35744a.m38018w();
                if (c9304ffM37988C.m37806w0("user property", 24, str2)) {
                    i10 = 0;
                } else {
                    i10 = 6;
                }
            } else {
                iM37810y0 = 15;
            }
            if (i10 != 0) {
                C9397l7 c9397l8 = this.f35744a;
                C9304ff c9304ffM37988C2 = c9397l8.m37988C();
                c9397l8.m38018w();
                this.f35744a.m37988C().m37758B(this.f36046w, null, i10, "_ev", c9304ffM37988C2.m37794q(str2, 24, true), str2 != null ? str2.length() : 0);
                return;
            }
            if (str == null) {
                str3 = Payload.TYPE_APP;
            } else {
                str3 = str;
            }
            if (obj != null) {
                m38238A(str3, str2, j10, null);
                return;
            }
            c9397l7 = this.f35744a;
            iM37809y = c9397l7.m37988C().m37809y(str2, obj);
            if (iM37809y != 0) {
                objM37811z = c9397l7.m37988C().m37811z(str2, obj);
                if (objM37811z != null) {
                    m38238A(str3, str2, j10, objM37811z);
                    return;
                }
                return;
            }
            C9304ff c9304ffM37988C3 = c9397l7.m37988C();
            c9397l7.m38018w();
            this.f35744a.m37988C().m37758B(this.f36046w, null, iM37809y, "_ev", c9304ffM37988C3.m37794q(str2, 24, true), (!(obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
        }
        iM37810y0 = this.f35744a.m37988C().m37810y0(str2);
        i10 = iM37810y0;
        if (i10 != 0) {
            C9397l7 c9397l9 = this.f35744a;
            C9304ff c9304ffM37988C4 = c9397l9.m37988C();
            c9397l9.m38018w();
            if (str2 != null) {
            }
            this.f35744a.m37988C().m37758B(this.f36046w, null, i10, "_ev", c9304ffM37988C4.m37794q(str2, 24, true), str2 != null ? str2.length() : 0);
            return;
        }
        if (str == null) {
            str3 = Payload.TYPE_APP;
        } else {
            str3 = str;
        }
        if (obj != null) {
            m38238A(str3, str2, j10, null);
            return;
        }
        c9397l7 = this.f35744a;
        iM37809y = c9397l7.m37988C().m37809y(str2, obj);
        if (iM37809y != 0) {
            objM37811z = c9397l7.m37988C().m37811z(str2, obj);
            if (objM37811z != null) {
                m38238A(str3, str2, j10, objM37811z);
                return;
            }
            return;
        }
        C9304ff c9304ffM37988C5 = c9397l7.m37988C();
        c9397l7.m38018w();
        this.f35744a.m37988C().m37758B(this.f36046w, null, iM37809y, "_ev", c9304ffM37988C5.m37794q(str2, 24, true), (!(obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
    }
}
