package dj;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import backtraceio.library.models.json.BacktraceReport;
import bh.C1250b1;
import bh.C1311u;
import bh.C1312u0;
import bh.C1314v;
import bh.C1326z;
import bi.C1336h;
import cl.C1672g;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.ossearch.C2985b;
import com.roblox.engine.jni.NativeSettingsInterface;
import com.roblox.engine.jni.user.NativeUserJavaInterface;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.universalapp.logging.LoggingProtocol;
import fj.C5223c;
import gh.C5931a;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import p079dl.C3868e;
import p079dl.C3873j;
import p104eh.C4240f;
import p107ek.C4332b;
import p135fn.C5266c;
import p200ik.C6560k0;
import p200ik.C6590r2;
import p239k6.C6983a;
import p331ob.C9634ze;
import p340ok.C9704c;
import p340ok.C9712h;
import p340ok.C9721q;
import p340ok.C9730z;
import p351ow.C9810a;
import p422rj.C10758r;
import p532wh.C12590d;
import p594yi.C13274b;
import p594yi.C13280h;
import uk.C11748c;
import uk.C11749d;
import vi.C12110c;

/* JADX INFO: renamed from: dj.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3856b {

    /* JADX INFO: renamed from: d */
    public static boolean f16180d;

    /* JADX INFO: renamed from: e */
    public static boolean f16181e;

    /* JADX INFO: renamed from: f */
    public static final AtomicBoolean f16182f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public static boolean f16183g;

    /* JADX INFO: renamed from: a */
    public volatile boolean f16184a;

    /* JADX INFO: renamed from: b */
    public boolean f16185b;

    /* JADX INFO: renamed from: c */
    public boolean f16186c;

    /* JADX INFO: renamed from: dj.b$a */
    public class a implements C5223c.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f16187a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractActivityC2931a f16188b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Bundle f16189c;

        /* JADX INFO: renamed from: dj.b$a$a, reason: collision with other inner class name */
        public class C14037a implements C13280h.c {
            public C14037a() {
            }

            @Override // p594yi.C13280h.c
            /* JADX INFO: renamed from: a */
            public void mo19614a(boolean z10) {
                C9721q.m38942b("rbx.AppManager", "handleLogout: ... Get-Locale API finished.");
                AbstractActivityC2931a abstractActivityC2931a = a.this.f16188b;
                if (abstractActivityC2931a != null && !abstractActivityC2931a.isFinishing()) {
                    a.this.f16188b.m15192T1();
                }
                C3859e.m19659c().m19663f(2, a.this.f16189c);
                C3856b.f16180d = false;
            }
        }

        public a(Activity activity, AbstractActivityC2931a abstractActivityC2931a, Bundle bundle) {
            this.f16187a = activity;
            this.f16188b = abstractActivityC2931a;
            this.f16189c = bundle;
        }

        @Override // fj.C5223c.b
        /* JADX INFO: renamed from: a */
        public void mo19654a() {
            C9721q.m38942b("rbx.AppManager", "handleLogout: ... Logout API finished.");
            new C13280h().m50747a(this.f16187a, new C14037a());
        }
    }

    /* JADX INFO: renamed from: dj.b$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16192a;

        static {
            int[] iArr = new int[d.values().length];
            f16192a = iArr;
            try {
                iArr[d.LOGOUT_BY_USER_IN_NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16192a[d.LOGOUT_BY_USER_IN_LUA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16192a[d.LOGOUT_BY_401_ERROR_IN_NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16192a[d.LOGOUT_BY_401_ERROR_IN_WEB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16192a[d.LOGOUT_BY_401_ERROR_IN_LUA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: dj.b$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final C3856b f16193a = new C3856b();
    }

    /* JADX INFO: renamed from: dj.b$d */
    public enum d {
        LOGOUT_BY_USER_IN_NATIVE,
        LOGOUT_BY_USER_IN_LUA,
        LOGOUT_BY_401_ERROR_IN_NATIVE,
        LOGOUT_BY_401_ERROR_IN_WEB,
        LOGOUT_BY_401_ERROR_IN_LUA
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m19637a(Context context, String str) {
        C1311u.m6884c(context);
        NativeSettingsInterface.nativeSetDefaultAppPolicyFile("content/guac/defaultConfigs/GuacDefaultPolicy-" + C1250b1.m6814t() + ".json");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m19639e() {
        if (!f16181e) {
            return false;
        }
        f16181e = false;
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static C3856b m19640f() {
        return c.f16193a;
    }

    /* JADX INFO: renamed from: g */
    public static d m19641g(Bundle bundle) {
        d dVar;
        if (bundle != null && (dVar = (d) bundle.getSerializable("logout_type")) != null) {
            return dVar;
        }
        C9721q.m38945e("rbx.AppManager", "getLogoutTypeFromBundle: Logic error: Cannot find LogoutType enum in bundle!");
        return d.LOGOUT_BY_USER_IN_NATIVE;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m19642m() {
        return f16183g;
    }

    /* JADX INFO: renamed from: p */
    public static void m19643p() {
        f16181e = true;
    }

    /* JADX INFO: renamed from: c */
    public void m19644c(Context context) {
        SharedPreferences sharedPreferencesM38990a = C9730z.m38990a(context, "DeviceInstallPreferences");
        boolean z10 = sharedPreferencesM38990a.getBoolean("AppFirstLaunch", true);
        this.f16185b = z10;
        if (z10) {
            C9721q.m38948h("rbx.AppManager", "First App launch!");
            C3861g.m19667b().m19703f();
            SharedPreferences.Editor editorEdit = sharedPreferencesM38990a.edit();
            editorEdit.putBoolean("AppFirstLaunch", false);
            editorEdit.putLong("AppFirstLaunchTime", System.currentTimeMillis());
            editorEdit.apply();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m19645d(d dVar) {
        int i10 = b.f16192a[dVar.ordinal()];
        if (i10 == 1) {
            C1312u0.m6897j("manual", "manual");
            return;
        }
        if (i10 == 2) {
            C1312u0.m6897j("manual", "luaapp");
            return;
        }
        if (i10 == 3) {
            C1312u0.m6897j("failedSessionCheck", "native");
            return;
        }
        if (i10 == 4) {
            C1312u0.m6897j("failedSessionCheck", "webview");
            return;
        }
        if (i10 == 5) {
            C1312u0.m6897j("failedSessionCheck", "luaapp");
            return;
        }
        C9721q.m38951k("rbx.AppManager", "fireLogoutEvent: Unknown logoutType:" + dVar);
    }

    /* JADX INFO: renamed from: h */
    public void m19646h() {
        f16183g = true;
    }

    /* JADX INFO: renamed from: i */
    public void m19647i(Activity activity, d dVar) {
        C9721q.m38948h("rbx.AppManager", "handleLogout: logoutType = " + dVar + ", activity = " + activity.getLocalClassName());
        if (C1336h.m7066a().mo7215V1() && (dVar == d.LOGOUT_BY_401_ERROR_IN_NATIVE || dVar == d.LOGOUT_BY_401_ERROR_IN_WEB || dVar == d.LOGOUT_BY_401_ERROR_IN_LUA)) {
            m19652o(dVar);
        }
        f16180d = true;
        m19645d(dVar);
        Bundle bundle = new Bundle();
        bundle.putSerializable("logout_type", dVar);
        if (C1336h.m7066a().mo7080B5()) {
            C9704c.m38901g().m38902c();
            C1250b1.m6768Y0();
        }
        C1326z.m6945h().m6949d().mo15282b();
        C2985b.m15662g(activity);
        if (dVar == d.LOGOUT_BY_USER_IN_NATIVE) {
            AbstractActivityC2931a abstractActivityC2931a = activity instanceof AbstractActivityC2931a ? (AbstractActivityC2931a) activity : null;
            if (abstractActivityC2931a != null) {
                abstractActivityC2931a.m15202d2(abstractActivityC2931a);
            }
            C6560k0.m27911s(activity).m27915C(activity, true, new a(activity, abstractActivityC2931a, bundle));
        } else {
            C6560k0.m27911s(activity).m27915C(activity, false, null);
            C3859e.m19659c().m19663f(2, bundle);
            f16180d = false;
        }
        if (C1336h.m7066a().mo7224W3()) {
            activity.getWindow().setFlags(8192, 8192);
        }
        f16183g = false;
    }

    /* JADX INFO: renamed from: j */
    public void m19648j(Activity activity) {
        C9721q.m38948h("rbx.AppManager", "handleSwitchAccount activity = " + activity.getLocalClassName());
        f16180d = true;
        C1312u0.m6913z();
        Bundle bundle = new Bundle();
        bundle.putSerializable("logout_type", d.LOGOUT_BY_USER_IN_LUA);
        if (C1336h.m7066a().mo7080B5()) {
            C9704c.m38901g().m38902c();
            C1250b1.m6768Y0();
        }
        C1326z.m6945h().m6949d().mo15282b();
        C2985b.m15662g(activity);
        C6560k0.m27911s(activity).m27915C(activity, false, null);
        C3859e.m19659c().m19663f(2, bundle);
        f16180d = false;
        f16183g = false;
    }

    /* JADX INFO: renamed from: k */
    public void m19649k(@NonNull Context context) {
        synchronized (C3856b.class) {
            try {
                C9721q.m38948h("rbx.AppManager", "initialize: Start...");
                if (this.f16184a) {
                    m19651n();
                    C9721q.m38948h("rbx.AppManager", "initialize: Already initialized.");
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    m19650l(context);
                    f16183g = false;
                    this.f16184a = true;
                    m19651n();
                    C9721q.m38948h("rbx.AppManager", "initialize: Completed OK. elapsedTime(ms) = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m19650l(@NonNull final Context context) {
        C9730z.m38992e(context.getApplicationContext());
        C1250b1.m6789g0(context);
        NativeSettingsInterface.nativeSetBaseUrl(C1250b1.m6788g(), C1250b1.m6790h());
        NativeSettingsInterface.nativeSetRobloxChannel(C1250b1.m6763W());
        if (C1336h.m7066a().mo7215V1()) {
            C3868e.a aVarM19759e = C3868e.m19759e();
            if (aVarM19759e == C3868e.a.NEW_FLOW_MIGRATED) {
                LoggingProtocol.m16514g("cookie_migrated");
                C9721q.m38948h("rbx.AppManager", "VersionB: cookies migrated from WebView to native storage.");
            } else if (aVarM19759e == C3868e.a.NEW_FLOW_LOADED) {
                LoggingProtocol.m16514g("cookie_loaded");
                C9721q.m38948h("rbx.AppManager", "VersionB: cookies loaded from native storage.");
            }
        }
        NativeUserJavaInterface.setImplementation(new C12110c());
        C6590r2.m27949b(context);
        C1672g.m9090i(C1326z.m6945h().m6956l());
        C1326z.m6945h().m6960p();
        C3862h.m19727e();
        C1314v.m6917g().m6918d(null);
        C5931a.m26166e().m26173g(context);
        C12590d.m48195b();
        C13274b.m50707f().m50721q(Locale.getDefault());
        C10758r.m42311k().m42335x(context);
        C11749d.m45495c(new C4332b());
        C9810a.m39211b(context.getApplicationContext());
        C11748c.m45475p().m45484s(new Consumer() { // from class: dj.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C3856b.m19637a(context, (String) obj);
            }
        });
        C11748c.m45475p().m45488x();
    }

    /* JADX INFO: renamed from: n */
    public final void m19651n() {
        String strM6773a1 = C1250b1.m6773a1();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ROBLOX\n| User-Agent = ");
        sb2.append(strM6773a1);
        sb2.append("\n| Build = ");
        sb2.append(C9712h.m38927a());
        sb2.append(", ID = ");
        sb2.append(C1250b1.m6739K());
        sb2.append("\n| Version = ");
        sb2.append("2.748.1527");
        sb2.append(", Code = ");
        sb2.append(22294);
        sb2.append("\n| BaseUrl = ");
        sb2.append(C1250b1.m6733H());
        sb2.append("\n| OS Ver. = ");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append(", Lvl = ");
        sb2.append(Build.VERSION.SDK_INT);
        sb2.append("\n| Arch = ");
        sb2.append(C1314v.m6917g().m6922i().toString());
        sb2.append("\n| Is domain set = ");
        sb2.append(C1672g.m9084c() != null);
        C9721q.m38948h("rbx.AppManager", sb2.toString());
    }

    /* JADX INFO: renamed from: o */
    public void m19652o(d dVar) {
        boolean z10;
        boolean z11;
        if (C1336h.m7066a().mo7215V1()) {
            try {
                boolean zM19734f = C3862h.m19727e().m19734f();
                boolean zM19728h = C3862h.m19728h();
                boolean zM6816u = C1250b1.m6816u();
                String strMo19809d = C3873j.m19806e().mo19809d(C1250b1.m6788g());
                boolean z12 = strMo19809d != null && strMo19809d.contains(".ROBLOSECURITY=_");
                String strM19764j = C3868e.m19764j();
                String strName = C3868e.m19759e().name();
                long jM19763i = C3868e.m19763i();
                long jCurrentTimeMillis = jM19763i > 0 ? (System.currentTimeMillis() - jM19763i) / 1000 : -1L;
                String strM19762h = C3868e.m19762h();
                long jM19761g = C3868e.m19761g();
                long jCurrentTimeMillis2 = jM19761g > 0 ? (System.currentTimeMillis() - jM19761g) / 1000 : -1L;
                String strM19760f = C3868e.m19760f();
                boolean z13 = z12;
                C5266c.m24371d(new C5266c.a("cookie_versionb_did_logout", C9634ze.m38567a(new Object[]{TelemetryBackend.COUNTER})).m24383j(2026, 10, 13).m24377d(), new C5266c.b().mo24361b("logout_type", dVar.name()).mo24361b("was_logged_in", String.valueOf(zM19734f)).mo24361b("has_cached_user", String.valueOf(zM19728h)).mo24361b("shell_has_roblosecurity", String.valueOf(z13)).mo24361b("engine_has_roblosecurity", String.valueOf(zM6816u)).mo24361b("webview_state", strM19764j).mo24361b("migration_result", strName).mo24361b("native_cookie_age_bucket", C3868e.m19757a(jM19763i)).mo24361b("native_cookie_write_source", strM19762h).mo24361b("native_cookie_delete_age_bucket", C3868e.m19757a(jM19761g)).mo24361b("native_cookie_delete_source", strM19760f).m24388l());
                boolean z14 = Math.random() * 100.0d < ((double) C1336h.m7066a().mo7170O4());
                C6983a c6983aM20854g = C4240f.m20851h().m20854g();
                if (!z14 || c6983aM20854g == null) {
                    z10 = true;
                    z11 = false;
                } else {
                    z10 = true;
                    z11 = false;
                    if (f16182f.compareAndSet(false, true)) {
                        HashMap map = new HashMap();
                        map.put("logout_type", dVar.name());
                        map.put("was_logged_in", String.valueOf(zM19734f));
                        map.put("has_cached_user", String.valueOf(zM19728h));
                        map.put("shell_has_roblosecurity", String.valueOf(z13));
                        map.put("cookie_webview_state", strM19764j);
                        map.put("cookie_migration_result", strName);
                        map.put("engine_has_roblosecurity", String.valueOf(zM6816u));
                        map.put("native_cookie_age_seconds", String.valueOf(jCurrentTimeMillis));
                        map.put("native_cookie_write_source", strM19762h);
                        map.put("native_cookie_delete_age_seconds", String.valueOf(jCurrentTimeMillis2));
                        map.put("native_cookie_delete_source", strM19760f);
                        c6983aM20854g.send(new BacktraceReport("involuntary_logout:" + dVar.name(), map));
                        C9721q.m38948h("rbx.AppManager", "reportInvoluntaryLogout: sent Backtrace report for " + dVar.name());
                        return;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("reportInvoluntaryLogout: counter only (inUploadSample=");
                sb2.append(z14);
                sb2.append(", clientReady=");
                sb2.append(c6983aM20854g != null ? z10 : z11);
                sb2.append(", alreadyUploadedThisProcess=");
                sb2.append(f16182f.get());
                sb2.append(")");
                C9721q.m38948h("rbx.AppManager", sb2.toString());
            } catch (Throwable th2) {
                C9721q.m38951k("rbx.AppManager", "reportInvoluntaryLogout: failed: " + th2);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m19653q(boolean z10) {
        this.f16186c = z10;
    }

    public C3856b() {
        this.f16184a = false;
        C9721q.m38948h("rbx.AppManager", "[AppManager]: Constructor called.");
    }
}
