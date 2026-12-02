package p585y7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: y7.a */
/* JADX INFO: loaded from: classes.dex */
public class C13166a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f48326a;

    /* JADX INFO: renamed from: b */
    public final String f48327b = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    public C13166a(IBinder iBinder) {
        this.f48326a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f48326a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m50374r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f48327b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final Parcel m50375s2(Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f48326a.transact(1, parcel, parcelObtain, 0);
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
