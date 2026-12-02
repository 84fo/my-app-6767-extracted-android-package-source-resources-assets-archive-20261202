package p216jb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: jb.a */
/* JADX INFO: loaded from: classes.dex */
public class C6814a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f26241a;

    /* JADX INFO: renamed from: b */
    public final String f26242b;

    public C6814a(IBinder iBinder, String str) {
        this.f26241a = iBinder;
        this.f26242b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f26241a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m28759r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f26242b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m28760s2(int i10, Parcel parcel) {
        try {
            this.f26241a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
