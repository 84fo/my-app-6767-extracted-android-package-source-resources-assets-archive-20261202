package p213j8;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import p044c8.AbstractC1509o;
import p152g8.C5768a;
import p241k8.InterfaceC6995d;
import p305n8.C8650a;

/* JADX INFO: renamed from: j8.d */
/* JADX INFO: loaded from: classes.dex */
public class C6755d implements InterfaceC6775x {

    /* JADX INFO: renamed from: a */
    public final Context f26113a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6995d f26114b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6757f f26115c;

    public C6755d(Context context, InterfaceC6995d interfaceC6995d, AbstractC6757f abstractC6757f) {
        this.f26113a = context;
        this.f26114b = interfaceC6995d;
        this.f26115c = abstractC6757f;
    }

    @Override // p213j8.InterfaceC6775x
    /* JADX INFO: renamed from: a */
    public void mo28678a(AbstractC1509o abstractC1509o, int i10, boolean z10) {
        ComponentName componentName = new ComponentName(this.f26113a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f26113a.getSystemService("jobscheduler");
        int iM28680c = m28680c(abstractC1509o);
        if (!z10 && m28681d(jobScheduler, iM28680c, i10)) {
            C5768a.m25949a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", abstractC1509o);
            return;
        }
        long jMo29436y0 = this.f26114b.mo29436y0(abstractC1509o);
        JobInfo.Builder builderM28687c = this.f26115c.m28687c(new JobInfo.Builder(iM28680c, componentName), abstractC1509o.mo8188d(), jMo29436y0, i10);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", abstractC1509o.mo8186b());
        persistableBundle.putInt("priority", C8650a.m35584a(abstractC1509o.mo8188d()));
        if (abstractC1509o.mo8187c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(abstractC1509o.mo8187c(), 0));
        }
        builderM28687c.setExtras(persistableBundle);
        C5768a.m25950b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", abstractC1509o, Integer.valueOf(iM28680c), Long.valueOf(this.f26115c.m28688g(abstractC1509o.mo8188d(), jMo29436y0, i10)), Long.valueOf(jMo29436y0), Integer.valueOf(i10));
        jobScheduler.schedule(builderM28687c.build());
    }

    @Override // p213j8.InterfaceC6775x
    /* JADX INFO: renamed from: b */
    public void mo28679b(AbstractC1509o abstractC1509o, int i10) {
        mo28678a(abstractC1509o, i10, false);
    }

    /* JADX INFO: renamed from: c */
    public int m28680c(AbstractC1509o abstractC1509o) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f26113a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(abstractC1509o.mo8186b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(C8650a.m35584a(abstractC1509o.mo8188d())).array());
        if (abstractC1509o.mo8187c() != null) {
            adler32.update(abstractC1509o.mo8187c());
        }
        return (int) adler32.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m28681d(JobScheduler jobScheduler, int i10, int i11) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i12 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i10) {
                if (i12 >= i11) {
                    return true;
                }
            }
        }
        return false;
    }
}
