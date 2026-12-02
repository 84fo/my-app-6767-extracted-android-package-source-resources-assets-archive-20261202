package p200ik;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.NonNull;
import bh.C1250b1;
import bh.C1299q;
import bh.C1312u0;
import bh.C1326z;
import bi.C1336h;
import cn.C1676a;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.C2955d;
import com.roblox.client.RobloxApplication;
import com.roblox.client.ossearch.C2985b;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.StartedForEnum;
import com.roblox.engine.jni.NativeAppBridgeInterface;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.NativeGLJavaInterface;
import com.roblox.engine.jni.NativeSettingsInterface;
import com.roblox.engine.jni.OnAppBridgeNotificationListener;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEvent;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventData;
import com.roblox.engine.jni.model.DeviceParams;
import com.roblox.protocols.calling.CallingHandler;
import com.roblox.protocols.connectivityv2.ConnectivityV2Monitor;
import com.roblox.universalapp.cookie.CookieProtocol;
import com.roblox.universalapp.logging.LoggingProtocol;
import dj.C3856b;
import dj.C3858d;
import dj.C3861g;
import dj.C3862h;
import fj.C5223c;
import fm.C5245c;
import fm.C5252j;
import gh.C5931a;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import li.C7581i;
import mm.C8112c;
import org.json.JSONException;
import org.json.JSONObject;
import p079dl.C3868e;
import p079dl.C3873j;
import p104eh.C4240f;
import p105ei.C4288f;
import p105ei.C4308p;
import p107ek.C4331a;
import p109em.C4340c;
import p144g0.C5542o0;
import p223jk.C6888a;
import p223jk.C6889b;
import p223jk.C6890c;
import p223jk.C6891d;
import p276lm.C7615g;
import p311nk.C8770c;
import p312nm.C8779e;
import p331ob.C9634ze;
import p340ok.AsyncTaskC9700a;
import p340ok.C9704c;
import p340ok.C9714j;
import p340ok.C9721q;
import p340ok.C9724t;
import p340ok.C9730z;
import p392qm.C10284a;
import p425rm.C10773b;
import p508vm.C12132b;
import p532wh.C12589c;
import p537wm.C12626f;
import p594yi.C13274b;
import p598ym.C13298g;
import pm.C10080r;
import uk.C11748c;

/* JADX INFO: renamed from: ik.k0 */
/* JADX INFO: loaded from: classes2.dex */
public class C6560k0 {

    /* JADX INFO: renamed from: j */
    public static boolean f25317j = false;

    /* JADX INFO: renamed from: k */
    public static C6560k0 f25318k;

    /* JADX INFO: renamed from: b */
    public volatile boolean f25320b;

    /* JADX INFO: renamed from: e */
    public WeakReference<InterfaceC6572n0> f25323e;

    /* JADX INFO: renamed from: f */
    public final Context f25324f;

    /* JADX INFO: renamed from: g */
    public final C3861g f25325g;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f25319a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public g f25321c = g.INIT_STATE_NONE;

    /* JADX INFO: renamed from: d */
    public StartedForEnum f25322d = StartedForEnum.SYSTEM;

    /* JADX INFO: renamed from: h */
    public final Set<InterfaceC6536e0> f25326h = new HashSet();

    /* JADX INFO: renamed from: i */
    public OnAppBridgeNotificationListener f25327i = new c();

    /* JADX INFO: renamed from: ik.k0$a */
    public class a implements C4288f.h {
        public a() {
        }

