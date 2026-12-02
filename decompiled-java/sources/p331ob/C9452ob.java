package p331ob;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.C1997j2;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.ob */
/* JADX INFO: loaded from: classes.dex */
public final class C9452ob extends AbstractC9311g5 {

    /* JADX INFO: renamed from: c */
    public volatile C9317gb f35751c;

    /* JADX INFO: renamed from: d */
    public volatile C9317gb f35752d;

    /* JADX INFO: renamed from: e */
    public C9317gb f35753e;

    /* JADX INFO: renamed from: f */
    public final Map f35754f;

    /* JADX INFO: renamed from: g */
    public C1997j2 f35755g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f35756h;

    /* JADX INFO: renamed from: i */
    public volatile C9317gb f35757i;

    /* JADX INFO: renamed from: j */
    public C9317gb f35758j;

    /* JADX INFO: renamed from: k */
    public boolean f35759k;

    /* JADX INFO: renamed from: l */
    public final Object f35760l;

    public C9452ob(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35760l = new Object();
        this.f35754f = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m38090A(Bundle bundle, C9317gb c9317gb, C9317gb c9317gb2, long j10) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        m38096G(c9317gb, c9317gb2, j10, true, this.f35744a.m37988C().m37799t(null, "screen_view", bundle, null, false));
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m38091B(C9317gb c9317gb, C9317gb c9317gb2, long j10, boolean z10, Bundle bundle) {
        m38096G(c9317gb, c9317gb2, j10, z10, null);
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m38092C(C9317gb c9317gb, boolean z10, long j10) {
        m38097o(c9317gb, false, j10);
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ C9317gb m38093D() {
        return this.f35758j;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m38094E(C9317gb c9317gb) {
        this.f35758j = null;
    }

    /* JADX INFO: renamed from: F */
    public final void m38095F(String str, C9317gb c9317gb, boolean z10) {
        C9317gb c9317gb2;
        C9317gb c9317gb3 = this.f35751c == null ? this.f35752d : this.f35751c;
        if (c9317gb.f35367b == null) {
            c9317gb2 = new C9317gb(c9317gb.f35366a, str != null ? m38100r(str, "Activity") : null, c9317gb.f35368c, c9317gb.f35370e, c9317gb.f35371f);
        } else {
            c9317gb2 = c9317gb;
        }
        this.f35752d = this.f35751c;
        this.f35751c = c9317gb2;
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38002b().m37951t(new RunnableC9351ib(this, c9317gb2, c9317gb3, c9397l7.mo38005e().mo46535b(), z10));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX INFO: renamed from: G */
    public final void m38096G(C9317gb c9317gb, C9317gb c9317gb2, long j10, boolean z10, Bundle bundle) {
        boolean z11;
        long j11;
        mo37719h();
        boolean z12 = false;
        if (c9317gb2 != null) {
            if (c9317gb2.f35368c == c9317gb.f35368c && Objects.equals(c9317gb2.f35367b, c9317gb.f35367b) && Objects.equals(c9317gb2.f35366a, c9317gb.f35366a)) {
                z11 = false;
            } else {
                z11 = true;
            }
        } else {
            z11 = true;
        }
        if (z10 && this.f35753e != null) {
            z12 = true;
        }
        if (z11) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            C9304ff.m37753k0(c9317gb, bundle2, true);
            if (c9317gb2 != null) {
                String str = c9317gb2.f35366a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = c9317gb2.f35367b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", c9317gb2.f35368c);
            }
            if (z12) {
                C9454od c9454od = this.f35744a.m38021z().f35863f;
                long j12 = j10 - c9454od.f35763b;
                c9454od.f35763b = j10;
                if (j12 > 0) {
                    this.f35744a.m37988C().m37778Z(bundle2, j12);
                }
            }
            C9397l7 c9397l7 = this.f35744a;
            if (!c9397l7.m38018w().m38042N()) {
                bundle2.putLong("_mst", 1L);
            }
            boolean z13 = c9317gb.f35370e;
            String str3 = true != z13 ? "auto" : Payload.TYPE_APP;
            long jMo46534a = c9397l7.mo38005e().mo46534a();
            if (z13) {
                long j13 = c9317gb.f35371f;
                if (j13 == 0) {
                    j11 = jMo46534a;
                } else {
                    j11 = j13;
                }
            } else {
                j11 = jMo46534a;
            }
            this.f35744a.m37987B().m38290u(str3, "_vs", j11, bundle2);
        }
        if (z12) {
            m38097o(this.f35753e, true, j10);
        }
        this.f35753e = c9317gb;
        if (c9317gb.f35370e) {
            this.f35758j = c9317gb;
        }
        this.f35744a.m37995J().m38535u(c9317gb);
    }

    @Override // p331ob.AbstractC9311g5
    /* JADX INFO: renamed from: m */
    public final boolean mo37679m() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final void m38097o(C9317gb c9317gb, boolean z10, long j10) {
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.m37998M().m37691k(c9397l7.mo38005e().mo46535b());
        if (!c9397l7.m38021z().f35863f.m38112d(c9317gb != null && c9317gb.f35369d, z10, j10) || c9317gb == null) {
            return;
        }
        c9317gb.f35369d = false;
    }

    /* JADX INFO: renamed from: p */
    public final C9317gb m38098p(@NonNull C1997j2 c1997j2) {
        C9177s.m37507l(c1997j2);
        Integer numValueOf = Integer.valueOf(c1997j2.f8513f);
        Map map = this.f35754f;
        C9317gb c9317gb = (C9317gb) map.get(numValueOf);
        if (c9317gb == null) {
            C9317gb c9317gb2 = new C9317gb(null, m38100r(c1997j2.f8514g, "Activity"), this.f35744a.m37988C().m37793p0());
            map.put(numValueOf, c9317gb2);
            c9317gb = c9317gb2;
        }
        return this.f35757i != null ? this.f35757i : c9317gb;
    }

    /* JADX INFO: renamed from: q */
    public final C9317gb m38099q(boolean z10) {
        m37820j();
        mo37719h();
        if (!z10) {
            return this.f35753e;
        }
        C9317gb c9317gb = this.f35753e;
        return c9317gb != null ? c9317gb : this.f35758j;
    }

    /* JADX INFO: renamed from: r */
    public final String m38100r(String str, String str2) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str3 = length > 0 ? strArrSplit[length - 1] : BuildConfig.FLAVOR;
        C9397l7 c9397l7 = this.f35744a;
        return str3.length() > c9397l7.m38018w().m38057x(null, false) ? str3.substring(0, c9397l7.m38018w().m38057x(null, false)) : str3;
    }

    /* JADX INFO: renamed from: s */
    public final void m38101s(Bundle bundle, long j10) {
        synchronized (this.f35760l) {
            try {
                if (!this.f35759k) {
                    this.f35744a.mo38001a().m37626t().m38561a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > this.f35744a.m38018w().m38057x(null, false))) {
                    this.f35744a.mo38001a().m37626t().m38562b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null && (string2.length() <= 0 || string2.length() > this.f35744a.m38018w().m38057x(null, false))) {
                    this.f35744a.mo38001a().m37626t().m38562b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    C1997j2 c1997j2 = this.f35755g;
                    string2 = c1997j2 != null ? m38100r(c1997j2.f8514g, "Activity") : "Activity";
                }
                C9317gb c9317gb = this.f35751c;
                if (this.f35756h && c9317gb != null) {
                    this.f35756h = false;
                    boolean zEquals = Objects.equals(c9317gb.f35367b, string2);
                    boolean zEquals2 = Objects.equals(c9317gb.f35366a, string);
                    if (zEquals && zEquals2) {
                        this.f35744a.mo38001a().m37626t().m38561a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                C9397l7 c9397l7 = this.f35744a;
                c9397l7.mo38001a().m37629w().m38563c("Logging screen view with name, class", string == null ? "null" : string, string2 == null ? "null" : string2);
                C9317gb c9317gb2 = this.f35751c == null ? this.f35752d : this.f35751c;
                C9317gb c9317gb3 = new C9317gb(string, string2, c9397l7.m37988C().m37793p0(), true, j10);
                this.f35751c = c9317gb3;
                this.f35752d = c9317gb2;
                this.f35757i = c9317gb3;
                c9397l7.mo38002b().m37951t(new RunnableC9334hb(this, bundle, c9317gb3, c9317gb2, c9397l7.mo38005e().mo46535b()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    public final void m38102t(@NonNull C1997j2 c1997j2, String str, String str2) {
        C9397l7 c9397l7 = this.f35744a;
        if (!c9397l7.m38018w().m38042N()) {
            c9397l7.mo38001a().m37626t().m38561a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        C9317gb c9317gb = this.f35751c;
        if (c9317gb == null) {
            c9397l7.mo38001a().m37626t().m38561a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        Map map = this.f35754f;
        Integer numValueOf = Integer.valueOf(c1997j2.f8513f);
        if (map.get(numValueOf) == null) {
            c9397l7.mo38001a().m37626t().m38561a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = m38100r(c1997j2.f8514g, "Activity");
        }
        String str3 = c9317gb.f35367b;
        String str4 = c9317gb.f35366a;
        boolean zEquals = Objects.equals(str3, str2);
        boolean zEquals2 = Objects.equals(str4, str);
        if (zEquals && zEquals2) {
            c9397l7.mo38001a().m37626t().m38561a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > c9397l7.m38018w().m38057x(null, false))) {
            c9397l7.mo38001a().m37626t().m38562b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > c9397l7.m38018w().m38057x(null, false))) {
            c9397l7.mo38001a().m37626t().m38562b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        c9397l7.mo38001a().m37629w().m38563c("Setting current screen to name, class", str == null ? "null" : str, str2);
        C9317gb c9317gb2 = new C9317gb(str, str2, c9397l7.m37988C().m37793p0());
        map.put(numValueOf, c9317gb2);
        m38095F(c1997j2.f8514g, c9317gb2, true);
    }

    /* JADX INFO: renamed from: u */
    public final C9317gb m38103u() {
        return this.f35751c;
    }

    /* JADX INFO: renamed from: v */
    public final void m38104v(C1997j2 c1997j2, Bundle bundle) {
        Bundle bundle2;
        if (!this.f35744a.m38018w().m38042N() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f35754f.put(Integer.valueOf(c1997j2.f8513f), new C9317gb(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    /* JADX INFO: renamed from: w */
    public final void m38105w(C1997j2 c1997j2) {
        Object obj = this.f35760l;
        synchronized (obj) {
            this.f35759k = true;
            if (!Objects.equals(c1997j2, this.f35755g)) {
                synchronized (obj) {
                    this.f35755g = c1997j2;
                    this.f35756h = false;
                    C9397l7 c9397l7 = this.f35744a;
                    if (c9397l7.m38018w().m38042N()) {
                        this.f35757i = null;
                        c9397l7.mo38002b().m37951t(new RunnableC9435nb(this));
                    }
                }
            }
        }
        C9397l7 c9397l8 = this.f35744a;
        if (!c9397l8.m38018w().m38042N()) {
            this.f35751c = this.f35757i;
            c9397l8.mo38002b().m37951t(new RunnableC9367jb(this));
            return;
        }
        m38095F(c1997j2.f8514g, m38098p(c1997j2), false);
        C9257d2 c9257d2M37998M = this.f35744a.m37998M();
        C9397l7 c9397l9 = c9257d2M37998M.f35744a;
        c9397l9.mo38002b().m37951t(new RunnableC9239c1(c9257d2M37998M, c9397l9.mo38005e().mo46535b()));
    }

    /* JADX INFO: renamed from: x */
    public final void m38106x(C1997j2 c1997j2) {
        synchronized (this.f35760l) {
            this.f35759k = false;
            this.f35756h = true;
        }
        C9397l7 c9397l7 = this.f35744a;
        long jMo46535b = c9397l7.mo38005e().mo46535b();
        if (!c9397l7.m38018w().m38042N()) {
            this.f35751c = null;
            c9397l7.mo38002b().m37951t(new RunnableC9384kb(this, jMo46535b));
        } else {
            C9317gb c9317gbM38098p = m38098p(c1997j2);
            this.f35752d = this.f35751c;
            this.f35751c = null;
            c9397l7.mo38002b().m37951t(new RunnableC9401lb(this, c9317gbM38098p, jMo46535b));
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m38107y(C1997j2 c1997j2, Bundle bundle) {
        C9317gb c9317gb;
        if (!this.f35744a.m38018w().m38042N() || bundle == null || (c9317gb = (C9317gb) this.f35754f.get(Integer.valueOf(c1997j2.f8513f))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", c9317gb.f35368c);
        bundle2.putString("name", c9317gb.f35366a);
        bundle2.putString("referrer_name", c9317gb.f35367b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX INFO: renamed from: z */
    public final void m38108z(C1997j2 c1997j2) {
        synchronized (this.f35760l) {
            try {
                if (Objects.equals(this.f35755g, c1997j2)) {
                    this.f35755g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f35744a.m38018w().m38042N()) {
            this.f35754f.remove(Integer.valueOf(c1997j2.f8513f));
        }
    }
}
