package com.roblox.client;

import ai.C0194j;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.StrictMode;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.C0695h0;
import androidx.work.C0837a;
import bh.C1250b1;
import bh.C1302r;
import bh.C1305s;
import bi.C1334f;
import bi.C1336h;
import com.appsflyer.sdk_base.referrer.Payload;
import com.roblox.client.startup.C3054a;
import com.roblox.engine.jni.NativeGLJavaInterface;
import com.roblox.protocols.systemdialog.PlatformSystemDialogHandler;
import com.roblox.universalapp.activitylifecyclecallbacks.JNIActivityLifecycleCallbacks;
import com.roblox.universalapp.applifecyclenativeadapter.JNIAppLifecycleNativeAdapter;
import com.roblox.universalapp.linking.JNIBaseUrlProtocol;
import com.roblox.universalapp.linking.JNIWebLoginProtocol;
import com.roblox.universalapp.logging.LoggingProtocol;
import java.util.Iterator;
import java.util.Locale;
import p079dl.C3868e;
import p104eh.C4248j;
import p104eh.C4276z;
import p105ei.C4308p;
import p105ei.EnumC4319u0;
import p200ik.C6588r0;
import p200ik.C6590r2;
import p200ik.C6607w0;
import p200ik.C6609x;
import p221jh.C6886c;
import p265l6.C7447d0;
import p265l6.InterfaceC7468s;
import p340ok.C9721q;
import p340ok.C9727w;
import p390qk.C10281a;
import p422rj.C10753m;
import p532wh.C12588b;
import p549x2.InterfaceC12772a;
import p563xi.C12849c;
import p563xi.C12859m;
import p567xm.C12880a;
import p583y5.AbstractC13121p0;
import p594yi.C13274b;

/* JADX INFO: loaded from: classes2.dex */
public class RobloxApplication extends Application implements C7447d0.a, C0837a.c {

    /* JADX INFO: renamed from: c */
    public static Context f11501c;

    /* JADX INFO: renamed from: d */
    public static Locale f11502d;

    /* JADX INFO: renamed from: a */
    public final long f11503a = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: b */
    public long f11504b;

    /* JADX INFO: renamed from: com.roblox.client.RobloxApplication$a */
    public static /* synthetic */ class C2928a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11505a;