        @Override // p105ei.C4288f.h
        /* JADX INFO: renamed from: a */
        public void mo21092a(int i10) {
            File parentFile;
            LoggingProtocol.m16514g("load_setting_end");
            C4240f.m20851h().m20855i(C6560k0.this.f25324f);
            if (i10 != 0) {
                C6560k0.this.m27916D();
                return;
            }
            C9721q.m38948h("InitHelper", "getAllAppSettings: ... Settings loaded.");
            C6560k0.this.f25321c = g.INIT_STATE_SETTINGS_LOADED_OK;
            C6560k0.m27912w(C6560k0.this.f25324f);
            if (C5252j.m24312j().m24314f()) {
                C5252j.m24312j().m24317i(C6560k0.this.f25324f);
            }
            C13298g.m50776G().m50810w();
            if (!C1336h.m7066a().mo7073A5()) {
                C6560k0.this.m27938y();
            }
            if (C1336h.m7066a().mo7402v2() && Environment.getExternalStorageState().equals("mounted")) {
                String absolutePath = C6560k0.this.f25324f.getExternalFilesDir(null).getAbsolutePath();
                if (C1336h.m7066a().mo7272d0()) {
                    C6891d.m28956d(absolutePath);
                } else {
                    NativeSettingsInterface.nativeSetExternalDirectory(absolutePath);
                }
            }
            if (C1336h.m7066a().mo7383s4()) {
                File externalFilesDir = C6560k0.this.f25324f.getExternalFilesDir(null);
                String absolutePath2 = (externalFilesDir == null || (parentFile = externalFilesDir.getParentFile()) == null) ? BuildConfig.FLAVOR : parentFile.getAbsolutePath();
                if (C1336h.m7066a().mo7272d0()) {
                    C6891d.m28954b(C6560k0.this.f25324f.getDataDir().getAbsolutePath(), absolutePath2);
                } else {
                    NativeSettingsInterface.nativeSetBaseDataDirectories(C6560k0.this.f25324f.getDataDir().getAbsolutePath(), absolutePath2);
                }
            }
            if (C1336h.m7066a().mo7272d0()) {
                C6891d.m28957e(C9730z.m38992e(C6560k0.this.f25324f).m38995f());
            } else {
                NativeSettingsInterface.nativeSetPreferencesFile(C9730z.m38992e(C6560k0.this.f25324f).m38995f());
            }
            C6560k0.this.m27917E(C1336h.m7066a().mo7073A5());
        }
    }

    /* JADX INFO: renamed from: ik.k0$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f25329a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f25330b;

        public b(String str, String str2) {
            this.f25329a = str;
            this.f25330b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C9721q.m38948h("InitHelper", "handleAppBridgeNotification: type = " + this.f25329a + ", data = " + this.f25330b + ".");
            C2955d.e eVar = new C2955d.e();
            try {
                JSONObject jSONObject = new JSONObject(this.f25330b);
                if (jSONObject.getInt("result") != 0) {
                    C6560k0.this.f25325g.m19717q("Android-AppLogin-BrowserTracker-JsonFailed");
                    C6560k0.this.m27918F("AppBridgeNotification: JSON Result failure");
                    return;
                }
                long j10 = jSONObject.getLong("btid");
                C1250b1.f5126u = j10;
                if (C1336h.m7066a().mo7212U5()) {
                    C7581i.m31427n(C6560k0.this.f25324f, j10);
                }
                int i10 = jSONObject.getInt("upgradeStatus");
                if (i10 == 1) {
                    eVar.m15448d();
                } else if (i10 != 2) {
                    eVar.m15450f();
                } else {
                    eVar.m15449e();
                }
                eVar.f11668b = jSONObject.optString("upgradeSource", BuildConfig.FLAVOR);
                eVar.f11669c = jSONObject.optString("MD5Sum", BuildConfig.FLAVOR);
                C6560k0.this.f25325g.m19717q("Android-AppLogin-BrowserTracker-Success");
                if (C6560k0.this.f25320b) {
                    ConnectivityV2Monitor.setup(C6560k0.this.f25324f.getApplicationContext());
                }
                if (CallingHandler.isCallingEnabled()) {
                    CallingHandler.setupAsync(C6560k0.this.f25324f);
                }
                C6560k0.m27896T();
                if (eVar.m15446b() || eVar.m15447c()) {
                    C2955d.m15436e().m15441g(eVar);
                }
                C9721q.m38948h("InitHelper", "doAfterFetchBrowserTrackerId:...");
                C1312u0.m6889b(C6560k0.this.f25324f, "appLaunch");
                if (C1336h.m7066a().mo7080B5()) {
                    return;
                }
                C6560k0.this.m27932p();
            } catch (JSONException unused) {
                C6560k0.this.f25325g.m19717q("Android-AppLogin-BrowserTracker-JsonFailed");
                C6560k0.this.m27918F("AppBridgeNotification: JSON Result failure");
            }
        }
    }

    /* JADX INFO: renamed from: ik.k0$c */
    public class c extends OnAppBridgeNotificationListener {
        public c() {
        }

        @Override // com.roblox.engine.jni.OnAppBridgeNotificationListener
        /* JADX INFO: renamed from: a */
        public void mo16186a(String str, String str2) {
            C6560k0.this.m27936u(str, str2);
        }
    }

