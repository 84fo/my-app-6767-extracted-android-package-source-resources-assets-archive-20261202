package p331ob;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.android.gms.internal.measurement.C1997j2;
import java.util.Objects;

/* JADX INFO: renamed from: ob.ia */
/* JADX INFO: loaded from: classes.dex */
public final class C9350ia implements Application.ActivityLifecycleCallbacks, InterfaceC9316ga {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9566va f35525a;

    public C9350ia(C9566va c9566va) {
        Objects.requireNonNull(c9566va);
        this.f35525a = c9566va;
    }

    @Override // p331ob.InterfaceC9316ga
    /* JADX INFO: renamed from: a */
    public final void mo37830a(C1997j2 c1997j2) {
        C9397l7 c9397l7 = this.f35525a.f35744a;
        c9397l7.m37994I().m38106x(c1997j2);
        C9488qd c9488qdM38021z = c9397l7.m38021z();
        C9397l7 c9397l8 = c9488qdM38021z.f35744a;
        c9397l8.mo38002b().m37951t(new RunnableC9353id(c9488qdM38021z, c9397l8.mo38005e().mo46535b()));
    }

    @Override // p331ob.InterfaceC9316ga
    /* JADX INFO: renamed from: b */
    public final void mo37831b(C1997j2 c1997j2) {
        this.f35525a.f35744a.m37994I().m38108z(c1997j2);
    }

    @Override // p331ob.InterfaceC9316ga
    /* JADX INFO: renamed from: c */
    public final void mo37832c(C1997j2 c1997j2, Bundle bundle) {
        this.f35525a.f35744a.m37994I().m38107y(c1997j2, bundle);
    }

    @Override // p331ob.InterfaceC9316ga
    /* JADX INFO: renamed from: d */
    public final void mo37833d(C1997j2 c1997j2) {
        C9397l7 c9397l7 = this.f35525a.f35744a;
        C9488qd c9488qdM38021z = c9397l7.m38021z();
        C9397l7 c9397l8 = c9488qdM38021z.f35744a;
        c9397l8.mo38002b().m37951t(new RunnableC9336hd(c9488qdM38021z, c9397l8.mo38005e().mo46535b()));
        c9397l7.m37994I().m38105w(c1997j2);
    }

    @Override // p331ob.InterfaceC9316ga
    /* JADX INFO: renamed from: e */
    public final void mo37834e(C1997j2 c1997j2, Bundle bundle) throws Throwable {
        C9350ia c9350ia;
        C9397l7 c9397l7;
        Uri uri;
        try {
            try {
                C9566va c9566va = this.f35525a;
                C9397l7 c9397l8 = c9566va.f35744a;
                c9397l8.mo38001a().m37629w().m38561a("onActivityCreated");
                Intent intent = c1997j2.f8515h;
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null || !data.isHierarchical()) {
                        Bundle extras = intent.getExtras();
                        uri = null;
                        if (extras != null) {
                            String string = extras.getString("com.android.vending.referral_url");
                            if (!TextUtils.isEmpty(string)) {
                                data = Uri.parse(string);
                                uri = data;
                            }
                        }
                    } else {
                        uri = data;
                    }
                    if (uri != null && uri.isHierarchical()) {
                        c9397l8.m37988C();
                        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                        String str = ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : "auto";
                        String queryParameter = uri.getQueryParameter(Payload.RFR);
                        c9350ia = this;
                        try {
                            c9397l8.mo38002b().m37951t(new RunnableC9333ha(c9350ia, bundle == null, uri, str, queryParameter));
                        } catch (RuntimeException e10) {
                            e = e10;
                            c9350ia.f35525a.f35744a.mo38001a().m37621o().m38562b("Throwable caught in onActivityCreated", e);
                        }
                        c9397l7 = c9350ia.f35525a.f35744a;
                    }
                    c9397l7.m37994I().m38104v(c1997j2, bundle);
                }
                c9397l7 = c9566va.f35744a;
            } catch (Throwable th2) {
                th = th2;
                c9350ia.f35525a.f35744a.m37994I().m38104v(c1997j2, bundle);
                throw th;
            }
        } catch (RuntimeException e11) {
            e = e11;
            c9350ia = this;
        } catch (Throwable th3) {
            th = th3;
            c9350ia = this;
            c9350ia.f35525a.f35744a.m37994I().m38104v(c1997j2, bundle);
            throw th;
        }
        c9397l7.m37994I().m38104v(c1997j2, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        mo37834e(C1997j2.m10681a(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        mo37831b(C1997j2.m10681a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        mo37830a(C1997j2.m10681a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        mo37833d(C1997j2.m10681a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        mo37832c(C1997j2.m10681a(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
