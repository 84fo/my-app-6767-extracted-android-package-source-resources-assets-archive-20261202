package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3669r1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        byte[] bArrM39884c = null;
        byte[] bArrM39884c2 = null;
        byte[] bArrM39884c3 = null;
        byte[] bArrM39884c4 = null;
        byte[] bArrM39884c5 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 2) {
                bArrM39884c = C9976b.m39884c(parcel, iM39902u);
            } else if (iM39895n == 3) {
                bArrM39884c2 = C9976b.m39884c(parcel, iM39902u);
            } else if (iM39895n == 4) {
                bArrM39884c3 = C9976b.m39884c(parcel, iM39902u);
            } else if (iM39895n == 5) {
                bArrM39884c4 = C9976b.m39884c(parcel, iM39902u);
            } else if (iM39895n != 6) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                bArrM39884c5 = C9976b.m39884c(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3634g(bArrM39884c, bArrM39884c2, bArrM39884c3, bArrM39884c4, bArrM39884c5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3634g[i10];
    }
}
