package com.roblox.client.startup;

import am.C0209d;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.Toast;
import bh.C1250b1;
import bh.C1291n0;
import bh.C1294o0;
import bh.C1303r0;
import bh.C1312u0;
import bh.C1326z;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.components.LoadingBar;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.pushnotification.actions.C3003a;
import com.roblox.engine.jni.NativeReportingInterface;
import com.roblox.protocols.systemdialog.PlatformSystemDialogHandler;
import com.roblox.universalapp.logging.LoggingProtocol;
import dj.C3856b;
import dj.C3861g;
import java.util.List;
import java.util.concurrent.Executors;
import p078di.C3854m;
import p200ik.C6560k0;
import p200ik.C6594s2;
import p200ik.InterfaceC6572n0;
import p340ok.C9721q;
import p340ok.C9727w;
import p340ok.C9728x;
import p422rj.C10758r;
import p422rj.C10761u;
import p422rj.C10763w;
import p422rj.C10764x;
import p459ti.C11388a;
import p479ui.C11704c;
import p479ui.C11705d;
import p505vj.AbstractC12118h;
import p532wh.C12588b;
import p567xm.C12880a;

/* JADX INFO: loaded from: classes2.dex */
public class ActivitySplash extends AbstractActivityC2931a implements InterfaceC6572n0, C3056c.b {

    /* JADX INFO: renamed from: e0 */
    public static boolean f12210e0 = true;

    /* JADX INFO: renamed from: f0 */
    public static boolean f12211f0 = false;

    /* JADX INFO: renamed from: S */
    public LoadingBar f12212S;

    /* JADX INFO: renamed from: T */
    public Runnable f12213T;

    /* JADX INFO: renamed from: U */
    public long f12214U;

    /* JADX INFO: renamed from: X */
    public Intent f12217X;

    /* JADX INFO: renamed from: Y */
    public boolean f12218Y;

    /* JADX INFO: renamed from: Z */
    public boolean f12219Z;

    /* JADX INFO: renamed from: a0 */
    public StartedForEnum f12220a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f12221b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f12222c0;

    /* JADX INFO: renamed from: V */
    public Handler f12215V = new Handler();

    /* JADX INFO: renamed from: W */
    public boolean f12216W = false;

    /* JADX INFO: renamed from: d0 */
    public C0209d f12223d0 = null;

    /* JADX INFO: renamed from: com.roblox.client.startup.ActivitySplash$a */
    public class RunnableC3039a implements Runnable {
        public RunnableC3039a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivitySplash.this.f12213T = null;
            ActivitySplash.this.f12212S.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: A2 */
    private void m15901A2(int i10) {
        LoggingProtocol.m16514g("retry_during_splash");
        C3056c.m16134y2(this, i10);
    }

    /* JADX INFO: renamed from: B2 */
    private void m15902B2() {
        C9721q.m38948h("rbx.splash", "startup:");
        m15903C2(true);
        C6560k0.m27911s(this).m27926O();
    }

    /* JADX INFO: renamed from: C2 */
    private void m15903C2(boolean z10) {
        if (C1250b1.m6809q0()) {
            C9721q.m38942b("rbx.splash", "updateLoadingView is disabled to disable loading screen for full VR experience.");
            return;
        }
        LoadingBar loadingBar = this.f12212S;
        if (loadingBar == null) {
            return;
        }
        if (!z10) {
            m15913p2();
            this.f12212S.setVisibility(8);
            return;
        }
        if (!f12210e0) {
            loadingBar.setVisibility(0);
            return;
        }
        f12210e0 = false;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f12214U;
        if (jElapsedRealtime >= 5000) {
            this.f12212S.setVisibility(0);
            return;
        }
        this.f12215V = new Handler();
        RunnableC3039a runnableC3039a = new RunnableC3039a();
        this.f12213T = runnableC3039a;
        this.f12215V.postDelayed(runnableC3039a, 5000 - jElapsedRealtime);
    }

