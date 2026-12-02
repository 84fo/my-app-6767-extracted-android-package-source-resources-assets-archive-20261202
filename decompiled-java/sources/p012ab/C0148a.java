package p012ab;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: ab.a */
/* JADX INFO: loaded from: classes.dex */
public class C0148a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f475a;

    /* JADX INFO: renamed from: b */
    public final String f476b = "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";

    public C0148a(IBinder iBinder, String str) {
        this.f475a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f475a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m441r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f476b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m442s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f475a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
