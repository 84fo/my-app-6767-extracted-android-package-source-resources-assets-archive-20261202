package p619zd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: zd.a */
/* JADX INFO: loaded from: classes2.dex */
public class C13801a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f50216a;

    /* JADX INFO: renamed from: b */
    public final String f50217b = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    public C13801a(IBinder iBinder, String str) {
        this.f50216a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f50216a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m52321r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f50217b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m52322s2(int i10, Parcel parcel) {
        try {
            this.f50216a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
