package p214j9;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: renamed from: j9.l */
/* JADX INFO: loaded from: classes.dex */
public final class C6795l implements Parcelable {
    public static final Parcelable.Creator<C6795l> CREATOR = new C6793j();

    /* JADX INFO: renamed from: a */
    public Messenger f26214a;

    public C6795l(IBinder iBinder) {
        this.f26214a = new Messenger(iBinder);
    }

    /* JADX INFO: renamed from: a */
    public final IBinder m28748a() {
        Messenger messenger = this.f26214a;
        messenger.getClass();
        return messenger.getBinder();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return m28748a().equals(((C6795l) obj).m28748a());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m28749f(Message message) throws RemoteException {
        Messenger messenger = this.f26214a;
        messenger.getClass();
        messenger.send(message);
    }

    public final int hashCode() {
        return m28748a().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Messenger messenger = this.f26214a;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
