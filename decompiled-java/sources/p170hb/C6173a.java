package p170hb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: hb.a */
/* JADX INFO: loaded from: classes.dex */
public class C6173a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f23534a;

    /* JADX INFO: renamed from: b */
    public final String f23535b;

    public C6173a(IBinder iBinder, String str) {
        this.f23534a = iBinder;
        this.f23535b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f23534a;
    }

    /* JADX INFO: renamed from: r2 */
    public Parcel m26784r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f23535b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public void m26785s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f23534a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
