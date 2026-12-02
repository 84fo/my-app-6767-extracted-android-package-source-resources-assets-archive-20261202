package com.roblox.client;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.DialogInterfaceC0220a;
import androidx.appcompat.widget.Toolbar;
import bh.C1250b1;
import bh.C1267f2;
import bh.C1282k0;
import bh.C1303r0;
import bh.C1312u0;
import bh.C1326z;
import bi.C1336h;
import cm.EnumC1675a;
import com.roblox.client.analytics.TelemetryFlushWorker;
import com.roblox.client.components.RobloxToolbar;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.C3054a;
import com.roblox.engine.jni.NativeReportingInterface;
import com.roblox.engine.jni.memstorage.MemStorage;
import dj.C3856b;
import dj.C3859e;
import dj.C3861g;
import kh.C7169a;
import lk.C7600e;
import p089e.C4000x;
import p104eh.C4250k;
import p104eh.C4258o;
import p200ik.C6560k0;
import p340ok.C9701a0;
import p340ok.C9721q;
import p340ok.C9724t;
import p340ok.C9728x;
import p422rj.C10758r;
import p479ui.C11704c;
import p532wh.C12588b;
import p594yi.C13274b;
import p594yi.C13280h;

/* JADX INFO: renamed from: com.roblox.client.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractActivityC2931a extends AbstractActivityC2942b implements C7600e.b {

    /* JADX INFO: renamed from: R */
    public static int f11511R;

    /* JADX INFO: renamed from: I */
    public DialogInterfaceC0220a f11512I;

    /* JADX INFO: renamed from: J */
    public DialogInterfaceC0220a f11513J;

    /* JADX INFO: renamed from: K */
    public DialogInterfaceC0220a f11514K;

    /* JADX INFO: renamed from: L */
    public ProgressDialog f11515L;

    /* JADX INFO: renamed from: M */
    public boolean f11516M = false;

    /* JADX INFO: renamed from: N */
    public C11704c f11517N = mo15095Q1();

    /* JADX INFO: renamed from: O */
    public C7169a f11518O = new C7169a();

    /* JADX INFO: renamed from: P */
    public Toolbar f11519P;

    /* JADX INFO: renamed from: Q */
    public C7600e f11520Q;

    /* JADX INFO: renamed from: com.roblox.client.a$a */
    public class a implements C13280h.d {
        public a() {
        }

        @Override // p594yi.C13280h.d
        /* JADX INFO: renamed from: a */
        public void mo15207a(boolean z10) {
            if (!z10) {
                C9721q.m38948h("rbx.locale", "Retrieved locale same as current locale");
            } else {
                C9721q.m38948h("rbx.locale", "(OnAppResume) Recreating activity due to Locale change.");
                AbstractActivityC2931a.this.recreate();
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.a$b */
    public class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            AbstractActivityC2931a.this.f11512I = null;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.a$c */
    public class c implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2955d.e f11523a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Activity f11524b;

        public c(C2955d.e eVar, Activity activity, g gVar) {
            this.f11523a = eVar;
            this.f11524b = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C9701a0.m38896d(this.f11524b);
            AbstractActivityC2931a.this.m15205g2(true, null);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.a$d */
    public class d implements DialogInterface.OnClickListener {
        public d(g gVar) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.a$e */
    public class e implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2955d.e f11527a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Activity f11528b;

        public e(C2955d.e eVar, Activity activity, g gVar) {
            this.f11527a = eVar;
            this.f11528b = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C9701a0.m38896d(this.f11528b);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.a$f */
    public static /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11530a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f11530a = iArr;
            try {
                iArr[EnumC1675a.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11530a[EnumC1675a.CLASSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11530a[EnumC1675a.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.a$g */
    public interface g {
    }

    /* JADX INFO: renamed from: N1 */
    public boolean m15188N1() {
        boolean zM6850j = C1267f2.m6850j(this);
        boolean z10 = !zM6850j;
        if (!zM6850j) {
            m15203e2();
        }
        return z10;
    }

    /* JADX INFO: renamed from: O1 */
    public void m15189O1() {
        m15193U1();
        if (this.f11513J == null) {
            this.f11513J = new DialogInterfaceC0220a.a(this).m799p(C1303r0.f5427V).m790g(C1303r0.f5419R).m787d(false).m784a();
        }
        if (this.f11513J.isShowing()) {
            return;
        }
        this.f11513J.show();
    }

    /* JADX INFO: renamed from: P1 */
    public boolean mo15093P1() {
        return false;
    }

    /* JADX INFO: renamed from: Q1 */
    public C11704c mo15095Q1() {
        return new C11704c();
    }

    /* JADX INFO: renamed from: R1 */
    public boolean m15190R1() {
        return C1250b1.m6759U(this).getBoolean("ROBLOXCrash", false);
    }

    /* JADX INFO: renamed from: S1 */
    public final void m15191S1(DialogInterfaceC0220a dialogInterfaceC0220a) {
        if (dialogInterfaceC0220a == null || !dialogInterfaceC0220a.isShowing()) {
            return;
        }
        dialogInterfaceC0220a.dismiss();
    }

    /* JADX INFO: renamed from: T1 */
    public void m15192T1() {
        ProgressDialog progressDialog = this.f11515L;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f11515L.dismiss();
        this.f11515L = null;
    }

    /* JADX INFO: renamed from: U1 */
    public final void m15193U1() {
        m15191S1(this.f11512I);
        this.f11512I = null;
    }

    /* JADX INFO: renamed from: V1 */
    public final String m15194V1() {
        return getString(C1303r0.f5382E);
    }

    /* JADX INFO: renamed from: W1 */
    public C11704c m15195W1() {
        return this.f11517N;
    }

    /* JADX INFO: renamed from: X1 */
    public void m15196X1(C3856b.d dVar) {
        C9721q.m38948h("RobloxActivity", "navigateToPostLogoutUI: logoutType = " + dVar + ", foreground = " + m15327J1());
        C9721q.m38948h("RobloxActivity", "navigateToPostLogoutUI: [New Startup] Launch Main activity...");
        startActivity(C1326z.m6945h().m6953i(this));
        if (dVar != C3856b.d.LOGOUT_BY_USER_IN_LUA) {
            C9721q.m38948h("RobloxActivity", "navigateToPostLogoutUI: notify Lua about this 401 logout condition");
            MemStorage.fire("NativeShellEvent", "NETWORK_ERROR_401");
        }
    }

    /* JADX INFO: renamed from: Y1 */
    public final void m15197Y1() {
        super.setContentView(this.f11517N.m45361i(LayoutInflater.from(this), this));
    }

    /* JADX INFO: renamed from: Z1 */
    public final void m15198Z1(int i10) {
        m15197Y1();
        LayoutInflater.from(this).inflate(i10, this.f11517N.m45359g());
    }

    /* JADX INFO: renamed from: a2 */
    public final void m15199a2(View view, ViewGroup.LayoutParams layoutParams) {
        m15197Y1();
        this.f11517N.m45359g().addView(view, layoutParams);
    }

    /* JADX INFO: renamed from: b2 */
    public final void m15200b2(EnumC1675a enumC1675a) {
        boolean z10 = enumC1675a != EnumC1675a.LIGHT;
        int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility();
        getWindow().getDecorView().setSystemUiVisibility(z10 ? systemUiVisibility & (-8193) : systemUiVisibility | 8192);
        if (C1250b1.m6797k0()) {
            getWindow().setStatusBarColor(f.f11530a[enumC1675a.ordinal()] != 1 ? getResources().getColor(C1282k0.f5188g) : getResources().getColor(C1282k0.f5194m));
        }
        getWindow().setNavigationBarColor(getResources().getColor(C1282k0.f5186e));
    }

    /* JADX INFO: renamed from: c2 */
    public void m15201c2() {
        View decorView = getWindow().getDecorView();
        if (C1336h.m7066a().mo7109G()) {
            C4000x.m20249a(this);
        } else {
            decorView.setSystemUiVisibility(1280);
        }
        this.f11586E.m45352g(decorView);
    }

    /* JADX INFO: renamed from: d2 */
    public void m15202d2(Context context) {
        String string = getString(C1303r0.f5482p);
        String string2 = getString(C1303r0.f5485q);
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setTitle(string);
        progressDialog.setMessage(string2);
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(false);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setOnCancelListener(null);
        this.f11515L = progressDialog;
        progressDialog.show();
    }

    /* JADX INFO: renamed from: e2 */
    public final void m15203e2() {
        DialogInterfaceC0220a dialogInterfaceC0220a = this.f11512I;
        if (dialogInterfaceC0220a == null) {
            DialogInterfaceC0220a dialogInterfaceC0220aM6844d = C1267f2.m6844d(this, getResources().getString(C1303r0.f5421S));
            this.f11512I = dialogInterfaceC0220aM6844d;
            dialogInterfaceC0220aM6844d.setOnDismissListener(new b());
        } else if (dialogInterfaceC0220a.isShowing()) {
            C9721q.m38942b("RobloxActivity", "A network-disconnected alert already exists. Do nothing.");
        } else {
            this.f11512I.show();
        }
    }

    /* JADX INFO: renamed from: f2 */
    public void m15204f2(boolean z10) {
        m15205g2(z10, null);
    }

    /* JADX INFO: renamed from: g0 */
    public void mo6937g0(EnumC1675a enumC1675a) {
        int color;
        C9721q.m38942b("rbx.theme", getClass().getSimpleName() + ".onThemeChanged() " + enumC1675a);
        Toolbar toolbar = this.f11519P;
        if (toolbar instanceof RobloxToolbar) {
            ((RobloxToolbar) toolbar).mo6937g0(enumC1675a);
        }
        if (this.f11517N != null) {
            int i10 = f.f11530a[enumC1675a.ordinal()];
            if (i10 != 1) {
                color = i10 != 2 ? getResources().getColor(C1282k0.f5188g) : getResources().getColor(C1282k0.f5182a);
            } else {
                color = getResources().getColor(C1282k0.f5194m);
            }
            this.f11517N.m45364l(color);
        }
        m15200b2(enumC1675a);
    }

    /* JADX INFO: renamed from: g2 */
    public void m15205g2(boolean z10, g gVar) {
        if (C1250b1.m6809q0()) {
            C9728x.m38988a(this, C1303r0.f5431X);
            if (z10) {
                finish();
                return;
            }
            return;
        }
        m15191S1(this.f11512I);
        m15191S1(this.f11514K);
        getPackageName();
        C2955d.e eVarM15439d = C2955d.m15436e().m15439d();
        String string = C9724t.m38980k() ? getString(C1303r0.f5470l) : getString(C1303r0.f5476n, m15194V1());
        if (z10) {
            m15191S1(this.f11513J);
            if (C7169a.m29938a(getIntent())) {
                this.f11518O.m29939b(this, true, eVarM15439d);
                return;
            }
            this.f11514K = new DialogInterfaceC0220a.a(this).m799p(C1303r0.f5473m).m791h(string).m796m(C1303r0.f5464j, new c(eVarM15439d, this, gVar)).m784a();
        } else {
            this.f11514K = new DialogInterfaceC0220a.a(this).m799p(C1303r0.f5473m).m791h(string).m796m(C1303r0.f5464j, new e(eVarM15439d, this, gVar)).m792i(C1303r0.f5461i, new d(gVar)).m784a();
        }
        this.f11514K.setCancelable(false);
        this.f11514K.show();
    }

    /* JADX INFO: renamed from: h2 */
    public final void m15206h2() {
        C9721q.m38948h("rbx.locale", "using new api on app resume. mIsAppResumedFromColdStart: " + this.f11516M);
        new C13280h().m50749c(this, new a());
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        C9721q.m38942b("RobloxActivity", "onActivityResult: requestCode = " + i10);
        if (i10 != 20103) {
            super.onActivityResult(i10, i11, intent);
            return;
        }
        if (i11 != -1) {
            C9721q.m38948h("RobloxActivity", "Sharing dialog dismissed.");
            C3861g.m19667b().m19717q("Android-AppMain-GameShare-ChooserDismissed");
            return;
        }
        String packageName = intent.getComponent().getPackageName();
        C9721q.m38948h("RobloxActivity", "Sharing with=" + packageName + ".");
        startActivity(intent);
        C1312u0.m6912y(packageName);
        C3861g.m19667b().m19717q("Android-AppMain-GameShare-AppSelected");
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (C6560k0.m27894B()) {
            C9721q.m38948h("RobloxActivity", "onCreate: App was previously destroyed due to process death");
            super.onCreate(bundle);
            finish();
            return;
        }
        if (C1336h.m7066a().mo7174P1()) {
            C9721q.m38948h("RobloxActivity", "GameActivity = ON. Return!");
            super.onCreate(bundle);
            return;
        }
        C3856b.m19640f().m19649k(this);
        boolean z10 = this instanceof ActivitySplash;
        boolean zM16094m = C3054a.m16094m();
        if (!zM16094m && !z10) {
            C9721q.m38948h("RobloxActivity", "onCreate ... settingsLoaded = false. Load from preferences!!!");
            C3054a.m16100s(this);
        }
        C13274b.m50707f().m50725u(this);
        C3859e.m19659c().m19661d(this);
        super.onCreate(bundle);
        C9721q.m38942b("RobloxActivity", "activity onCreate, name = " + getClass().getSimpleName());
        mo15322E1();
        m15201c2();
        if (!zM16094m && !mo15093P1()) {
            C9721q.m38948h("RobloxActivity", "onCreate: no AppSettings in activity:" + getClass().getSimpleName() + ". Finish self!");
            finish();
        }
        this.f11516M = true;
        C7600e c7600e = new C7600e(this);
        this.f11520Q = c7600e;
        c7600e.m31488b(this);
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onDestroy() {
        if (C6560k0.m27894B()) {
            C9721q.m38948h("RobloxActivity", "onCreate: App was previously destroyed due to process death");
            super.onDestroy();
        } else {
            super.onDestroy();
            m15193U1();
            m15191S1(this.f11513J);
        }
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, android.app.Activity
    public void onResume() {
        super.onResume();
        C10758r.m42311k().m42330s(this);
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStart() {
        super.onStart();
        if (C12588b.m48187a() && C1250b1.m6823x0()) {
            C9721q.m38951k("RobloxActivity", "Alert: needs restart");
            m15189O1();
        }
        int i10 = f11511R;
        f11511R = i10 + 1;
        if (i10 == 0) {
            C3856b.m19640f().m19653q(true);
            C1250b1.m6759U(this).edit().putBoolean("ROBLOXCrash", true).apply();
            if (!this.f11516M) {
                m15206h2();
            }
        }
        C3861g.m19667b().m19709i0();
        this.f11516M = false;
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStop() {
        int i10 = f11511R - 1;
        f11511R = i10;
        if (i10 == 0) {
            C3856b.m19640f().m19653q(false);
            NativeReportingInterface.stopPushNotificationSession();
            C1250b1.m6759U(this).edit().remove("ROBLOXCrash").apply();
            C9721q.m38948h("RobloxActivity", "The Shell is in background.");
            C4250k.m20893q().m20909s();
            C4250k.m20893q().m20908r();
            C4258o.m20923j(false);
            if (C1336h.m7066a().mo7090D1()) {
                boolean zMo7195S2 = C1336h.m7066a().mo7195S2();
                boolean zMo7287f = C1336h.m7066a().mo7287f();
                if (zMo7195S2 || zMo7287f) {
                    TelemetryFlushWorker.m15210d(this);
                }
            }
        }
        super.onStop();
    }

    @Override // p204j.ActivityC6690b, p089e.ActivityC3984p, android.app.Activity
    public void setContentView(int i10) {
        m15198Z1(i10);
    }

    @Override // p204j.ActivityC6690b, p089e.ActivityC3984p, android.app.Activity
    public void setContentView(View view) {
        m15199a2(view, null);
    }

    @Override // p204j.ActivityC6690b, p089e.ActivityC3984p, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m15199a2(view, layoutParams);
    }
}
