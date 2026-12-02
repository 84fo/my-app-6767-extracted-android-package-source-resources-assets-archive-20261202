package com.roblox.client.appsflyer;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import bh.C1250b1;
import bh.C1312u0;
import bi.C1336h;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.sdk_base.referrer.Payload;
import com.appsflyer.share.AFInAppEventParameterName;
import com.appsflyer.share.AFInAppEventType;
import com.appsflyer.share.AppsFlyerConsent;
import com.appsflyer.share.AppsFlyerConversionListener;
import com.appsflyer.share.SessionReadyListener;
import com.appsflyer.share.deeplink.DeepLinkListener;
import com.appsflyer.share.deeplink.DeepLinkResult;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.universalapp.messagebus.MessageBus;
import com.roblox.universalapp.messagebus.MessageBusHelper;
import dj.C3858d;
import dj.C3861g;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;
import mv.AbstractC8403i0;
import mv.C8397f0;
import mv.C8401h0;
import mv.InterfaceC8394e;
import mv.InterfaceC8396f;
import org.json.JSONException;
import org.json.JSONObject;
import p104eh.C4230a;
import p104eh.C4233b0;
import p104eh.C4276z;
import p104eh.InterfaceC4231a0;
import p135fn.C5266c;
import p294mi.C8076k;
import p311nk.C8770c;
import p331ob.C9634ze;
import p340ok.C9703b0;
import p340ok.C9721q;
import p532wh.C12588b;
import p598ym.C13298g;

/* JADX INFO: renamed from: com.roblox.client.appsflyer.a */
/* JADX INFO: loaded from: classes2.dex */
public class C2941a extends C3858d {

    /* JADX INFO: renamed from: r */
    public static final Pattern f11560r = Pattern.compile("[A-Za-z0-9_-]+");

    /* JADX INFO: renamed from: b */
    public Context f11561b;

    /* JADX INFO: renamed from: c */
    public boolean f11562c = false;

    /* JADX INFO: renamed from: d */
    public final Object f11563d = new Object();

    /* JADX INFO: renamed from: e */
    public boolean f11564e = false;

    /* JADX INFO: renamed from: f */
    public boolean f11565f = false;

    /* JADX INFO: renamed from: g */
    public boolean f11566g = false;

    /* JADX INFO: renamed from: h */
    public boolean f11567h = false;

    /* JADX INFO: renamed from: i */
    public boolean f11568i = false;

    /* JADX INFO: renamed from: j */
    public boolean f11569j = false;

    /* JADX INFO: renamed from: k */
    public final Object f11570k = new Object();

    /* JADX INFO: renamed from: l */
    public volatile boolean f11571l = false;

    /* JADX INFO: renamed from: m */
    public boolean f11572m = false;

    /* JADX INFO: renamed from: n */
    public String f11573n = null;

    /* JADX INFO: renamed from: o */
    public volatile boolean f11574o = false;

    /* JADX INFO: renamed from: p */
    public volatile String f11575p = "Unresolved";

    /* JADX INFO: renamed from: q */
    public boolean f11576q = false;

    /* JADX INFO: renamed from: com.roblox.client.appsflyer.a$a */
    public class a implements AppsFlyerConversionListener {
        public a() {
        }

        @Override // com.appsflyer.share.AppsFlyerConversionListener
        public void onConversionDataFail(String str) {
        }

