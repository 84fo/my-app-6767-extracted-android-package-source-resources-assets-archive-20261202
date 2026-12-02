package p331ob;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.google.android.gms.internal.measurement.C2015k1;
import com.google.android.gms.internal.measurement.C2034l1;

/* JADX INFO: renamed from: ob.yd */
/* JADX INFO: loaded from: classes.dex */
public final class C9617yd extends AbstractC9320ge {

    /* JADX INFO: renamed from: d */
    public final AlarmManager f36195d;

    /* JADX INFO: renamed from: e */
    public AbstractC9619z f36196e;

    /* JADX INFO: renamed from: f */
    public Integer f36197f;

    public C9617yd(C9570ve c9570ve) {
        super(c9570ve);
        this.f36195d = (AlarmManager) this.f35744a.mo38004d().getSystemService("alarm");
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: p */
    private final void m38541p() {
        JobScheduler jobScheduler = (JobScheduler) this.f35744a.mo38004d().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(m38542q());
        }
    }

    /* JADX INFO: renamed from: q */
    private final int m38542q() {
        if (this.f36197f == null) {
            this.f36197f = Integer.valueOf("measurement".concat(String.valueOf(this.f35744a.mo38004d().getPackageName())).hashCode());
        }
        return this.f36197f.intValue();
    }

    @Override // p331ob.AbstractC9320ge
    /* JADX INFO: renamed from: l */
    public final boolean mo37565l() {
        AlarmManager alarmManager = this.f36195d;
        if (alarmManager != null) {
            alarmManager.cancel(m38546r());
        }
        m38541p();
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m38543m(long j10) {
        m37847j();
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38003c();
        Context contextMo38004d = c9397l7.mo38004d();
        if (!C9304ff.m37752j0(contextMo38004d)) {
            c9397l7.mo38001a().m37628v().m38561a("Receiver not registered/enabled");
        }
        if (!C9304ff.m37746E(contextMo38004d, false)) {
            c9397l7.mo38001a().m37628v().m38561a("Service not registered/enabled");
        }
        m38544n();
        c9397l7.mo38001a().m37629w().m38562b("Scheduling upload, millis", Long.valueOf(j10));
        c9397l7.mo38005e().mo46535b();
        c9397l7.m38018w();
        if (j10 < Math.max(0L, ((Long) C9277e5.f35189M.m37699b(null)).longValue()) && !m38545o().m38557c()) {
            m38545o().m38556b(j10);
        }
        c9397l7.mo38003c();
        Context contextMo38004d2 = c9397l7.mo38004d();
        ComponentName componentName = new ComponentName(contextMo38004d2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iM38542q = m38542q();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        C2034l1.m10869a(contextMo38004d2, new JobInfo.Builder(iM38542q, componentName).setMinimumLatency(j10).setOverrideDeadline(j10 + j10).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    /* JADX INFO: renamed from: n */
    public final void m38544n() {
        m37847j();
        this.f35744a.mo38001a().m37629w().m38561a("Unscheduling upload");
        AlarmManager alarmManager = this.f36195d;
        if (alarmManager != null) {
            alarmManager.cancel(m38546r());
        }
        m38545o().m38558d();
        m38541p();
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC9619z m38545o() {
        if (this.f36196e == null) {
            this.f36196e = new C9601xd(this, this.f36236b.m38355g0());
        }
        return this.f36196e;
    }

    /* JADX INFO: renamed from: r */
    public final PendingIntent m38546r() {
        Context contextMo38004d = this.f35744a.mo38004d();
        return PendingIntent.getBroadcast(contextMo38004d, 0, new Intent().setClassName(contextMo38004d, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), C2015k1.f8532a);
    }
}
