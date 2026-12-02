package gb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: gb.a */
/* JADX INFO: loaded from: classes.dex */
public class C5781a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f22822a;

    /* JADX INFO: renamed from: b */
    public final String f22823b;

    public C5781a(IBinder iBinder, String str) {
        this.f22822a = iBinder;
        this.f22823b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f22822a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m25974r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f22823b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m25975s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f22822a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
