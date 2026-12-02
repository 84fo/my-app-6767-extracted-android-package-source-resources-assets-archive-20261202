package p292mb;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: mb.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7988a0 implements Parcelable.Creator<C8016z> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C8016z createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 1;
        int iM39904w2 = 1;
        long jM39906y = -1;
        long jM39906y2 = -1;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 3) {
                jM39906y = C9976b.m39906y(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                jM39906y2 = C9976b.m39906y(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C8016z(iM39904w, iM39904w2, jM39906y, jM39906y2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C8016z[] newArray(int i10) {
        return new C8016z[i10];
    }
}