    /* JADX INFO: renamed from: ik.k0$d */
    public class d implements C3862h.f {
        public d() {
        }

        @Override // dj.C3862h.f
        /* JADX INFO: renamed from: a */
        public void mo19746a() {
            C9721q.m38948h("InitHelper", "onDidLoginEventFromLua: ... onPostLoginCompleted.");
            C6560k0.this.m27935t().mo15123k0();
            C6560k0.this.m27931o();
        }
    }

    /* JADX INFO: renamed from: ik.k0$e */
    public static /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25334a;

        static {
            int[] iArr = new int[StartedForEnum.values().length];
            f25334a = iArr;
            try {
                iArr[StartedForEnum.AFTER_SIGN_UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25334a[StartedForEnum.AFTER_LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25334a[StartedForEnum.AFTER_LOGIN_FOR_RESULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25334a[StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25334a[StartedForEnum.REMINDER_NOTIFICATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25334a[StartedForEnum.PROTOCOL_LAUNCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25334a[StartedForEnum.SYSTEM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ik.k0$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public static final Set<String> f25335a = C9634ze.m38567a(new Object[]{"RBXThemeOverride", "RBXHideThemeSetting"});
    }

    /* JADX INFO: renamed from: ik.k0$g */
    public enum g {
        INIT_STATE_NONE,
        INIT_STATE_IN_PROGRESS,
        INIT_STATE_SETTINGS_LOADED_OK,
        INIT_STATE_DONE_OK,
        INIT_STATE_NO_USER_ID,
        INIT_STATE_UNAUTHORIZED,
        INIT_STATE_FAILED_APP_SETTINGS
    }

    /* JADX INFO: renamed from: ik.k0$h */
    public static class h implements InterfaceC6572n0 {
        @Override // p200ik.InterfaceC6572n0
        /* JADX INFO: renamed from: F */
        public void mo15079F() {
        }

        @Override // p200ik.InterfaceC6572n0
        /* JADX INFO: renamed from: I */
        public void mo15083I() {
        }

        @Override // p200ik.InterfaceC6572n0
        /* JADX INFO: renamed from: N */
        public void mo15090N() {
        }

        @Override // p200ik.InterfaceC6572n0
        /* JADX INFO: renamed from: i0 */
        public void mo15119i0() {
        }

        @Override // p200ik.InterfaceC6572n0
        /* JADX INFO: renamed from: k0 */
        public void mo15123k0() {
        }

        public h() {
        }
    }

    public C6560k0(Context context, @NonNull C3861g c3861g) {
        C9721q.m38948h("InitHelper", "InitHelper created.");
        this.f25324f = context.getApplicationContext();
        this.f25325g = c3861g;
    }

    /* JADX INFO: renamed from: A */
    public static boolean m27893A(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("FirstRunPrefs", 0);
        boolean z10 = sharedPreferences.getBoolean("isFreshInstall", true);
        if (z10) {
            sharedPreferences.edit().putBoolean("isFreshInstall", false).apply();
        }
        return z10;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m27894B() {
        return f25317j;
    }

    /* JADX INFO: renamed from: G */
    public static void m27895G(final Activity activity, String str) {
        m27911s(activity).m27919H(str);
        if (C1336h.m7066a().mo7224W3()) {
            C3856b.m19640f().m19646h();
            activity.getWindow().clearFlags(8192);
        }
        C10284a.m41190a().m41191b(new C10284a.b() { // from class: ik.i0
            @Override // p392qm.C10284a.b
            /* JADX INFO: renamed from: a */
            public final void mo6859a(JSONObject jSONObject) {
                C1299q.m6865b(jSONObject, activity);
            }
        });
        if (C1336h.m7066a().mo7071A3()) {
            if (C1336h.m7066a().mo7272d0()) {
                C6889b.m28949a();
            } else {
                NativeGLInterface.screenTimeStartByGuac();
            }
        }
        C2985b.m15663h(activity);
        C2985b.m15661f(activity);
    }

    /* JADX INFO: renamed from: T */
    public static boolean m27896T() {
        String strM21248c = new C4331a(RobloxApplication.m15178f()).m21248c();
        C9721q.m38942b("InitHelper", "updateCookiesFromEngine: Got Cookies from external file = " + strM21248c);
        if (strM21248c != null) {
            C3873j.m19806e().m19815k(C1250b1.m6747O(), ".ROBLOSECURITY=" + strM21248c + "; Domain=" + C1250b1.m6747O(), C3868e.c.ENGINE_PUSH);
            return true;
        }
        for (String str : (C1336h.m7066a().mo7272d0() ? C6891d.m28953a(C1250b1.m6788g()) : NativeSettingsInterface.nativeGetCookiesInNetscapeFormat(C1250b1.m6788g())).split(";")) {
            String strTrim = str.trim();
            String[] strArrSplit = strTrim.split("\t");
            if (strArrSplit.length != 7 && strArrSplit.length != 6) {
                C9721q.m38945e("InitHelper", "updateCookiesFromEngine: Invalid cookie format: [" + strTrim + "]");
            } else if (strArrSplit[0].endsWith(C1250b1.m6747O())) {
                String str2 = strArrSplit[5];
                if (f.f25335a.contains(str2)) {
                    C9721q.m38942b("InitHelper", "updateCookiesFromEngine: Skipping cookie update for: " + str2);
                } else {
                    C3873j.m19806e().m19815k(C1250b1.m6747O(), str2 + "=" + (strArrSplit.length == 7 ? strArrSplit[6] : BuildConfig.FLAVOR) + "; Domain=" + C1250b1.m6747O(), C3868e.c.ENGINE_PUSH);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m27898b(String str) {
    }

    /* JADX INFO: renamed from: s */
    public static C6560k0 m27911s(Context context) {
        if (f25318k == null) {
            synchronized (C6560k0.class) {
                try {
                    if (f25318k == null) {
                        f25318k = new C6560k0(context, C3861g.m19667b());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25318k;
    }

    /* JADX INFO: renamed from: w */
    public static void m27912w(Context context) {
        C8112c.m32953i().m32955e();
        CookieProtocol.m16503a();
        C8779e.m36109m().m36117l(context);
        C12626f.m48268z().m48284w(context);
        C4340c.m21274h().m21279g(context);
        C13298g.m50776G().m50783B(context);
        C12132b.m46742h().m46748l(context);
        C7615g.m31501x();
        C1676a.m9114c();
        C10773b.m42370i().m42375g();
        if (C9724t.m38975f()) {
            if (C1336h.m7066a().mo7155M3()) {
                C5245c.m24304d().m24305c(context);
            } else {
                C5245c.m24304d();
            }
            C10080r.m40190y();
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m27913x(boolean z10) {
        f25317j = z10;
    }

    /* JADX INFO: renamed from: z */
    public static void m27914z(Context context, int i10, boolean z10) {
        boolean zExists = new File("/system/fonts/NotoSansCJK-Regular.ttc").exists();
        List<String> listM25279a = C5542o0.m25279a(new Object[]{RobloxTelemetryEventConfig.EVENT_INGEST_BACKEND, RobloxTelemetryEventConfig.POINTS_BACKEND});
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("FastFollowCJKAvailable", Boolean.toString(false)));
        arrayList.add(new Pair("SystemCJKAvailable", Boolean.toString(zExists)));
        arrayList.add(new Pair("EitherCJKAvailable", Boolean.toString(zExists)));
        if (C1336h.m7066a().mo7208U1()) {
            arrayList.add(new Pair("IsFreshInstall", Boolean.toString(z10)));
        } else {
            arrayList.add(new Pair("IsFreshInstall", Boolean.toString(m27893A(context))));
        }
        if (C1336h.m7066a().mo7410w3()) {
            arrayList.add(new Pair("AvailableStorage", Long.toString(C9714j.m38931b().getAvailableBytes())));
            arrayList.add(new Pair("TotalStorage", Long.toString(C9714j.m38931b().getTotalBytes())));
            arrayList.add(new Pair("ExternalStorage", Long.toString(C9714j.m38930a().getTotalBytes())));
            arrayList.add(new Pair("AvailableExternalStorage", Long.toString(C9714j.m38931b().getAvailableBytes())));
        }
        LoggingProtocol.m16517j(RobloxTelemetryEvent.builder().mo16245e(RobloxTelemetryEvent.ROBLOX_TELEMETRY_EVENT_TYPE).mo16243c(RobloxTelemetryEventConfig.builder().mo16247c(listM25279a).mo16249e(i10).mo16248d("JavaFastFollowEvent").m16291b()).mo16244d(RobloxTelemetryEventData.builder().mo16252d(C5542o0.m25279a(new Object[]{RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_OS_INFO})).mo16251c(arrayList).m16292b()).m16290b());
    }

    /* JADX INFO: renamed from: C */
    public void m27915C(Context context, boolean z10, C5223c.b bVar) {
        C9721q.m38948h("InitHelper", "logout: callServer = " + z10 + ", initState = " + this.f25321c);
        this.f25321c = g.INIT_STATE_NO_USER_ID;
        C3862h.m19727e().m19732c(context, z10, bVar);
    }

    /* JADX INFO: renamed from: D */
    public final void m27916D() {
        C9721q.m38948h("InitHelper", "AppSettings FAILURE");
        this.f25321c = g.INIT_STATE_FAILED_APP_SETTINGS;
        LoggingProtocol.m16514g("init_failure");
        m27935t().mo15083I();
        synchronized (this) {
            try {
                Iterator it = new HashSet(this.f25326h).iterator();
                while (it.hasNext()) {
                    ((InterfaceC6536e0) it.next()).mo27887b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m27917E(boolean z10) {
        C9721q.m38948h("InitHelper", "AppSettings loaded.");
        C3054a.m16074B(this.f25324f);
        if (z10) {
            m27938y();
        }
        this.f25320b = C1336h.m7066a().mo7361p3();
        if (C1336h.m7066a().mo7272d0()) {
            C6888a.m28943b(this.f25320b);
        } else {
            NativeAppBridgeInterface.setEnableConnectivityV2ForAndroid(this.f25320b);
        }
        synchronized (this) {
            try {
                Iterator it = new HashSet(this.f25326h).iterator();
                while (it.hasNext()) {
                    ((InterfaceC6536e0) it.next()).mo27886a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (C1336h.m7066a().mo7212U5()) {
            C7581i.m31430q(this.f25324f);
        }
        if (C1336h.m7066a().mo7232X4()) {
            C12589c.m48190c(this.f25324f);
        }
        C5931a.m26166e().m26176k(C1336h.m7066a().mo7350o(), C1336h.m7066a().mo7362p4(), C1336h.m7066a().mo7375r3(), C1336h.m7066a().mo7386t0(), TimeUnit.MINUTES.toMillis(C1336h.m7066a().mo7219V5()), C1336h.m7066a().mo7095E());
        m27935t().mo15079F();
    }

    /* JADX INFO: renamed from: F */
    public final void m27918F(String str) {
        if (this.f25319a.compareAndSet(true, false)) {
            C9721q.m38948h("InitHelper", "Init FAILURE: (" + str + ")");
            LoggingProtocol.m16514g("init_failure");
            m27935t().mo15083I();
        }
    }

    /* JADX INFO: renamed from: H */
    public void m27919H(String str) {
        C9721q.m38948h("InitHelper", "onDidLoginEventFromLua: initState = " + this.f25321c + ", data = " + str);
        this.f25321c = g.INIT_STATE_DONE_OK;
        m27896T();
        C3862h.m19727e().m19737j(this.f25324f, str, new d());
    }

    /* JADX INFO: renamed from: I */
    public void m27920I(String str) {
        C9721q.m38948h("InitHelper", "onDidSignUpEventFromLua: initState = " + this.f25321c + ", data = " + str);
        m27924M(StartedForEnum.AFTER_SIGN_UP);
    }

    /* JADX INFO: renamed from: J */
    public void m27921J() {
        C9721q.m38948h("InitHelper", "onLoginRequestFromLua: initState = " + this.f25321c);
        this.f25321c = g.INIT_STATE_UNAUTHORIZED;
        m27935t().mo15090N();
    }

    /* JADX INFO: renamed from: K */
    public synchronized void m27922K(InterfaceC6536e0 interfaceC6536e0) {
        this.f25326h.add(interfaceC6536e0);
    }

    /* JADX INFO: renamed from: L */
    public final void m27923L() {
        DeviceParams deviceParamsM21195c = C4308p.m21195c(this.f25324f);
        if (C1336h.m7066a().mo7272d0()) {
            C6891d.m28955c(deviceParamsM21195c);
        } else {
            NativeSettingsInterface.nativeSetDeviceInfo(deviceParamsM21195c);
        }
    }

    /* JADX INFO: renamed from: M */
    public void m27924M(StartedForEnum startedForEnum) {
        this.f25322d = startedForEnum;
    }

    /* JADX INFO: renamed from: N */
    public void m27925N(InterfaceC6572n0 interfaceC6572n0) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("start: setView = [");
        sb2.append(interfaceC6572n0 == null ? "null" : interfaceC6572n0.getClass().getSimpleName());
        sb2.append("]");
        C9721q.m38948h("InitHelper", sb2.toString());
        this.f25323e = new WeakReference<>(interfaceC6572n0);
    }

    /* JADX INFO: renamed from: O */
    public void m27926O() {
        C9721q.m38948h("InitHelper", "start: initState = " + this.f25321c + ", StartedFor: " + this.f25322d);
        g gVar = this.f25321c;
        g gVar2 = g.INIT_STATE_NONE;
        if (gVar == gVar2 && !C1336h.m7066a().mo7084C2()) {
            C11748c.m45475p().m45484s(new Consumer() { // from class: ik.h0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C6560k0.m27898b((String) obj);
                }
            });
        }
        if (this.f25321c == g.INIT_STATE_DONE_OK) {
            this.f25321c = gVar2;
        }
        g gVar3 = this.f25321c;
        if (gVar3 == gVar2 || gVar3 == g.INIT_STATE_FAILED_APP_SETTINGS) {
            this.f25321c = g.INIT_STATE_IN_PROGRESS;
            m27933q();
            return;
        }
        g gVar4 = g.INIT_STATE_SETTINGS_LOADED_OK;
        if (gVar3 == gVar4) {
            m27917E(false);
        } else if (gVar3 != g.INIT_STATE_NO_USER_ID && gVar3 != g.INIT_STATE_UNAUTHORIZED) {
            C9721q.m38948h("InitHelper", "The initialization must be in progress. Do nothing.");
        } else {
            this.f25321c = gVar4;
            m27917E(false);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m27927P() {
        LoggingProtocol.m16514g("start_app_bridge_begin");
        C9721q.m38948h("InitHelper", "startAppBridge:...");
        m27923L();
        if (C1336h.m7066a().mo7371r()) {
            LoggingProtocol.m16514g("after_set_device_info_in_engine");
        }
        if (C1336h.m7066a().mo7208U1()) {
            boolean zM27893A = m27893A(this.f25324f);
            if (C1336h.m7066a().mo7272d0()) {
                C6888a.m28944c(zM27893A);
            } else {
                NativeAppBridgeInterface.setIsFirstInstall(zM27893A);
            }
            m27914z(this.f25324f, 100, zM27893A);
        } else {
            m27914z(this.f25324f, 100, false);
        }
        if (C1336h.m7066a().mo7371r()) {
            LoggingProtocol.m16514g("after_initialize_fonts_asset_pack");
        }
        if (C1336h.m7066a().mo7272d0()) {
            C6890c.m28951a(this.f25327i);
        } else {
            NativeGLJavaInterface.setAppBridgeNotificationListener(this.f25327i);
        }
        if (C1336h.m7066a().mo7371r()) {
            LoggingProtocol.m16514g("after_set_app_bridge_notification_listener");
        }
        String strM6788g = C1250b1.m6788g();
        String strM6773a1 = C1250b1.m6773a1();
        boolean zM6811r0 = C1250b1.m6811r0();
        if (C1336h.m7066a().mo7272d0()) {
            C6888a.m28942a(strM6788g, strM6773a1, zM6811r0, C1250b1.f5125t, C1250b1.m6727E());
        } else {
            NativeAppBridgeInterface.m16181a(strM6788g, strM6773a1, zM6811r0, C1250b1.f5125t, C1250b1.m6727E());
        }
        if (C1336h.m7066a().mo7396u3()) {
            C4288f.m21062j().m21067E();
        }
        LoggingProtocol.m16514g("start_app_bridge_end");
    }

    /* JADX INFO: renamed from: Q */
    public void m27928Q() {
        C9721q.m38948h("InitHelper", "startV2: initState = " + this.f25321c + ", StartedFor: " + this.f25322d);
        if (this.f25319a.compareAndSet(false, true)) {
            if (C1336h.m7066a().mo7074B() && !C3054a.m16094m()) {
                throw new RuntimeException("Flags are not loaded when starting AppBridge");
            }
            m27927P();
        }
        g gVar = this.f25321c;
        g gVar2 = g.INIT_STATE_DONE_OK;
        if (gVar == gVar2 || gVar == g.INIT_STATE_UNAUTHORIZED || gVar == g.INIT_STATE_NO_USER_ID) {
            C9721q.m38948h("InitHelper", "The initialization is done or unauthorized. Go to Main screen.");
            m27935t().mo15123k0();
        } else if (gVar == g.INIT_STATE_SETTINGS_LOADED_OK) {
            C9721q.m38948h("rbx.locale", " mContext: " + this.f25324f);
            C13274b.m50707f().m50717m(this.f25324f);
            m27935t().mo15119i0();
            C9721q.m38948h("InitHelper", "SessionCheck... New startup flow. Go directly to the Main screen.");
            this.f25321c = gVar2;
            m27935t().mo15123k0();
        } else {
            C9721q.m38948h("InitHelper", "The initialization must be in progress. Do nothing.");
        }
        C8779e.m36109m().m36117l(this.f25324f);
        C12626f.m48268z().m48284w(this.f25324f);
        C4340c.m21274h().m21279g(this.f25324f);
        C13298g.m50776G().m50783B(this.f25324f);
        if (C1336h.m7066a().mo7155M3() && C9724t.m38975f()) {
            C5245c.m24304d().m24305c(this.f25324f);
        }
    }

    /* JADX INFO: renamed from: R */
    public synchronized void m27929R(InterfaceC6536e0 interfaceC6536e0) {
        this.f25326h.remove(interfaceC6536e0);
    }

    /* JADX INFO: renamed from: S */
    public void m27930S(InterfaceC6572n0 interfaceC6572n0) {
        InterfaceC6572n0 interfaceC6572n1;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("start: unsetView = [");
        sb2.append(interfaceC6572n0 == null ? "null" : interfaceC6572n0.getClass().getSimpleName());
        sb2.append("]");
        C9721q.m38948h("InitHelper", sb2.toString());
        WeakReference<InterfaceC6572n0> weakReference = this.f25323e;
        if (weakReference == null || (interfaceC6572n1 = weakReference.get()) == null || interfaceC6572n1 != interfaceC6572n0) {
            return;
        }
        this.f25323e = null;
    }

    /* JADX INFO: renamed from: o */
    public final void m27931o() {
        C9721q.m38948h("InitHelper", "After post login. StartedFor: " + this.f25322d);
        if (C1336h.m7066a().mo7080B5() && !C8770c.m36077c().m36090n()) {
            C9704c.m38901g().m38904f(this.f25324f, new AsyncTaskC9700a.a() { // from class: ik.j0
                @Override // p340ok.AsyncTaskC9700a.a
                /* JADX INFO: renamed from: a */
                public final void mo27892a(String str) {
                    C1250b1.m6768Y0();
                }
            });
        }
        switch (e.f25334a[this.f25322d.ordinal()]) {
            case 1:
                m27934r().mo15292g(this.f25324f);
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                m27934r().mo15286d(this.f25324f);
                break;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m27932p() {
        C9704c.m38901g().m38903e(this.f25324f);
    }

    /* JADX INFO: renamed from: q */
    public final void m27933q() {
        C9721q.m38948h("InitHelper", "getAllAppSettings:...");
        LoggingProtocol.m16514g("load_setting_begin");
        C4288f.m21062j().m21080o(this.f25324f, new a());
    }

    /* JADX INFO: renamed from: r */
    public final C3858d m27934r() {
        return C1326z.m6945h().m6949d();
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC6572n0 m27935t() {
        WeakReference<InterfaceC6572n0> weakReference = this.f25323e;
        if (weakReference == null || weakReference.get() == null) {
            this.f25323e = new WeakReference<>(new h());
        }
        return this.f25323e.get();
    }

    /* JADX INFO: renamed from: u */
    public final void m27936u(String str, String str2) {
        new Handler(Looper.getMainLooper()).post(new b(str, str2));
    }

    /* JADX INFO: renamed from: v */
    public boolean m27937v() {
        return this.f25321c != g.INIT_STATE_NONE;
    }

    /* JADX INFO: renamed from: y */
    public void m27938y() {
        m27934r().mo15280a(this.f25324f);
    }
}
