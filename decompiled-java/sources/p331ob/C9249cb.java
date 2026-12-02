package p331ob;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import com.google.android.gms.internal.measurement.EnumC2095o7;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.cb */
/* JADX INFO: loaded from: classes.dex */
public final class C9249cb extends AbstractC9311g5 {

    /* JADX INFO: renamed from: c */
    public JobScheduler f35099c;

    public C9249cb(C9397l7 c9397l7) {
        super(c9397l7);
    }

    @Override // p331ob.AbstractC9311g5
    /* JADX INFO: renamed from: m */
    public final boolean mo37679m() {
        return true;
    }

    @Override // p331ob.AbstractC9311g5
    @TargetApi(24)
    /* JADX INFO: renamed from: n */
    public final void mo37680n() {
        this.f35099c = (JobScheduler) this.f35744a.mo38004d().getSystemService("jobscheduler");
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: o */
    public final void m37681o(long j10) {
        m37820j();
        mo37719h();
        JobScheduler jobScheduler = this.f35099c;
        if (jobScheduler != null && jobScheduler.getPendingJob(m37682p()) != null) {
            this.f35744a.mo38001a().m37629w().m38561a("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        EnumC2095o7 enumC2095o7M37683q = m37683q();
        if (enumC2095o7M37683q != EnumC2095o7.CLIENT_UPLOAD_ELIGIBLE) {
            this.f35744a.mo38001a().m37629w().m38562b("[sgtm] Not eligible for Scion upload", enumC2095o7M37683q.name());
            return;
        }
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38001a().m37629w().m38562b("[sgtm] Scheduling Scion upload, millis", Long.valueOf(j10));
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        c9397l7.mo38001a().m37629w().m38562b("[sgtm] Scion upload job scheduled with result", ((JobScheduler) C9177s.m37507l(this.f35099c)).schedule(new JobInfo.Builder(m37682p(), new ComponentName(c9397l7.mo38004d(), "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j10).setOverrideDeadline(j10 + j10).setExtras(persistableBundle).build()) == 1 ? "SUCCESS" : "FAILURE");
    }

    /* JADX INFO: renamed from: p */
    public final int m37682p() {
        return "measurement-client".concat(String.valueOf(this.f35744a.mo38004d().getPackageName())).hashCode();
    }

    /* JADX INFO: renamed from: q */
    public final EnumC2095o7 m37683q() {
        m37820j();
        mo37719h();
        if (this.f35099c == null) {
            return EnumC2095o7.MISSING_JOB_SCHEDULER;
        }
        C9397l7 c9397l7 = this.f35744a;
        if (!c9397l7.m38018w().m38044P()) {
            return EnumC2095o7.NOT_ENABLED_IN_MANIFEST;
        }
        C9397l7 c9397l8 = this.f35744a;
        if (c9397l8.m37997L().m38125u() < 119000) {
            return EnumC2095o7.SDK_TOO_OLD;
        }
        if (C9304ff.m37747F(c9397l7.mo38004d(), "com.google.android.gms.measurement.AppMeasurementJobService")) {
            return !c9397l8.m37995J().m38539y() ? EnumC2095o7.NON_PLAY_MODE : EnumC2095o7.CLIENT_UPLOAD_ELIGIBLE;
        }
        return EnumC2095o7.MEASUREMENT_SERVICE_NOT_ENABLED;
    }
}
