package va;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: va.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC12020e extends BinderC12017b implements InterfaceC12021f {
    /* JADX INFO: renamed from: r2 */
    public static InterfaceC12021f m46582r2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC12021f ? (InterfaceC12021f) iInterfaceQueryLocalInterface : new C12019d(iBinder);
    }
}
