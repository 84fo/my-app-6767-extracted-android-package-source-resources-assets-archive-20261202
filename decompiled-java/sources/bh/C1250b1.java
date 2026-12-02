package bh;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import bi.C1336h;
import cl.C1672g;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import com.roblox.client.analytics.CrashpadHandler;
import com.roblox.engine.jni.NativeSettingsInterface;
import com.roblox.engine.jni.model.NativeInitCrashpadParams;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.universalapp.logging.LoggingProtocol;
import dj.C3862h;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p079dl.C3868e;
import p079dl.C3873j;
import p135fn.C5266c;
import p200ik.C6560k0;
import p200ik.C6607w0;
import p221jh.C6886c;
import p331ob.C9634ze;
import p340ok.C9703b0;
import p340ok.C9704c;
import p340ok.C9708e;
import p340ok.C9710f;
import p340ok.C9712h;
import p340ok.C9721q;
import p340ok.C9724t;
import p340ok.C9730z;
import pe.C9987a0;
import ph.C10050c;

/* JADX INFO: renamed from: bh.b1 */
/* JADX INFO: loaded from: classes2.dex */
public class C1250b1 {

    /* JADX INFO: renamed from: b */
    public static C9708e f5107b;

    /* JADX INFO: renamed from: g */
    public static boolean f5112g;

    /* JADX INFO: renamed from: l */
    public static boolean f5117l;

    /* JADX INFO: renamed from: q */
    public static Pattern f5122q;

    /* JADX INFO: renamed from: r */
    public static boolean f5123r;

    /* JADX INFO: renamed from: s */
    public static SharedPreferences f5124s;

    /* JADX INFO: renamed from: t */
    public static String f5125t;

    /* JADX INFO: renamed from: u */
    public static long f5126u;

    /* JADX INFO: renamed from: v */
    public static boolean f5127v;

    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean f5106a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public static String f5108c = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: d */
    public static String f5109d = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: e */
    public static String f5110e = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: f */
    public static boolean f5111f = false;

    /* JADX INFO: renamed from: h */
    public static String f5113h = null;

    /* JADX INFO: renamed from: i */
    public static boolean f5114i = false;

    /* JADX INFO: renamed from: j */
    public static String f5115j = null;

    /* JADX INFO: renamed from: k */
    public static boolean f5116k = false;

    /* JADX INFO: renamed from: m */
    public static boolean f5118m = false;

    /* JADX INFO: renamed from: n */
    public static String f5119n = null;

    /* JADX INFO: renamed from: o */
    public static String f5120o = null;

    /* JADX INFO: renamed from: p */
    public static boolean f5121p = false;

    static {
        f5112g = false;
        m6740K0("www.roblox.com");
        m6750P0(BuildConfig.FLAVOR);
        if (!f5108c.isEmpty()) {
            f5112g = true;
        }
        f5123r = false;
        f5124s = null;
        f5125t = BuildConfig.FLAVOR;
        f5126u = 0L;
        f5127v = false;
    }

    /* JADX INFO: renamed from: A */
    public static String m6719A(String str) {
        return m6788g() + "games/?SortFilter=" + str;
    }

    /* JADX INFO: renamed from: A0 */
    public static String m6720A0(long j10) {
        return m6788g() + "my/messages/#!/inbox?conversationId=" + j10;
    }

