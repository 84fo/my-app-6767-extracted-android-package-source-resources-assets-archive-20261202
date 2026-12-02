package de;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: de.j0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC3736j0 extends BinderC3731h1 implements InterfaceC3739k0 {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC3739k0 m19334s2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC3739k0 ? (InterfaceC3739k0) iInterfaceQueryLocalInterface : new C3733i0(iBinder);
    }
}
