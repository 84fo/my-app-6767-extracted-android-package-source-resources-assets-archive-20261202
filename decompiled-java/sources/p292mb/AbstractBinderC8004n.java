package p292mb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import p195ib.BinderC6479o;
import p195ib.C6486v;

/* JADX INFO: renamed from: mb.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC8004n extends BinderC6479o implements InterfaceC8005o {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC8005o m32640s2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof InterfaceC8005o ? (InterfaceC8005o) iInterfaceQueryLocalInterface : new C8003m(iBinder);
    }

    @Override // p195ib.BinderC6479o
    /* JADX INFO: renamed from: r2 */
    public final boolean mo27622r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            mo27617W0((LocationResult) C6486v.m27626b(parcel, LocationResult.CREATOR));
        } else {
            if (i10 != 2) {
                return false;
            }
            mo27616N((LocationAvailability) C6486v.m27626b(parcel, LocationAvailability.CREATOR));
        }
        return true;
    }
}
