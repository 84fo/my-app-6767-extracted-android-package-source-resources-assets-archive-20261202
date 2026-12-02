package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3689y0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        byte[] bArrM39884c = null;
        String strM39889h = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 2) {
                bArrM39884c = C9976b.m39884c(parcel, iM39902u);
            } else if (iM39895n == 3) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 4) {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h3 = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3682w(bArrM39884c, strM39889h, strM39889h2, strM39889h3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3682w[i10];
    }
}
