package p331ob;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.internal.measurement.C2289z3;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.gd */
/* JADX INFO: loaded from: classes.dex */
public final class C9319gd {

    /* JADX INFO: renamed from: a */
    public final Context f35376a;

    public C9319gd(Context context) {
        C9177s.m37507l(context);
        this.f35376a = context;
    }

    /* JADX INFO: renamed from: i */
    public static final void m37835i(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m37836j(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m37837a() {
        Log.v("FA", this.f35376a.getClass().getSimpleName().concat(" is starting up."));
    }

    /* JADX INFO: renamed from: b */
    public final void m37838b() {
        Log.v("FA", this.f35376a.getClass().getSimpleName().concat(" is shutting down."));
    }

    /* JADX INFO: renamed from: c */
    public final int m37839c(final Intent intent, int i10, final int i11) {
        if (intent == null) {
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Context context = this.f35376a;
        C9397l7 c9397l7M37980O = C9397l7.m37980O(context, null, null);
        final C9227b6 c9227b6Mo38001a = c9397l7M37980O.mo38001a();
        String action = intent.getAction();
        c9397l7M37980O.mo38003c();
        c9227b6Mo38001a.m37629w().m38563c("Local AppMeasurementService called. startId, action", Integer.valueOf(i11), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            m37845k(C9570ve.m38300F(context), new Runnable() { // from class: ob.fd
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f35337a.m37842f(i11, c9227b6Mo38001a, intent);
                }
            });
        }
        return 2;
    }

    /* JADX INFO: renamed from: d */
    public final IBinder m37840d(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC9432n8(C9570ve.m38300F(this.f35376a), null);
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: e */
    public final boolean m37841e(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            String str = (String) C9177s.m37507l(string);
            C9570ve c9570veM38300F = C9570ve.m38300F(this.f35376a);
            final C9227b6 c9227b6Mo38001a = c9570veM38300F.mo38001a();
            c9570veM38300F.mo38003c();
            c9227b6Mo38001a.m37629w().m38562b("Local AppMeasurementJobService called. action", str);
            m37845k(c9570veM38300F, new Runnable() { // from class: ob.dd
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f35137a.m37843g(c9227b6Mo38001a, jobParameters);
                }
            });
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        C2289z3.m11458r(this.f35376a, null).m11467I(new Runnable() { // from class: ob.ed
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35307a.m37844h(jobParameters);
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m37842f(int i10, C9227b6 c9227b6, Intent intent) {
        Context context = this.f35376a;
        InterfaceC9251cd interfaceC9251cd = (InterfaceC9251cd) context;
        if (interfaceC9251cd.mo12249a(i10)) {
            c9227b6.m37629w().m38562b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i10));
            C9397l7.m37980O(context, null, null).mo38001a().m37629w().m38561a("Completed wakeful intent.");
            interfaceC9251cd.mo12252g(intent);
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m37843g(C9227b6 c9227b6, JobParameters jobParameters) {
        c9227b6.m37629w().m38561a("AppMeasurementJobService processed last upload request.");
        ((InterfaceC9251cd) this.f35376a).mo12250b(jobParameters, false);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m37844h(JobParameters jobParameters) {
        Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        ((InterfaceC9251cd) this.f35376a).mo12250b(jobParameters, false);
    }

    /* JADX INFO: renamed from: k */
    public final void m37845k(C9570ve c9570ve, Runnable runnable) {
        c9570ve.mo38002b().m37951t(new RunnableC9234bd(this, c9570ve, runnable));
    }
}
