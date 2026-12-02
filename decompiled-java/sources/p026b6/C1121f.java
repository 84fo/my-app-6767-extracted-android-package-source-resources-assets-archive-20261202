package p026b6;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.C0837a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p150g6.C5670j0;
import p150g6.C5686o1;
import p150g6.C5705v;
import p150g6.InterfaceC5673k0;
import p150g6.SystemIdInfo;
import p150g6.WorkGenerationalId;
import p165h6.C6125n;
import p549x2.InterfaceC12772a;
import p583y5.AbstractC13134w;
import p583y5.C13119o0;
import p583y5.EnumC13101f0;
import p613z5.InterfaceC13719u;

/* JADX INFO: renamed from: b6.f */
/* JADX INFO: loaded from: classes.dex */
public class C1121f implements InterfaceC13719u {

    /* JADX INFO: renamed from: f */
    public static final String f4643f = AbstractC13134w.m50185i("SystemJobScheduler");

    /* JADX INFO: renamed from: a */
    public final Context f4644a;

    /* JADX INFO: renamed from: b */
    public final JobScheduler f4645b;

    /* JADX INFO: renamed from: c */
    public final C1119d f4646c;

    /* JADX INFO: renamed from: d */
    public final WorkDatabase f4647d;

    /* JADX INFO: renamed from: e */
    public final C0837a f4648e;

    public C1121f(Context context, WorkDatabase workDatabase, C0837a c0837a) {
        this(context, workDatabase, c0837a, C1118c.m6313c(context), new C1119d(context, c0837a.getClock(), c0837a.getIsMarkingJobsAsImportantWhileForeground()));
    }

