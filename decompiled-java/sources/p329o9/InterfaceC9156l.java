package p329o9;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.NonNull;
import p101eb.BinderC4171n;

/* JADX INFO: renamed from: o9.l */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9156l extends IInterface {

    /* JADX INFO: renamed from: o9.l$a */
    public static abstract class a extends BinderC4171n implements InterfaceC9156l {
        @NonNull
        /* JADX INFO: renamed from: s2 */
        public static InterfaceC9156l m37467s2(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof InterfaceC9156l ? (InterfaceC9156l) iInterfaceQueryLocalInterface : new C9188v1(iBinder);
        }
    }

    @NonNull
    Account zzb();
}
