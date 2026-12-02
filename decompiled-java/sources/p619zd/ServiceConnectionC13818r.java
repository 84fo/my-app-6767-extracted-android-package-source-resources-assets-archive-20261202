package p619zd;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: zd.r */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceConnectionC13818r implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13820t f50231a;

    public /* synthetic */ ServiceConnectionC13818r(C13820t c13820t, C13819s c13819s) {
        this.f50231a = c13820t;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f50231a.f50234b.m52329c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f50231a.m52349c().post(new C13816p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f50231a.f50234b.m52329c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f50231a.m52349c().post(new C13817q(this));
    }
}
