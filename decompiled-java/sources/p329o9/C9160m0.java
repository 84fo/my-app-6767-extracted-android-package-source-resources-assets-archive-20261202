package p329o9;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: o9.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9160m0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = -1;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        int iM39904w4 = 0;
        int iM39904w5 = 0;
        String strM39889h = null;
        String strM39889h2 = null;
        long jM39906y = 0;
        long jM39906y2 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    iM39904w3 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 3:
                    iM39904w4 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 4:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 5:
                    jM39906y2 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 6:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 7:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    iM39904w5 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 9:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9168p(iM39904w2, iM39904w3, iM39904w4, jM39906y, jM39906y2, strM39889h, strM39889h2, iM39904w5, iM39904w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9168p[i10];
    }
}
