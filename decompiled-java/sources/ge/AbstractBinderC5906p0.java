package ge;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: ge.p0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC5906p0 extends BinderC5878b0 implements InterfaceC5908q0 {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC5908q0 m26135s2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC5908q0 ? (InterfaceC5908q0) iInterfaceQueryLocalInterface : new C5904o0(iBinder);
    }
}
