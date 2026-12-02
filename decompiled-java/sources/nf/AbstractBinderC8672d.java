package nf;

import android.os.IBinder;
import android.os.IInterface;
import p527wa.BinderC12564w;

/* JADX INFO: renamed from: nf.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC8672d extends BinderC12564w implements InterfaceC8673e {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC8673e m35609s2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.appindexing.internal.IAppIndexingService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC8673e ? (InterfaceC8673e) iInterfaceQueryLocalInterface : new C8671c(iBinder);
    }
}
