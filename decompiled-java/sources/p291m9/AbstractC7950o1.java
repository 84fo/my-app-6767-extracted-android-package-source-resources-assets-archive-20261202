package p291m9;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: m9.o1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7950o1 {

    /* JADX INFO: renamed from: a */
    public final int f29982a;

    public AbstractC7950o1(int i10) {
        this.f29982a = i10;
    }

    /* JADX INFO: renamed from: e */
    public static /* bridge */ /* synthetic */ Status m32565e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo32496a(@NonNull Status status);

    /* JADX INFO: renamed from: b */
    public abstract void mo32497b(@NonNull Exception exc);

    /* JADX INFO: renamed from: c */
    public abstract void mo32498c(C7934j0 c7934j0);

    /* JADX INFO: renamed from: d */
    public abstract void mo32544d(@NonNull C7981z c7981z, boolean z10);
}
