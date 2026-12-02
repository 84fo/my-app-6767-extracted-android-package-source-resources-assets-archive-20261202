package ge;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: ge.k0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC5896k0 extends BinderC5878b0 implements InterfaceC5898l0 {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC5898l0 m26118s2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC5898l0 ? (InterfaceC5898l0) iInterfaceQueryLocalInterface : new C5894j0(iBinder);
    }
}
