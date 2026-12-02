package ge;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: ge.e */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceConnectionC5883e implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5885f f22965a;

    public /* synthetic */ ServiceConnectionC5883e(C5885f c5885f, C5881d c5881d) {
        this.f22965a = c5885f;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f22965a.f22968b.m26146c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f22965a.m26096c().post(new C5877b(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f22965a.f22968b.m26146c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f22965a.m26096c().post(new C5879c(this));
    }
}
