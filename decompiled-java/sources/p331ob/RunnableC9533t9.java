package p331ob;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.t9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9533t9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f35959a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35960b;

    public RunnableC9533t9(C9566va c9566va, Bundle bundle) {
        this.f35959a = bundle;
        Objects.requireNonNull(c9566va);
        this.f35960b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9566va c9566va = this.f35960b;
        c9566va.mo37719h();
        c9566va.m37820j();
        Bundle bundle = this.f35959a;
        C9177s.m37507l(bundle);
        String strM37501f = C9177s.m37501f(bundle.getString("name"));
        if (!c9566va.f35744a.m38007g()) {
            c9566va.f35744a.mo38001a().m37629w().m38561a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            c9566va.f35744a.m37995J().m38520d0(new C9339i(bundle.getString("app_id"), BuildConfig.FLAVOR, new C9236bf(strM37501f, 0L, null, BuildConfig.FLAVOR), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), c9566va.f35744a.m37988C().m37771R(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), BuildConfig.FLAVOR, bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
