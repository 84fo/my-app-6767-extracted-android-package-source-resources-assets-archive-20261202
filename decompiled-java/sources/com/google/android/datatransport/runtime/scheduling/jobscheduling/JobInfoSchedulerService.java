package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import p044c8.AbstractC1509o;
import p044c8.C1514t;
import p305n8.C8650a;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i10 = jobParameters.getExtras().getInt("priority");
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        C1514t.m8230f(getApplicationContext());
        AbstractC1509o.a aVarMo8192d = AbstractC1509o.m8219a().mo8190b(string).mo8192d(C8650a.m35585b(i10));
        if (string2 != null) {
            aVarMo8192d.mo8191c(Base64.decode(string2, 0));
        }
        C1514t.m8228c().m8232e().m28706m(aVarMo8192d.mo8189a(), i11, new Runnable() { // from class: j8.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f26116a.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
