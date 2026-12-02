package bb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: bb.a */
/* JADX INFO: loaded from: classes.dex */
public class C1161a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f4871a;

    /* JADX INFO: renamed from: b */
    public final String f4872b;

    public C1161a(IBinder iBinder, String str) {
        this.f4871a = iBinder;
        this.f4872b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f4871a;
    }

    /* JADX INFO: renamed from: r2 */
    public Parcel m6449r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f4872b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public void m6450s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f4871a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