    /* JADX INFO: renamed from: o2 */
    public static Intent m15910o2(Context context, StartedForEnum startedForEnum) {
        Intent intent = new Intent(context, (Class<?>) ActivitySplash.class);
        C9721q.m38948h("rbx.splash", "buildIntent for: " + startedForEnum);
        intent.putExtra("STARTED_FOR_INTENT_KEY", startedForEnum);
        return intent;
    }

    /* JADX INFO: renamed from: q2 */
    private void m15911q2() {
        C3056c.m16132v2(this);
    }

    /* JADX INFO: renamed from: r2 */
    public static boolean m15912r2() {
        return f12211f0;
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: F */
    public void mo15079F() {
        C3861g.m19667b().m19708i(this.f12216W);
        m15921z2();
        if (m15327J1()) {
            if (C1336h.m7066a().mo7365q0() && this.f12223d0 != null) {
                Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: ik.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25287a.m15917v2();
                    }
                });
                return;
            }
            C9721q.m38948h("rbx.splash", "updateViewAppSettingsLoaded: (NEW_STARTUP) launch the Main activity now...");
            this.f12222c0 = true;
            C6560k0.m27911s(this).m27930S(this);
            m15918w2(this.f12221b0);
            finish();
        }
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: I */
    public void mo15083I() {
        if (C1250b1.m6809q0()) {
            C9728x.m38988a(this, C1303r0.f5421S);
            finish();
        } else {
            m15903C2(false);
            if (m15327J1()) {
                m15901A2(C1303r0.f5421S);
            }
        }
    }

