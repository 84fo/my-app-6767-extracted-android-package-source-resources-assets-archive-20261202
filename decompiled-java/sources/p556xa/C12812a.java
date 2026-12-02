package p556xa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: xa.a */
/* JADX INFO: loaded from: classes.dex */
public class C12812a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f47046a;

    /* JADX INFO: renamed from: b */
    public final String f47047b = "com.google.android.gms.appset.internal.IAppSetService";

    public C12812a(IBinder iBinder, String str) {
        this.f47046a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f47046a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m49093r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f47047b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m49094s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f47046a.transact(1, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
