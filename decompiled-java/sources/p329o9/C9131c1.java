package p329o9;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: o9.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9131c1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 3) {
                zM39896o2 = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 4) {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w3 = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9183u(iM39904w, zM39896o, zM39896o2, iM39904w2, iM39904w3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9183u[i10];
    }
}
