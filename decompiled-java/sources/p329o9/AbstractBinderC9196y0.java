package p329o9;

import android.os.IBinder;
import android.os.IInterface;
import p101eb.BinderC4171n;

/* JADX INFO: renamed from: o9.y0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC9196y0 extends BinderC4171n implements InterfaceC9199z0 {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC9199z0 m37544s2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9199z0 ? (InterfaceC9199z0) iInterfaceQueryLocalInterface : new C9193x0(iBinder);
    }
}
