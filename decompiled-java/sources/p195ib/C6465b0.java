package p195ib;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: ib.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6465b0 implements Parcelable.Creator<C6463a0> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C6463a0 createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C6489y c6489y = null;
        int iM39904w = 1;
        IBinder iBinderM39903v = null;
        IBinder iBinderM39903v2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                c6489y = (C6489y) C9976b.m39888g(parcel, iM39902u, C6489y.CREATOR);
            } else if (iM39895n == 3) {
                iBinderM39903v = C9976b.m39903v(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iBinderM39903v2 = C9976b.m39903v(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C6463a0(iM39904w, c6489y, iBinderM39903v, iBinderM39903v2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C6463a0[] newArray(int i10) {
        return new C6463a0[i10];
    }
}
