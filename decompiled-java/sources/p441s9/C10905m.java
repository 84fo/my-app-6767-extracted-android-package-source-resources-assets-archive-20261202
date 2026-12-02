package p441s9;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: s9.m */
/* JADX INFO: loaded from: classes.dex */
public final class C10905m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        Long lM39907z = null;
        Long lM39907z2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 3) {
                lM39907z = C9976b.m39907z(parcel, iM39902u);
            } else if (iM39895n == 4) {
                lM39907z2 = C9976b.m39907z(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w3 = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C10900h(iM39904w, iM39904w2, lM39907z, lM39907z2, iM39904w3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10900h[i10];
    }
}
