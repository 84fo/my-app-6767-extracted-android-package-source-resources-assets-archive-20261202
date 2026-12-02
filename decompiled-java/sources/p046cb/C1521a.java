package p046cb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: cb.a */
/* JADX INFO: loaded from: classes.dex */
public class C1521a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f6411a;

    /* JADX INFO: renamed from: b */
    public final String f6412b;

    public C1521a(IBinder iBinder, String str) {
        this.f6411a = iBinder;
        this.f6412b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f6411a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m8239r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f6412b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m8240s2(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f6411a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: t2 */
    public final void m8241t2(int i10, Parcel parcel) {
        try {
            this.f6411a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
