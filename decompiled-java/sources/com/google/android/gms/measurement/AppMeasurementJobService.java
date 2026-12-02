package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.NonNull;
import p331ob.C9319gd;
import p331ob.InterfaceC9251cd;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements InterfaceC9251cd {

    /* JADX INFO: renamed from: a */
    public C9319gd f9638a;

    @Override // p331ob.InterfaceC9251cd
    /* JADX INFO: renamed from: a */
    public final boolean mo12249a(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p331ob.InterfaceC9251cd
    @TargetApi(24)
    /* JADX INFO: renamed from: b */
    public final void mo12250b(@NonNull JobParameters jobParameters, boolean z10) {
        jobFinished(jobParameters, false);
    }

    /* JADX INFO: renamed from: c */
    public final C9319gd m12251c() {
        if (this.f9638a == null) {
            this.f9638a = new C9319gd(this);
        }
        return this.f9638a;
    }

    @Override // p331ob.InterfaceC9251cd
    /* JADX INFO: renamed from: g */
    public final void mo12252g(@NonNull Intent intent) {
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m12251c().m37837a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m12251c().m37838b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(@NonNull Intent intent) {
        m12251c();
        C9319gd.m37835i(intent);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NonNull JobParameters jobParameters) {
        m12251c().m37841e(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(@NonNull Intent intent) {
        m12251c();
        C9319gd.m37836j(intent);
        return true;
    }
}