        @Override // com.appsflyer.share.AppsFlyerConversionListener
        public void onConversionDataSuccess(Map<String, Object> map) {
            C2941a.this.m15273U(map);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.appsflyer.a$b */
    public class b implements DeepLinkListener {
        public b() {
        }

        @Override // com.appsflyer.share.deeplink.DeepLinkListener
        public void onDeepLinking(DeepLinkResult deepLinkResult) {
            C2941a.this.m15277W(deepLinkResult);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.appsflyer.a$c */
    public class c implements InterfaceC8396f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f11579a;

        public c(Context context) {
            this.f11579a = context;
        }

        @Override // mv.InterfaceC8396f
        public void onFailure(@NonNull InterfaceC8394e interfaceC8394e, @NonNull IOException iOException) {
            C2941a.this.m15300n0(this.f11579a, null);
        }

        @Override // mv.InterfaceC8396f
        public void onResponse(@NonNull InterfaceC8394e interfaceC8394e, @NonNull C8401h0 c8401h0) {
            C2941a.this.m15300n0(this.f11579a, C2941a.m15247x0(c8401h0));
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.appsflyer.a$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final boolean f11581a;

        /* JADX INFO: renamed from: b */
        public final boolean f11582b;

        public d(boolean z10, boolean z11) {
            this.f11581a = z10;
            this.f11582b = z11;
        }

        /* JADX INFO: renamed from: a */
        public boolean m15320a() {
            return this.f11581a && !this.f11582b;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.appsflyer.a$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public static final C2941a f11583a = new C2941a();
    }

    public C2941a() {
        C9721q.m38948h("AppsFlyerManager", "[AppsFlyerManager]: Constructor called.");
    }

    /* JADX INFO: renamed from: C */
    public static Boolean m15218C(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("consented")) {
            return null;
        }
        return Boolean.valueOf(jSONObject.optBoolean("consented"));
    }

    /* JADX INFO: renamed from: F */
    public static String m15219F(Boolean bool) {
        if (bool == null) {
            return "Unresolved";
        }
        return bool.booleanValue() ? "Flagged" : "NotFlagged";
    }

    /* JADX INFO: renamed from: G */
    public static C8397f0 m15220G() {
        return new C8397f0.a().m34402t(C1250b1.m6783e()).m34387e().m34384b();
    }

    /* JADX INFO: renamed from: J0 */
    public static void m15221J0(Context context, String str, long j10) {
        SharedPreferences.Editor editorEdit = m15231R(context).edit();
        editorEdit.putLong(str, j10);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: L0 */
    public static String m15222L0(Map<String, Object> map) {
        String strM15230Q0 = m15230Q0(map, "af_ad");
        return m15236Y0(map) ? m15224N(strM15230Q0, m15230Q0(map, "adgroup")) : strM15230Q0;
    }

    /* JADX INFO: renamed from: M0 */
    public static String m15223M0(Map<String, Object> map) {
        return m15224N(m15230Q0(map, "af_adset"), m15230Q0(map, "adset"));
    }

    /* JADX INFO: renamed from: N */
    public static String m15224N(String... strArr) {
        for (String str : strArr) {
            if (str != null && !str.isEmpty()) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public static String m15225N0(String str, String str2, String str3, String str4) {
        return m15224N(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: O0 */
    public static String m15226O0(Map<String, Object> map) {
        return m15225N0(m15233W0(map, "af_ad"), m15233W0(map, "af_adset"), m15233W0(map, "adgroup"), m15233W0(map, "adset"));
    }

    /* JADX INFO: renamed from: P */
    public static C2941a m15227P() {
        return e.f11583a;
    }

    /* JADX INFO: renamed from: P0 */
    public static String m15228P0(Map<String, Object> map) {
        return m15224N(m15230Q0(map, "af_c_id"), m15230Q0(map, Payload.CAMPAIGN_ID));
    }

    /* JADX INFO: renamed from: Q */
    public static long m15229Q(Context context, String str, long j10) {
        return m15231R(context).getLong(str, j10);
    }

    /* JADX INFO: renamed from: Q0 */
    public static String m15230Q0(Map<String, Object> map, String str) {
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        return C9703b0.m38898b(obj);
    }

    /* JADX INFO: renamed from: R */
    public static SharedPreferences m15231R(Context context) {
        return context.getSharedPreferences("APPS_FLYER_SHARED_PREFS", 0);
    }

    /* JADX INFO: renamed from: S */
    public static String m15232S(long j10) {
        return "signupReportedTimeInSeconds_" + j10;
    }

    /* JADX INFO: renamed from: W0 */
    public static String m15233W0(Map<String, Object> map, String str) {
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: X0 */
    public static String m15234X0(Object obj) {
        if (obj == null) {
            return BuildConfig.FLAVOR;
        }
        String string = obj.toString();
        try {
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", locale);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", locale);
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat2.format(simpleDateFormat.parse(string));
        } catch (Exception unused) {
            return string;
        }
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m15235Y(long j10, long j11, long j12) {
        return j10 != 0 && j11 - j10 <= j12;
    }

    /* JADX INFO: renamed from: Y0 */
    public static boolean m15236Y0(Map<String, Object> map) {
        return (map.containsKey("af_ad") || map.containsKey("af_adset")) ? false : true;
    }

    /* JADX INFO: renamed from: i0 */
    public static String m15237i0(String str, String str2) {
        if (str == null || str2 == null || !str.contains("://navigation/crossdevice") || !f11560r.matcher(str2).matches() || str.indexOf(35) >= 0) {
            return str;
        }
        int iIndexOf = str.indexOf(63);
        String str3 = BuildConfig.FLAVOR;
        String strSubstring = iIndexOf < 0 ? BuildConfig.FLAVOR : str.substring(iIndexOf + 1);
        if (strSubstring.startsWith("code=") || strSubstring.contains("&code=")) {
            return str;
        }
        if (iIndexOf < 0) {
            str3 = "?";
        } else if (!strSubstring.isEmpty() && !strSubstring.endsWith("&")) {
            str3 = "&";
        }
        return str + str3 + "code=" + str2;
    }

    /* JADX INFO: renamed from: k0 */
    public static String m15240k0() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date());
    }

    /* JADX INFO: renamed from: o */
    public static boolean m15243o(boolean z10, Boolean bool) {
        return z10 || !Boolean.FALSE.equals(bool);
    }

    /* JADX INFO: renamed from: p0 */
    public static JSONObject m15244p0(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public static d m15245q0(String str, boolean z10) {
        boolean zBooleanValue;
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Object objOpt = jSONObject.opt("isAdConsentRequired");
                if (!(objOpt instanceof Boolean)) {
                    return null;
                }
                if (z10 && jSONObject.has("isAttributionBlocked")) {
                    Object obj = jSONObject.get("isAttributionBlocked");
                    if (!(obj instanceof Boolean)) {
                        return null;
                    }
                    zBooleanValue = ((Boolean) obj).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return new d(((Boolean) objOpt).booleanValue(), zBooleanValue);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v0 */
    public static String m15246v0(String str, String str2) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(63)) < 0) {
            return null;
        }
        int iIndexOf2 = str.indexOf(35, iIndexOf);
        int i10 = iIndexOf + 1;
        if (iIndexOf2 < 0) {
            iIndexOf2 = str.length();
        }
        for (String str3 : str.substring(i10, iIndexOf2).split("&")) {
            int iIndexOf3 = str3.indexOf(61);
            if (iIndexOf3 > 0 && str3.substring(0, iIndexOf3).equals(str2)) {
                try {
                    return URLDecoder.decode(str3.substring(iIndexOf3 + 1), "UTF-8");
                } catch (UnsupportedEncodingException | IllegalArgumentException unused) {
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public static d m15247x0(C8401h0 c8401h0) {
        try {
            AbstractC8403i0 body = c8401h0.getBody();
            try {
                if (!c8401h0.getIsSuccessful() || body == null) {
                    if (body != null) {
                        body.close();
                    }
                    return null;
                }
                d dVarM15245q0 = m15245q0(body.m34484h(), C1336h.m7066a().mo7132J1());
                body.close();
                return dVarM15245q0;
            } catch (Throwable th2) {
                if (body != null) {
                    try {
                        body.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException unused) {
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public final void m15248A(Context context) {
        synchronized (this.f11563d) {
            m15231R(context).edit().remove("delayedStartConsentTs").remove("delayedStartConsentApplySharingFilter").remove("delayedStartConsentDma").apply();
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final void m15249A0(Context context) {
        boolean zM15279Z = m15279Z();
        C9721q.m38948h("AppsFlyerManager", "Login retention: enabled=" + zM15279Z);
        if (zM15279Z) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long jConvert = timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
            long jM36086j = C8770c.m36077c().m36086j();
            long jM15229Q = m15229Q(context, m15232S(jM36086j), 0L);
            if (jM15229Q > 0) {
                long jConvert2 = TimeUnit.DAYS.convert(jConvert - jM15229Q, timeUnit);
                if (jConvert2 < 1 || jConvert2 > 3) {
                    return;
                }
                Locale locale = Locale.ENGLISH;
                String str = String.format(locale, "af_retention_d%d", Long.valueOf(jConvert2));
                String str2 = String.format(locale, "Android-AppsFlyer-AppRetention-D%d", Long.valueOf(jConvert2));
                String str3 = String.format(locale, "appRetentionReportedD%d", Long.valueOf(jConvert2));
                String str4 = str3 + "_" + jM36086j;
                if (m15268O(context, str4, false)) {
                    return;
                }
                m15262I0(context, str4, true);
                if (!C1336h.m7066a().mo7254a6()) {
                    AppsFlyerLib.getInstance().logEvent(this.f11561b, str, null);
                }
                m15256E0(str3, null);
                m15254D0(str2);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final long m15250B() {
        return ((long) C1336h.m7066a().mo7093D4()) * 1000;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m15251B0(String str) {
        if (C1336h.m7066a().mo7173P0()) {
            synchronized (this.f11563d) {
                try {
                    if (this.f11576q) {
                        return;
                    }
                    this.f11576q = true;
                    m15252C0(String.format(Locale.ROOT, str, this.f11575p));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m15252C0(String str) {
        C5266c.m24369b(new C5266c.a(str, C9634ze.m38567a(new Object[]{TelemetryBackend.COUNTER})).m24383j(2026, 7, 30).m24377d());
    }

    /* JADX INFO: renamed from: D */
    public final void m15253D(String str) {
        AppsFlyerLib.getInstance().start();
        if (str != null) {
            m15252C0(str);
            m15251B0(this.f11574o ? "Android-AppsFlyer-StartOutcome-Filtered-%s" : "Android-AppsFlyer-StartOutcome-Unfiltered-%s");
        }
        m15305r0();
    }

    /* JADX INFO: renamed from: D0 */
    public final void m15254D0(String str) {
        C3861g.m19667b().m19717q(str);
    }

    /* JADX INFO: renamed from: E */
    public final void m15255E(Context context) {
        m15262I0(context, "enableTracking", true);
        m15275V(true);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m15256E0(String str, List<NameValuePair> list) {
        C1312u0.m6896i(str, "appsFlyer", list);
    }

    /* JADX INFO: renamed from: F0 */
    public final d m15257F0() {
        try {
            C8401h0 c8401h0Mo34365j = C8076k.m32890a().m32891b().mo34289a(m15220G()).mo34365j();
            try {
                d dVarM15247x0 = m15247x0(c8401h0Mo34365j);
                if (c8401h0Mo34365j != null) {
                    c8401h0Mo34365j.close();
                }
                return dVarM15247x0;
            } catch (Throwable th2) {
                if (c8401h0Mo34365j != null) {
                    try {
                        c8401h0Mo34365j.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m15258G0(Context context) {
        d dVarM15314w0;
        d dVarM15314w1;
        if (!C1336h.m7066a().mo7132J1()) {
            synchronized (this.f11563d) {
                try {
                    dVarM15314w0 = m15314w0(context);
                    if (dVarM15314w0 != null && dVarM15314w0.m15320a()) {
                        m15291f0(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (dVarM15314w0 == null) {
                m15263J(context);
                return;
            } else {
                m15252C0("Android-AppsFlyer-Eligibility-CacheHit");
                m15306s(context, dVarM15314w0.f11581a, true);
                return;
            }
        }
        synchronized (this.f11563d) {
            try {
                dVarM15314w1 = m15314w0(context);
                if (dVarM15314w1 != null) {
                    if (dVarM15314w1.m15320a()) {
                        m15291f0(context);
                    }
                    this.f11564e = false;
                    if (dVarM15314w1.f11582b) {
                        this.f11565f = true;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (dVarM15314w1 == null) {
            m15263J(context);
        } else {
            m15252C0("Android-AppsFlyer-Eligibility-CacheHit");
            m15304r(context, dVarM15314w1);
        }
    }

    /* JADX INFO: renamed from: H */
    public final long m15259H() {
        return ((long) C1336h.m7066a().mo7185Q5()) * 1000;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m15260H0() {
        JSONObject jSONObjectM50797j;
        if (this.f16200a == null) {
            return;
        }
        synchronized (this.f11563d) {
            try {
                if (this.f11567h) {
                    return;
                }
                this.f11567h = true;
                String dataString = this.f16200a.getDataString();
                String strM15224N = m15224N(m15246v0(dataString, "deep_link_value"), m15246v0(dataString, "af_dp"));
                if (strM15224N == null) {
                    return;
                }
                if (C1336h.m7066a().mo7388t2() && C1336h.m7066a().mo7226W5()) {
                    strM15224N = m15237i0(strM15224N, m15246v0(dataString, "code"));
                }
                if (C1336h.m7066a().mo7303h1()) {
                    jSONObjectM50797j = C13298g.m50776G().m50797j(strM15224N, "android_appsflyer_udl", false);
                } else {
                    C13298g.m50776G().m50795h(strM15224N, "android_appsflyer_udl", false);
                    jSONObjectM50797j = null;
                }
                if (C1336h.m7066a().mo7226W5()) {
                    strM15224N = m15237i0(strM15224N, m15246v0(dataString, "code"));
                    if (jSONObjectM50797j != null) {
                        C13298g.m50776G().m50792L(jSONObjectM50797j, strM15224N);
                    }
                }
                C13298g.m50776G().m50801n(strM15224N, null, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m15261I() {
        if (!C1336h.m7066a().mo7080B5() || C8770c.m36077c().m36090n()) {
            return;
        }
        AppsFlyerLib.getInstance().setDisableAdvertisingIdentifiers(false);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m15262I0(Context context, String str, boolean z10) {
        SharedPreferences.Editor editorEdit = m15231R(context).edit();
        editorEdit.putBoolean(str, z10);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: J */
    public final void m15263J(Context context) {
        C8076k.m32890a().m32891b().mo34289a(m15220G()).mo34363b0(new c(context));
    }

    /* JADX INFO: renamed from: K */
    public void m15264K(Context context) {
        m15276V0(context, null);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m15265K0(Context context, long j10) {
        Context applicationContext = context.getApplicationContext();
        long jCurrentTimeMillis = j10 - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            m15264K(applicationContext);
        } else {
            ConsentBackstopWorker.INSTANCE.m15217b(applicationContext, jCurrentTimeMillis);
        }
    }

    /* JADX INFO: renamed from: L */
    public void m15266L() {
        if (this.f11561b == null) {
            return;
        }
        synchronized (this.f11563d) {
            try {
                if (this.f11562c) {
                    return;
                }
                long j10 = m15231R(this.f11561b).getLong("delayedStartBackstopDeadline", 0L);
                if (j10 == 0 || System.currentTimeMillis() < j10) {
                    return;
                }
                m15267M(this.f11561b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public void m15267M(Context context) {
        synchronized (this.f11563d) {
            try {
                if (this.f11562c) {
                    return;
                }
                boolean z10 = m15231R(context).getBoolean("delayedStartBackstopEligibilityResolved", true);
                if (z10) {
                    m15252C0("Android-AppsFlyer-Eligibility-Recheck-Skipped");
                    m15264K(context);
                    return;
                }
                m15252C0("Android-AppsFlyer-Eligibility-Recheck-Attempted");
                d dVarM15257F0 = m15257F0();
                if (dVarM15257F0 != null) {
                    synchronized (this.f11563d) {
                        try {
                            boolean z11 = this.f11564e;
                            this.f11564e = false;
                            if (dVarM15257F0.f11582b) {
                                this.f11565f = true;
                                m15313w(context, dVarM15257F0);
                            } else if (z11) {
                                m15296j0(context, dVarM15257F0.f11581a);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                if (dVarM15257F0 == null || !dVarM15257F0.f11582b) {
                    m15298m0(context, dVarM15257F0 == null ? null : Boolean.valueOf(dVarM15257F0.f11581a));
                } else {
                    m15252C0("Android-AppsFlyer-Eligibility-Recheck-Blocked");
                    m15302p(context);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m15268O(Context context, String str, boolean z10) {
        return m15231R(context).getBoolean(str, z10);
    }

    /* JADX INFO: renamed from: R0 */
    public void m15269R0(Context context, boolean z10) {
        m15262I0(context, "disableDeeplinkTracking", !z10);
        C4276z.m20996C(context);
        synchronized (this.f11563d) {
            try {
                if (this.f11562c) {
                    if (z10 && AppsFlyerLib.getInstance().isStopped()) {
                        m15307s0(context, null, false);
                    } else if (!z10 && !AppsFlyerLib.getInstance().isStopped()) {
                        AppsFlyerLib.getInstance().stop(true, context);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m15270S0() {
        synchronized (this.f11563d) {
            try {
                if (!this.f11566g) {
                    return false;
                }
                if (!C1336h.m7066a().mo7407w0()) {
                    return false;
                }
                m15252C0("Android-AppsFlyer-DeferredRoute-Skip-ConsentHeld");
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public void m15271T(Map<String, String> map) {
        JSONObject jSONObjectM50797j;
        String strM15237i0 = map.get("af_dp");
        if (strM15237i0 != null) {
            if (C1336h.m7066a().mo7388t2() && C1336h.m7066a().mo7226W5()) {
                strM15237i0 = m15237i0(strM15237i0, map.get("code"));
            }
            if (C1336h.m7066a().mo7303h1()) {
                jSONObjectM50797j = C13298g.m50776G().m50797j(strM15237i0, "android_appsflyer_re_engagement", false);
            } else {
                C13298g.m50776G().m50795h(strM15237i0, "android_appsflyer_re_engagement", false);
                jSONObjectM50797j = null;
            }
            String str = map.get("link");
            String strM15225N0 = m15225N0(map.get("af_ad"), map.get("af_adset"), map.get("adgroup"), map.get("adset"));
            if (C1336h.m7066a().mo7226W5()) {
                strM15237i0 = m15237i0(strM15237i0, map.get("code"));
                if (jSONObjectM50797j != null) {
                    C13298g.m50776G().m50792L(jSONObjectM50797j, strM15237i0);
                }
            }
            if (str != null) {
                C13298g.m50776G().m50801n(strM15237i0, str, strM15225N0);
            } else {
                C9721q.m38945e("AppsFlyerManager", "Received null attribution URL. This should never happen.");
                C13298g.m50776G().m50801n(strM15237i0, null, strM15225N0);
            }
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final void m15272T0(Context context, String str) {
        synchronized (this.f11563d) {
            if (!this.f11562c && !m15283b0()) {
                boolean zM15285c0 = m15285c0(context);
                this.f11562c = true;
                m15307s0(context, str, zM15285c0);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public void m15273U(Map<String, Object> map) {
        String strM15226O0;
        JSONObject jSONObjectM50797j;
        C9721q.m38948h("AppsFlyerManager", "media-source: " + ((String) map.get("media_source")));
        boolean zEquals = Boolean.TRUE.equals(map.get("is_first_launch"));
        if (zEquals) {
            m15309t0(map);
        }
        if (zEquals && map.containsKey("af_dp")) {
            if (!m15270S0() && m15316y("Android-AppsFlyer-DeferredRoute-Skip-Gcd")) {
                boolean zMo7226W5 = C1336h.m7066a().mo7226W5();
                HashMap map2 = new HashMap();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    map2.put(entry.getKey(), (value == null && zMo7226W5 && "code".equals(entry.getKey())) ? null : String.valueOf(value));
                }
                String str = map2.get("af_dp");
                if (str != null) {
                    if (C1336h.m7066a().mo7303h1()) {
                        C13298g.m50776G().m50797j(str, "android_appsflyer_gcd", false);
                    } else {
                        C13298g.m50776G().m50795h(str, "android_appsflyer_gcd", true);
                    }
                }
                m15271T(map2);
                return;
            }
            return;
        }
        if (!zEquals || !(map.get("deep_link_value") instanceof String) || ((String) map.get("deep_link_value")).isEmpty()) {
            if (!zEquals || !C1336h.m7066a().mo7193S() || (strM15226O0 = m15226O0(map)) == null || m15270S0()) {
                return;
            }
            m15311u0(strM15226O0);
            return;
        }
        String strM15237i0 = (String) map.get("deep_link_value");
        if (!m15270S0() && m15316y("Android-AppsFlyer-DeferredRoute-Skip-Gcd")) {
            if (C1336h.m7066a().mo7388t2() && C1336h.m7066a().mo7226W5()) {
                Object obj = map.get("code");
                strM15237i0 = m15237i0(strM15237i0, obj instanceof String ? (String) obj : null);
            }
            if (C1336h.m7066a().mo7303h1()) {
                jSONObjectM50797j = C13298g.m50776G().m50797j(strM15237i0, "android_appsflyer_gcd", false);
            } else {
                C13298g.m50776G().m50795h(strM15237i0, "android_appsflyer_gcd", true);
                jSONObjectM50797j = null;
            }
            String strM15226O1 = m15226O0(map);
            if (C1336h.m7066a().mo7226W5()) {
                Object obj2 = map.get("code");
                strM15237i0 = m15237i0(strM15237i0, obj2 instanceof String ? (String) obj2 : null);
                if (jSONObjectM50797j != null) {
                    C13298g.m50776G().m50792L(jSONObjectM50797j, strM15237i0);
                }
            }
            C13298g.m50776G().m50801n(strM15237i0, null, strM15226O1);
        }
    }

    /* JADX INFO: renamed from: U0 */
    public final void m15274U0(Context context) {
        if (!m15285c0(context)) {
            m15272T0(context, "Android-AppsFlyer-Start-AtInit");
        } else {
            m15251B0("Android-AppsFlyer-StartOutcome-Skip-OptedOut-%s");
            m15305r0();
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m15275V(boolean z10) {
        if (z10) {
            AppsFlyerLib.getInstance().anonymizeUser(false);
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final void m15276V0(Context context, Boolean bool) {
        boolean zM15243o;
        synchronized (this.f11563d) {
            try {
                if (!this.f11562c && !m15283b0() && !m15278X(context)) {
                    if (bool != null) {
                        boolean z10 = m15231R(context).getBoolean("delayedStartBackstopEligibilityResolved", true);
                        if (!z10) {
                            m15315x(context, bool.booleanValue());
                        }
                        zM15243o = m15243o(z10, bool);
                    } else {
                        zM15243o = true;
                    }
                    if (zM15243o) {
                        AppsFlyerLib.getInstance().setSharingFilterForPartners("all");
                        if (C1336h.m7066a().mo7173P0()) {
                            this.f11574o = true;
                        }
                        m15312v(context, true, null);
                    }
                    if (zM15243o) {
                        C4276z.m21018y(context);
                    } else {
                        m15296j0(context, false);
                    }
                    boolean zM15285c0 = m15285c0(context);
                    this.f11562c = true;
                    m15307s0(context, zM15243o ? "Android-AppsFlyer-Start-Backstop" : "Android-AppsFlyer-Start-BackstopGeoResolved", zM15285c0);
                    m15318z(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public void m15277W(DeepLinkResult deepLinkResult) {
        String deepLinkValue;
        JSONObject jSONObjectM50797j;
        if (deepLinkResult.getStatus() != DeepLinkResult.Status.FOUND || deepLinkResult.getDeepLink() == null || (deepLinkValue = deepLinkResult.getDeepLink().getDeepLinkValue()) == null || deepLinkValue.isEmpty()) {
            return;
        }
        Boolean boolIsDeferred = deepLinkResult.getDeepLink().isDeferred();
        if (!Boolean.TRUE.equals(boolIsDeferred) || (!m15270S0() && m15316y("Android-AppsFlyer-DeferredRoute-Skip-Udl"))) {
            if (C1336h.m7066a().mo7388t2() && C1336h.m7066a().mo7226W5()) {
                deepLinkValue = m15237i0(deepLinkValue, deepLinkResult.getDeepLink().getStringValue("code"));
            }
            if (C1336h.m7066a().mo7303h1()) {
                jSONObjectM50797j = C13298g.m50776G().m50797j(deepLinkValue, "android_appsflyer_udl", false);
            } else {
                if (boolIsDeferred != null) {
                    C13298g.m50776G().m50795h(deepLinkValue, "android_appsflyer_udl", boolIsDeferred.booleanValue());
                } else {
                    C13298g.m50776G().m50794g(deepLinkValue, "android_appsflyer_udl");
                }
                jSONObjectM50797j = null;
            }
            String strM15225N0 = m15225N0(deepLinkResult.getDeepLink().getStringValue("af_ad"), deepLinkResult.getDeepLink().getStringValue("af_adset"), deepLinkResult.getDeepLink().getStringValue("adgroup"), deepLinkResult.getDeepLink().getStringValue("adset"));
            if (C1336h.m7066a().mo7226W5()) {
                deepLinkValue = m15237i0(deepLinkValue, deepLinkResult.getDeepLink().getStringValue("code"));
                if (jSONObjectM50797j != null) {
                    C13298g.m50776G().m50792L(jSONObjectM50797j, deepLinkValue);
                }
            }
            C13298g.m50776G().m50801n(deepLinkValue, null, strM15225N0);
        }
    }

    /* JADX INFO: renamed from: X */
    public final boolean m15278X(Context context) {
        d dVarM15314w0 = m15314w0(context);
        return dVarM15314w0 != null && dVarM15314w0.f11582b;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m15279Z() {
        return (C8770c.m36077c().m36090n() || C12588b.m48187a()) ? false : true;
    }

    @Override // dj.C3858d
    /* JADX INFO: renamed from: a */
    public void mo15280a(Context context) {
        boolean zM48187a = C12588b.m48187a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("init: initEnabled=");
        sb2.append(!zM48187a);
        C9721q.m38948h("AppsFlyerManager", sb2.toString());
        if (zM48187a) {
            return;
        }
        AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
        appsFlyerLib.setMinTimeBetweenSessions(90);
        appsFlyerLib.setOneLinkCustomDomain("roblox.onelink.me", "ro.blox.com", "go.roblox.com");
        m15275V(m15268O(context, "enableTracking", true));
        a aVar = new a();
        appsFlyerLib.setCollectAndroidID(false);
        if (C1336h.m7066a().mo7080B5()) {
            appsFlyerLib.setDisableAdvertisingIdentifiers(true);
        }
        appsFlyerLib.init("Quwp4RGsFwE6rVnyTFm6jQ", aVar, context);
        appsFlyerLib.registerSessionReadyListener(new SessionReadyListener() { // from class: hh.a
            @Override // com.appsflyer.share.SessionReadyListener
            public final void onSessionReady() {
                this.f23646a.m15301o0();
            }
        });
        appsFlyerLib.subscribeForDeepLink(new b());
        boolean zMo7132J1 = C1336h.m7066a().mo7132J1();
        synchronized (this.f11563d) {
            if (zMo7132J1) {
                try {
                    this.f11564e = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f11561b = context;
        }
        C4276z.m20998G(new BooleanSupplier() { // from class: hh.b
            @Override // java.util.function.BooleanSupplier
            public final boolean getAsBoolean() {
                return this.f23647a.m15287d0();
            }
        });
        C13298g.m50776G().m50811x(new C13298g.h() { // from class: hh.c
            @Override // p598ym.C13298g.h
            /* JADX INFO: renamed from: a */
            public final void mo26883a(JSONObject jSONObject) {
                this.f23648a.m15297l0(jSONObject);
            }
        });
        m15258G0(context);
        if (C1336h.m7066a().mo7348n4()) {
            C13298g.m50776G().m50812y(new C13298g.i() { // from class: hh.d
                @Override // p598ym.C13298g.i
                /* JADX INFO: renamed from: a */
                public final void mo26884a(boolean z10) {
                    this.f23649a.m15289e0(z10);
                }
            });
        }
        C13298g.m50776G().m50787F(appsFlyerLib.getAppsFlyerUID(context));
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m15281a0() {
        boolean zM15283b0;
        synchronized (this.f11563d) {
            zM15283b0 = m15283b0();
        }
        return zM15283b0;
    }

    @Override // dj.C3858d
    /* JADX INFO: renamed from: b */
    public void mo15282b() {
        if (C1336h.m7066a().mo7080B5()) {
            AppsFlyerLib.getInstance().setDisableAdvertisingIdentifiers(true);
        }
        Context context = this.f11561b;
        if (context == null) {
            return;
        }
        synchronized (this.f11563d) {
            try {
                if (C4276z.m21015r()) {
                    m15248A(context);
                }
                C4276z.m20995B(context);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m15283b0() {
        return this.f11564e || this.f11565f;
    }

    @Override // dj.C3858d
    /* JADX INFO: renamed from: c */
    public void mo15284c(Context context) {
        boolean zM15279Z = m15279Z();
        C9721q.m38948h("AppsFlyerManager", "first play: enabled=" + zM15279Z);
        if (zM15279Z) {
            String str = "firstPlayReported_" + C8770c.m36077c().m36086j();
            if (m15268O(context, str, false)) {
                return;
            }
            m15262I0(context, str, true);
            if (!C1336h.m7066a().mo7190R3()) {
                AppsFlyerLib.getInstance().logEvent(this.f11561b, AFInAppEventType.LEVEL_ACHIEVED, null);
            }
            m15256E0("firstPlayReported", null);
            m15254D0("Android-AppsFlyer-FirstPlay");
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m15285c0(Context context) {
        return C1336h.m7066a().mo7142K4() && m15268O(context, "disableDeeplinkTracking", false);
    }

    @Override // dj.C3858d
    /* JADX INFO: renamed from: d */
    public void mo15286d(Context context) {
        boolean zM15279Z = m15279Z();
        C9721q.m38948h("AppsFlyerManager", "login: enabled=" + zM15279Z);
        if (!zM15279Z) {
            m15299n(context);
            return;
        }
        m15261I();
        m15256E0("loginReported", null);
        m15254D0("Android-AppsFlyer-Login");
        m15249A0(context);
        m15255E(context);
    }

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ boolean m15287d0() {
        return m15285c0(this.f11561b);
    }

    @Override // dj.C3858d
    /* JADX INFO: renamed from: e */
    public void mo15288e(Context context, long j10) {
        boolean zM15279Z = m15279Z();
        C9721q.m38948h("AppsFlyerManager", "playtime: enabled=" + zM15279Z);
        if (zM15279Z) {
            String str = "experiencePlaytimeReported_" + C8770c.m36077c().m36086j();
            if (m15268O(context, str, false) || j10 < TimeUnit.MILLISECONDS.convert(15L, TimeUnit.MINUTES)) {
                return;
            }
            if (!C1336h.m7066a().mo7164N5()) {
                AppsFlyerLib.getInstance().logEvent(this.f11561b, String.format(Locale.ENGLISH, "af_experience_playtime_%dmin", 15), null);
            }
            m15256E0("experiencePlaytimeReported", null);
            m15254D0("Android-AppsFlyer-ExperiencePlaytime");
            m15262I0(context, str, true);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final /* synthetic */ void m15289e0(boolean z10) {
        m15269R0(this.f11561b, z10);
    }

    @Override // dj.C3858d
    /* JADX INFO: renamed from: f */
    public void mo15290f(@NonNull String str, String str2, String str3, long j10, boolean z10) {
        boolean zM15279Z = m15279Z();
        C9721q.m38948h("AppsFlyerManager", "Purchase. enabled=" + zM15279Z + ". Price: " + str2 + ".");
        if (zM15279Z) {
            m15319z0(str, str2, str3);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m15291f0(Context context) {
        SharedPreferences sharedPreferencesM15231R = m15231R(context);
        if (sharedPreferencesM15231R.getLong("delayedStartBackstopDeadline", 0L) != 0) {
            sharedPreferencesM15231R.edit().putBoolean("delayedStartBackstopEligibilityResolved", true).apply();
        }
    }

    @Override // dj.C3858d
    /* JADX INFO: renamed from: g */
    public void mo15292g(Context context) {
        boolean zM15279Z = m15279Z();
        C9721q.m38948h("AppsFlyerManager", "signup: enabled=" + zM15279Z);
        if (!zM15279Z) {
            m15299n(context);
            return;
        }
        m15261I();
        m15256E0("signUpReported", null);
        m15254D0("Android-AppsFlyer-Registration");
        m15221J0(context, m15232S(C8770c.m36077c().m36086j()), TimeUnit.SECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS));
        m15255E(context);
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m15293g0(Context context) {
        SharedPreferences sharedPreferencesM15231R = m15231R(context);
        if (!m15235Y(sharedPreferencesM15231R.getLong("delayedStartConsentTs", 0L), System.currentTimeMillis(), m15259H())) {
            return false;
        }
        boolean z10 = sharedPreferencesM15231R.getBoolean("delayedStartConsentApplySharingFilter", true);
        JSONObject jSONObjectM15244p0 = m15244p0(sharedPreferencesM15231R.getString("delayedStartConsentDma", null));
        m15296j0(context, true);
        synchronized (this.f11563d) {
            try {
                if (this.f11562c) {
                    return true;
                }
                if (m15283b0()) {
                    return false;
                }
                m15303q(AppsFlyerLib.getInstance(), jSONObjectM15244p0, z10);
                boolean zM15285c0 = m15285c0(context);
                this.f11562c = true;
                m15318z(context);
                m15307s0(context, "Android-AppsFlyer-Start-CachedConsent", zM15285c0);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m15294h0(Context context) {
        if (!C4276z.m21015r() || C1336h.m7066a().mo7311i2() || m15285c0(context) || !C4233b0.m20813e(m15317y0(context))) {
            return false;
        }
        JSONObject jSONObjectM15244p0 = m15244p0(m15231R(context).getString("delayedStartConsentDma", null));
        synchronized (this.f11563d) {
            if (!this.f11562c && !m15283b0()) {
                m15303q(AppsFlyerLib.getInstance(), jSONObjectM15244p0, true);
                boolean zM15285c0 = m15285c0(context);
                this.f11562c = true;
                m15318z(context);
                m15307s0(context, "Android-AppsFlyer-Start-CachedConsent", zM15285c0);
                return true;
            }
            return false;
        }
    }

    @Override // dj.C3858d
    /* JADX INFO: renamed from: i */
    public void mo15295i(String str) {
        AppsFlyerLib.getInstance().setCustomerUserId(str);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m15296j0(Context context, boolean z10) {
        if (m15281a0()) {
            return;
        }
        C4276z.m20994A(context, z10, m15317y0(context));
    }

    /* JADX INFO: renamed from: l0 */
    public void m15297l0(JSONObject jSONObject) {
        boolean zM15285c0;
        boolean z10;
        AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
        synchronized (this.f11563d) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dmaConsent");
                boolean zOptBoolean = jSONObject.optBoolean("applySharingFilter", true);
                Boolean boolValueOf = jSONObject.isNull("applySharingFilter") ? null : Boolean.valueOf(zOptBoolean);
                Boolean boolM15218C = m15218C(jSONObjectOptJSONObject);
                m15303q(appsFlyerLib, jSONObjectOptJSONObject, zOptBoolean);
                m15312v(this.f11561b, zOptBoolean, jSONObjectOptJSONObject);
                zM15285c0 = false;
                z10 = this.f11562c || m15283b0();
                if (!this.f11565f) {
                    C4276z.m21019z(this.f11561b, boolValueOf, boolM15218C);
                }
                if (!z10) {
                    zM15285c0 = m15285c0(this.f11561b);
                    this.f11562c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            return;
        }
        m15318z(this.f11561b);
        m15307s0(this.f11561b, "Android-AppsFlyer-Start-Attribution", zM15285c0);
    }

    /* JADX INFO: renamed from: m0 */
    public void m15298m0(Context context, Boolean bool) {
        if (bool != null && C1336h.m7066a().mo7173P0()) {
            this.f11575p = m15219F(bool);
        }
        if (bool == null) {
            m15252C0("Android-AppsFlyer-Eligibility-Recheck-Unresolved");
        } else {
            m15252C0(bool.booleanValue() ? "Android-AppsFlyer-Eligibility-Recheck-Flagged" : "Android-AppsFlyer-Eligibility-Recheck-NotFlagged");
        }
        if (Boolean.TRUE.equals(bool) && C1336h.m7066a().mo7132J1() && m15293g0(context)) {
            return;
        }
        m15276V0(context, bool);
    }

    /* JADX INFO: renamed from: n */
    public final void m15299n(Context context) {
        AppsFlyerLib.getInstance().anonymizeUser(true);
        m15262I0(context, "enableTracking", false);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m15300n0(Context context, d dVar) {
        if (dVar == null) {
            m15252C0("Android-AppsFlyer-Eligibility-Unresolved");
            m15306s(context, true, false);
            if (m15281a0()) {
                m15260H0();
                return;
            }
            return;
        }
        synchronized (this.f11563d) {
            try {
                this.f11564e = false;
                this.f11565f |= dVar.f11582b;
                m15313w(context, dVar);
                if (dVar.m15320a()) {
                    m15291f0(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (dVar.f11582b) {
            m15252C0("Android-AppsFlyer-Eligibility-Blocked");
        } else {
            m15252C0(dVar.f11581a ? "Android-AppsFlyer-Eligibility-Flagged" : "Android-AppsFlyer-Eligibility-NotFlagged");
        }
        m15304r(context, dVar);
    }

    /* JADX INFO: renamed from: o0 */
    public void m15301o0() {
        synchronized (this.f11563d) {
            try {
                this.f11571l = true;
                if (this.f11572m) {
                    String str = this.f11573n;
                    this.f11572m = false;
                    this.f11573n = null;
                    m15253D(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public void m15302p(Context context) {
        synchronized (this.f11563d) {
            this.f11565f = true;
        }
        C4276z.m21017x(context);
        if (m15231R(context).getLong("delayedStartBackstopDeadline", 0L) != 0) {
            m15318z(context);
        }
        m15260H0();
    }

    /* JADX INFO: renamed from: q */
    public final void m15303q(AppsFlyerLib appsFlyerLib, JSONObject jSONObject, boolean z10) {
        if (jSONObject != null) {
            Boolean boolValueOf = jSONObject.has("consented") ? Boolean.valueOf(jSONObject.optBoolean("consented")) : null;
            appsFlyerLib.setConsentData(new AppsFlyerConsent(jSONObject.has("isSubjectToGdpr") ? Boolean.valueOf(jSONObject.optBoolean("isSubjectToGdpr")) : null, boolValueOf, boolValueOf, boolValueOf));
        }
        if (z10) {
            appsFlyerLib.setSharingFilterForPartners("all");
            m15252C0("Android-AppsFlyer-Sharing-Filter-Applied");
        } else {
            appsFlyerLib.setSharingFilterForPartners(BuildConfig.FLAVOR);
            m15252C0("Android-AppsFlyer-Sharing-Filter-Cleared");
        }
        if (C1336h.m7066a().mo7173P0()) {
            this.f11574o = z10;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m15304r(Context context, d dVar) {
        if (dVar.f11582b) {
            m15302p(context);
        } else {
            m15306s(context, dVar.f11581a, true);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m15305r0() {
        if (this.f16200a == null) {
            return;
        }
        synchronized (this.f11563d) {
            try {
                if (this.f11567h) {
                    return;
                }
                this.f11567h = true;
                String dataString = this.f16200a.getDataString();
                if (dataString != null) {
                    AppsFlyerLib.getInstance().performDeepLinking(dataString, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m15306s(Context context, boolean z10, boolean z11) {
        if (C1336h.m7066a().mo7173P0()) {
            this.f11575p = m15219F(z11 ? Boolean.valueOf(z10) : null);
        }
        if (z10) {
            if (m15293g0(context)) {
                return;
            }
            m15296j0(context, true);
            m15308t(context, z11);
            return;
        }
        m15296j0(context, false);
        if (!m15294h0(context)) {
            m15274U0(context);
        }
        if (m15231R(context).getLong("delayedStartBackstopDeadline", 0L) != 0) {
            m15318z(context);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m15307s0(Context context, String str, boolean z10) {
        if (z10) {
            AppsFlyerLib.getInstance().stop(true, context);
            if (str != null) {
                m15251B0("Android-AppsFlyer-StartOutcome-Skip-OptedOut-%s");
                return;
            }
            return;
        }
        synchronized (this.f11563d) {
            try {
                if (this.f11571l) {
                    m15253D(str);
                } else {
                    this.f11572m = true;
                    this.f11573n = str;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m15308t(Context context, boolean z10) {
        synchronized (this.f11563d) {
            try {
                if (this.f11562c) {
                    return;
                }
                SharedPreferences sharedPreferencesM15231R = m15231R(context);
                long jCurrentTimeMillis = sharedPreferencesM15231R.getLong("delayedStartBackstopDeadline", 0L);
                if (jCurrentTimeMillis == 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() + m15250B();
                    sharedPreferencesM15231R.edit().putLong("delayedStartBackstopDeadline", jCurrentTimeMillis).putBoolean("delayedStartBackstopEligibilityResolved", z10).apply();
                } else if (z10) {
                    sharedPreferencesM15231R.edit().putBoolean("delayedStartBackstopEligibilityResolved", true).apply();
                }
                if (jCurrentTimeMillis > System.currentTimeMillis()) {
                    this.f11566g = true;
                }
                m15265K0(context, jCurrentTimeMillis);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public void m15309t0(Map<String, Object> map) {
        boolean zEquals = "Organic".equals(map.get("af_status"));
        long j10 = C1250b1.f5126u;
        if (j10 == 0) {
            m15254D0("Android-AppsFlyer-AttributionContext-Skip-BtidNotReady");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("body", m15310u(j10, map).toString());
            MessageBus.getInstance().publish(MessageBusHelper.INSTANCE.getMessageId("Linking", "recordAttributionContext"), jSONObject);
            m15254D0(zEquals ? "Android-AppsFlyer-AttributionContext-Published-Organic" : "Android-AppsFlyer-AttributionContext-Published");
        } catch (Exception e10) {
            C9721q.m38945e("AppsFlyerManager", "Failed to publish recordAttributionContext: " + e10.getMessage());
            m15254D0("Android-AppsFlyer-AttributionContext-Skip-JsonError");
        }
    }

    /* JADX INFO: renamed from: u */
    public JSONObject m15310u(long j10, Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("btid", String.valueOf(j10));
        jSONObject.put("afAd", C9703b0.m38898b(m15222L0(map)));
        jSONObject.put("afAdset", C9703b0.m38898b(m15223M0(map)));
        jSONObject.put("mediaSource", C9703b0.m38898b(map.get("media_source")));
        jSONObject.put("country", C9703b0.m38898b(map.get("country_code")));
        jSONObject.put("campaign", C9703b0.m38898b(map.get("campaign")));
        jSONObject.put("campaignId", C9703b0.m38898b(m15228P0(map)));
        jSONObject.put("isRetargeting", Boolean.parseBoolean(String.valueOf(map.get("is_retargeting"))));
        jSONObject.put("retargetingConversionType", C9703b0.m38898b(map.get("retargeting_conversion_type")));
        jSONObject.put("siteId", C9703b0.m38898b(map.get("af_siteid")));
        jSONObject.put("channel", C9703b0.m38898b(map.get(AFInAppEventParameterName.AF_CHANNEL)));
        jSONObject.put("appsflyerId", C9703b0.m38898b(AppsFlyerLib.getInstance().getAppsFlyerUID(this.f11561b)));
        jSONObject.put("deepLinkValue", C9703b0.m38898b(map.get("deep_link_value")));
        jSONObject.put("afDp", C9703b0.m38898b(map.get("af_dp")));
        jSONObject.put("installTime", m15234X0(map.get("install_time")));
        jSONObject.put("platform", "ANDROID");
        jSONObject.put("requestId", UUID.randomUUID().toString());
        jSONObject.put("clientTime", m15240k0());
        return jSONObject;
    }

    /* JADX INFO: renamed from: u0 */
    public void m15311u0(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        synchronized (this.f11570k) {
            try {
                if (this.f11569j) {
                    m15252C0("Android-AppsFlyer-DDR-Publish-Skip-Duplicate");
                    return;
                }
                this.f11569j = true;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("attributionAdName", str);
                    MessageBus.getInstance().publish(MessageBusHelper.INSTANCE.getMessageId("Linking", "resolveAttributionAdName"), jSONObject);
                } catch (JSONException e10) {
                    C9721q.m38945e("AppsFlyerManager", "Failed to publish resolveAttributionAdName: " + e10.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m15312v(Context context, boolean z10, JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = m15231R(context).edit();
        editorEdit.putBoolean("delayedStartConsentApplySharingFilter", z10);
        if (jSONObject != null) {
            editorEdit.putString("delayedStartConsentDma", jSONObject.toString());
        } else {
            editorEdit.remove("delayedStartConsentDma");
        }
        editorEdit.putLong("delayedStartConsentTs", System.currentTimeMillis());
        editorEdit.putLong("delayedStartFreshnessTtlMs", m15259H());
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: w */
    public final void m15313w(Context context, d dVar) {
        m15231R(context).edit().putBoolean("delayedStartFlagged", dVar.f11581a).putBoolean("delayedStartEligibilityBlockAware", C1336h.m7066a().mo7132J1()).putBoolean("delayedStartAttributionBlocked", dVar.f11582b).putLong("delayedStartEligibilityTs", System.currentTimeMillis()).putLong("delayedStartFreshnessTtlMs", m15259H()).apply();
    }

    /* JADX INFO: renamed from: w0 */
    public final d m15314w0(Context context) {
        SharedPreferences sharedPreferencesM15231R = m15231R(context);
        long j10 = sharedPreferencesM15231R.getLong("delayedStartEligibilityTs", 0L);
        d dVar = null;
        if (j10 != 0 && System.currentTimeMillis() - j10 <= m15259H()) {
            boolean zM15268O = m15268O(context, "delayedStartFlagged", true);
            boolean zMo7132J1 = C1336h.m7066a().mo7132J1();
            if (zMo7132J1 && !sharedPreferencesM15231R.getBoolean("delayedStartEligibilityBlockAware", false)) {
                return null;
            }
            dVar = new d(zM15268O, zMo7132J1 && sharedPreferencesM15231R.getBoolean("delayedStartAttributionBlocked", false));
        }
        return dVar;
    }

    /* JADX INFO: renamed from: x */
    public final void m15315x(Context context, boolean z10) {
        m15313w(context, new d(z10, false));
    }

    /* JADX INFO: renamed from: y */
    public boolean m15316y(String str) {
        synchronized (this.f11570k) {
            try {
                if (this.f11568i) {
                    m15252C0(str);
                    return false;
                }
                this.f11568i = true;
                m15252C0("Android-AppsFlyer-DeferredRoute");
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final InterfaceC4231a0 m15317y0(Context context) {
        return C4230a.m20806d(m15231R(context), System.currentTimeMillis(), m15259H());
    }

    /* JADX INFO: renamed from: z */
    public final void m15318z(Context context) {
        synchronized (this.f11563d) {
            m15231R(context).edit().remove("delayedStartBackstopDeadline").remove("delayedStartBackstopEligibilityResolved").apply();
        }
        ConsentBackstopWorker.INSTANCE.m15216a(context);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m15319z0(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NameValuePair("productId", str));
        arrayList.add(new NameValuePair("price", str2));
        arrayList.add(new NameValuePair("currencyCode", str3));
        m15256E0("purchaseReported", arrayList);
        m15254D0("Android-AppsFlyer-Purchase");
    }
}
