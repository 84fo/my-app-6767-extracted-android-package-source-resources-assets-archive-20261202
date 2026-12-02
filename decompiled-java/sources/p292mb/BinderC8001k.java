package p292mb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p195ib.BinderC6479o;

/* JADX INFO: renamed from: mb.k */
/* JADX INFO: loaded from: classes.dex */
public class BinderC8001k extends BinderC6479o implements InterfaceC8002l {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC8002l m32639s2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
        return iInterfaceQueryLocalInterface instanceof InterfaceC8002l ? (InterfaceC8002l) iInterfaceQueryLocalInterface : new C8000j(iBinder);
    }

    @Override // p195ib.BinderC6479o
    /* JADX INFO: renamed from: r2 */
    public final boolean mo27622r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        throw null;
    }
}
