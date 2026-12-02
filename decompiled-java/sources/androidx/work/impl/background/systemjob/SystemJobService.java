package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p150g6.WorkGenerationalId;
import p583y5.AbstractC13134w;
import p613z5.C13671d1;
import p613z5.C13677f1;
import p613z5.C13714s;
import p613z5.C13727y;
import p613z5.InterfaceC13665b1;
import p613z5.InterfaceC13672e;
import p613z5.InterfaceC13729z;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC13672e {

    /* JADX INFO: renamed from: e */
    public static final String f3891e = AbstractC13134w.m50185i("SystemJobService");

    /* JADX INFO: renamed from: a */
    public C13677f1 f3892a;

    /* JADX INFO: renamed from: b */
    public final Map<WorkGenerationalId, JobParameters> f3893b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final InterfaceC13729z f3894c = InterfaceC13729z.m52245d(false);

    /* JADX INFO: renamed from: d */
    public InterfaceC13665b1 f3895d;

    /* JADX INFO: renamed from: androidx.work.impl.background.systemjob.SystemJobService$a */
    public static class C0843a {
        /* JADX INFO: renamed from: a */
        public static String[] m5114a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        /* JADX INFO: renamed from: b */
        public static Uri[] m5115b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemjob.SystemJobService$b */
    public static class C0844b {
        /* JADX INFO: renamed from: a */
        public static Network m5116a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemjob.SystemJobService$c */
    public static class C0845c {
        /* JADX INFO: renamed from: a */
        public static int m5117a(JobParameters jobParameters) {
            return SystemJobService.m5112c(jobParameters.getStopReason());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5111b(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* JADX INFO: renamed from: c */
    public static int m5112c(int i10) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i10;
            default:
                return -512;
        }
    }

    /* JADX INFO: renamed from: d */
    public static WorkGenerationalId m5113d(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p613z5.InterfaceC13672e
    /* JADX INFO: renamed from: a */
    public void mo273a(WorkGenerationalId workGenerationalId, boolean z10) {
        m5111b("onExecuted");
        AbstractC13134w.m50183e().mo50186a(f3891e, workGenerationalId.getWorkSpecId() + " executed on JobScheduler");
        JobParameters jobParametersRemove = this.f3893b.remove(workGenerationalId);
        this.f3894c.mo52102f(workGenerationalId);
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            C13677f1 c13677f1M52133p = C13677f1.m52133p(getApplicationContext());
            this.f3892a = c13677f1M52133p;
            C13714s c13714sM52139r = c13677f1M52133p.m52139r();
            this.f3895d = new C13671d1(c13714sM52139r, this.f3892a.m52143v());
            c13714sM52139r.m52216e(this);
        } catch (IllegalStateException e10) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
            }
            AbstractC13134w.m50183e().mo50193k(f3891e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C13677f1 c13677f1 = this.f3892a;
        if (c13677f1 != null) {
            c13677f1.m52139r().m52223m(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        m5111b("onStartJob");
        if (this.f3892a == null) {
            AbstractC13134w.m50183e().mo50186a(f3891e, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        WorkGenerationalId workGenerationalIdM5113d = m5113d(jobParameters);
        if (workGenerationalIdM5113d == null) {
            AbstractC13134w.m50183e().mo50188c(f3891e, "WorkSpec id not found!");
            return false;
        }
        if (this.f3893b.containsKey(workGenerationalIdM5113d)) {
            AbstractC13134w.m50183e().mo50186a(f3891e, "Job is already being executed by SystemJobService: " + workGenerationalIdM5113d);
            return false;
        }
        AbstractC13134w.m50183e().mo50186a(f3891e, "onStartJob for " + workGenerationalIdM5113d);
        this.f3893b.put(workGenerationalIdM5113d, jobParameters);
        int i10 = Build.VERSION.SDK_INT;
        WorkerParameters.C0836a c0836a = new WorkerParameters.C0836a();
        if (C0843a.m5115b(jobParameters) != null) {
            c0836a.f3829b = Arrays.asList(C0843a.m5115b(jobParameters));
        }
        if (C0843a.m5114a(jobParameters) != null) {
            c0836a.f3828a = Arrays.asList(C0843a.m5114a(jobParameters));
        }
        if (i10 >= 28) {
            c0836a.f3830c = C0844b.m5116a(jobParameters);
        }
        this.f3895d.mo52104b(this.f3894c.mo52101c(workGenerationalIdM5113d), c0836a);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        m5111b("onStopJob");
        if (this.f3892a == null) {
            AbstractC13134w.m50183e().mo50186a(f3891e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        WorkGenerationalId workGenerationalIdM5113d = m5113d(jobParameters);
        if (workGenerationalIdM5113d == null) {
            AbstractC13134w.m50183e().mo50188c(f3891e, "WorkSpec id not found!");
            return false;
        }
        AbstractC13134w.m50183e().mo50186a(f3891e, "onStopJob for " + workGenerationalIdM5113d);
        this.f3893b.remove(workGenerationalIdM5113d);
        C13727y c13727yMo52102f = this.f3894c.mo52102f(workGenerationalIdM5113d);
        if (c13727yMo52102f != null) {
            this.f3895d.m52105c(c13727yMo52102f, Build.VERSION.SDK_INT >= 31 ? C0845c.m5117a(jobParameters) : -512);
        }
        return !this.f3892a.m52139r().m52220j(workGenerationalIdM5113d.getWorkSpecId());
    }
}
