package va;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: va.a */
/* JADX INFO: loaded from: classes.dex */
public class C12016a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f44031a;

    /* JADX INFO: renamed from: b */
    public final String f44032b = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

    public C12016a(IBinder iBinder, String str) {
        this.f44031a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f44031a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m46577r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f44032b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final Parcel m46578s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f44031a.transact(i10, parcel, parcelObtain, 0);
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
}
