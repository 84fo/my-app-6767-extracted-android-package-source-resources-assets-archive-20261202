package p329o9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p101eb.BinderC4171n;
import p101eb.C4172o;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: o9.x1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC9194x1 extends BinderC4171n implements InterfaceC9197y1 {
    public AbstractBinderC9194x1() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    /* JADX INFO: renamed from: s2 */
    public static InterfaceC9197y1 m37542s2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9197y1 ? (InterfaceC9197y1) iInterfaceQueryLocalInterface : new C9191w1(iBinder);
    }

    @Override // p101eb.BinderC4171n
    /* JADX INFO: renamed from: r2 */
    public final boolean mo20562r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            InterfaceC13762a interfaceC13762aZzd = zzd();
            parcel2.writeNoException();
            C4172o.m20566d(parcel2, interfaceC13762aZzd);
        } else {
            if (i10 != 2) {
                return false;
            }
            int iZze = zze();
            parcel2.writeNoException();
            parcel2.writeInt(iZze);
        }
        return true;
    }
}
