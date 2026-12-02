package p331ob;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import p329o9.C9177s;
import p412r8.C10634a;

/* JADX INFO: renamed from: ob.p6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9464p6 extends AbstractC9466p8 {

    /* JADX INFO: renamed from: A */
    public static final Pair f35789A = new Pair(BuildConfig.FLAVOR, 0L);

    /* JADX INFO: renamed from: c */
    public SharedPreferences f35790c;

    /* JADX INFO: renamed from: d */
    public SharedPreferences f35791d;

    /* JADX INFO: renamed from: e */
    public C9430n6 f35792e;

    /* JADX INFO: renamed from: f */
    public final C9413m6 f35793f;

    /* JADX INFO: renamed from: g */
    public final C9413m6 f35794g;

    /* JADX INFO: renamed from: h */
    public final C9447o6 f35795h;

    /* JADX INFO: renamed from: i */
    public String f35796i;

    /* JADX INFO: renamed from: j */
    public boolean f35797j;

    /* JADX INFO: renamed from: k */
    public long f35798k;

    /* JADX INFO: renamed from: l */
    public final C9413m6 f35799l;

    /* JADX INFO: renamed from: m */
    public final C9379k6 f35800m;

    /* JADX INFO: renamed from: n */
    public final C9447o6 f35801n;

    /* JADX INFO: renamed from: o */
    public final C9396l6 f35802o;

    /* JADX INFO: renamed from: p */
    public final C9379k6 f35803p;

    /* JADX INFO: renamed from: q */
    public final C9413m6 f35804q;

    /* JADX INFO: renamed from: r */
    public final C9413m6 f35805r;

    /* JADX INFO: renamed from: s */
    public boolean f35806s;

    /* JADX INFO: renamed from: t */
    public final C9379k6 f35807t;

    /* JADX INFO: renamed from: u */
    public final C9379k6 f35808u;

    /* JADX INFO: renamed from: v */
    public final C9413m6 f35809v;

    /* JADX INFO: renamed from: w */
    public final C9447o6 f35810w;

    /* JADX INFO: renamed from: x */
    public final C9447o6 f35811x;

    /* JADX INFO: renamed from: y */
    public final C9413m6 f35812y;

    /* JADX INFO: renamed from: z */
    public final C9396l6 f35813z;

    public C9464p6(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35799l = new C9413m6(this, "session_timeout", BacktraceMetrics.defaultTimeIntervalMs);
        this.f35800m = new C9379k6(this, "start_new_session", true);
        this.f35804q = new C9413m6(this, "last_pause_time", 0L);
        this.f35805r = new C9413m6(this, "session_id", 0L);
        this.f35801n = new C9447o6(this, "non_personalized_ads", null);
        this.f35802o = new C9396l6(this, "last_received_uri_timestamps_by_source", null);
        this.f35803p = new C9379k6(this, "allow_remote_dynamite", false);
        this.f35793f = new C9413m6(this, "first_open_time", 0L);
        this.f35794g = new C9413m6(this, "app_install_time", 0L);
        this.f35795h = new C9447o6(this, "app_instance_id", null);
        this.f35807t = new C9379k6(this, "app_backgrounded", false);
        this.f35808u = new C9379k6(this, "deep_link_retrieval_complete", false);
        this.f35809v = new C9413m6(this, "deep_link_retrieval_attempts", 0L);
        this.f35810w = new C9447o6(this, "firebase_feature_rollouts", null);
        this.f35811x = new C9447o6(this, "deferred_attribution_cache", null);
        this.f35812y = new C9413m6(this, "deferred_attribution_cache_timestamp", 0L);
        this.f35813z = new C9396l6(this, "default_event_parameters", null);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m38129A(long j10) {
        return j10 - this.f35799l.m38061a() > this.f35804q.m38061a();
    }

    @Override // p331ob.AbstractC9466p8
    /* JADX INFO: renamed from: i */
    public final boolean mo37564i() {
        return true;
    }

    @Override // p331ob.AbstractC9466p8
    /* JADX INFO: renamed from: j */
    public final void mo37787j() {
        C9397l7 c9397l7 = this.f35744a;
        SharedPreferences sharedPreferences = c9397l7.mo38004d().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f35790c = sharedPreferences;
        boolean z10 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f35806s = z10;
        if (!z10) {
            SharedPreferences.Editor editorEdit = this.f35790c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        c9397l7.m38018w();
        this.f35792e = new C9430n6(this, "health_monitor", Math.max(0L, ((Long) C9277e5.f35226d.m37699b(null)).longValue()), null);
    }

    /* JADX INFO: renamed from: o */
    public final Pair m38130o(String str) {
        mo37719h();
        if (!m38138w().m38232o(EnumC9548u8.AD_STORAGE)) {
            return new Pair(BuildConfig.FLAVOR, Boolean.FALSE);
        }
        C9397l7 c9397l7 = this.f35744a;
        long jMo46535b = c9397l7.mo38005e().mo46535b();
        String str2 = this.f35796i;
        if (str2 != null && jMo46535b < this.f35798k) {
            return new Pair(str2, Boolean.valueOf(this.f35797j));
        }
        this.f35798k = jMo46535b + c9397l7.m38018w().m38032D(str, C9277e5.f35220b);
        C10634a.m42009b(true);
        try {
            C10634a.a aVarM42008a = C10634a.m42008a(c9397l7.mo38004d());
            this.f35796i = BuildConfig.FLAVOR;
            String strM42015a = aVarM42008a.m42015a();
            if (strM42015a != null) {
                this.f35796i = strM42015a;
            }
            this.f35797j = aVarM42008a.m42016b();
        } catch (Exception e10) {
            this.f35744a.mo38001a().m37628v().m38562b("Unable to get advertising id", e10);
            this.f35796i = BuildConfig.FLAVOR;
        }
        C10634a.m42009b(false);
        return new Pair(this.f35796i, Boolean.valueOf(this.f35797j));
    }

    /* JADX INFO: renamed from: p */
    public final SharedPreferences m38131p() {
        mo37719h();
        m38143l();
        C9177s.m37507l(this.f35790c);
        return this.f35790c;
    }

    /* JADX INFO: renamed from: q */
    public final SharedPreferences m38132q() {
        mo37719h();
        m38143l();
        if (this.f35791d == null) {
            C9397l7 c9397l7 = this.f35744a;
            String strValueOf = String.valueOf(c9397l7.mo38004d().getPackageName());
            C9625z5 c9625z5M37629w = c9397l7.mo38001a().m37629w();
            String strConcat = strValueOf.concat("_preferences");
            c9625z5M37629w.m38562b("Default prefs file", strConcat);
            this.f35791d = c9397l7.mo38004d().getSharedPreferences(strConcat, 0);
        }
        return this.f35791d;
    }

    /* JADX INFO: renamed from: r */
    public final SparseArray m38133r() {
        Bundle bundleM37978a = this.f35802o.m37978a();
        int[] intArray = bundleM37978a.getIntArray("uriSources");
        long[] longArray = bundleM37978a.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            this.f35744a.mo38001a().m37621o().m38561a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i10 = 0; i10 < intArray.length; i10++) {
            sparseArray.put(intArray[i10], Long.valueOf(longArray[i10]));
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: s */
    public final void m38134s(Boolean bool) {
        mo37719h();
        SharedPreferences.Editor editorEdit = m38131p().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: t */
    public final Boolean m38135t() {
        mo37719h();
        if (m38131p().contains("measurement_enabled")) {
            return Boolean.valueOf(m38131p().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public final C9204a0 m38136u() {
        mo37719h();
        return C9204a0.m37551g(m38131p().getString("dma_consent_settings", null));
    }

    /* JADX INFO: renamed from: v */
    public final boolean m38137v(int i10) {
        return C9564v8.m38226u(i10, m38131p().getInt("consent_source", 100));
    }

    /* JADX INFO: renamed from: w */
    public final C9564v8 m38138w() {
        mo37719h();
        return C9564v8.m38220f(m38131p().getString("consent_settings", "G1"), m38131p().getInt("consent_source", 100));
    }

    /* JADX INFO: renamed from: x */
    public final boolean m38139x(C9505rd c9505rd) {
        mo37719h();
        String string = m38131p().getString("stored_tcf_param", BuildConfig.FLAVOR);
        String strM38163a = c9505rd.m38163a();
        if (strM38163a.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = m38131p().edit();
        editorEdit.putString("stored_tcf_param", strM38163a);
        editorEdit.apply();
        return true;
    }

    /* JADX INFO: renamed from: y */
    public final void m38140y(boolean z10) {
        mo37719h();
        this.f35744a.mo38001a().m37629w().m38562b("App measurement setting deferred collection", Boolean.valueOf(z10));
        SharedPreferences.Editor editorEdit = m38131p().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z10);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: z */
    public final boolean m38141z() {
        SharedPreferences sharedPreferences = this.f35790c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }
}
