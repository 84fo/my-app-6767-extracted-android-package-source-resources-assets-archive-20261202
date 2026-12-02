package p331ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.C2301zf;
import java.util.Objects;

/* JADX INFO: renamed from: ob.nf */
/* JADX INFO: loaded from: classes.dex */
public final class C9439nf extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final C9397l7 f35731a;

    public C9439nf(C9397l7 c9397l7) {
        this.f35731a = c9397l7;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m38083a() {
        this.f35731a.m37999N().m37681o(((Long) C9277e5.f35171D.m37699b(null)).longValue());
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            this.f35731a.mo38001a().m37624r().m38561a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            this.f35731a.mo38001a().m37624r().m38561a("App receiver called with null action");
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -1928239649) {
            if (iHashCode == 1279883384 && action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                C9397l7 c9397l7 = this.f35731a;
                c9397l7.mo38001a().m37629w().m38561a("[sgtm] App Receiver notified batches are available");
                c9397l7.mo38002b().m37951t(new Runnable() { // from class: ob.kf
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f35597a.m38083a();
                    }
                });
                return;
            }
        } else if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            final C9397l7 c9397l8 = this.f35731a;
            C2301zf.m11531a();
            if (c9397l8.m38018w().m38036H(null, C9277e5.f35200R0)) {
                c9397l8.mo38001a().m37629w().m38561a("App receiver notified triggers are available");
                c9397l8.mo38002b().m37951t(new Runnable() { // from class: ob.lf
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        C9397l7 c9397l9 = c9397l8;
                        if (!c9397l9.m37988C().m37762G()) {
                            c9397l9.mo38001a().m37624r().m38561a("registerTrigger called but app not eligible");
                            return;
                        }
                        c9397l9.m37987B().m38289t0();
                        final C9566va c9566vaM37987B = c9397l9.m37987B();
                        Objects.requireNonNull(c9566vaM37987B);
                        new Thread(new Runnable() { // from class: ob.mf
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                c9566vaM37987B.m38291u0();
                            }
                        }).start();
                    }
                });
                return;
            }
            return;
        }
        this.f35731a.mo38001a().m37624r().m38561a("App receiver called with unknown action");
    }
}
