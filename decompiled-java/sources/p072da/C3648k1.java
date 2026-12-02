package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3648k1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C3624d0 c3624d0 = null;
        C3657n1 c3657n1 = null;
        C3631f c3631f = null;
        C3663p1 c3663p1 = null;
        String strM39889h = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                c3624d0 = (C3624d0) C9976b.m39888g(parcel, iM39902u, C3624d0.CREATOR);
            } else if (iM39895n == 2) {
                c3657n1 = (C3657n1) C9976b.m39888g(parcel, iM39902u, C3657n1.CREATOR);
            } else if (iM39895n == 3) {
                c3631f = (C3631f) C9976b.m39888g(parcel, iM39902u, C3631f.CREATOR);
            } else if (iM39895n == 4) {
                c3663p1 = (C3663p1) C9976b.m39888g(parcel, iM39902u, C3663p1.CREATOR);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3627e(c3624d0, c3657n1, c3631f, c3663p1, strM39889h);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3627e[i10];
    }
}
