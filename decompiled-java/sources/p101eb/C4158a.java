package p101eb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: eb.a */
/* JADX INFO: loaded from: classes.dex */
public class C4158a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f17181a;

    /* JADX INFO: renamed from: b */
    public final String f17182b;

    public C4158a(IBinder iBinder, String str) {
        this.f17181a = iBinder;
        this.f17182b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f17181a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m20542r2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f17181a.transact(i10, parcel, parcelObtain, 0);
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

    /* JADX INFO: renamed from: s2 */
    public final Parcel m20543s2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f17182b);
        return parcelObtain;
    }
}