    /* JADX INFO: renamed from: a */
    public static void m6319a(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            C1118c.m6313c(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listM6322g = m6322g(context, jobScheduler);
        if (listM6322g == null || listM6322g.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = listM6322g.iterator();
        while (it.hasNext()) {
            m6320c(jobScheduler, it.next().getId());
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6320c(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th2) {
            AbstractC13134w.m50183e().mo50189d(f4643f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static List<Integer> m6321f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listM6322g = m6322g(context, jobScheduler);
        if (listM6322g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listM6322g) {
            WorkGenerationalId workGenerationalIdM6323h = m6323h(jobInfo);
            if (workGenerationalIdM6323h != null && str.equals(workGenerationalIdM6323h.getWorkSpecId())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static List<JobInfo> m6322g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listM6312b = C1118c.m6312b(jobScheduler);
        if (listM6312b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listM6312b.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listM6312b) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static WorkGenerationalId m6323h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m6324i(Context context, WorkDatabase workDatabase) {
        JobScheduler jobSchedulerM6313c = C1118c.m6313c(context);
        List<JobInfo> listM6322g = m6322g(context, jobSchedulerM6313c);
        List<String> listMo25696d = workDatabase.mo5065Z().mo25696d();
        boolean z10 = false;
        HashSet hashSet = new HashSet(listM6322g != null ? listM6322g.size() : 0);
        if (listM6322g != null && !listM6322g.isEmpty()) {
            for (JobInfo jobInfo : listM6322g) {
                WorkGenerationalId workGenerationalIdM6323h = m6323h(jobInfo);
                if (workGenerationalIdM6323h != null) {
                    hashSet.add(workGenerationalIdM6323h.getWorkSpecId());
                } else {
                    m6320c(jobSchedulerM6313c, jobInfo.getId());
                }
            }
        }
        Iterator<String> it = listMo25696d.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                AbstractC13134w.m50183e().mo50186a(f4643f, "Reconciling jobs");
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return z10;
        }
        workDatabase.m50014i();
        try {
            InterfaceC5673k0 interfaceC5673k0Mo5068c0 = workDatabase.mo5068c0();
            Iterator<String> it2 = listMo25696d.iterator();
            while (it2.hasNext()) {
                interfaceC5673k0Mo5068c0.mo25613q(it2.next(), -1L);
            }
            workDatabase.m50009V();
            return z10;
        } finally {
            workDatabase.m50017p();
        }
    }

    @Override // p613z5.InterfaceC13719u
    /* JADX INFO: renamed from: b */
    public void mo274b(String str) {
        List<Integer> listM6321f = m6321f(this.f4644a, this.f4645b, str);
        if (listM6321f == null || listM6321f.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listM6321f.iterator();
        while (it.hasNext()) {
            m6320c(this.f4645b, it.next().intValue());
        }
        this.f4647d.mo5065Z().mo25697e(str);
    }

    @Override // p613z5.InterfaceC13719u
    /* JADX INFO: renamed from: d */
    public boolean mo276d() {
        return true;
    }

    @Override // p613z5.InterfaceC13719u
    /* JADX INFO: renamed from: e */
    public void mo277e(C5670j0... c5670j0Arr) {
        C6125n c6125n = new C6125n(this.f4647d);
        for (C5670j0 c5670j0 : c5670j0Arr) {
            this.f4647d.m50014i();
            try {
                C5670j0 c5670j0Mo25604h = this.f4647d.mo5068c0().mo25604h(c5670j0.id);
                if (c5670j0Mo25604h == null) {
                    AbstractC13134w.m50183e().mo50193k(f4643f, "Skipping scheduling " + c5670j0.id + " because it's no longer in the DB");
                    this.f4647d.m50009V();
                } else if (c5670j0Mo25604h.state != C13119o0.c.ENQUEUED) {
                    AbstractC13134w.m50183e().mo50193k(f4643f, "Skipping scheduling " + c5670j0.id + " because it is no longer enqueued");
                    this.f4647d.m50009V();
                } else {
                    WorkGenerationalId workGenerationalIdM25692a = C5686o1.m25692a(c5670j0);
                    SystemIdInfo systemIdInfoM25693a = this.f4647d.mo5065Z().m25693a(workGenerationalIdM25692a);
                    int iM26678b = systemIdInfoM25693a != null ? systemIdInfoM25693a.systemId : c6125n.m26678b(this.f4648e.getMinJobSchedulerId(), this.f4648e.getMaxJobSchedulerId());
                    if (systemIdInfoM25693a == null) {
                        this.f4647d.mo5065Z().mo25694b(C5705v.m25722a(workGenerationalIdM25692a, iM26678b));
                    }
                    m6325j(c5670j0, iM26678b);
                    this.f4647d.m50009V();
                }
                this.f4647d.m50017p();
            } catch (Throwable th2) {
                this.f4647d.m50017p();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m6325j(C5670j0 c5670j0, int i10) {
        JobInfo jobInfoM6317a = this.f4646c.m6317a(c5670j0, i10);
        AbstractC13134w abstractC13134wM50183e = AbstractC13134w.m50183e();
        String str = f4643f;
        abstractC13134wM50183e.mo50186a(str, "Scheduling work ID " + c5670j0.id + "Job ID " + i10);
        try {
            if (this.f4645b.schedule(jobInfoM6317a) == 0) {
                AbstractC13134w.m50183e().mo50193k(str, "Unable to schedule work ID " + c5670j0.id);
                if (c5670j0.expedited && c5670j0.outOfQuotaPolicy == EnumC13101f0.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    c5670j0.expedited = false;
                    AbstractC13134w.m50183e().mo50186a(str, String.format("Scheduling a non-expedited job (work ID %s)", c5670j0.id));
                    m6325j(c5670j0, i10);
                }
            }
        } catch (IllegalStateException e10) {
            String strM6311a = C1118c.m6311a(this.f4644a, this.f4647d, this.f4648e);
            AbstractC13134w.m50183e().mo50188c(f4643f, strM6311a);
            IllegalStateException illegalStateException = new IllegalStateException(strM6311a, e10);
            InterfaceC12772a<Throwable> interfaceC12772aM4997l = this.f4648e.m4997l();
            if (interfaceC12772aM4997l == null) {
                throw illegalStateException;
            }
            interfaceC12772aM4997l.accept(illegalStateException);
        } catch (Throwable th2) {
            AbstractC13134w.m50183e().mo50189d(f4643f, "Unable to schedule " + c5670j0, th2);
        }
    }

    public C1121f(Context context, WorkDatabase workDatabase, C0837a c0837a, JobScheduler jobScheduler, C1119d c1119d) {
        this.f4644a = context;
        this.f4645b = jobScheduler;
        this.f4646c = c1119d;
        this.f4647d = workDatabase;
        this.f4648e = c0837a;
    }
}
