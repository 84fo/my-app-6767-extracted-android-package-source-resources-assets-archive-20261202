package p329o9;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: renamed from: o9.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC9146h1 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final int f34879a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9132d f34880b;

    public ServiceConnectionC9146h1(AbstractC9132d abstractC9132d, int i10) {
        Objects.requireNonNull(abstractC9132d);
        this.f34880b = abstractC9132d;
        this.f34879a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC9132d abstractC9132d = this.f34880b;
        if (iBinder == null) {
            abstractC9132d.zzf(16);
            return;
        }
        synchronized (abstractC9132d.zzh()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC9132d.zzi((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC9162n)) ? new C9190w0(iBinder) : (InterfaceC9162n) iInterfaceQueryLocalInterface);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f34880b.zzb(0, null, this.f34879a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC9132d abstractC9132d = this.f34880b;
        synchronized (abstractC9132d.zzh()) {
            abstractC9132d.zzi(null);
        }
        AbstractC9132d abstractC9132d2 = this.f34880b;
        int i10 = this.f34879a;
        Handler handler = abstractC9132d2.zzb;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
