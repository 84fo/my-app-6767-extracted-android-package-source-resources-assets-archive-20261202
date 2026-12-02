package p331ob;

import android.os.Bundle;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.s9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9517s9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f35925a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35926b;

    public RunnableC9517s9(C9566va c9566va, Bundle bundle) {
        this.f35925a = bundle;
        Objects.requireNonNull(c9566va);
        this.f35926b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9566va c9566va = this.f35926b;
        c9566va.mo37719h();
        c9566va.m37820j();
        Bundle bundle = this.f35925a;
        C9177s.m37507l(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        C9177s.m37501f(string);
        C9177s.m37501f(string2);
        C9177s.m37507l(bundle.get("value"));
        if (!c9566va.f35744a.m38007g()) {
            c9566va.f35744a.mo38001a().m37629w().m38561a("Conditional property not set since app measurement is disabled");
            return;
        }
        C9236bf c9236bf = new C9236bf(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            C9397l7 c9397l7 = c9566va.f35744a;
            C9340i0 c9340i0M37771R = c9397l7.m37988C().m37771R(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            c9566va.f35744a.m37995J().m38520d0(new C9339i(bundle.getString("app_id"), string2, c9236bf, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), c9397l7.m37988C().m37771R(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), c9340i0M37771R, bundle.getLong("time_to_live"), c9397l7.m37988C().m37771R(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
