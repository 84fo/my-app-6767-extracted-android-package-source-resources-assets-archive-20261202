package p242k9;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p329o9.C9177s;

/* JADX INFO: renamed from: k9.a */
/* JADX INFO: loaded from: classes.dex */
public class ServiceConnectionC7036a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public boolean f27696a = false;

    /* JADX INFO: renamed from: b */
    public final BlockingQueue f27697b = new LinkedBlockingQueue();

    @NonNull
    /* JADX INFO: renamed from: a */
    public IBinder m29522a(long j10, @NonNull TimeUnit timeUnit) throws TimeoutException {
        C9177s.m37506k("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f27696a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f27696a = true;
        IBinder iBinder = (IBinder) this.f27697b.poll(j10, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        this.f27697b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
    }
}