    /* JADX INFO: renamed from: B */
    public static String m6721B(Context context) {
        return m6759U(context).getString("moduleName", BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: B0 */
    public static String m6722B0() {
        return m6781d0("profile");
    }

    /* JADX INFO: renamed from: C */
    public static String m6723C(Context context) {
        SharedPreferences sharedPreferencesM6759U = m6759U(context);
        String string = sharedPreferencesM6759U.getString("engine", BuildConfig.FLAVOR);
        sharedPreferencesM6759U.edit().remove("engine").apply();
        return string;
    }

    /* JADX INFO: renamed from: C0 */
    public static void m6724C0() {
        try {
            C5266c.m24371d(new C5266c.a("cookie_versionb_webview_pull", C9634ze.m38567a(new Object[]{TelemetryBackend.COUNTER})).m24383j(2026, 10, 13).m24377d(), new C5266c.b().mo24361b("result", C3868e.m19767q().name()).m24388l());
        } catch (UnsatisfiedLinkError e10) {
            C9721q.m38951k("roblox.config", "pullSecurityCookieFromWebView: telemetry failed: " + e10);
        }
    }

    /* JADX INFO: renamed from: D */
    public static String m6725D(Context context) {
        SharedPreferences sharedPreferencesM6759U = m6759U(context);
        String string = sharedPreferencesM6759U.getString("channel", BuildConfig.FLAVOR);
        if (C1305s.m6880c(context)) {
            sharedPreferencesM6759U.edit().remove("channel").apply();
        }
        return string;
    }

    /* JADX INFO: renamed from: D0 */
    public static String m6726D0() {
        return "https://ecsv2." + m6749P() + "mobile/pbe";
    }

    /* JADX INFO: renamed from: E */
    public static String m6727E() {
        return "AppAndroidV";
    }

    /* JADX INFO: renamed from: E0 */
    public static boolean m6728E0() {
        return false;
    }

    /* JADX INFO: renamed from: F */
    public static String m6729F() {
        return f5113h;
    }

    /* JADX INFO: renamed from: F0 */
    public static String m6730F0() {
        return m6788g() + "upgrades/robux";
    }

    /* JADX INFO: renamed from: G */
    public static String m6731G() {
        return f5107b.m38912c();
    }

    /* JADX INFO: renamed from: G0 */
    public static String m6732G0(String str) {
        return m6788g() + "catalog?Keyword=" + str;
    }

    /* JADX INFO: renamed from: H */
    public static String m6733H() {
        return f5107b.m38913d();
    }

    /* JADX INFO: renamed from: H0 */
    public static String m6734H0(String str) {
        return m6788g() + "games/?Keyword=" + str;
    }

    /* JADX INFO: renamed from: I */
    public static String m6735I() {
        return f5110e;
    }

    /* JADX INFO: renamed from: I0 */
    public static String m6736I0(String str) {
        return m6788g() + "search/groups?keyword=" + str;
    }

    /* JADX INFO: renamed from: J */
    public static String m6737J() {
        return f5109d;
    }

    /* JADX INFO: renamed from: J0 */
    public static String m6738J0(String str) {
        return m6788g() + "users/search?keyword=" + str;
    }

    /* JADX INFO: renamed from: K */
    public static String m6739K() {
        return "Development";
    }

    /* JADX INFO: renamed from: K0 */
    public static void m6740K0(String str) {
        C9721q.m38948h("roblox.config", "setBaseUrl() " + f5107b + " => " + str);
        f5107b = new C9708e(str);
        f5122q = Pattern.compile(m6817u0(), 2);
    }

    /* JADX INFO: renamed from: L */
    public static SharedPreferences m6741L(Context context) {
        return C9730z.m38992e(context).m38993c("cached_app_settings_prefs");
    }

    /* JADX INFO: renamed from: L0 */
    public static boolean m6742L0(C10050c c10050c) {
        if (c10050c == null) {
            return false;
        }
        String strM40117a = c10050c.m40117a();
        if (TextUtils.isEmpty(strM40117a)) {
            return false;
        }
        m6740K0(strM40117a);
        return true;
    }

    /* JADX INFO: renamed from: M */
    public static String m6743M() {
        return "GoogleAndroidApp";
    }

    /* JADX INFO: renamed from: M0 */
    public static void m6744M0(String str) {
        if (str != null) {
            f5113h = new C9710f().m38922d(str);
        } else {
            f5113h = null;
        }
    }

    /* JADX INFO: renamed from: N */
    public static String m6745N() {
        if (C9724t.m38980k()) {
            return "Android-TENCENTPlayer-Crash";
        }
        return m6809q0() ? "Quest-ROBLOXPlayer-Crash" : "Android-ROBLOXPlayer-Crash";
    }

    /* JADX INFO: renamed from: N0 */
    public static void m6746N0(String str) {
        C9721q.m38948h("roblox.config", "setBinaryChannelEngineLibName() " + f5110e + " => " + str);
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        f5110e = str;
    }

    /* JADX INFO: renamed from: O */
    public static String m6747O() {
        return f5107b.m38910a();
    }

    /* JADX INFO: renamed from: O0 */
    public static void m6748O0(String str) {
        C9721q.m38948h("roblox.config", "setBinaryChannelModuleName() " + f5109d + " => " + str);
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        f5109d = str;
    }

    /* JADX INFO: renamed from: P */
    public static String m6749P() {
        return f5107b.m38911b();
    }

    /* JADX INFO: renamed from: P0 */
    public static void m6750P0(String str) {
        if (str == null || C6886c.m28938e(str)) {
            return;
        }
        C9721q.m38948h("roblox.config", "setChannel() " + f5108c + " => " + str);
        f5108c = str.trim();
    }

    /* JADX INFO: renamed from: Q */
    public static String m6751Q(Context context) {
        return "{\"searchParams\":{\"searchType\":\"Players\"},\"url\":\"" + m6753R() + "\",\"title\":\"" + context.getString(C1303r0.f5376C) + "\",\"animated\":true}";
    }

    /* JADX INFO: renamed from: Q0 */
    public static void m6752Q0(boolean z10) {
        f5123r = z10;
    }

    /* JADX INFO: renamed from: R */
    public static String m6753R() {
        return m6788g() + "/users/friends#!/friend-requests";
    }

    /* JADX INFO: renamed from: R0 */
    public static boolean m6754R0(Configuration configuration) {
        return m6799l0() && configuration.orientation == 2;
    }

    /* JADX INFO: renamed from: S */
    public static String m6755S() {
        return "application/json;charset=UTF-8";
    }

    /* JADX INFO: renamed from: S0 */
    public static void m6756S0(Context context) {
        f5116k = context.getResources().getBoolean(C1279j0.f5178a);
        f5117l = context.getPackageManager().hasSystemFeature("org.chromium.arc.device_management");
        f5118m = context.getPackageManager().hasSystemFeature("android.software.leanback");
    }

    /* JADX INFO: renamed from: T */
    public static SharedPreferences m6757T() {
        return f5124s;
    }

    /* JADX INFO: renamed from: T0 */
    public static void m6758T0() {
        boolean zMo7140K2 = C1336h.m7066a().mo7140K2();
        if (zMo7140K2) {
            LoggingProtocol.m16514g("cookie_read_begin");
        }
        String strMo19809d = C3873j.m19806e().mo19809d(m6788g());
        if (zMo7140K2) {
            LoggingProtocol.m16514g("cookie_read_end");
        }
        C6607w0.m27968l();
        if (strMo19809d == null) {
            strMo19809d = BuildConfig.FLAVOR;
        }
        NativeSettingsInterface.nativeSetMultipleCookies(m6788g(), strMo19809d);
        if (C1336h.m7066a().mo7215V1() && f5106a.compareAndSet(false, true)) {
            boolean zContains = strMo19809d.contains(".ROBLOSECURITY=_");
            boolean zM19728h = C3862h.m19728h();
            String strM19764j = C3868e.m19764j();
            boolean zM6816u = m6816u();
            TelemetryBackend telemetryBackend = TelemetryBackend.COUNTER;
            C5266c.m24371d(new C5266c.a("cookie_versionb_migration_result", C9634ze.m38567a(new Object[]{telemetryBackend})).m24383j(2026, 6, 24).m24377d(), new C5266c.b().mo24361b("has_roblosecurity", String.valueOf(zContains)).mo24361b("has_cached_user", String.valueOf(zM19728h)).mo24361b("webview_state", strM19764j).m24388l());
            C5266c.m24371d(new C5266c.a("cookie_versionb_engine_push", C9634ze.m38567a(new Object[]{telemetryBackend})).m24383j(2026, 6, 24).m24377d(), new C5266c.b().mo24361b("has_roblosecurity", String.valueOf(zContains)).mo24361b("has_cached_user", String.valueOf(zM19728h)).mo24361b("engine_has_roblosecurity", String.valueOf(zM6816u)).m24388l());
            C9721q.m38948h("roblox.config", "updateNativeCookies: pushed len=" + strMo19809d.length() + " shellHasRoblosecurity=" + zContains + " engineHasRoblosecurity=" + zM6816u + " webviewState=" + strM19764j);
        }
    }

    /* JADX INFO: renamed from: U */
    public static SharedPreferences m6759U(Context context) {
        return C9730z.m38990a(context, "prefs");
    }

    /* JADX INFO: renamed from: U0 */
    public static void m6760U0() {
        NativeSettingsInterface.nativeSetCacheDirectory(f5119n);
        NativeSettingsInterface.nativeSetFilesDirectory(f5120o);
    }

    /* JADX INFO: renamed from: V */
    public static String m6761V(String str) {
        Matcher matcher = f5122q.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public static void m6762V0() {
        NativeSettingsInterface.nativeSetHttpClientProxy(System.getProperty("http.proxyHost", BuildConfig.FLAVOR), Long.getLong("http.proxyPort", 0L).longValue());
    }

    /* JADX INFO: renamed from: W */
    public static String m6763W() {
        return f5108c;
    }

    /* JADX INFO: renamed from: W0 */
    public static void m6764W0() {
        m6766X0(true);
    }

    /* JADX INFO: renamed from: X */
    public static String m6765X() {
        return "my/account#!/notifications";
    }

    /* JADX INFO: renamed from: X0 */
    public static void m6766X0(boolean z10) {
        NativeSettingsInterface.nativeSetExceptionReasonFilename(m6826z());
        NativeSettingsInterface.nativeSetBaseUrl(m6788g(), m6790h());
        NativeSettingsInterface.nativeSetRobloxChannel(m6763W());
        if (C1336h.m7066a().mo7180Q0()) {
            NativeSettingsInterface.nativeOverrideChannelPlatformName2(m6743M());
        } else {
            NativeSettingsInterface.nativeOverrideChannelPlatformName(m6743M());
        }
        if (f5119n == null) {
            throw new NullPointerException("Missing cacheDirectory");
        }
        m6760U0();
        NativeSettingsInterface.nativeInitFastLog();
        NativeSettingsInterface.nativeSetRobloxVersion(m6785e1());
        C9704c.f36514c.mo39979a(new Runnable() { // from class: bh.a1
            @Override // java.lang.Runnable
            public final void run() {
                C1250b1.m6771a();
            }
        }, C9987a0.m39951a());
        m6791h0();
        if (C6560k0.m27896T()) {
            NativeSettingsInterface.nativeSetUserId("1");
        }
        if (z10) {
            m6758T0();
        }
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m6767Y() {
        return f5111f;
    }

    /* JADX INFO: renamed from: Y0 */
    public static void m6768Y0() {
        NativeSettingsInterface.nativeSetPlatformHeadersWithIdfa(f5125t, "googleplay", C9704c.m38900d());
    }

    /* JADX INFO: renamed from: Z */
    public static String m6769Z(long j10) {
        return C9703b0.m38897a("%sv1/users/%d", m6796k(), Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: Z0 */
    public static String m6770Z0() {
        return m6777c() + "v1/mobile-client-version?appVersion=" + m6727E() + m6785e1();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6771a() {
        m6768Y0();
        LoggingProtocol.m16514g("get_advertisingid_end");
    }

    /* JADX INFO: renamed from: a0 */
    public static String m6772a0(long j10) {
        return m6788g() + "users/" + j10 + "/friends#!/friend-requests";
    }

    /* JADX INFO: renamed from: a1 */
    public static String m6773a1() {
        return f5115j;
    }

    /* JADX INFO: renamed from: b */
    public static String m6774b() {
        return m6788g().replace("www.", "apis.");
    }

    /* JADX INFO: renamed from: b0 */
    public static String m6775b0(long j10) {
        return m6788g() + "users/" + j10 + "/friends#!/friends";
    }

    /* JADX INFO: renamed from: b1 */
    public static String m6776b1() {
        return m6796k() + "v1/users/authenticated";
    }

    /* JADX INFO: renamed from: c */
    public static String m6777c() {
        return "https://clientsettingscdn." + m6749P();
    }

    /* JADX INFO: renamed from: c0 */
    public static String m6778c0(long j10) {
        return m6788g() + "users/" + j10 + "/profile";
    }

    /* JADX INFO: renamed from: c1 */
    public static String m6779c1() {
        return m6798l() + "v1/google/validate";
    }

    /* JADX INFO: renamed from: d */
    public static String m6780d(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6777c());
        sb2.append("v2/settings");
        if (z10) {
            sb2.append("-compressed");
        }
        sb2.append("/application/");
        sb2.append(m6743M());
        String strM6763W = m6763W();
        if (!strM6763W.isEmpty()) {
            sb2.append("/bucket/");
            sb2.append(strM6763W);
        }
        if (z10) {
            sb2.append("/");
            sb2.append("06a11b9007aec583915468186bc3ce7251250c16a99abf9d626c481e046d3ff9");
            sb2.append(".dcz");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d0 */
    public static String m6781d0(String str) {
        long jM19735g = C3862h.m19727e().m19735g();
        if (jM19735g == -1) {
            return m6788g() + "users/" + str;
        }
        return m6788g() + "users/" + jM19735g + "/" + str;
    }

    /* JADX INFO: renamed from: d1 */
    public static String m6782d1() {
        return m6798l() + "v1/google/purchase";
    }

    /* JADX INFO: renamed from: e */
    public static String m6783e() {
        return m6774b() + "v1/attribution-eligibility";
    }

    /* JADX INFO: renamed from: e0 */
    public static String m6784e0() {
        return m6788g() + "home";
    }

    /* JADX INFO: renamed from: e1 */
    public static String m6785e1() {
        return "2.748.1527";
    }

    /* JADX INFO: renamed from: f */
    public static String m6786f() {
        return m6794j() + "v1/user/currency";
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m6787f0() {
        return f5108c.isEmpty();
    }

    /* JADX INFO: renamed from: g */
    public static String m6788g() {
        return "https://" + f5107b.m38913d();
    }

    /* JADX INFO: renamed from: g0 */
    public static void m6789g0(Context context) {
        f5120o = context.getFilesDir().getAbsolutePath();
        f5119n = context.getCacheDir().getAbsolutePath();
        f5125t = Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    /* JADX INFO: renamed from: h */
    public static String m6790h() {
        if (f5113h == null) {
            return "https://api." + m6749P();
        }
        return "https://" + f5113h;
    }

    /* JADX INFO: renamed from: h0 */
    public static void m6791h0() {
        if (f5114i) {
            return;
        }
        ApplicationInfo applicationInfo = RobloxApplication.m15178f().getApplicationInfo();
        if (NativeSettingsInterface.nativeInitCrashpad(NativeInitCrashpadParams.builder().mo16295c(m6785e1()).mo16296d(m6788g()).mo16299g(m6745N()).mo16304l(C1336h.m7066a().mo7161N2()).mo16303k(C1336h.m7066a().mo7231X3()).mo16301i(CrashpadHandler.class.getCanonicalName()).mo16300h(Arrays.asList("ANDROID_DATA=" + System.getenv("ANDROID_DATA"), "ANDROID_ROOT=" + System.getenv("ANDROID_ROOT"), "ANDROID_STORAGE=" + System.getenv("ANDROID_STORAGE"), "LIBRARYPATH=" + applicationInfo.nativeLibraryDir, "CLASSPATH=.:" + applicationInfo.sourceDir)).mo16302j(m6795j0()).mo16297e(C9712h.m38927a()).mo16298f(C1336h.m7066a().mo7143K5()).m16310b())) {
            f5114i = true;
            C9721q.m38948h("roblox.config", "Crashpad monitoring with API unification is ON");
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m6792i() {
        return "https://auth." + m6749P();
    }

    /* JADX INFO: renamed from: i0 */
    public static void m6793i0(Context context, C10050c c10050c) {
        String string = Settings.Global.getString(context.getContentResolver(), "roblox_channel_override");
        if (string != null) {
            string = string.trim();
        }
        boolean z10 = (f5112g || TextUtils.isEmpty(string)) ? false : true;
        if (z10) {
            C9721q.m38948h("roblox.config", "Using channel from launch override: " + string);
            m6750P0(string);
        }
        if (c10050c != null) {
            if (!f5112g && !z10) {
                m6750P0(c10050c.m40124h());
            }
            String strM40117a = c10050c.m40117a();
            if (m6742L0(c10050c)) {
                C9721q.m38948h("roblox.config", "initConfig: Set base-URL from: " + f5107b + " => " + strM40117a);
            }
        }
        m6744M0(C9730z.m38991b(context, "configure_dev_roblox", true).getString("BaseApiUrl", null));
        f5124s = m6759U(context);
        if (C1336h.m7066a().mo7403v3()) {
            m6748O0(m6721B(context));
            m6746N0(m6723C(context));
            f5111f = m6759U(context).getString("supportsAndroidBinaries", BuildConfig.FLAVOR).equals("true");
        }
        String strM6725D = m6725D(context);
        if (!f5112g && !z10 && !strM6725D.isEmpty()) {
            C9721q.m38948h("roblox.config", "Found channel from preferences: " + strM6725D);
            m6750P0(strM6725D);
        }
        m6756S0(context);
        if (c10050c == null || TextUtils.isEmpty(c10050c.m40127k())) {
            f5115j = m6800m(context);
            return;
        }
        f5115j = c10050c.m40127k();
        f5121p = true;
        C9721q.m38951k("roblox.config", "Using a custom user agent: " + f5115j);
    }

    /* JADX INFO: renamed from: j */
    public static String m6794j() {
        return "https://economy." + m6749P();
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m6795j0() {
        return Build.VERSION.SDK_INT >= 29;
    }

    /* JADX INFO: renamed from: k */
    public static String m6796k() {
        return "https://users." + m6749P();
    }

    /* JADX INFO: renamed from: k0 */
    public static boolean m6797k0() {
        return f5117l;
    }

    /* JADX INFO: renamed from: l */
    public static String m6798l() {
        return m6788g().replace("www.", "billing.");
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m6799l0() {
        return (!C1336h.m7066a().mo7211U4() || m6797k0() || m6809q0()) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    public static String m6800m(Context context) {
        return m6802n(context, Payload.SOURCE_GOOGLE);
    }

    /* JADX INFO: renamed from: m0 */
    public static boolean m6801m0(String str) {
        String strM6761V = m6761V(str);
        return (!m6803n0(str)) & ((strM6761V == null || strM6761V.isEmpty()) ? false : true);
    }

    /* JADX INFO: renamed from: n */
    public static String m6802n(Context context, String str) {
        return C1672g.m9082a(context, m6785e1(), "AppleWebKit/537.36", "GlobalDist", "GooglePlayStore", "questvr".equals(str), m6807p0(), m6797k0(), m6815t0());
    }

    /* JADX INFO: renamed from: n0 */
    public static boolean m6803n0(String str) {
        return str.contains("Login/FulfillConstraint.aspx") || str.toLowerCase().contains("login/maintenance");
    }

    /* JADX INFO: renamed from: o */
    public static String m6804o() {
        return m6788g() + "mobile-app-upgrades/native-ios/bc";
    }

    /* JADX INFO: renamed from: o0 */
    public static boolean m6805o0() {
        if (C1336h.m7066a().mo7156M4()) {
            return true;
        }
        return C1336h.m7066a().mo7426y5() && m6811r0();
    }

    /* JADX INFO: renamed from: p */
    public static String m6806p(String str, String str2) {
        return C9703b0.m38897a("%scaptcha/app/login?credentialsType=%s&credentialsValue=%s&hybrid-return-token=1", m6788g(), str, str2);
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m6807p0() {
        return !f5116k;
    }

    /* JADX INFO: renamed from: q */
    public static String m6808q() {
        return C9703b0.m38897a("%scaptcha/app/signup?hybrid-return-token=1", m6788g());
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m6809q0() {
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m6810r(Context context) {
        return m6759U(context).getBoolean("under13", true);
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m6811r0() {
        return f5116k;
    }

    /* JADX INFO: renamed from: s */
    public static void m6812s(Context context) {
        m6759U(context).edit().remove("moduleName").apply();
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m6813s0() {
        return f5107b.m38912c().contains(".robloxlabs.com");
    }

    /* JADX INFO: renamed from: t */
    public static String m6814t() {
        if (!f5121p) {
            return "GlobalDist";
        }
        Matcher matcher = Pattern.compile("\\b[A-Za-z]+Dist\\b").matcher(f5115j);
        if (matcher.find()) {
            return matcher.group();
        }
        C9721q.m38945e("roblox.config", "Unable to find correct distributor type inside customized user agent.");
        return "GlobalDist";
    }

    /* JADX INFO: renamed from: t0 */
    public static boolean m6815t0() {
        return f5118m;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m6816u() {
        if (!C1336h.m7066a().mo7215V1()) {
            return false;
        }
        try {
            String strNativeGetCookiesInNetscapeFormat = NativeSettingsInterface.nativeGetCookiesInNetscapeFormat(m6788g());
            return strNativeGetCookiesInNetscapeFormat != null && strNativeGetCookiesInNetscapeFormat.contains(".ROBLOSECURITY");
        } catch (Throwable th2) {
            C9721q.m38951k("roblox.config", "engineHasSecurityCookie: read-back failed: " + th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: u0 */
    public static String m6817u0() {
        return "^(https?://" + Pattern.quote(m6733H()) + "(?:login|newlogin))(?!/reset-password).*";
    }

    /* JADX INFO: renamed from: v */
    public static String m6818v(String str, int i10) {
        return "&counterName=" + str + "&amount=" + i10;
    }

    /* JADX INFO: renamed from: v0 */
    public static String m6819v0() {
        return m6792i() + "/v2/logout";
    }

    /* JADX INFO: renamed from: w */
    public static String m6820w() {
        return "https://ephemeralcounters.api." + m6749P() + "v1.1/Counters/Increment/?apiKey=76E5A40C-3AE1-4028-9F10-7C62520BD94F";
    }

    /* JADX INFO: renamed from: w0 */
    public static String m6821w0() {
        return m6788g() + "my/messages/#!/inbox";
    }

    /* JADX INFO: renamed from: x */
    public static String m6822x(String str, long j10) {
        return "&sequenceName=" + str + "&value=" + j10;
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m6823x0() {
        return f5123r;
    }

    /* JADX INFO: renamed from: y */
    public static String m6824y() {
        return "https://ephemeralcounters.api." + m6749P() + "v1.0/SequenceStatistics/AddToSequence?apiKey=76E5A40C-3AE1-4028-9F10-7C62520BD94F";
    }

    /* JADX INFO: renamed from: y0 */
    public static String m6825y0() {
        return m6788g() + C1336h.m7066a().mo7250a2();
    }

    /* JADX INFO: renamed from: z */
    public static String m6826z() {
        return "exception_reason.txt";
    }

    /* JADX INFO: renamed from: z0 */
    public static String m6827z0() {
        return m6788g() + "login/resetpasswordrequest/success";
    }
}
