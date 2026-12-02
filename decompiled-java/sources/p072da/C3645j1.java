package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3645j1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        short sM39876A = 0;
        short sM39876A2 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                sM39876A = C9976b.m39876A(parcel, iM39902u);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                sM39876A2 = C9976b.m39876A(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3628e0(iM39904w, sM39876A, sM39876A2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3628e0[i10];
    }
}
