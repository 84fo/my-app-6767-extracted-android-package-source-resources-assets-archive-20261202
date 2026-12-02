package p329o9;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: o9.a */
/* JADX INFO: loaded from: classes.dex */
public class BinderC9123a extends InterfaceC9156l.a {
    /* JADX INFO: renamed from: t2 */
    public static Account m37395t2(@NonNull InterfaceC9156l interfaceC9156l) {
        if (interfaceC9156l == null) {
            return null;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return interfaceC9156l.zzb();
        } catch (RemoteException unused) {
            Log.w("AccountAccessor", "Remote account accessor probably died");
            return null;
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }
}
