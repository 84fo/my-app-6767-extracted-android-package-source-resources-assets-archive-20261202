package com.roblox.client;

import ai.C0194j;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.DialogInterfaceC0220a;
import androidx.p637lifecycle.AbstractC0702l;
import bh.C1250b1;
import bh.C1303r0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.locale.NativeLocaleJavaInterface;
import com.roblox.engine.jni.reporter.SessionReporterJavaInterface;
import java.util.Locale;
import p105ei.EnumC4319u0;
import p200ik.C6560k0;
import p204j.ActivityC6690b;
import p294mi.C8068c;
import p311nk.C8770c;
import p340ok.C9721q;
import p340ok.C9727w;
import p479ui.C11702a;
import p594yi.C13274b;
import p594yi.C13278f;
import vi.C12108a;
import vi.C12109b;

/* JADX INFO: renamed from: com.roblox.client.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractActivityC2942b extends ActivityC6690b {

    /* JADX INFO: renamed from: G */
    public static int f11584G;

    /* JADX INFO: renamed from: H */
    public static int f11585H;

    /* JADX INFO: renamed from: E */
    public C11702a f11586E = new C11702a();

    /* JADX INFO: renamed from: F */
    public boolean f11587F;

    /* JADX INFO: renamed from: E1 */
    public void mo15322E1() {
        if (C1250b1.m6797k0()) {
            return;
        }
        if (C1250b1.m6805o0()) {
            setRequestedOrientation(13);
        } else {
            setRequestedOrientation(C1250b1.m6807p0() ? 7 : 6);
        }
    }

    /* JADX INFO: renamed from: F1 */
    public void m15323F1(String str, String str2) {
        m15326I1(str, str2, null);
    }

    /* JADX INFO: renamed from: G1 */
    public C11702a m15324G1() {
        return this.f11586E;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m15325H1(String str, DialogInterface.OnDismissListener onDismissListener) {
        if (isDestroyed()) {
            return;
        }
        DialogInterfaceC0220a.a aVar = new DialogInterfaceC0220a.a(this);
        aVar.m793j(C1303r0.f5497u, null);
        aVar.m791h(str);
        if (onDismissListener != null) {
            aVar.m794k(onDismissListener);
        }
        aVar.m784a().show();
    }

    /* JADX INFO: renamed from: I1 */
    public final void m15326I1(String str, String str2, DialogInterface.OnDismissListener onDismissListener) {
        if (isDestroyed()) {
            return;
        }
        DialogInterfaceC0220a.a aVar = new DialogInterfaceC0220a.a(this);
        aVar.m793j(C1303r0.f5497u, null);
        aVar.m800q(str2);
        aVar.m791h(str);
        if (onDismissListener != null) {
            aVar.m794k(onDismissListener);
        }
        aVar.m784a().show();
    }

    /* JADX INFO: renamed from: J1 */
    public boolean m15327J1() {
        return this.f11587F;
    }

    /* JADX INFO: renamed from: K1 */
    public void m15328K1(int i10, int i11) {
        Toast.makeText(this, i10, i11).show();
    }

    /* JADX INFO: renamed from: L1 */
    public void m15329L1(String str, int i10) {
        Toast.makeText(this, str, i10).show();
    }

    /* JADX INFO: renamed from: T */
    public void m15330T(int i10) {
        m15325H1(getString(i10), null);
    }

    /* JADX INFO: renamed from: V */
    public void m15331V(String str) {
        m15325H1(str, null);
    }

    @Override // p204j.ActivityC6690b, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        C13278f c13278fM50709d = C13274b.m50707f().m50709d(context);
        C13278f c13278fM50714j = C13274b.m50707f().m50714j();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append(" -> Locale: base = ");
        sb2.append(configuration.locale);
        sb2.append("; default = ");
        sb2.append(c13278fM50709d.m50744c());
        sb2.append("; user = ");
        sb2.append(c13278fM50714j != null ? c13278fM50714j.m50744c() : "null");
        C9721q.m38942b("rbx.locale", sb2.toString());
        Locale localeM50706b = C13274b.m50706b(c13278fM50714j != null ? c13278fM50714j.m50744c() : c13278fM50709d.m50744c());
        configuration.setLocale(localeM50706b);
        configuration.setLayoutDirection(localeM50706b);
        super.attachBaseContext(context.createConfigurationContext(configuration));
        C0194j.m645b(this);
    }

    @Override // android.app.Activity
    public boolean isDestroyed() {
        return AbstractC0702l.b.DESTROYED == mo3649a().getState();
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (C6560k0.m27894B()) {
            C9721q.m38948h("RobloxBaseActivity", "onCreate: App was previously destroyed due to process death");
            super.onCreate(bundle);
            finish();
        } else {
            if (C1336h.m7066a().mo7174P1()) {
                C9721q.m38948h("RobloxBaseActivity", "GameActivity = ON. Return!");
                super.onCreate(bundle);
                return;
            }
            C1250b1.m6756S0(this);
            C8068c.m32873e(this);
            super.onCreate(bundle);
            int i10 = f11584G;
            f11584G = i10 + 1;
            if (i10 == 0) {
                NativeLocaleJavaInterface.setImplementation(new C12108a());
                SessionReporterJavaInterface.setImplementation(new C12109b(this));
            }
            C8770c.m36077c().m36089m();
        }
    }

    @Override // p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onDestroy() {
        if (!C6560k0.m27894B()) {
            super.onDestroy();
            f11584G--;
            return;
        }
        C9721q.m38948h("RobloxBaseActivity", "onDestroy: App was previously destroyed due to process death");
        super.onDestroy();
        if (C1336h.m7066a().mo7263c()) {
            C8068c.m32869a();
        }
        C9727w.m38987c(this);
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onPause() {
        this.f11587F = false;
        C8068c.m32874f(getCacheDir(), C1250b1.f5124s.getString("webview_url", BuildConfig.FLAVOR));
        super.onPause();
    }

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f11587F = true;
        C8068c.m32875g();
    }

    @Override // p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("RESTART_AFTER_PROCESS_DEATH", true);
        super.onSaveInstanceState(bundle);
    }

    @Override // p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStart() {
        super.onStart();
        f11585H++;
    }

    @Override // p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStop() {
        C8068c.m32876h();
        super.onStop();
        f11585H--;
    }

    @Override // p089e.ActivityC3984p, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        C9721q.m38951k("RobloxBaseActivity", "onTrimMemory: in " + getClass().getSimpleName() + ", level = " + i10);
        super.onTrimMemory(i10);
        RobloxApplication.m15179g("RobloxBaseActivity", EnumC4319u0.EXPERIENCE, i10);
    }
}
