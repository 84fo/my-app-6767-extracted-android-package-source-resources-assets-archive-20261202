package p329o9;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p101eb.BinderC4171n;
import p101eb.C4172o;

/* JADX INFO: renamed from: o9.z1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC9200z1 extends BinderC4171n implements InterfaceC9159m {
    public AbstractBinderC9200z1() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // p101eb.BinderC4171n
    /* JADX INFO: renamed from: r2 */
    public final boolean mo20562r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            int i12 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) C4172o.m20564b(parcel, Bundle.CREATOR);
            C4172o.m20567e(parcel);
            mo37442Z(i12, strongBinder, bundle);
        } else if (i10 == 2) {
            int i13 = parcel.readInt();
            Bundle bundle2 = (Bundle) C4172o.m20564b(parcel, Bundle.CREATOR);
            C4172o.m20567e(parcel);
            mo37443i(i13, bundle2);
        } else {
            if (i10 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            C9158l1 c9158l1 = (C9158l1) C4172o.m20564b(parcel, C9158l1.CREATOR);
            C4172o.m20567e(parcel);
            mo37441T1(i14, strongBinder2, c9158l1);
        }
        parcel2.writeNoException();
        return true;
    }
}
