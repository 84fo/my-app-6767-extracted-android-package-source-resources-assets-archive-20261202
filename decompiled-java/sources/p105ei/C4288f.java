package p105ei;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.view.Surface;
import bh.C1250b1;
import bh.C1326z;
import bi.C1336h;
import com.roblox.client.RobloxApplication;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.C3055b;
import com.roblox.engine.jni.EngineJavaCallback2;
import com.roblox.engine.jni.EngineJavaCallbackWrapper;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.NativeGLJavaInterface;
import com.roblox.engine.jni.autovalue.InitParams;
import com.roblox.engine.jni.autovalue.StartAppParams;
import com.roblox.engine.jni.model.DeviceParams;
import com.roblox.engine.jni.model.PlatformParams;
import com.roblox.universalapp.logging.LoggingProtocol;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import org.fmod.FMOD;
import p079dl.C3871h;
import p107ek.C4331a;
import p200ik.C6598t2;
import p340ok.C9712h;
import p340ok.C9721q;
import p392qm.C10284a;
import p532wh.C12588b;
import p535wk.C12612a;
import p535wk.C12613b;
import p535wk.C12614c;
import pe.C10012s;
import pe.C9987a0;
import pe.C9995e0;
import uk.C11748c;

/* JADX INFO: renamed from: ei.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4288f implements C3871h.d {

    /* JADX INFO: renamed from: f */
    public boolean f17649f;

    /* JADX INFO: renamed from: h */
    public d f17651h;

    /* JADX INFO: renamed from: i */
    public f f17652i;

    /* JADX INFO: renamed from: k */
    public e f17654k;

    /* JADX INFO: renamed from: a */
    public final String f17644a = "rbx.appshell";

    /* JADX INFO: renamed from: b */
    public boolean f17645b = false;

    /* JADX INFO: renamed from: c */
    public boolean f17646c = false;

    /* JADX INFO: renamed from: d */
    public boolean f17647d = false;

    /* JADX INFO: renamed from: e */
    public boolean f17648e = false;

    /* JADX INFO: renamed from: g */
    public boolean f17650g = false;

    /* JADX INFO: renamed from: j */
    public Vector<C12613b> f17653j = new Vector<>();

    /* JADX INFO: renamed from: ei.f$a */
    public class a implements h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ h f17655a;

        public a(h hVar) {
            this.f17655a = hVar;
        }

        @Override // p105ei.C4288f.h
        /* JADX INFO: renamed from: a */
        public void mo21092a(int i10) {
            LoggingProtocol.m16514g("update_setting_to_app_bridge_end");
            if (i10 == 0) {
                this.f17655a.mo21092a(0);
            } else {
                this.f17655a.mo21092a(1);
            }
        }
    }

    /* JADX INFO: renamed from: ei.f$b */
    public class b implements h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ h f17657a;

        public b(h hVar) {
            this.f17657a = hVar;
        }

        @Override // p105ei.C4288f.h
        /* JADX INFO: renamed from: a */
        public void mo21092a(int i10) {
            if (i10 == 0) {
                C4288f.this.f17646c = true;
            }
            h hVar = this.f17657a;
            if (hVar != null) {
                hVar.mo21092a(i10);
            }
        }
    }

    /* JADX INFO: renamed from: ei.f$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f17659a;

        public c(d dVar) {
            this.f17659a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeGLInterface.initMaquettesSDK(this.f17659a.f17661a);
        }
    }

    /* JADX INFO: renamed from: ei.f$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public Activity f17661a;

        /* JADX INFO: renamed from: b */
        public PlatformParams f17662b;

        /* JADX INFO: renamed from: c */
        public DeviceParams f17663c;

        /* JADX INFO: renamed from: d */
        public String f17664d;

        /* JADX INFO: renamed from: e */
        public String f17665e;

        /* JADX INFO: renamed from: f */
        public long f17666f;

        /* JADX INFO: renamed from: g */
        public boolean f17667g;

        /* JADX INFO: renamed from: h */
        public String f17668h;

        /* JADX INFO: renamed from: i */
        public int f17669i;

        /* JADX INFO: renamed from: j */
        public String f17670j;

        /* JADX INFO: renamed from: a */
        public DeviceParams m21093a() {
            return this.f17663c;
        }

        /* JADX INFO: renamed from: b */
        public PlatformParams m21094b() {
            return this.f17662b;
        }
    }

    /* JADX INFO: renamed from: ei.f$e */
    public class e extends EngineJavaCallbackWrapper {
        public e(EngineJavaCallback2 engineJavaCallback2) {
            super(engineJavaCallback2);
        }

        @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: f */
        public void mo15565f(String str, String str2) {
            if (str.equals("APP_READY")) {
                C4288f.this.m21082q(str2);
            }
            super.mo15565f(str, str2);
        }
    }

    /* JADX INFO: renamed from: ei.f$f */
    public static class f extends AsyncTask<Void, Void, Integer> {

        /* JADX INFO: renamed from: a */
        public h f17672a;

        /* JADX INFO: renamed from: b */
        public final String f17673b = "rbx.appshell";

        public f(h hVar) {
            this.f17672a = hVar;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(Void... voidArr) {
            String strM16096o;
            C3055b.b bVarM16102u = C3054a.m16102u();
            String strM16129d = bVarM16102u.m16129d();
            String strM16130e = bVarM16102u.m16130e();
            if (strM16129d == null || strM16129d.isEmpty()) {
                return 1;
            }
            if (C12588b.m48187a()) {
                strM16096o = C3054a.m16096o();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("overridePayload = ");
                sb2.append(strM16096o);
                C9721q.m38942b("rbx.appshell", sb2.toString() != null ? strM16096o : "no overrides");
            } else {
                strM16096o = new C4331a(RobloxApplication.m15178f()).m21246a();
            }
            return C1336h.m7066a().mo7270c6() ? Integer.valueOf(NativeGLInterface.nativeInitClientSettingsSigned(strM16129d, strM16130e, strM16096o, C1250b1.m6743M())) : Integer.valueOf(NativeGLInterface.nativeInitClientSettings(strM16129d, strM16096o, C1250b1.m6743M()));
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            if (num.intValue() == 0) {
                NativeGLInterface.nativePostClientSettingsLoadedInitialization3(C6598t2.m27953a(RobloxApplication.m15178f()));
                C9721q.m38948h("rbx.appshell", "GetClientSettingsTask onPostExecute initialized TaskScheduler");
            }
            h hVar = this.f17672a;
            if (hVar != null) {
                hVar.mo21092a(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: ei.f$g */
    public static class g {

        /* JADX INFO: renamed from: a */
        public static final C4288f f17674a = new C4288f();
    }

    /* JADX INFO: renamed from: ei.f$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        void mo21092a(int i10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m21058b(C9995e0 c9995e0, String str) {
        LoggingProtocol.m16514g("asset_unpack_end");
        c9995e0.mo39975D(null);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m21060d(C9995e0 c9995e0, String str) {
        LoggingProtocol.m16514g("asset_unpack_end");
        c9995e0.mo39975D(null);
    }

    /* JADX INFO: renamed from: j */
    public static C4288f m21062j() {
        return g.f17674a;
    }

    /* JADX INFO: renamed from: A */
    public void m21063A(C12614c c12614c) {
        if (this.f17645b || (this.f17647d && C1336h.m7066a().mo7346n2())) {
            NativeGLInterface.nativeAppBridgeV2SendAppEventOnGameLoaded(c12614c.f46094a, c12614c.f46095b, c12614c.f46096c);
        } else {
            C9721q.m38951k("rbx.appshell", "ASMA.sendAppEventOnGameLoaded: The manager is not yet setup. Ignore.");
        }
    }

    /* JADX INFO: renamed from: B */
    public void m21064B(boolean z10) {
        m21063A(new C12612a(z10));
    }

    /* JADX INFO: renamed from: C */
    public void m21065C(C12613b c12613b) {
        if (c12613b == null) {
            return;
        }
        this.f17653j.add(c12613b);
        if (m21077l()) {
            m21086u(this.f17653j);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m21066D(EngineJavaCallback2 engineJavaCallback2) {
        e eVar = new e(engineJavaCallback2);
        this.f17654k = eVar;
        NativeGLJavaInterface.setImplementation(eVar);
    }

    /* JADX INFO: renamed from: E */
    public void m21067E() {
        this.f17649f = true;
    }

    /* JADX INFO: renamed from: F */
    public void m21068F(Context context) {
        C9721q.m38942b("rbx.appshell", "ASMA.setup() " + this.f17645b);
        if (this.f17645b) {
            C1250b1.m6758T0();
            return;
        }
        this.f17645b = true;
        boolean zMo7140K2 = C1336h.m7066a().mo7140K2();
        if (zMo7140K2) {
            LoggingProtocol.m16514g("update_native_settings_begin");
        }
        C1250b1.m6764W0();
        if (zMo7140K2) {
            LoggingProtocol.m16514g("update_native_settings_end");
        }
        if (zMo7140K2) {
            LoggingProtocol.m16514g("fmod_init_begin");
        }
        FMOD.init(context);
        if (zMo7140K2) {
            LoggingProtocol.m16514g("fmod_init_end");
        }
        if (zMo7140K2) {
            LoggingProtocol.m16514g("game_global_init_begin");
        }
        NativeGLInterface.nativeGameGlobalInit();
        if (zMo7140K2) {
            LoggingProtocol.m16514g("game_global_init_end");
        }
        C1250b1.m6762V0();
        NativeGLInterface.nativeUpdateAdapterInit();
    }

    /* JADX INFO: renamed from: G */
    public void m21069G(Surface surface) {
        if (this.f17647d) {
            this.f17650g = true;
            m21091z();
            d dVarM21075i = m21075i();
            StartAppParams.AbstractC3108a abstractC3108aMo16261h = StartAppParams.builder().mo16262i(surface).mo16260g(dVarM21075i.f17662b).mo16255b(dVarM21075i.f17664d).mo16256c(dVarM21075i.f17665e).mo16257d(dVarM21075i.f17666f).mo16258e(dVarM21075i.f17667g).mo16263j(dVarM21075i.f17668h).mo16259f(dVarM21075i.f17669i).mo16261h(dVarM21075i.f17670j);
            if (C1250b1.m6728E0()) {
                abstractC3108aMo16261h.mo16264k(dVarM21075i.f17661a);
            }
            NativeGLInterface.nativeAppBridgeV2StartAppWithParams(abstractC3108aMo16261h.mo16254a());
            if (C1250b1.m6728E0()) {
                Executors.newSingleThreadExecutor().execute(new c(dVarM21075i));
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public void m21070H() {
        C9721q.m38942b("rbx.appshell", "ASMA.stop");
        if (this.f17647d && this.f17650g) {
            this.f17650g = false;
            NativeGLInterface.nativeAppBridgeV2PauseApp();
            if (C1326z.m6945h().m6951f().m15621i()) {
                return;
            }
            NativeGLInterface.setTaskSchedulerBackgroundMode(true, "ASMA.stop");
        }
    }

    /* JADX INFO: renamed from: I */
    public void m21071I(Surface surface, float f10, int i10, int i11) {
        C9721q.m38942b("rbx.appshell", "ASMA.updateWindowHandle");
        if (this.f17647d) {
            PlatformParams platformParams = new PlatformParams();
            platformParams.dpiScale = f10;
            platformParams.viewportWidthMm = i10;
            platformParams.viewportHeightMm = i11;
            NativeGLInterface.nativeAppBridgeV2UpdateSurfaceAppWithPlatformParams(surface, platformParams);
        }
    }

    @Override // p079dl.C3871h.d
    /* JADX INFO: renamed from: a */
    public void mo19804a() {
        C9721q.m38948h("rbx.appshell", "onCookieChanged.");
        if (C1336h.m7066a().mo7215V1()) {
            C1250b1.m6724C0();
        }
        C1250b1.m6758T0();
    }

    /* JADX INFO: renamed from: f */
    public void m21072f() {
        synchronized (this) {
            m21073g();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m21073g() {
        if (this.f17647d) {
            C9721q.m38948h("rbx.appshell", "ASMA.destroy() ....");
            NativeGLInterface.nativeAppBridgeV2DestroyApp();
        }
        m21087v();
    }

    /* JADX INFO: renamed from: h */
    public final void m21074h() {
        e eVar = this.f17654k;
        if (eVar != null) {
            NativeGLJavaInterface.setImplementation(eVar);
        }
    }

    /* JADX INFO: renamed from: i */
    public d m21075i() {
        return this.f17651h;
    }

    /* JADX INFO: renamed from: k */
    public void m21076k(d dVar) {
        C9721q.m38948h("rbx.appshell", "ASMA.initializeDataModel: hasSettings:" + this.f17646c + ", isInitialized:" + this.f17647d + ", CrashWhenAppBridgeNotStarted:" + C1336h.m7066a().mo7396u3() + ", appBridgeStarted:" + this.f17649f);
        if (!this.f17646c || this.f17647d) {
            return;
        }
        m21074h();
        C9721q.m38942b("rbx.appshell", "ASMA.initializeDataModel()");
        this.f17651h = dVar;
        this.f17647d = true;
        String strM6788g = C1250b1.m6788g();
        InitParams.AbstractC3100a abstractC3100aMo16212h = InitParams.builder().mo16213i(dVar.f17662b).mo16208d(dVar.f17663c).mo16206b(strM6788g).mo16214j(C1250b1.m6773a1()).mo16210f(C1250b1.m6811r0()).mo16212h(0L);
        if (C1336h.m7066a().mo7324k1()) {
            abstractC3100aMo16212h.mo16207c(C9712h.m38927a());
        }
        abstractC3100aMo16212h.mo16211g(C1250b1.m6809q0());
        abstractC3100aMo16212h.mo16209e(C1250b1.m6815t0());
        if (dVar.f17662b.assetFolderPath == null) {
            C9721q.m38945e("rbx.appshell", "Asset folder path is null");
        } else {
            C9721q.m38948h("rbx.appshell", "Asset folder path: " + dVar.f17662b.assetFolderPath);
        }
        if (dVar.f17662b.assetFolderPath == null) {
            throw new RuntimeException("Asset folder path is null");
        }
        if (C1336h.m7066a().mo7396u3() && !this.f17649f) {
            throw new RuntimeException("AppBridge is not yet started");
        }
        NativeGLInterface.nativeAppBridgeV2InitWithParams(abstractC3100aMo16212h.mo16205a());
    }

    /* JADX INFO: renamed from: l */
    public boolean m21077l() {
        return this.f17648e;
    }

    /* JADX INFO: renamed from: m */
    public boolean m21078m() {
        return this.f17647d;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object m21079n(Context context, h hVar) {
        m21084s(context, hVar, true);
        return null;
    }

    /* JADX INFO: renamed from: o */
    public void m21080o(final Context context, final h hVar) {
        C9721q.m38948h("rbx.appshell", "ASMA.loadAllAppSettings()");
        LoggingProtocol.m16514g("asset_unpack_begin");
        final C9995e0 c9995e0M40010H = C9995e0.m40010H();
        if (C1336h.m7066a().mo7084C2()) {
            C11748c.m45475p().m45482q().thenAccept(new Consumer() { // from class: ei.c
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C4288f.m21060d(c9995e0M40010H, (String) obj);
                }
            });
        } else {
            C11748c.m45475p().m45484s(new Consumer() { // from class: ei.d
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C4288f.m21058b(c9995e0M40010H, (String) obj);
                }
            });
        }
        C10012s.m40076o(C3054a.m16090i(context), c9995e0M40010H).m40077a(new Callable() { // from class: ei.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f17640a.m21079n(context, hVar);
            }
        }, C9987a0.m39951a());
    }

    /* JADX INFO: renamed from: p */
    public void m21081p(h hVar) {
        C9721q.m38942b("rbx.appshell", "ASMA.loadSettings() " + this.f17646c);
        if (this.f17646c) {
            C9721q.m38942b("rbx.appshell", "ASMA.loadSettings() ... skipping because Init already does it!");
            if (hVar != null) {
                hVar.mo21092a(0);
                return;
            }
            return;
        }
        m21088w();
        f fVar = new f(new b(hVar));
        this.f17652i = fVar;
        fVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: renamed from: q */
    public void m21082q(String str) {
        C9721q.m38942b("rbx.appshell", "ASMA.onAppReady() " + str);
        this.f17648e = true;
        m21086u(this.f17653j);
    }

    /* JADX INFO: renamed from: r */
    public void m21083r() {
        NativeGLInterface.nativeHandleBackPressed();
    }

    /* JADX INFO: renamed from: s */
    public final void m21084s(Context context, h hVar, boolean z10) {
        if (C1336h.m7066a().mo7140K2()) {
            LoggingProtocol.m16514g("settings_join_resolved");
        }
        if (!z10) {
            hVar.mo21092a(1);
            return;
        }
        m21068F(context);
        LoggingProtocol.m16514g("update_setting_to_app_bridge_start");
        m21081p(new a(hVar));
    }

    /* JADX INFO: renamed from: t */
    public void m21085t() {
        C9721q.m38942b("rbx.appshell", "ASMA.pause");
        if (this.f17647d) {
            C9721q.m38948h("rbx.appshell", "ASMA.pause(): Do nothing in AppBridge refactor!");
            if (C1326z.m6945h().m6951f().m15621i()) {
                return;
            }
            NativeGLInterface.setTaskSchedulerBackgroundMode(true, "ASMA.pause");
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m21086u(Vector<C12613b> vector) {
        while (!vector.isEmpty()) {
            C12613b c12613bRemove = vector.remove(0);
            C9721q.m38942b("rbx.appshell", "publishPendingReadyEvents() " + c12613bRemove.f46094a + ", " + c12613bRemove.f46095b + ", " + c12613bRemove.f46096c + ", " + c12613bRemove.f46093d);
            NativeGLInterface.nativeAppBridgeV2SendAppEventOnAppReady(c12613bRemove.f46094a, c12613bRemove.f46095b, c12613bRemove.f46096c, c12613bRemove.f46093d);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m21087v() {
        C9721q.m38942b("rbx.appshell", "ASMA.reset()");
        this.f17645b = false;
        this.f17647d = false;
        this.f17648e = false;
        this.f17651h = null;
        NativeGLJavaInterface.replaceImplementation(e.class, new EngineJavaCallback2());
        m21088w();
        C10284a.m41190a().m41192c();
    }

    /* JADX INFO: renamed from: w */
    public final void m21088w() {
        f fVar = this.f17652i;
        if (fVar != null && !fVar.isCancelled()) {
            C9721q.m38948h("rbx.appshell", "ASMA.resetTask: Cancel the current (running) task...");
            fVar.cancel(true);
        }
        this.f17652i = null;
    }

    /* JADX INFO: renamed from: x */
    public void m21089x(Context context, Surface surface) {
        m21090y(context, surface, null);
    }

    /* JADX INFO: renamed from: y */
    public void m21090y(Context context, Surface surface, Activity activity) {
        C9721q.m38948h("rbx.appshell", "ASMA.restart");
        m21072f();
        m21076k(C1250b1.m6728E0() ? C4308p.m21194b(context, activity) : C4308p.m21193a(context));
        m21069G(surface);
    }

    /* JADX INFO: renamed from: z */
    public void m21091z() {
        m21074h();
        NativeGLInterface.setTaskSchedulerBackgroundMode(false, "ASMA.start");
    }
}