        static {
            int[] iArr = new int[EnumC4319u0.values().length];
            f11505a = iArr;
            try {
                iArr[EnumC4319u0.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11505a[EnumC4319u0.EXPERIENCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public RobloxApplication() {
        C6609x c6609xM28003m = C6609x.m28003m();
        c6609xM28003m.m28024x();
        c6609xM28003m.m28004A();
        c6609xM28003m.m28015o();
    }

    /* JADX INFO: renamed from: f */
    public static Context m15178f() {
        return f11501c;
    }

    /* JADX INFO: renamed from: g */
    public static void m15179g(String str, EnumC4319u0 enumC4319u0, int i10) {
        String str2;
        int i11 = C2928a.f11505a[enumC4319u0.ordinal()];
        String str3 = "unknown";
        if (i11 != 1) {
            str2 = i11 != 2 ? "unknown" : "experience";
        } else {
            str2 = Payload.TYPE_APP;
        }
        if (i10 == 5) {
            str3 = "TRIM_MEMORY_RUNNING_MODERATE";
        } else if (i10 == 10) {
            str3 = "TRIM_MEMORY_RUNNING_LOW";
        } else if (i10 == 15) {
            str3 = "TRIM_MEMORY_RUNNING_CRITICAL";
        } else if (i10 == 20) {
            str3 = "TRIM_MEMORY_UI_HIDDEN";
        } else if (i10 == 40) {
            str3 = "TRIM_MEMORY_BACKGROUND";
        } else if (i10 == 60) {
            str3 = "TRIM_MEMORY_MODERATE";
        } else if (i10 == 80) {
            str3 = "TRIM_MEMORY_COMPLETE";
        }
        C9721q.m38951k(str, "Mode: " + str2 + ", TrimLevel: " + str3);
    }

    @Override // p265l6.C7447d0.a
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC7468s mo15180a(@NonNull Context context) {
        return C10281a.f38864a.m41189a(context);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        this.f11504b = SystemClock.elapsedRealtime();
        super.attachBaseContext(context);
        if (C6607w0.m27966i(context) && !C6607w0.m27965h(context)) {
            C6607w0.m27960A(context);
        }
        C0194j.m644a(this);
    }

    @Override // androidx.work.C0837a.c
    @NonNull
    /* JADX INFO: renamed from: b */
    public C0837a mo5028b() {
        return new C0837a.a().m5027w(4).m5026v(new InterfaceC12772a() { // from class: bh.w0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C9721q.m38946f("rbx.application", "WorkManager failed to initialize", (Throwable) obj);
            }
        }).m5005a();
    }

    /* JADX INFO: renamed from: d */
    public final void m15181d() {
        if (C1336h.m7066a().mo7099E3()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Iterator<String> it = C0194j.m646c(this).iterator();
            int i10 = 0;
            while (it.hasNext()) {
                LoggingProtocol.m16514g(it.next() + "_installed");
                i10++;
                if (i10 >= 10) {
                    break;
                }
            }
            LoggingProtocol.m16515h("ondemand_module_check", SystemClock.elapsedRealtime() - jElapsedRealtime);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m15182e() {
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build());
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().detectAll().penaltyLog().build());
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C13274b.m50707f().m50721q(configuration.getLocales().get(0));
    }

    @Override // android.app.Application
    public void onCreate() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        super.onCreate();
        f11501c = getApplicationContext();
        if (C12588b.m48187a()) {
            m15182e();
        }
        C1334f.f5715a.m7060p(C1250b1.m6759U(this));
        C10753m.m42300g();
        C4248j.m20889a(f11501c);
        C4276z.m21016w(f11501c);
        C6609x c6609xM28003m = C6609x.m28003m();
        c6609xM28003m.m28008E();
        c6609xM28003m.m28005B();
        C6886c.m28936c(f11501c);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        C6590r2.m27950c(f11501c);
        C1305s.m6879b(f11501c);
        C1302r.m6876c();
        C6886c.m28941h(f11501c);
        registerActivityLifecycleCallbacks(new JNIActivityLifecycleCallbacks());
        if (C1336h.m7066a().mo7259b3()) {
            registerActivityLifecycleCallbacks(PlatformSystemDialogHandler.INSTANCE);
        }
        if (C1336h.m7066a().mo7285e5()) {
            C0695h0.m3648m().mo3649a().mo3678a(C12859m.f47134a);
        } else {
            C0695h0.m3648m().mo3649a().mo3678a(C12849c.f47115a);
        }
        if (C1336h.m7066a().mo7215V1()) {
            C3868e.m19771x(this);
            C3868e.m19773z(C1250b1.m6788g());
            C9721q.m38948h("rbx.application", "NativeCookieStorage context injected, migrationSourceUrl=" + C1250b1.m6788g());
        }
        if (C1336h.m7066a().mo7313i4()) {
            LoggingProtocol.m16518k("work_manager_initialization_deferred");
        } else {
            AbstractC13121p0.m50135i(this, mo5028b());
        }
        if (C1336h.m7066a().mo7174P1()) {
            if (C1336h.m7066a().mo7390t4()) {
                C6588r0.m27944a(this);
            }
            C3054a.m16081I("main");
            JNIAAssetManagerSetup.m15162a(f11501c);
            LocalStorageManager.m15163a(f11501c);
            if (C1336h.m7066a().mo7112G2()) {
                LoggingProtocol.m16519l("application_attachbasecontext", Long.valueOf(this.f11504b));
            }
            LoggingProtocol.m16519l("application_constructor", Long.valueOf(this.f11503a));
            LoggingProtocol.m16519l("application_oncreate", Long.valueOf(jElapsedRealtime));
            C6607w0.m27967k();
            if (!C9727w.m38985a(this).equals("foreground")) {
                C9721q.m38948h("rbx.application", "Background process detected");
                C12880a.m49323i();
            }
            C0695h0.m3648m().mo3649a().mo3678a(new JNIAppLifecycleNativeAdapter());
            C9721q.m38948h("rbx.application", "GameActivity = ON. Return after loading native libs!");
            return;
        }
        C3054a.m16103v(f11501c);
        boolean zEquals = C9727w.m38985a(this).equals("foreground");
        NativeGLJavaInterface.setDeviceStaticParams(C4308p.m21196e());
        if (C1336h.m7066a().mo7390t4()) {
            C6588r0.m27944a(this);
        }
        C3054a.m16081I("main");
        JNIAAssetManagerSetup.m15162a(f11501c);
        LocalStorageManager.m15163a(f11501c);
        f11502d = Locale.getDefault();
        if (C1336h.m7066a().mo7112G2()) {
            LoggingProtocol.m16519l("application_attachbasecontext", Long.valueOf(this.f11504b));
        }
        LoggingProtocol.m16519l("application_constructor", Long.valueOf(this.f11503a));
        LoggingProtocol.m16519l("flag_prefetch_begin", Long.valueOf(jElapsedRealtime2));
        LoggingProtocol.m16519l("application_oncreate", Long.valueOf(jElapsedRealtime));
        C6607w0.m27967k();
        if (!zEquals) {
            C9721q.m38948h("rbx.application", "Background process detected");
            C12880a.m49323i();
        }
        JNIBaseUrlProtocol.init(getApplicationContext());
        JNIWebLoginProtocol.init(getApplicationContext());
        C0695h0.m3648m().mo3649a().mo3678a(new JNIAppLifecycleNativeAdapter());
        m15181d();
    }
}
