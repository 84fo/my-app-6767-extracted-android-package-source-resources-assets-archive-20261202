package za;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: za.a */
/* JADX INFO: loaded from: classes.dex */
public class C13765a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f50175a;

    /* JADX INFO: renamed from: b */
    public final String f50176b;

    public C13765a(IBinder iBinder, String str) {
        this.f50175a = iBinder;
        this.f50176b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f50175a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m52297r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f50176b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m52298s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f50175a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
