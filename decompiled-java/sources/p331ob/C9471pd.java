package p331ob;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: ob.pd */
/* JADX INFO: loaded from: classes.dex */
public final class C9471pd {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9488qd f35830a;

    public C9471pd(C9488qd c9488qd) {
        Objects.requireNonNull(c9488qd);
        this.f35830a = c9488qd;
    }

    /* JADX INFO: renamed from: a */
    public final void m38146a() {
        C9488qd c9488qd = this.f35830a;
        c9488qd.mo37719h();
        C9397l7 c9397l7 = c9488qd.f35744a;
        if (c9397l7.m38019x().m38129A(c9397l7.mo38005e().mo46534a())) {
            c9397l7.m38019x().f35800m.m37977b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                c9397l7.mo38001a().m37629w().m38561a("Detected application was in foreground");
                m38148c(c9397l7.mo38005e().mo46534a(), false);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m38147b(long j10, boolean z10) {
        C9488qd c9488qd = this.f35830a;
        c9488qd.mo37719h();
        c9488qd.m38154q();
        C9397l7 c9397l7 = c9488qd.f35744a;
        if (c9397l7.m38019x().m38129A(j10)) {
            c9397l7.m38019x().f35800m.m37977b(true);
            c9488qd.f35744a.m37997L().m38120p();
        }
        c9397l7.m38019x().f35804q.m38062b(j10);
        if (c9397l7.m38019x().f35800m.m37976a()) {
            m38148c(j10, z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m38148c(long j10, boolean z10) {
        C9488qd c9488qd = this.f35830a;
        c9488qd.mo37719h();
        if (c9488qd.f35744a.m38007g()) {
            C9397l7 c9397l7 = c9488qd.f35744a;
            c9397l7.m38019x().f35804q.m38062b(j10);
            c9397l7.mo38001a().m37629w().m38562b("Session started, time", Long.valueOf(c9397l7.mo38005e().mo46535b()));
            long j11 = j10 / 1000;
            C9397l7 c9397l8 = c9488qd.f35744a;
            c9397l8.m37987B().m38239B("auto", "_sid", Long.valueOf(j11), j10);
            c9397l7.m38019x().f35805r.m38062b(j11);
            c9397l7.m38019x().f35800m.m37977b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j11);
            c9397l8.m37987B().m38290u("auto", "_s", j10, bundle);
            String strM38088a = c9397l7.m38019x().f35810w.m38088a();
            if (TextUtils.isEmpty(strM38088a)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strM38088a);
            c9397l8.m37987B().m38290u("auto", "_ssr", j10, bundle2);
        }
    }
}
