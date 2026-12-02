package p195ib;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: ib.a */
/* JADX INFO: loaded from: classes.dex */
public class C6462a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f25066a;

    /* JADX INFO: renamed from: b */
    public final String f25067b;

    public C6462a(IBinder iBinder, String str) {
        this.f25066a = iBinder;
        this.f25067b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f25066a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m27609r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f25067b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m27610s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f25066a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
