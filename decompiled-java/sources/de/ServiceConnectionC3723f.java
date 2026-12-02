package de;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: de.f */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceConnectionC3723f implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3726g f15825a;

    public /* synthetic */ ServiceConnectionC3723f(C3726g c3726g, C3720e c3720e) {
        this.f15825a = c3726g;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f15825a.f15831b.m19369d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        C3726g c3726g = this.f15825a;
        c3726g.m19309c().post(new C3714c(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f15825a.f15831b.m19369d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        C3726g c3726g = this.f15825a;
        c3726g.m19309c().post(new C3717d(this));
    }
}
