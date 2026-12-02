package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.NonNull;
import p188i4.AbstractC6413a;
import p331ob.C9319gd;
import p331ob.InterfaceC9251cd;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements InterfaceC9251cd {

    /* JADX INFO: renamed from: a */
    public C9319gd f9640a;

    /* JADX INFO: renamed from: c */
    private final C9319gd m12254c() {
        if (this.f9640a == null) {
            this.f9640a = new C9319gd(this);
        }
        return this.f9640a;
    }

    @Override // p331ob.InterfaceC9251cd
    /* JADX INFO: renamed from: a */
    public final boolean mo12249a(int i10) {
        return stopSelfResult(i10);
    }

    @Override // p331ob.InterfaceC9251cd
    /* JADX INFO: renamed from: b */
    public final void mo12250b(@NonNull JobParameters jobParameters, boolean z10) {
        throw new UnsupportedOperationException();
    }

    @Override // p331ob.InterfaceC9251cd
    /* JADX INFO: renamed from: g */
    public final void mo12252g(@NonNull Intent intent) {
        AbstractC6413a.m27508b(intent);
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        return m12254c().m37840d(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m12254c().m37837a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m12254c().m37838b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(@NonNull Intent intent) {
        m12254c();
        C9319gd.m37835i(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(@NonNull Intent intent, int i10, int i11) {
        m12254c().m37839c(intent, i10, i11);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(@NonNull Intent intent) {
        m12254c();
        C9319gd.m37836j(intent);
        return true;
    }
}
