package p292mb;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p195ib.BinderC6479o;
import p195ib.C6486v;

/* JADX INFO: renamed from: mb.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC8007q extends BinderC6479o implements InterfaceC8008r {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC8008r m32641s2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        return iInterfaceQueryLocalInterface instanceof InterfaceC8008r ? (InterfaceC8008r) iInterfaceQueryLocalInterface : new C8006p(iBinder);
    }

    @Override // p195ib.BinderC6479o
    /* JADX INFO: renamed from: r2 */
    public final boolean mo27622r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        mo27618t((Location) C6486v.m27626b(parcel, Location.CREATOR));
        return true;
    }
}
