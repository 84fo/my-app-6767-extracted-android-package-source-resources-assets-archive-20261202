package com.roblox.client.startup;

import ai.C0186b;
import ai.C0195k;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.Os;
import android.text.TextUtils;
import bh.C1250b1;
import bi.C1334f;
import bi.C1336h;
import bi.InterfaceC1337i;
import com.github.luben.zstd.BuildConfig;
import com.github.luben.zstd.ZstdInputStream;
import com.github.luben.zstd.util.Native;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.client.RobloxApplication;
import com.roblox.client.flags.C2962a;
import com.roblox.client.flags.C2963b;
import com.roblox.client.scheduledwork.FlagFetchWorker;
import com.roblox.client.scheduledwork.OtaConfigHandler;
import com.roblox.client.scheduledwork.OtaPollingWorker;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.C3055b;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.model.ClientLocalFlags;
import com.roblox.universalapp.logging.LoggingProtocol;
import com.roblox.universalapp.webrtc.WebRtcLoader;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.C8048d;
import org.json.JSONException;
import org.json.JSONObject;
import p079dl.C3873j;
import p104eh.C4244h;
import p107ek.C4331a;
import p200ik.C6609x;
import p200ik.EnumC6586q2;
import p261l2.C7418b;
import p294mi.C8084s;
import p340ok.AsyncTaskC9700a;
import p340ok.C9704c;
import p340ok.C9719o;
import p340ok.C9721q;
import p340ok.C9727w;
import p354p1.C9880t;
import p532wh.C12587a;
import p532wh.C12588b;
import p583y5.AbstractC13121p0;
import p583y5.C13096d;
import p583y5.C13103g0;
import p583y5.EnumC13090a;
import p583y5.EnumC13106i;
import p583y5.EnumC13136x;
import pe.C10012s;
import pe.C9995e0;
import pe.InterfaceC10002i;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: com.roblox.client.startup.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3054a {

    /* JADX INFO: renamed from: b */
    public static InterfaceFutureC10017x<C3055b.b> f12303b;

    /* JADX INFO: renamed from: a */
    public static AtomicReference<b> f12302a = new AtomicReference<>(b.UNINITIALIZED);

    /* JADX INFO: renamed from: c */
    public static boolean f12304c = true;

    /* JADX INFO: renamed from: d */
    public static String f12305d = "roblox";

    /* JADX INFO: renamed from: e */
    public static long f12306e = 0;

    /* JADX INFO: renamed from: f */
    public static final Object f12307f = new Object();

    /* JADX INFO: renamed from: g */
    public static final Object f12308g = new Object();

    /* JADX INFO: renamed from: h */
    public static final AtomicBoolean f12309h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public static boolean f12310i = false;

    /* JADX INFO: renamed from: j */
    public static JSONObject f12311j = null;

    /* JADX INFO: renamed from: k */
    public static final a f12312k = new a();

    /* JADX INFO: renamed from: com.roblox.client.startup.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public JSONObject f12313a;

        /* JADX INFO: renamed from: b */
        public final Handler f12314b;

        /* JADX INFO: renamed from: c */
        public final Runnable f12315c;

        /* JADX INFO: renamed from: d */
        public final AtomicBoolean f12316d;

        /* JADX INFO: renamed from: a */
        public void m16108a() {
            if (this.f12316d.getAndSet(true)) {
                return;
            }
            this.f12314b.removeCallbacks(this.f12315c);
            if (this.f12313a == null) {
                return;
            }
            C1250b1.m6741L(RobloxApplication.m15178f()).edit().putString("AndroidAppSettingsCache", this.f12313a.toString()).apply();
            this.f12313a = null;
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m16109b(JSONObject jSONObject) {
            this.f12313a = jSONObject;
            this.f12314b.removeCallbacks(this.f12315c);
            this.f12314b.postDelayed(this.f12315c, C1336h.m7066a().mo7216V2());
        }

        public a() {
            this.f12314b = new Handler(Looper.getMainLooper());
            this.f12315c = new Runnable() { // from class: ik.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25316a.m16108a();
                }
            };
            this.f12316d = new AtomicBoolean(false);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.a$b */
    public enum b {
        UNINITIALIZED,
        PREFETCHED,
        REQUEST_SENT,
        ENGINE_FLAG_LOADED
    }

    /* JADX INFO: renamed from: A */
    public static void m16073A(C9995e0<C3055b.b> c9995e0, C3055b.b bVar, Context context) {
        m16077E(bVar, context);
        m16089h();
        m16105x();
        c9995e0.mo39975D(bVar);
        if (C3873j.m19806e() instanceof C8084s) {
            ((C8084s) C3873j.m19806e()).m32907m();
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m16074B(Context context) {
        C2963b.f11693a.m15493f(C1250b1.m6759U(context));
        f12302a.set(b.ENGINE_FLAG_LOADED);
        if (C1336h.m7066a().mo7104F1()) {
            Iterator<String> it = OtaConfigHandler.getActiveBehaviorNames(OtaConfigHandler.getOtaPrefs(context)).iterator();
            while (it.hasNext()) {
                OtaConfigHandler.checkAndPromoteWorkerBlob(context, it.next());
            }
        }
        OtaPollingWorker.m15863B(context);
    }

    /* JADX INFO: renamed from: C */
    public static void m16075C(String str) {
        f12305d = str;
    }

    /* JADX INFO: renamed from: D */
    public static void m16076D() {
        int i10;
        try {
            InterfaceC1337i interfaceC1337iM7066a = C1336h.m7066a();
            if (!interfaceC1337iM7066a.mo7220W() || Process.is64Bit()) {
                return;
            }
            if (interfaceC1337iM7066a.mo7267c3()) {
                i10 = Barcode.FORMAT_UPC_A;
            } else if (interfaceC1337iM7066a.mo7322k()) {
                i10 = 768;
            } else {
                i10 = interfaceC1337iM7066a.mo7423y2() ? Barcode.FORMAT_UPC_E : 0;
            }
            if (i10 != 0) {
                Os.setenv("MIMALLOC_RESERVE_OS_MEMORY", i10 + "M", true);
            }
            if (interfaceC1337iM7066a.mo7217V3()) {
                Os.setenv("MIMALLOC_DISALLOW_OS_ALLOC", "1", true);
                Os.setenv("MIMALLOC_LIMIT_OS_ALLOC", "1", true);
            }
            if (interfaceC1337iM7066a.mo7318j2()) {
                Os.setenv("MIMALLOC_EAGER_COMMIT", "0", true);
            }
            if (interfaceC1337iM7066a.mo7347n3()) {
                Os.setenv("MIMALLOC_ARENA_EAGER_COMMIT", "0", true);
            }
        } catch (ErrnoException e10) {
            C9721q.m38951k("AndroidAppSettings", "tuneMimalloc failed " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: E */
    public static boolean m16077E(C3055b.b bVar, Context context) {
        JSONObject jSONObjectM16128c = bVar.m16128c();
        boolean z10 = false;
        if (jSONObjectM16128c != null) {
            boolean zM16080H = m16080H(jSONObjectM16128c, 1);
            m16079G(context, jSONObjectM16128c, false);
            f12309h.set(zM16080H);
            m16106y(zM16080H);
            z10 = zM16080H;
        } else {
            m16092k(context);
        }
        m16093l(context);
        C1334f.f5715a.m7054h(C1250b1.m6759U(context));
        C4244h.m20875a(context);
        return z10;
    }

    /* JADX INFO: renamed from: F */
    public static void m16078F(String str, Context context) {
        JSONObject jSONObjectM16126a = C3055b.b.m16126a(str);
        if (jSONObjectM16126a != null) {
            m16079G(context, jSONObjectM16126a, true);
            m16080H(jSONObjectM16126a, 1);
        } else {
            m16092k(context);
        }
        m16093l(context);
        C1334f.f5715a.m7054h(C1250b1.m6759U(context));
        C4244h.m20875a(context);
    }

    /* JADX INFO: renamed from: G */
    public static void m16079G(final Context context, final JSONObject jSONObject, boolean z10) {
        if (!z10 && C1336h.m7066a().mo7265c1() && C9727w.m38985a(context).equals("foreground")) {
            f12312k.m16109b(jSONObject);
        } else {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: ik.g
                @Override // java.lang.Runnable
                public final void run() {
                    C1250b1.m6741L(context.getApplicationContext()).edit().putString("AndroidAppSettingsCache", jSONObject.toString()).apply();
                }
            });
        }
    }

    /* JADX INFO: renamed from: H */
    public static boolean m16080H(JSONObject jSONObject, int i10) {
        Object objValueOf;
        boolean z10 = false;
        for (Map.Entry<String, C2962a> entry : C1336h.m7066a().mo7065Z3()) {
            String key = entry.getKey();
            C2962a value = entry.getValue();
            String strM16097p = m16097p(jSONObject, key, value);
            if (strM16097p != null) {
                try {
                    if ((value instanceof C2962a.a) || (value instanceof C2962a.d)) {
                        objValueOf = Boolean.valueOf(jSONObject.getBoolean(strM16097p));
                    } else if (value instanceof C2962a.c) {
                        objValueOf = Long.valueOf(jSONObject.getLong(strM16097p));
                    } else {
                        objValueOf = ((value instanceof C2962a.b) || (value instanceof C2962a.f)) ? Integer.valueOf(jSONObject.getInt(strM16097p)) : jSONObject.getString(strM16097p);
                    }
                    value.m15474f(objValueOf, i10);
                    z10 = true;
                } catch (JSONException unused) {
                    value.m15471c(i10);
                    C9721q.m38951k("AndroidAppSettings", "Error reading value for setting: " + key);
                }
            } else {
                value.m15471c(i10);
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: I */
    public static void m16081I(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m16101t();
        LoggingProtocol.m16519l("native_lib_wait_" + str + "_begin", Long.valueOf(jElapsedRealtime));
        LoggingProtocol.m16518k("native_lib_wait_" + str + "_end");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m16082a(final Context context, final C9995e0 c9995e0) {
        C9880t.m39450a(f12302a, b.PREFETCHED, b.REQUEST_SENT);
        m16104w();
        LoggingProtocol.m16518k("vb_flag_enabled");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: ik.j
            @Override // java.lang.Runnable
            public final void run() {
                C3054a.m16083b(context, atomicBoolean, c9995e0);
            }
        });
        C3055b.b bVarM16112b = C3055b.m16112b(context);
        if (atomicBoolean.compareAndSet(false, true)) {
            C9721q.m38948h("AndroidAppSettings", "[VersionB] Network won the race.");
            m16073A(c9995e0, bVarM16112b, context);
        } else {
            C9721q.m38948h("AndroidAppSettings", "[VersionB] Network fetch complete; cache already won.");
        }
        FlagCacheUtils.storePendingVersionBWrite(bVarM16112b, context);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m16083b(Context context, AtomicBoolean atomicBoolean, C9995e0 c9995e0) {
        try {
            C3055b.b bVarTryLoadVersionBCache = FlagCacheUtils.tryLoadVersionBCache(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (bVarTryLoadVersionBCache == null) {
                String lastCacheOutcomeValue = FlagCacheUtils.getLastCacheOutcomeValue();
                LoggingProtocol.m16519l("vb_cache_" + lastCacheOutcomeValue, Long.valueOf(jElapsedRealtime));
                C9721q.m38948h("AndroidAppSettings", "[VersionB] Cache miss (" + lastCacheOutcomeValue + "); waiting for network.");
                return;
            }
            if (!atomicBoolean.compareAndSet(false, true)) {
                LoggingProtocol.m16519l("vb_network_faster", Long.valueOf(jElapsedRealtime));
                C9721q.m38948h("AndroidAppSettings", "[VersionB] Cache hit, but network already won.");
                FlagCacheUtils.recordVersionBCacheOutcome(FlagCacheUtils.EnumC3040a.MISS_NETWORK_WON);
            } else {
                LoggingProtocol.m16519l("vb_cache_applied", Long.valueOf(jElapsedRealtime));
                if (C1336h.m7066a().mo7431z3()) {
                    LoggingProtocol.m16519l(FlagCacheUtils.wasVersionBCacheWrittenByWorker(context) ? "vb_cache_source_worker" : "vb_cache_source_previous_launch", Long.valueOf(jElapsedRealtime));
                }
                C9721q.m38948h("AndroidAppSettings", "[VersionB] Cache won the race.");
                FlagCacheUtils.recordVersionBCacheOutcome(FlagCacheUtils.EnumC3040a.SUCCESS);
                m16073A(c9995e0, bVarTryLoadVersionBCache, context);
            }
        } catch (Exception e10) {
            C9721q.m38946f("AndroidAppSettings", "Failed to read cache", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m16084c(Context context) {
        boolean zMo7337m0 = C1336h.m7066a().mo7337m0();
        if (zMo7337m0) {
            LoggingProtocol.m16518k("cookie_manager_init_begin");
        }
        C3873j.m19806e();
        if (zMo7337m0) {
            LoggingProtocol.m16518k("cookie_manager_init_end");
        }
        C9704c.m38901g().m38904f(context, new AsyncTaskC9700a.a() { // from class: ik.h
            @Override // p340ok.AsyncTaskC9700a.a
            /* JADX INFO: renamed from: a */
            public final void mo27892a(String str) {
                C9704c.f36514c.mo39975D(str);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceFutureC10017x m16085d(Context context, C3055b.b bVar) {
        C1334f.f5715a.m7061q();
        return m16091j(context);
    }

    /* JADX INFO: renamed from: g */
    public static synchronized void m16088g(Context context) {
        if (!C1336h.m7066a().mo7431z3()) {
            SharedPreferences sharedPreferencesM6759U = C1250b1.m6759U(context);
            if (sharedPreferencesM6759U.getBoolean("flag_task_scheduled", false)) {
                AbstractC13121p0.m50134h(context).mo50136a("fetch_flags");
                sharedPreferencesM6759U.edit().putBoolean("flag_task_scheduled", false).apply();
            }
            return;
        }
        AbstractC13121p0 abstractC13121p0M50134h = AbstractC13121p0.m50134h(context);
        SharedPreferences.Editor editorEdit = C1250b1.m6759U(context).edit();
        editorEdit.putLong("last_startup_time", System.currentTimeMillis());
        editorEdit.putBoolean("flag_task_scheduled", true);
        editorEdit.apply();
        C13096d c13096dM50087a = new C13096d.a().m50088b(EnumC13136x.CONNECTED).m50090d(false).m50089c(true).m50092f(false).m50091e(false).m50087a();
        long jMo7114G4 = C1336h.m7066a().mo7114G4();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        C13103g0 c13103g0M50151b = new C13103g0.a(FlagFetchWorker.class, jMo7114G4, timeUnit, C1336h.m7066a().mo7429z1(), timeUnit).m50150a("fetch_flags").m50158k(c13096dM50087a).m50156i(EnumC13090a.EXPONENTIAL, 60L, TimeUnit.SECONDS).m50151b();
        C9721q.m38945e("fetch_flags", "requested periodic work");
        abstractC13121p0M50134h.mo50140e("fetch_flags", EnumC13106i.REPLACE, c13103g0M50151b);
    }

    /* JADX INFO: renamed from: h */
    public static void m16089h() {
        LoggingProtocol.m16519l("fetch_flag_begin", Long.valueOf(f12306e));
    }

    /* JADX INFO: renamed from: i */
    public static synchronized InterfaceFutureC10017x<C3055b.b> m16090i(Context context) {
        InterfaceFutureC10017x<C3055b.b> interfaceFutureC10017x = f12303b;
        if (interfaceFutureC10017x != null && f12304c) {
            f12304c = false;
            return interfaceFutureC10017x;
        }
        InterfaceFutureC10017x<C3055b.b> interfaceFutureC10017xM16091j = m16091j(context);
        f12303b = interfaceFutureC10017xM16091j;
        return interfaceFutureC10017xM16091j;
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceFutureC10017x<C3055b.b> m16091j(final Context context) {
        final C9995e0 c9995e0M40010H = C9995e0.m40010H();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: ik.i
            @Override // java.lang.Runnable
            public final void run() {
                C3054a.m16082a(context, c9995e0M40010H);
            }
        });
        return c9995e0M40010H;
    }

    /* JADX INFO: renamed from: k */
    public static void m16092k(Context context) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(C1250b1.m6741L(context).getString("AndroidAppSettingsCache", "{}"));
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        m16080H(jSONObject, 1);
    }

    /* JADX INFO: renamed from: l */
    public static void m16093l(Context context) {
        JSONObject jSONObjectM48183b = C12587a.m48183b(context);
        if (jSONObjectM48183b != null && jSONObjectM48183b.length() > 0) {
            m16080H(jSONObjectM48183b, 2);
        }
        m16081I("fetch");
        ClientLocalFlags localFlags = NativeGLInterface.readLocalFlags();
        JSONObject all = localFlags.getAll();
        if (!localFlags.isEmpty()) {
            C9721q.m38942b("AndroidAppSettings", "localFlags size:" + localFlags.size());
            m16080H(all, 3);
        }
        JSONObject jSONObject = null;
        if (C12588b.m48187a()) {
            String strM21253h = new C4331a(context).m21253h();
            if (!TextUtils.isEmpty(strM21253h)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strM21253h);
                    try {
                        m16080H(jSONObject2, 3);
                        jSONObject = jSONObject2;
                    } catch (JSONException e10) {
                        e = e10;
                        jSONObject = jSONObject2;
                        C9721q.m38943c("AndroidAppSettings", "Failed to parse external dev app settings JSON", e);
                    }
                } catch (JSONException e11) {
                    e = e11;
                }
            }
        }
        if (C12588b.m48187a()) {
            JSONObject jSONObject3 = new JSONObject();
            f12311j = jSONObject3;
            C9719o.m38939a(jSONObject3, jSONObjectM48183b);
            C9719o.m38939a(f12311j, all);
            C9719o.m38939a(f12311j, jSONObject);
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m16094m() {
        return f12302a.get() == b.ENGINE_FLAG_LOADED;
    }

    /* JADX INFO: renamed from: n */
    public static void m16095n() {
        if (C1336h.m7066a().mo7265c1()) {
            f12312k.m16108a();
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m16096o() {
        JSONObject jSONObject = f12311j;
        return jSONObject == null ? BuildConfig.FLAVOR : jSONObject.toString();
    }

    /* JADX INFO: renamed from: p */
    public static String m16097p(JSONObject jSONObject, String str, C2962a c2962a) {
        return C12587a.m48184c(jSONObject, str, c2962a);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m16098q(C3055b.b bVar) {
        return bVar == null || bVar.m16129d() == null || bVar.m16129d().isEmpty();
    }

    /* JADX INFO: renamed from: r */
    public static void m16099r() {
        C6609x c6609xM28003m = C6609x.m28003m();
        synchronized (f12307f) {
            try {
                if (!Native.isLoaded()) {
                    EnumC6586q2 enumC6586q2 = EnumC6586q2.ZSTD;
                    if (!c6609xM28003m.m28014n(enumC6586q2).isDone()) {
                        Native.load();
                        ZstdInputStream zstdInputStream = new ZstdInputStream(new ByteArrayInputStream(new byte[]{40, -75, 47, -3, 32, 11, 89, 0, 0, 84, 101, 115, 116, 105, 110, 103, 32, 49, 50, 51}));
                        try {
                            String str = new String(C8048d.m32828d(zstdInputStream), StandardCharsets.UTF_8);
                            zstdInputStream.setDict(new byte[0]);
                            c6609xM28003m.m28010G(enumC6586q2, "Testing 123".equals(str));
                            zstdInputStream.close();
                        } catch (Throwable th2) {
                            try {
                                zstdInputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                }
            } catch (Exception e10) {
                C9721q.m38946f("AndroidAppSettings", "Failed to initialize ZSTD library", e10);
                c6609xM28003m.m28010G(EnumC6586q2.ZSTD, false);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m16100s(Context context) {
        m16092k(context);
        m16093l(context);
    }

    /* JADX INFO: renamed from: t */
    public static void m16101t() {
        String strM608e;
        try {
            synchronized (f12307f) {
                try {
                    m16099r();
                    if (!f12310i) {
                        m16076D();
                        System.loadLibrary(f12305d);
                        if (C0195k.m648b() && (strM608e = C0186b.m608e(RobloxApplication.m15178f(), "robloxwebrtc", "android_app_settings")) != null) {
                            WebRtcLoader.initialize(strM608e);
                        }
                        f12310i = true;
                        C6609x.m28003m().m28010G(EnumC6586q2.ROBLOX, true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (UnsatisfiedLinkError e10) {
            C9721q.m38948h("AndroidAppSettings", e10.getLocalizedMessage());
        }
    }

    /* JADX INFO: renamed from: u */
    public static C3055b.b m16102u() {
        Context contextM15178f;
        try {
            C3055b.b bVar = f12303b.get();
            if (C1336h.m7066a().mo7218V4() && m16098q(bVar) && (contextM15178f = RobloxApplication.m15178f()) != null) {
                C9721q.m38951k("AndroidAppSettings", "Initial prefetch returned empty; retrying before popping.");
                LoggingProtocol.m16514g("automatic_retry_applied");
                C3055b.b bVarM16112b = C3055b.m16112b(contextM15178f);
                if (m16098q(bVarM16112b)) {
                    C9721q.m38945e("AndroidAppSettings", "popFetchedResponse retry still returned empty.");
                    LoggingProtocol.m16514g("flag_fetch_retry_empty_payload");
                } else {
                    m16077E(bVarM16112b, contextM15178f);
                    FlagCacheUtils.storePendingVersionBWrite(bVarM16112b, contextM15178f);
                    bVar = bVarM16112b;
                }
            }
            f12303b = null;
            return bVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m16103v(final Context context) {
        f12303b = m16090i(context);
        f12302a.set(b.PREFETCHED);
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: ik.f
            @Override // java.lang.Runnable
            public final void run() {
                C3054a.m16084c(context);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public static void m16104w() {
        f12306e = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: x */
    public static void m16105x() {
        LoggingProtocol.m16518k("fetch_flag_end");
    }

    /* JADX INFO: renamed from: y */
    public static void m16106y(boolean z10) {
        if (z10) {
            LoggingProtocol.m16518k("fastflag_load_success");
        } else {
            LoggingProtocol.m16518k("fastflag_load_failure");
        }
    }

    /* JADX INFO: renamed from: z */
    public static synchronized void m16107z(final Context context) {
        b bVar = f12302a.get();
        if (bVar != b.UNINITIALIZED && bVar != b.PREFETCHED) {
            f12303b = C10012s.m40074m(f12303b, new InterfaceC10002i() { // from class: ik.e
                @Override // pe.InterfaceC10002i
                public final InterfaceFutureC10017x apply(Object obj) {
                    return C3054a.m16085d(context, (C3055b.b) obj);
                }
            }, C7418b.m30989i(context));
        }
    }
}
