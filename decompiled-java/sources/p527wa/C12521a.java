package p527wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: wa.a */
/* JADX INFO: loaded from: classes.dex */
public class C12521a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f45862a;

    /* JADX INFO: renamed from: b */
    public final String f45863b;

    public C12521a(IBinder iBinder, String str) {
        this.f45862a = iBinder;
        this.f45863b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f45862a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m48085r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f45863b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final Parcel m48086s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f45862a.transact(8, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: t2 */
    public final void m48087t2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f45862a.transact(7, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
