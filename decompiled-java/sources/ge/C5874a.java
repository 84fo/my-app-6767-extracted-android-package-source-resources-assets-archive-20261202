package ge;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: ge.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5874a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f22959a;

    /* JADX INFO: renamed from: b */
    public final String f22960b;

    public C5874a(IBinder iBinder, String str) {
        this.f22959a = iBinder;
        this.f22960b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f22959a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m26071r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f22960b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m26072s2(int i10, Parcel parcel) {
        try {
            this.f22959a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
