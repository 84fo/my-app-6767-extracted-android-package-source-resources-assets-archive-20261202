package p214j9;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: renamed from: j9.y */
/* JADX INFO: loaded from: classes.dex */
public final class C6808y {

    /* JADX INFO: renamed from: a */
    public final Messenger f26239a;

    /* JADX INFO: renamed from: b */
    public final C6795l f26240b;

    public C6808y(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f26239a = new Messenger(iBinder);
            this.f26240b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f26240b = new C6795l(iBinder);
            this.f26239a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28757a(Message message) throws RemoteException {
        Messenger messenger = this.f26239a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        C6795l c6795l = this.f26240b;
        if (c6795l == null) {
            throw new IllegalStateException("Both messengers are null");
        }
        c6795l.m28749f(message);
    }
}