    @Override // com.roblox.client.startup.C3056c.b
    /* JADX INFO: renamed from: M */
    public void mo15088M() {
        m15911q2();
        m15902B2();
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: N */
    public void mo15090N() {
    }

    @Override // com.roblox.client.AbstractActivityC2931a
    /* JADX INFO: renamed from: P1 */
    public boolean mo15093P1() {
        return true;
    }

    @Override // com.roblox.client.AbstractActivityC2931a
    /* JADX INFO: renamed from: Q1 */
    public C11704c mo15095Q1() {
        return new C11705d();
    }

    @Override // com.roblox.client.startup.C3056c.b
    /* JADX INFO: renamed from: i */
    public void mo15118i() {
        m15911q2();
        m15902B2();
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: i0 */
    public void mo15119i0() {
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: k0 */
    public void mo15123k0() {
        if (m15327J1()) {
            if (!C1336h.m7066a().mo7365q0() || this.f12223d0 == null) {
                m15918w2(false);
            } else {
                Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: ik.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25275a.m15915t2();
                    }
                });
            }
        }
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        StartedForEnum startedForEnumM15920y2 = m15920y2(getIntent());
        if (C1336h.m7066a().mo7174P1()) {
            C9721q.m38948h("rbx.splash", "GameActivity = ON. Start new GameActivity...");
            super.onCreate(bundle);
            Intent intentM15953i2 = MainGameActivity.m15953i2(this, startedForEnumM15920y2);
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                intentM15953i2.putExtras(extras);
            }
            startActivity(intentM15953i2);
            finish();
            return;
        }
        if (m15912r2()) {
            C9721q.m38948h("rbx.splash", "Process reuse detected.");
            LoggingProtocol.m16514g("process_reuse");
        }
        LoggingProtocol.m16514g("splash_activity_oncreate");
        super.onCreate(bundle);
        if (C1336h.m7066a().mo7365q0()) {
            C9721q.m38948h("rbx.splash", "Attach platform emergency observer.");
            if (this.f12223d0 == null) {
                this.f12223d0 = new C0209d();
            }
            PlatformSystemDialogHandler platformSystemDialogHandler = PlatformSystemDialogHandler.INSTANCE;
            platformSystemDialogHandler.attachObserver(this.f12223d0);
            platformSystemDialogHandler.setActivity(this);
        }
        C12880a.m49322c(this);
        C12880a.m49324j().m49325a(C12880a.a.SPLASH, bundle);
        this.f12214U = SystemClock.elapsedRealtime();
        this.f12217X = getIntent();
        this.f12220a0 = startedForEnumM15920y2;
        NativeReportingInterface.initAppShellReporter();
        C9721q.m38942b("rbx.splash", "Started for: " + this.f12220a0);
        StartedForEnum startedForEnum = this.f12220a0;
        this.f12218Y = startedForEnum == StartedForEnum.SHELL_PROCESS_RESTART_FOR_RESULT || startedForEnum == StartedForEnum.AFTER_LOGIN_FOR_RESULT;
        this.f12219Z = startedForEnum == StartedForEnum.AFTER_SIGN_UP;
        this.f12221b0 = startedForEnum == StartedForEnum.PROTOCOL_LAUNCH;
        C9721q.m38948h("rbx.splash", "onCreate: startedForResult=" + this.f12218Y + ", appRestarted=" + (startedForEnum == StartedForEnum.APP_RESTART));
        if (C6594s2.m27952b()) {
            getWindow().setBackgroundDrawable(new ColorDrawable(-16777216));
        } else {
            setContentView(C1294o0.f5331e);
            this.f12212S = (LoadingBar) findViewById(C1291n0.f5261W);
        }
        if (C12588b.m48187a()) {
            String strM6731G = C1250b1.m6731G();
            if (!TextUtils.isEmpty(strM6731G)) {
                Toast.makeText(this, "Using " + strM6731G, 1).show();
            }
        }
        C11388a.m44499h();
        this.f12216W = m15190R1();
        if (bundle == null) {
            C3856b.m19640f().m19644c(this);
        }
        if (C12588b.m48187a() && C1250b1.m6823x0()) {
            C9721q.m38951k("rbx.splash", "Alert: needs restart");
            m15189O1();
        } else {
            C6560k0.m27911s(this).m27924M(this.f12220a0);
            C6560k0.m27911s(this).m27925N(this);
        }
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f12223d0 != null) {
            C9721q.m38948h("rbx.splash", "Detach platform emergency observer.");
            PlatformSystemDialogHandler.INSTANCE.detachObserver(this.f12223d0);
            this.f12223d0 = null;
        }
        C9721q.m38948h("rbx.splash", "onDestroy: unset the activity from InitHelper.");
        C6560k0.m27911s(this).m27930S(this);
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p089e.ActivityC3984p, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C9721q.m38948h("rbx.splash", "onNewIntent: intent=" + intent);
        this.f12217X = intent;
        this.f12220a0 = m15920y2(intent);
        m15919x2();
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, android.app.Activity
    public void onPause() {
        super.onPause();
        LoggingProtocol.m16514g("splash_activity_onpause");
        if (C1336h.m7066a().mo7183Q3()) {
            if (isFinishing()) {
                C9721q.m38942b("rbx.splash", "ActivitySplash is paused due to finish()");
            } else {
                C9721q.m38951k("rbx.splash", "ActivitySplash is paused due to the app being put into the background.");
                LoggingProtocol.m16514g("startup_interrupted");
            }
        }
        C9721q.m38942b("rbx.splash", "onPause: isFinishing = " + isFinishing());
        m15913p2();
        if (this.f12222c0) {
            return;
        }
        C12880a.m49324j().m49326b(C12880a.a.SPLASH);
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, android.app.Activity
    public void onResume() {
        super.onResume();
        C9721q.m38942b("rbx.splash", "onResume:");
        m15911q2();
        m15902B2();
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStart() {
        super.onStart();
        f12211f0 = true;
        C12880a.m49324j().m49331h();
        C1312u0.m6909v("splash");
    }

    /* JADX INFO: renamed from: p2 */
    public final void m15913p2() {
        Runnable runnable = this.f12213T;
        if (runnable != null) {
            this.f12215V.removeCallbacks(runnable);
            this.f12213T = null;
        }
    }

    /* JADX INFO: renamed from: s2 */
    public final /* synthetic */ void m15914s2() {
        C9721q.m38948h("rbx.splash", "navigateToMainScreen: launch the Main activity now...");
        m15918w2(false);
    }

    /* JADX INFO: renamed from: t2 */
    public final /* synthetic */ void m15915t2() {
        C9721q.m38948h("rbx.splash", "navigateToMainScreen: check for platform emergency...");
        this.f12223d0.m694g(new Runnable() { // from class: ik.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f25284a.m15914s2();
            }
        });
    }

    /* JADX INFO: renamed from: u2 */
    public final /* synthetic */ void m15916u2() {
        C9721q.m38948h("rbx.splash", "updateViewAppSettingsLoaded: (NEW_STARTUP) launch the Main activity now...");
        this.f12222c0 = true;
        C6560k0.m27911s(this).m27930S(this);
        m15918w2(this.f12221b0);
        finish();
    }

    /* JADX INFO: renamed from: v2 */
    public final /* synthetic */ void m15917v2() {
        C9721q.m38948h("rbx.splash", "updateViewAppSettingsLoaded: (NEW_STARTUP) check for platform emergency...");
        this.f12223d0.m694g(new Runnable() { // from class: ik.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f25289a.m15916u2();
            }
        });
    }

    /* JADX INFO: renamed from: w2 */
    public final void m15918w2(boolean z10) {
        m15919x2();
        if (isFinishing()) {
            C9721q.m38948h("rbx.splash", "isFinishing");
            return;
        }
        C9721q.m38948h("rbx.splash", "launchMainActivity");
        Intent intentM6953i = C1326z.m6945h().m6953i(this);
        if (z10) {
            C1312u0.m6889b(this, "protocolLaunch");
        }
        if (this.f12219Z) {
            intentM6953i.putExtra("loginAfterSignup", true);
        }
        if (this.f12217X.getExtras() != null) {
            intentM6953i.putExtras(this.f12217X.getExtras());
        }
        if (C1336h.m7066a().mo7252a4()) {
            LoggingProtocol.m16514g("main_activity_launch_begin");
        }
        C12880a.m49324j().m49328e();
        startActivity(intentM6953i);
        overridePendingTransition(0, 0);
        finish();
    }

    /* JADX INFO: renamed from: x2 */
    public final void m15919x2() {
        if (this.f12220a0 != StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION) {
            return;
        }
        Bundle extras = this.f12217X.getExtras();
        if (extras != null) {
            C10758r.m42311k().m42318G(extras);
        }
        String string = extras.getString("EXTRA_NOTIFICATION_TYPE", BuildConfig.FLAVOR);
        String string2 = extras.getString("EXTRA_NOTIFICATION_VERSION", BuildConfig.FLAVOR);
        String string3 = extras.getString("EXTRA_NOTIFICATION_ID", BuildConfig.FLAVOR);
        List<NameValuePair> listM42355a = C10763w.m42355a(this.f12217X);
        if (string2.isEmpty()) {
            if (string == "ChatNewMessage") {
                C10761u.m42345c().m42353i(extras.getString("EXTRA_CATEGORY", BuildConfig.FLAVOR));
            } else {
                C10761u.m42345c().m42348d(string).clear();
                AbstractC12118h.m46719g(this.f12217X, this);
            }
        }
        C1312u0.m6905r("clicked", new C10764x().m42357a(this, "GcmPlatform"), string, string3, C9727w.m38985a(this), true, string2, "startup", listM42355a);
        C3003a.m15772a(this, this.f12217X, true);
    }

    /* JADX INFO: renamed from: y2 */
    public final StartedForEnum m15920y2(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.setClassLoader(StartedForEnum.class.getClassLoader());
            try {
                StartedForEnum startedForEnum = Build.VERSION.SDK_INT >= 33 ? (StartedForEnum) intent.getSerializableExtra("STARTED_FOR_INTENT_KEY", StartedForEnum.class) : (StartedForEnum) intent.getSerializableExtra("STARTED_FOR_INTENT_KEY");
                if (startedForEnum != null) {
                    return startedForEnum;
                }
            } catch (RuntimeException e10) {
                C9721q.m38948h("rbx.splash", "readStartedForEnum: Exception caught: " + e10);
            }
        }
        return StartedForEnum.SYSTEM;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m15921z2() {
        C3854m c3854mM19633b = C3854m.m19633b();
        c3854mM19633b.m19636d(C1336h.m7066a().mo7274d2());
        c3854mM19633b.m19635c(C1250b1.m6784e0());
    }
}
