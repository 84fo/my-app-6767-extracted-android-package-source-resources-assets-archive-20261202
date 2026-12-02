package com.roblox.client.scheduledwork;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import androidx.work.AbstractC0839c;
import androidx.work.C0838b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bh.C1250b1;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.flags.C2963b;
import com.roblox.client.scheduledwork.OtaPollingWorker;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import lu.C7712b;
import lu.C7713c;
import lu.C7724n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p261l2.C7418b;
import p340ok.C9727w;
import p583y5.AbstractC13121p0;
import p583y5.C13096d;
import p583y5.C13103g0;
import p583y5.C13140z;
import p583y5.EnumC13090a;
import p583y5.EnumC13106i;
import p583y5.EnumC13108j;
import p583y5.EnumC13136x;
import p605yu.C13422p;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.C7279y;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.Charsets;
import p638kotlin.text.StringsKt;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 22\u00020\u0001:\u000223B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ*\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J'\u0010*\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u000b2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020#H\u0002¢\u0006\u0004\b/\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, m29992d2 = {"Lcom/roblox/client/scheduledwork/OtaPollingWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "behaviorName", "configUrl", "Landroid/content/SharedPreferences;", "prefs", "Lcom/roblox/client/scheduledwork/OtaPollingWorker$c;", "v", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "behaviorNames", BuildConfig.FLAVOR, "w", "(Landroid/content/SharedPreferences;Ljava/util/Set;)V", "url", "Ljava/io/File;", "dest", "m", "(Ljava/lang/String;Ljava/io/File;Leu/b;)Ljava/lang/Object;", "Lorg/json/JSONArray;", "o", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Ljava/net/HttpURLConnection;", "u", "(Ljava/lang/String;)Ljava/net/HttpURLConnection;", BuildConfig.FLAVOR, "p", "()Z", "eventName", BuildConfig.FLAVOR, "Lcom/roblox/client/datastructures/NameValuePair;", "extraParams", "r", "(Ljava/lang/String;Ljava/util/List;)V", "message", "n", "(Ljava/lang/String;)Ljava/lang/String;", "q", "a", "Landroid/content/Context;", "b", "c", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class OtaPollingWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final long f12136c;

    /* JADX INFO: renamed from: d */
    public static final long f12137d;

    /* JADX INFO: renamed from: e */
    @NotNull
    public static Function2<? super Network, ? super URL, ? extends URLConnection> f12138e;

    /* JADX INFO: renamed from: f */
    @NotNull
    public static Function1<? super Context, ? extends Network> f12139f;

    /* JADX INFO: renamed from: g */
    @NotNull
    public static Function0<String> f12140g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: com.roblox.client.scheduledwork.OtaPollingWorker$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class C3031a extends C7265k implements Function0<String> {
        public C3031a(Object obj) {
            super(0, obj, OtaConfigHandler.class, "getEngineVersion", "getEngineVersion()Ljava/lang/String;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ((OtaConfigHandler) this.receiver).getEngineVersion();
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.scheduledwork.OtaPollingWorker$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ!\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0016R\u0014\u0010#\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u0014\u0010$\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u0014\u0010%\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0014\u0010&\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b&\u0010\u0016R\u0014\u0010'\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010\u0016R\u0014\u0010(\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b(\u0010\u0016R\u0014\u0010)\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u0016R\u0014\u0010*\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u0016¨\u0006+"}, m29992d2 = {"Lcom/roblox/client/scheduledwork/OtaPollingWorker$b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "f", "(Landroid/content/Context;)V", "b", BuildConfig.FLAVOR, "configUrl", "engineVersion", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lorg/json/JSONObject;", "rawConfig", "appVersion", BuildConfig.FLAVOR, "c", "(Lorg/json/JSONObject;Ljava/lang/String;)Z", "WORK_TAG", "Ljava/lang/String;", "TAG", "OTA_WORKER_BLOBS_DIR", "WORKER_BLOB_PREFIX", "Lkotlin/time/a;", "CONNECT_TIMEOUT", "J", "READ_TIMEOUT", BuildConfig.FLAVOR, "MAX_RETRY_ATTEMPTS", "I", "DEFAULT_INACTIVITY_DAYS", "KEY_MAX_RETRY_ATTEMPTS", "KEY_INACTIVITY_DAYS", "KEY_FLAGS_FROM_SCHEDULE", "KEY_DEBUG_MODE", "KEY_MAX_APP_VERSION_CHECK", "KEY_RETARGET_CONFIG_URL", "KEY_BIND_NETWORK", "PREF_LAST_STARTUP_TIME", "PREF_OTA_POLLING_SCHEDULED", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: e */
        public static final CharSequence m15891e(String str, String pair) {
            Intrinsics.checkNotNullParameter(pair, "pair");
            if (!Intrinsics.m30301c(Uri.decode(StringsKt.m30495g1(pair, '=', null, 2, null)), "version")) {
                return pair;
            }
            return "version=" + Uri.encode(str);
        }

        /* JADX INFO: renamed from: b */
        public final void m15892b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC13121p0.INSTANCE.m50143a(context).mo50136a("background_ota_polling");
            SharedPreferences sharedPreferencesM6759U = C1250b1.m6759U(context);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesM6759U, "getKeyValues(...)");
            SharedPreferences.Editor editorEdit = sharedPreferencesM6759U.edit();
            editorEdit.putBoolean("ota_polling_scheduled", false);
            editorEdit.apply();
        }

        /* JADX INFO: renamed from: c */
        public final boolean m15893c(@NotNull JSONObject rawConfig, @NotNull String appVersion) {
            String str;
            Long lT;
            Intrinsics.checkNotNullParameter(rawConfig, "rawConfig");
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            if (!rawConfig.optBoolean("isDevelopmentConfig", false) && (str = (String) CollectionsKt.m30035f0(StringsKt.m30463N0(appVersion, new char[]{'.'}, false, 0, 6, null), 1)) != null && (lT = StringsKt.m30448t(str)) != null) {
                if (lT.longValue() < 0) {
                    lT = null;
                }
                if (lT != null) {
                    long jLongValue = lT.longValue();
                    String strOptString = rawConfig.optString("maxAppVersion", "0");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    Long lT2 = StringsKt.m30448t(strOptString);
                    if (lT2 != null) {
                        Long l10 = lT2.longValue() >= 0 ? lT2 : null;
                        if (l10 != null && l10.longValue() < jLongValue) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final String m15894d(@NotNull String configUrl, @Nullable final String engineVersion) {
            Intrinsics.checkNotNullParameter(configUrl, "configUrl");
            Uri uri = Uri.parse(configUrl);
            String queryParameter = uri.getQueryParameter("version");
            if (engineVersion == null || queryParameter == null || Intrinsics.m30301c(queryParameter, engineVersion)) {
                return configUrl;
            }
            String encodedQuery = uri.getEncodedQuery();
            if (encodedQuery == null) {
                encodedQuery = BuildConfig.FLAVOR;
            }
            String string = uri.buildUpon().encodedQuery(CollectionsKt.m30042m0(StringsKt.m30463N0(encodedQuery, new char[]{'&'}, false, 0, 6, null), "&", null, null, 0, null, new Function1() { // from class: ck.g
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OtaPollingWorker.Companion.m15891e(engineVersion, (String) obj);
                }
            }, 30, null)).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        /* JADX INFO: renamed from: f */
        public final void m15895f(@NotNull Context context) {
            C0838b c0838bM5040a;
            Intrinsics.checkNotNullParameter(context, "context");
            boolean zMo7157M5 = C1336h.m7066a().mo7157M5();
            boolean zMo7104F1 = C1336h.m7066a().mo7104F1();
            if (zMo7157M5) {
                Log.i("OtaPollingWorker", "DEV scheduleOtaPolling: enabled=" + zMo7104F1);
            }
            if (!zMo7104F1) {
                if (Intrinsics.m30301c(C9727w.m38985a(context), "foreground")) {
                    boolean z10 = C1250b1.m6759U(context).getBoolean("ota_polling_scheduled", false);
                    m15892b(context);
                    AbstractC13121p0.INSTANCE.m50143a(context).mo50137b("background_ota_polling_debug_once");
                    if (z10) {
                        OtaConfigHandler.logEvent$NativeShell_googleProdRelease$default(OtaConfigHandler.INSTANCE, "ota_polling_worker_flag_disabled_foreground_cancelled", "background_ota_worker", null, 4, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (C1336h.m7066a().mo7278d6()) {
                Pair[] pairArr = {C13951s.m52708a("flags_from_schedule", Boolean.TRUE), C13951s.m52708a("debug_mode", Boolean.valueOf(zMo7157M5)), C13951s.m52708a("max_app_version_check", Boolean.valueOf(C1336h.m7066a().mo7315j())), C13951s.m52708a("retarget_config_url", Boolean.valueOf(C1336h.m7066a().mo7092D3())), C13951s.m52708a("bind_network", Boolean.valueOf(C1336h.m7066a().mo7302h0()))};
                C0838b.a aVar = new C0838b.a();
                for (int i10 = 0; i10 < 5; i10++) {
                    Pair pair = pairArr[i10];
                    aVar.m5041b((String) pair.m30000c(), pair.m30001d());
                }
                c0838bM5040a = aVar.m5040a();
            } else {
                c0838bM5040a = new C0838b.a().m5040a();
            }
            if (zMo7157M5) {
                AbstractC13121p0.INSTANCE.m50143a(context).m50142g("background_ota_polling_debug_once", EnumC13108j.KEEP, new C13140z.a(OtaPollingWorker.class).m50150a("background_ota_polling_debug_once").m50162o(c0838bM5040a).m50161n(30L, TimeUnit.SECONDS).m50158k(new C13096d.a().m50088b(EnumC13136x.CONNECTED).m50087a()).m50151b());
                Log.i("OtaPollingWorker", "DEV scheduleOtaPolling: enqueued one-time debug work (30s delay, KEEP — kill app within 30s to test dead-process wakeup)");
            } else {
                AbstractC13121p0.INSTANCE.m50143a(context).mo50137b("background_ota_polling_debug_once");
            }
            boolean zMo7397u4 = C1336h.m7066a().mo7397u4();
            long jMo7277d5 = C1336h.m7066a().mo7277d5();
            long jMo7280e0 = C1336h.m7066a().mo7280e0();
            int iMo7366q1 = C1336h.m7066a().mo7366q1();
            int iMo7122H5 = C1336h.m7066a().mo7122H5();
            C13096d c13096dM50087a = new C13096d.a().m50088b(zMo7397u4 ? EnumC13136x.UNMETERED : EnumC13136x.CONNECTED).m50089c(true).m50092f(true).m50087a();
            TimeUnit timeUnit = TimeUnit.MINUTES;
            C13103g0 c13103g0M50151b = new C13103g0.a(OtaPollingWorker.class, jMo7277d5, timeUnit, jMo7280e0, timeUnit).m50150a("background_ota_polling").m50158k(c13096dM50087a).m50156i(EnumC13090a.EXPONENTIAL, 10L, TimeUnit.SECONDS).m50162o(new C0838b.a().m5042c(c0838bM5040a).m5045f("max_retry_attempts", iMo7366q1).m5045f("inactivity_days", iMo7122H5).m5040a()).m50151b();
            SharedPreferences sharedPreferencesM6759U = C1250b1.m6759U(context);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesM6759U, "getKeyValues(...)");
            SharedPreferences.Editor editorEdit = sharedPreferencesM6759U.edit();
            editorEdit.putLong("last_startup_time", System.currentTimeMillis());
            editorEdit.putBoolean("ota_polling_scheduled", true);
            editorEdit.apply();
            AbstractC13121p0.INSTANCE.m50143a(context).mo50140e("background_ota_polling", EnumC13106i.UPDATE, c13103g0M50151b);
            if (zMo7157M5) {
                Log.i("OtaPollingWorker", "DEV scheduleOtaPolling: enqueued periodic work tag=background_ota_polling intervalMin=" + jMo7277d5 + " flexMin=" + jMo7280e0);
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.scheduledwork.OtaPollingWorker$c, reason: from toString */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m29992d2 = {"Lcom/roblox/client/scheduledwork/OtaPollingWorker$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "assetId", "assetVersion", "<init>", "(JJ)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class PollResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long assetId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long assetVersion;

        public PollResult(long j10, long j11) {
            this.assetId = j10;
            this.assetVersion = j11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getAssetId() {
            return this.assetId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getAssetVersion() {
            return this.assetVersion;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PollResult)) {
                return false;
            }
            PollResult pollResult = (PollResult) other;
            return this.assetId == pollResult.assetId && this.assetVersion == pollResult.assetVersion;
        }

        public int hashCode() {
            return (Long.hashCode(this.assetId) * 31) + Long.hashCode(this.assetVersion);
        }

        @NotNull
        public String toString() {
            return "PollResult(assetId=" + this.assetId + ", assetVersion=" + this.assetVersion + ")";
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.scheduledwork.OtaPollingWorker$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.scheduledwork.OtaPollingWorker", m26366f = "OtaPollingWorker.kt", m26367l = {318}, m26368m = "doWork", m26369v = 1)
    public static final class C3034d extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public long f12144A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f12145B;

        /* JADX INFO: renamed from: D */
        public int f12147D;

        /* JADX INFO: renamed from: t */
        public boolean f12148t;

        /* JADX INFO: renamed from: u */
        public boolean f12149u;

        /* JADX INFO: renamed from: v */
        public Object f12150v;

        /* JADX INFO: renamed from: w */
        public Object f12151w;

        /* JADX INFO: renamed from: x */
        public Object f12152x;

        /* JADX INFO: renamed from: y */
        public Object f12153y;

        /* JADX INFO: renamed from: z */
        public int f12154z;

        public C3034d(InterfaceC4681b<? super C3034d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12145B = obj;
            this.f12147D |= Integer.MIN_VALUE;
            return OtaPollingWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.scheduledwork.OtaPollingWorker$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.scheduledwork.OtaPollingWorker$doWork$2", m26366f = "OtaPollingWorker.kt", m26367l = {329}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3035e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ C7279y f12155A;

        /* JADX INFO: renamed from: t */
        public Object f12156t;

        /* JADX INFO: renamed from: u */
        public Object f12157u;

        /* JADX INFO: renamed from: v */
        public Object f12158v;

        /* JADX INFO: renamed from: w */
        public int f12159w;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ SharedPreferences f12161y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ Set<String> f12162z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3035e(SharedPreferences sharedPreferences, Set<String> set, C7279y c7279y, InterfaceC4681b<? super C3035e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12161y = sharedPreferences;
            this.f12162z = set;
            this.f12155A = c7279y;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return OtaPollingWorker.this.new C3035e(this.f12161y, this.f12162z, this.f12155A, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3035e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0043  */
        /* JADX WARN: Code duplicated, block: B:17:0x0054 A[LOOP:0: B:13:0x003d->B:17:0x0054, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:20:0x0084 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x006e A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0082 -> B:21:0x0085). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 302
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.roblox.client.scheduledwork.OtaPollingWorker.C3035e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.scheduledwork.OtaPollingWorker$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.scheduledwork.OtaPollingWorker", m26366f = "OtaPollingWorker.kt", m26367l = {419, 492}, m26368m = "pollBehavior", m26369v = 1)
    public static final class C3036f extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public Object f12163A;

        /* JADX INFO: renamed from: B */
        public Object f12164B;

        /* JADX INFO: renamed from: C */
        public Object f12165C;

        /* JADX INFO: renamed from: D */
        public Object f12166D;

        /* JADX INFO: renamed from: E */
        public Object f12167E;

        /* JADX INFO: renamed from: F */
        public Object f12168F;

        /* JADX INFO: renamed from: G */
        public Object f12169G;

        /* JADX INFO: renamed from: H */
        public Object f12170H;

        /* JADX INFO: renamed from: I */
        public long f12171I;

        /* JADX INFO: renamed from: J */
        public long f12172J;

        /* JADX INFO: renamed from: K */
        public boolean f12173K;

        /* JADX INFO: renamed from: L */
        public boolean f12174L;

        /* JADX INFO: renamed from: M */
        public /* synthetic */ Object f12175M;

        /* JADX INFO: renamed from: O */
        public int f12177O;

        /* JADX INFO: renamed from: t */
        public Object f12178t;

        /* JADX INFO: renamed from: u */
        public Object f12179u;

        /* JADX INFO: renamed from: v */
        public Object f12180v;

        /* JADX INFO: renamed from: w */
        public Object f12181w;

        /* JADX INFO: renamed from: x */
        public Object f12182x;

        /* JADX INFO: renamed from: y */
        public Object f12183y;

        /* JADX INFO: renamed from: z */
        public Object f12184z;

        public C3036f(InterfaceC4681b<? super C3036f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12175M = obj;
            this.f12177O |= Integer.MIN_VALUE;
            return OtaPollingWorker.this.m15887v(null, null, null, this);
        }
    }

    static {
        C7321a.Companion companion = C7321a.INSTANCE;
        EnumC13960b enumC13960b = EnumC13960b.SECONDS;
        f12136c = C7322b.m30699p(10, enumC13960b);
        f12137d = C7322b.m30699p(30, enumC13960b);
        f12138e = new Function2() { // from class: ck.a
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return OtaPollingWorker.m15876t((Network) obj, (URL) obj2);
            }
        };
        f12139f = new Function1() { // from class: ck.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OtaPollingWorker.m15874l((Context) obj);
            }
        };
        f12140g = new C3031a(OtaConfigHandler.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtaPollingWorker(@NotNull Context context, @NotNull WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.context = context;
    }

    /* JADX INFO: renamed from: A */
    public static final String m15862A(List list) {
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        return "WorkerBlob_" + ((String) list.get(0)) + "_" + ((String) list.get(1));
    }

    /* JADX INFO: renamed from: B */
    public static final void m15863B(@NotNull Context context) {
        INSTANCE.m15895f(context);
    }

    /* JADX INFO: renamed from: l */
    public static final Network m15874l(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        ConnectivityManager connectivityManager = (ConnectivityManager) C7418b.m30991k(context, ConnectivityManager.class);
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetwork();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m15875s(OtaPollingWorker otaPollingWorker, String str, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = C7220p.m30215k();
        }
        otaPollingWorker.m15885r(str, list);
    }

    /* JADX INFO: renamed from: t */
    public static final URLConnection m15876t(Network network, URL it) {
        Intrinsics.checkNotNullParameter(network, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        return network.openConnection(it);
    }

    /* JADX INFO: renamed from: x */
    public static final String m15877x(SharedPreferences sharedPreferences, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return sharedPreferences.getString(OtaConfigHandler.KEY_WORKER_PENDING_PREFIX + it, null);
    }

    /* JADX INFO: renamed from: y */
    public static final List m15878y(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.m30009H0(StringsKt.split$default(it, new String[]{":"}, false, 3, 2, null), 2);
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m15879z(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.size() == 2;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0253  */
    /* JADX WARN: Code duplicated, block: B:62:0x025b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0274 A[Catch: all -> 0x02d4, TRY_LEAVE, TryCatch #1 {all -> 0x02d4, blocks: (B:68:0x0270, B:70:0x0274, B:75:0x02d6), top: B:78:0x0270 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x02d6 A[Catch: all -> 0x02d4, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x02d4, blocks: (B:68:0x0270, B:70:0x0274, B:75:0x02d6), top: B:78:0x0270 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) throws Throwable {
        C3034d c3034d;
        C7279y c7279y;
        String str;
        String str2;
        long j10;
        String str3;
        String str4;
        long j11;
        if (interfaceC4681b instanceof C3034d) {
            c3034d = (C3034d) interfaceC4681b;
            int i10 = c3034d.f12147D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3034d.f12147D = i10 - Integer.MIN_VALUE;
            } else {
                c3034d = new C3034d(interfaceC4681b);
            }
        } else {
            c3034d = new C3034d(interfaceC4681b);
        }
        C3034d c3034d2 = c3034d;
        Object obj = c3034d2.f12145B;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3034d2.f12147D;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            if (!m15883p() && !C1336h.m7066a().mo7104F1()) {
                m15875s(this, "ota_polling_worker_flag_disabled_cancelled", null, 2, null);
                INSTANCE.m15892b(this.context);
                AbstractC0839c.a aVarM5060d = AbstractC0839c.a.m5060d();
                Intrinsics.checkNotNullExpressionValue(aVarM5060d, "success(...)");
                return aVarM5060d;
            }
            boolean zContains = getTags().contains("background_ota_polling_debug_once");
            String strM38985a = C9727w.m38985a(this.context);
            Log.i("OtaPollingWorker", "OtaPollingWorker started: clientState=" + strM38985a + " isDebugOnce=" + zContains);
            if (!zContains && Intrinsics.m30301c(strM38985a, "foreground")) {
                Log.i("OtaPollingWorker", "OtaPollingWorker: app in foreground, skipping (in-process timer active)");
                m15875s(this, "ota_polling_worker_skipped_foreground", null, 2, null);
                AbstractC0839c.a aVarM5060d2 = AbstractC0839c.a.m5060d();
                Intrinsics.checkNotNullExpressionValue(aVarM5060d2, "success(...)");
                return aVarM5060d2;
            }
            if (!m15884q()) {
                Log.i("OtaPollingWorker", "OtaPollingWorker: app inactive beyond threshold, cancelling work");
                m15875s(this, "ota_polling_worker_inactivity_cancelled", null, 2, null);
                INSTANCE.m15892b(this.context);
                AbstractC13121p0.INSTANCE.m50143a(this.context).mo50137b("background_ota_polling_debug_once");
                AbstractC0839c.a aVarM5060d3 = AbstractC0839c.a.m5060d();
                Intrinsics.checkNotNullExpressionValue(aVarM5060d3, "success(...)");
                return aVarM5060d3;
            }
            int iM5033d = getInputData().m5033d("max_retry_attempts", 3);
            if (getRunAttemptCount() > iM5033d) {
                Log.w("OtaPollingWorker", "OtaPollingWorker: exceeded " + iM5033d + " consecutive retries (attempt " + getRunAttemptCount() + "), giving up for this period");
                m15875s(this, "ota_polling_worker_retry_exhausted", null, 2, null);
                AbstractC0839c.a aVarM5057a = AbstractC0839c.a.m5057a();
                Intrinsics.checkNotNullExpressionValue(aVarM5057a, "failure(...)");
                return aVarM5057a;
            }
            boolean zM15494g = C2963b.f11693a.m15494g();
            m15885r("ota_polling_worker_start", C7220p.m30218n(new NameValuePair("native_lib_loaded", String.valueOf(zM15494g)), new NameValuePair("run_attempt_count", String.valueOf(getRunAttemptCount()))));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c7279y = new C7279y();
            try {
                SharedPreferences otaPrefs = OtaConfigHandler.getOtaPrefs(this.context);
                Set<String> activeBehaviorNames = OtaConfigHandler.getActiveBehaviorNames(otaPrefs);
                if (activeBehaviorNames.isEmpty()) {
                    Log.i("OtaPollingWorker", "OtaPollingWorker: no behaviors registered yet, nothing to poll");
                    AbstractC0839c.a aVarM5060d4 = AbstractC0839c.a.m5060d();
                    Intrinsics.checkNotNullExpressionValue(aVarM5060d4, "success(...)");
                    m15885r("ota_polling_worker_end", C7220p.m30218n(new NameValuePair("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)), new NameValuePair("run_attempt_count", String.valueOf(getRunAttemptCount()))));
                    return aVarM5060d4;
                }
                AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
                str3 = "ota_polling_worker_end";
                str4 = "run_attempt_count";
                j10 = jElapsedRealtime;
                try {
                    C3035e c3035e = new C3035e(otaPrefs, activeBehaviorNames, c7279y, null);
                    c3034d2.f12150v = C6015l.m26378a(strM38985a);
                    c3034d2.f12151w = c7279y;
                    c3034d2.f12152x = C6015l.m26378a(otaPrefs);
                    c3034d2.f12153y = C6015l.m26378a(activeBehaviorNames);
                    c3034d2.f12148t = zContains;
                    c3034d2.f12154z = iM5033d;
                    c3034d2.f12149u = zM15494g;
                    c3034d2.f12144A = j10;
                    c3034d2.f12147D = 1;
                    if (C0987i.m5707g(abstractC1003l0M5662b, c3035e, c3034d2) == objM24843e) {
                        return objM24843e;
                    }
                    j11 = j10;
                    m15885r(str3, C7220p.m30218n(new NameValuePair("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - j11)), new NameValuePair(str4, String.valueOf(getRunAttemptCount()))));
                    if (c7279y.f28176a) {
                        AbstractC0839c.a aVarM5059c = AbstractC0839c.a.m5059c();
                        Intrinsics.checkNotNullExpressionValue(aVarM5059c, "retry(...)");
                        return aVarM5059c;
                    }
                    AbstractC0839c.a aVarM5060d5 = AbstractC0839c.a.m5060d();
                    Intrinsics.checkNotNullExpressionValue(aVarM5060d5, "success(...)");
                    return aVarM5060d5;
                } catch (Exception e10) {
                    e = e10;
                    str = str3;
                    str2 = str4;
                    if (!(e instanceof CancellationException)) {
                        throw e;
                    }
                    Log.e("OtaPollingWorker", "OtaPollingWorker: fatal error", e);
                    m15885r("ota_polling_worker_error", C7220p.m30218n(new NameValuePair("error_type", e.getClass().getSimpleName()), new NameValuePair("failed_host", m15881n(e.getMessage()))));
                    AbstractC0839c.a aVarM5059c2 = AbstractC0839c.a.m5059c();
                    Intrinsics.checkNotNullExpressionValue(aVarM5059c2, "retry(...)");
                    m15885r(str, C7220p.m30218n(new NameValuePair("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - j10)), new NameValuePair(str2, String.valueOf(getRunAttemptCount()))));
                    return aVarM5059c2;
                } catch (Throwable th2) {
                    th = th2;
                    str = str3;
                    str2 = str4;
                }
            } catch (Exception e11) {
                e = e11;
                str = "ota_polling_worker_end";
                str2 = "run_attempt_count";
                j10 = jElapsedRealtime;
            } catch (Throwable th3) {
                th = th3;
                str = "ota_polling_worker_end";
                str2 = "run_attempt_count";
                j10 = jElapsedRealtime;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c3034d2.f12144A;
            c7279y = (C7279y) c3034d2.f12151w;
            try {
                C13947o.m52701b(obj);
                str3 = "ota_polling_worker_end";
                str4 = "run_attempt_count";
                m15885r(str3, C7220p.m30218n(new NameValuePair("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - j11)), new NameValuePair(str4, String.valueOf(getRunAttemptCount()))));
                if (c7279y.f28176a) {
                    AbstractC0839c.a aVarM5059c3 = AbstractC0839c.a.m5059c();
                    Intrinsics.checkNotNullExpressionValue(aVarM5059c3, "retry(...)");
                    return aVarM5059c3;
                }
                AbstractC0839c.a aVarM5060d6 = AbstractC0839c.a.m5060d();
                Intrinsics.checkNotNullExpressionValue(aVarM5060d6, "success(...)");
                return aVarM5060d6;
            } catch (Exception e12) {
                e = e12;
                str2 = "run_attempt_count";
                str = "ota_polling_worker_end";
                j10 = j11;
                try {
                    if (!(e instanceof CancellationException)) {
                        throw e;
                    }
                    Log.e("OtaPollingWorker", "OtaPollingWorker: fatal error", e);
                    m15885r("ota_polling_worker_error", C7220p.m30218n(new NameValuePair("error_type", e.getClass().getSimpleName()), new NameValuePair("failed_host", m15881n(e.getMessage()))));
                    AbstractC0839c.a aVarM5059c4 = AbstractC0839c.a.m5059c();
                    Intrinsics.checkNotNullExpressionValue(aVarM5059c4, "retry(...)");
                    m15885r(str, C7220p.m30218n(new NameValuePair("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - j10)), new NameValuePair(str2, String.valueOf(getRunAttemptCount()))));
                    return aVarM5059c4;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                str2 = "run_attempt_count";
                str = "ota_polling_worker_end";
                j10 = j11;
            }
        }
        m15885r(str, C7220p.m30218n(new NameValuePair("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - j10)), new NameValuePair(str2, String.valueOf(getRunAttemptCount()))));
        throw th;
    }

    /* JADX INFO: renamed from: m */
    public final Object m15880m(String str, File file, InterfaceC4681b<? super Unit> interfaceC4681b) throws Exception {
        File file2 = new File(file.getParent(), file.getName() + ".tmp." + getId());
        try {
            HttpURLConnection httpURLConnectionM15886u = m15886u(str);
            int responseCode = httpURLConnectionM15886u.getResponseCode();
            if (responseCode != 200) {
                throw new IOException("HTTP " + responseCode + " downloading blob " + str);
            }
            Log.i("OtaPollingWorker", "OtaPollingWorker: blob HTTP " + responseCode + " contentLength=" + httpURLConnectionM15886u.getContentLengthLong() + " dest=" + file.getName());
            InputStream inputStream = httpURLConnectionM15886u.getInputStream();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    Intrinsics.checkNotNull(inputStream);
                    C7712b.m31847b(inputStream, fileOutputStream, 0, 2, null);
                    C7713c.m31849a(fileOutputStream, null);
                    C7713c.m31849a(inputStream, null);
                    Log.i("OtaPollingWorker", "OtaPollingWorker: blob copy complete size=" + file2.length() + " dest=" + file.getName());
                    if (file2.renameTo(file)) {
                        return Unit.f28062a;
                    }
                    throw new IOException("Failed to rename " + file2 + " to " + file);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    C7713c.m31849a(inputStream, th4);
                    throw th5;
                }
            }
        } catch (Exception e10) {
            file2.delete();
            throw e10;
        }
    }

    /* JADX INFO: renamed from: n */
    public final String m15881n(String message) {
        Object objM52691b;
        if (message == null) {
            return "unknown";
        }
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(new URL(StringsKt.m30489d1(message, " ", null, 2, null)).getHost());
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        return (String) (C13946n.m52696g(objM52691b) ? "unknown" : objM52691b);
    }

    /* JADX INFO: renamed from: o */
    public final Object m15882o(String str, InterfaceC4681b<? super JSONArray> interfaceC4681b) throws IOException {
        HttpURLConnection httpURLConnectionM15886u = m15886u(str);
        int responseCode = httpURLConnectionM15886u.getResponseCode();
        if (responseCode != 200) {
            throw new IOException("HTTP " + responseCode + " fetching " + str);
        }
        InputStream inputStream = httpURLConnectionM15886u.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
        try {
            String strM31891h = C7724n.m31891h(bufferedReader);
            C7713c.m31849a(bufferedReader, null);
            return new JSONArray(strM31891h);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C7713c.m31849a(bufferedReader, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m15883p() {
        return getInputData().m5032c("flags_from_schedule", false);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m15884q() {
        SharedPreferences sharedPreferencesM6759U = C1250b1.m6759U(this.context);
        C7321a.Companion companion = C7321a.INSTANCE;
        long j10 = sharedPreferencesM6759U.getLong("last_startup_time", 0L);
        EnumC13960b enumC13960b = EnumC13960b.MILLISECONDS;
        return C7321a.m30667k(C7321a.m30654L(C7322b.m30700q(System.currentTimeMillis(), enumC13960b), C7322b.m30700q(j10, enumC13960b)), C7322b.m30700q((long) getInputData().m5033d("inactivity_days", 3), EnumC13960b.DAYS)) <= 0;
    }

    /* JADX INFO: renamed from: r */
    public final void m15885r(String eventName, List<? extends NameValuePair> extraParams) {
        OtaConfigHandler.INSTANCE.logEvent$NativeShell_googleProdRelease(eventName, "background_ota_worker", extraParams);
    }

    /* JADX INFO: renamed from: u */
    public final HttpURLConnection m15886u(String url) throws IOException {
        Network networkInvoke;
        URLConnection uRLConnectionOpenConnection;
        if (getInputData().m5032c("bind_network", false)) {
            networkInvoke = (Build.VERSION.SDK_INT < 28 || getNetwork() == null) ? f12139f.invoke(this.context) : getNetwork();
        } else {
            networkInvoke = null;
        }
        if (networkInvoke == null || (uRLConnectionOpenConnection = f12138e.invoke(networkInvoke, new URL(url))) == null) {
            uRLConnectionOpenConnection = new URL(url).openConnection();
        }
        Intrinsics.m30302d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout((int) C7321a.m30676w(f12136c));
        httpURLConnection.setReadTimeout((int) C7321a.m30676w(f12137d));
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0502  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x0502, please report this as an issue */
    /* JADX INFO: renamed from: v */
    public final Object m15887v(String str, String str2, SharedPreferences sharedPreferences, InterfaceC4681b<? super PollResult> interfaceC4681b) throws IOException {
        C3036f c3036f;
        String patchStorageKey;
        String strM15894d;
        String str3;
        String str4;
        SharedPreferences sharedPreferences2;
        String str5;
        String str6;
        JSONObject jSONObjectOptJSONObject;
        long jOptLong;
        long j10;
        File file;
        Object objM52691b;
        boolean zBooleanValue;
        String str7;
        String host;
        String str8;
        String str9;
        String str10;
        String string;
        long j11;
        long j12;
        String str11;
        File file2;
        SharedPreferences sharedPreferences3;
        JSONObject jSONObject;
        if (interfaceC4681b instanceof C3036f) {
            c3036f = (C3036f) interfaceC4681b;
            int i10 = c3036f.f12177O;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3036f.f12177O = i10 - Integer.MIN_VALUE;
            } else {
                c3036f = new C3036f(interfaceC4681b);
            }
        } else {
            c3036f = new C3036f(interfaceC4681b);
        }
        Object obj = c3036f.f12175M;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3036f.f12177O;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            Log.d("OtaPollingWorker", "OtaPollingWorker: polling " + str + " from " + str2);
            OtaConfigHandler otaConfigHandler = OtaConfigHandler.INSTANCE;
            patchStorageKey = otaConfigHandler.getPatchStorageKey(sharedPreferences, str);
            if (patchStorageKey == null) {
                Log.w("OtaPollingWorker", "OtaPollingWorker: no patchStorageKey for " + str + " yet, skipping");
                return null;
            }
            String baseUrl = otaConfigHandler.getBaseUrl(sharedPreferences);
            if (baseUrl == null) {
                Log.w("OtaPollingWorker", "OtaPollingWorker: no base URL for blob download yet, skipping");
                return null;
            }
            String perUserPatchKey = otaConfigHandler.getPerUserPatchKey(sharedPreferences, str);
            if (perUserPatchKey == null) {
                Log.w("OtaPollingWorker", "OtaPollingWorker: no perUserPatchKey for " + str + " yet, skipping");
                return null;
            }
            strM15894d = getInputData().m5032c("retarget_config_url", false) ? INSTANCE.m15894d(str2, f12140g.invoke()) : str2;
            if (!Intrinsics.m30301c(strM15894d, str2)) {
                Log.i("OtaPollingWorker", "OtaPollingWorker: re-targeted " + str + " config URL to " + strM15894d);
            }
            c3036f.f12178t = str;
            c3036f.f12179u = C6015l.m26378a(str2);
            c3036f.f12180v = sharedPreferences;
            c3036f.f12181w = patchStorageKey;
            c3036f.f12182x = baseUrl;
            c3036f.f12183y = perUserPatchKey;
            c3036f.f12184z = C6015l.m26378a(strM15894d);
            c3036f.f12177O = 1;
            Object objM15882o = m15882o(strM15894d, c3036f);
            if (objM15882o == objM24843e) {
                return objM24843e;
            }
            str3 = str2;
            str4 = perUserPatchKey;
            obj = objM15882o;
            sharedPreferences2 = sharedPreferences;
            str5 = baseUrl;
            str6 = str;
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z10 = c3036f.f12174L;
                j12 = c3036f.f12172J;
                j11 = c3036f.f12171I;
                file2 = (File) c3036f.f12167E;
                jSONObject = (JSONObject) c3036f.f12164B;
                sharedPreferences3 = (SharedPreferences) c3036f.f12180v;
                str11 = (String) c3036f.f12178t;
                try {
                    C13947o.m52701b(obj);
                    zBooleanValue = z10;
                    jOptLong = j12;
                    str10 = ":";
                    file = file2;
                    jSONObjectOptJSONObject = jSONObject;
                    sharedPreferences2 = sharedPreferences3;
                    str6 = str11;
                    j10 = j11;
                    SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                    editorEdit.putString(OtaConfigHandler.KEY_WORKER_PENDING_PREFIX + str6, j10 + str10 + jOptLong);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(OtaConfigHandler.KEY_CONFIG_JSON_PREFIX);
                    sb2.append(str6);
                    editorEdit.putString(sb2.toString(), OtaConfigHandler.INSTANCE.buildStorageConfig(jSONObjectOptJSONObject).toString());
                    editorEdit.apply();
                    if (zBooleanValue) {
                        Log.w("OtaPollingWorker", "DEV: pending marker written for " + str6 + "=" + j10 + str10 + jOptLong);
                    }
                    Log.i("OtaPollingWorker", "OtaPollingWorker: blob downloaded for " + str6 + " at " + file.getAbsolutePath());
                    return new PollResult(j10, jOptLong);
                } catch (IOException e10) {
                    e = e10;
                    String str12 = ")";
                    str8 = " assetVersion=";
                    str7 = " assetId=";
                    Log.e("OtaPollingWorker", "OtaPollingWorker: download failed for " + str11 + str7 + j11 + str8 + j12 + " (" + e.getClass().getSimpleName() + ": " + e.getMessage() + str12);
                    throw e;
                }
            }
            String str13 = (String) c3036f.f12184z;
            str4 = (String) c3036f.f12183y;
            str5 = (String) c3036f.f12182x;
            patchStorageKey = (String) c3036f.f12181w;
            sharedPreferences2 = (SharedPreferences) c3036f.f12180v;
            str3 = (String) c3036f.f12179u;
            str6 = (String) c3036f.f12178t;
            C13947o.m52701b(obj);
            strM15894d = str13;
        }
        JSONArray jSONArray = (JSONArray) obj;
        if (jSONArray.length() == 0) {
            Log.w("OtaPollingWorker", "OtaPollingWorker: empty config array for " + str6);
            return null;
        }
        String str14 = str5;
        String str15 = strM15894d;
        jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        C3036f c3036f2 = c3036f;
        long jOptLong2 = jSONObjectOptJSONObject.optLong("assetId", 0L);
        jOptLong = jSONObjectOptJSONObject.optLong("assetVersion", 0L);
        if (jOptLong2 == 0 || jOptLong == 0) {
            Log.w("OtaPollingWorker", "OtaPollingWorker: invalid patch config for " + str6 + " (assetId=" + jOptLong2 + ", assetVersion=" + jOptLong + ")");
            return null;
        }
        String strM6785e1 = C1250b1.m6785e1();
        boolean zM5032c = m15883p() ? getInputData().m5032c("max_app_version_check", false) : C1336h.m7066a().mo7315j();
        if (zM5032c) {
            Companion companion = INSTANCE;
            Intrinsics.checkNotNull(strM6785e1);
            if (companion.m15893c(jSONObjectOptJSONObject, strM6785e1)) {
                String strOptString = jSONObjectOptJSONObject.optString("maxAppVersion");
                Log.i("OtaPollingWorker", "OtaPollingWorker: " + str6 + " maxAppVersion " + strOptString + " is below app version " + strM6785e1 + ", skipping download");
                m15885r("ota_polling_worker_incompatible_config_skipped", C7220p.m30218n(new NameValuePair("behavior_name", str6), new NameValuePair("asset_id", String.valueOf(jOptLong2)), new NameValuePair("asset_version", String.valueOf(jOptLong)), new NameValuePair("max_app_version", strOptString), new NameValuePair("app_version", strM6785e1)));
                return null;
            }
        }
        OtaConfigHandler otaConfigHandler2 = OtaConfigHandler.INSTANCE;
        Long pendingWorkerBlobVersion = otaConfigHandler2.getPendingWorkerBlobVersion(sharedPreferences2, str6);
        if (pendingWorkerBlobVersion == null) {
            pendingWorkerBlobVersion = otaConfigHandler2.getCachedAssetVersionFromAppStorage(this.context, patchStorageKey, str4);
        }
        if (pendingWorkerBlobVersion != null && pendingWorkerBlobVersion.longValue() == jOptLong) {
            Log.i("OtaPollingWorker", "OtaPollingWorker: " + str6 + " already at version " + jOptLong + ", skipping download");
            m15885r("ota_polling_worker_no_update", C7220p.m30218n(new NameValuePair("behavior_name", str6), new NameValuePair("asset_version", String.valueOf(jOptLong))));
            return null;
        }
        File file3 = new File(this.context.getFilesDir(), "appData/OTAWorkerBlobs");
        file3.mkdirs();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("WorkerBlob_");
        Long l10 = pendingWorkerBlobVersion;
        j10 = jOptLong2;
        sb3.append(j10);
        sb3.append("_");
        sb3.append(jOptLong);
        file = new File(file3, sb3.toString());
        if (m15883p()) {
            zBooleanValue = getInputData().m5032c("debug_mode", false);
        } else {
            try {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C6005b.m26361a(C1336h.m7066a().mo7157M5()));
            } catch (Throwable th2) {
                C13946n.Companion companion3 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            Boolean boolM26361a = C6005b.m26361a(false);
            if (C13946n.m52696g(objM52691b)) {
                objM52691b = boolM26361a;
            }
            zBooleanValue = ((Boolean) objM52691b).booleanValue();
        }
        if (zBooleanValue) {
            Log.w("OtaPollingWorker", "DEV: blobFile path=" + file.getAbsolutePath() + " perUserPatchKey=" + str4);
        }
        if (file.exists()) {
            C6005b.m26363c(Log.i("OtaPollingWorker", "OtaPollingWorker: blob for " + str6 + " already on disk, updating pending marker"));
            str10 = ":";
        } else {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("OtaPollingWorker: downloading patch for ");
            sb4.append(str6);
            str7 = " assetId=";
            sb4.append(str7);
            sb4.append(j10);
            sb4.append(" assetVersion=");
            sb4.append(jOptLong);
            Log.i("OtaPollingWorker", sb4.toString());
            Uri uri = Uri.parse(str14);
            String host2 = uri.getHost();
            if (host2 == null || (host = C7318x.m30633P(host2, "www.", "assetdelivery.", false, 4, null)) == null) {
                host = uri.getHost();
            }
            String str16 = str4;
            String str17 = host;
            Uri.Builder builderScheme = new Uri.Builder().scheme(uri.getScheme());
            str8 = " assetVersion=";
            if (uri.getPort() != -1) {
                int port = uri.getPort();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(str17);
                str9 = str17;
                str10 = ":";
                sb5.append(str10);
                sb5.append(port);
                string = sb5.toString();
            } else {
                str9 = str17;
                str10 = ":";
                string = str9;
            }
            String string2 = builderScheme.encodedAuthority(string).path("/v1/asset/").appendQueryParameter("id", String.valueOf(j10)).appendQueryParameter("version", String.valueOf(jOptLong)).build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            try {
                c3036f2.f12178t = str6;
                c3036f2.f12179u = C6015l.m26378a(str3);
                c3036f2.f12180v = sharedPreferences2;
                c3036f2.f12181w = C6015l.m26378a(patchStorageKey);
                c3036f2.f12182x = C6015l.m26378a(str14);
                c3036f2.f12183y = C6015l.m26378a(str16);
                c3036f2.f12184z = C6015l.m26378a(str15);
                c3036f2.f12163A = C6015l.m26378a(jSONArray);
                c3036f2.f12164B = jSONObjectOptJSONObject;
                c3036f2.f12165C = C6015l.m26378a(strM6785e1);
                c3036f2.f12166D = C6015l.m26378a(l10);
                c3036f2.f12167E = file;
                c3036f2.f12168F = C6015l.m26378a(uri);
                c3036f2.f12169G = C6015l.m26378a(str9);
                c3036f2.f12170H = C6015l.m26378a(string2);
                c3036f2.f12171I = j10;
                c3036f2.f12172J = jOptLong;
                c3036f2.f12173K = zM5032c;
                c3036f2.f12174L = zBooleanValue;
                c3036f2.f12177O = 2;
                if (m15880m(string2, file, c3036f2) == objM24843e) {
                    return objM24843e;
                }
                j11 = j10;
                file2 = file;
                str11 = str6;
                sharedPreferences3 = sharedPreferences2;
                jSONObject = jSONObjectOptJSONObject;
                file = file2;
                jSONObjectOptJSONObject = jSONObject;
                sharedPreferences2 = sharedPreferences3;
                str6 = str11;
                j10 = j11;
            } catch (IOException e11) {
                e = e11;
                j11 = j10;
                j12 = jOptLong;
                str11 = str6;
                Log.e("OtaPollingWorker", "OtaPollingWorker: download failed for " + str11 + str7 + j11 + str8 + j12 + " (" + e.getClass().getSimpleName() + ": " + e.getMessage() + str12);
                throw e;
            }
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
        editorEdit2.putString(OtaConfigHandler.KEY_WORKER_PENDING_PREFIX + str6, j10 + str10 + jOptLong);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(OtaConfigHandler.KEY_CONFIG_JSON_PREFIX);
        sb6.append(str6);
        editorEdit2.putString(sb6.toString(), OtaConfigHandler.INSTANCE.buildStorageConfig(jSONObjectOptJSONObject).toString());
        editorEdit2.apply();
        if (zBooleanValue) {
            Log.w("OtaPollingWorker", "DEV: pending marker written for " + str6 + "=" + j10 + str10 + jOptLong);
        }
        Log.i("OtaPollingWorker", "OtaPollingWorker: blob downloaded for " + str6 + " at " + file.getAbsolutePath());
        return new PollResult(j10, jOptLong);
    }

    /* JADX INFO: renamed from: w */
    public final void m15888w(final SharedPreferences prefs, Set<String> behaviorNames) {
        int i10;
        Iterator<String> it = behaviorNames.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            String string = prefs.getString(OtaConfigHandler.KEY_WORKER_PENDING_PREFIX + next, null);
            if (string != null) {
                List listSplit$default = StringsKt.split$default(string, new String[]{":"}, false, 0, 6, null);
                List list = listSplit$default.size() >= 2 ? listSplit$default : null;
                if (list != null) {
                    if (!new File(this.context.getFilesDir(), "appData/OTAWorkerBlobs/WorkerBlob_" + ((String) list.get(0)) + "_" + ((String) list.get(1))).exists()) {
                        Log.i("OtaPollingWorker", "OtaPollingWorker: clearing marker for missing blob " + next + "=" + string);
                        m15885r("ota_polling_worker_orphan_marker_cleared", C7218o.m30201d(new NameValuePair("behavior_name", next)));
                        OtaConfigHandler.INSTANCE.clearPendingWorkerBlob(prefs, next);
                    }
                }
            }
        }
        File file = new File(this.context.getFilesDir(), "appData/OTAWorkerBlobs");
        if (file.exists()) {
            Set setM51117A = C13422p.m51117A(C13422p.m51130x(C13422p.m51122p(C13422p.m51130x(C13422p.m51131y(CollectionsKt.m30023U(behaviorNames), new Function1() { // from class: ck.c
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OtaPollingWorker.m15877x(prefs, (String) obj);
                }
            }), new Function1() { // from class: ck.d
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OtaPollingWorker.m15878y((String) obj);
                }
            }), new Function1() { // from class: ck.e
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(OtaPollingWorker.m15879z((List) obj));
                }
            }), new Function1() { // from class: ck.f
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OtaPollingWorker.m15862A((List) obj);
                }
            }));
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (!setM51117A.contains(file2.getName())) {
                        Log.i("OtaPollingWorker", "OtaPollingWorker: pruning orphaned blob " + file2.getName());
                        m15885r("ota_polling_worker_orphan_blob_pruned", C7218o.m30201d(new NameValuePair("blob_name", file2.getName())));
                        file2.delete();
                    }
                }
            }
        }
    }
}
