package p292mb;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: mb.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7992c0 implements Parcelable.Creator<C7990b0> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C7990b0 createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = true;
        long jM39906y = 50;
        float fM39900s = 0.0f;
        long jM39906y2 = Long.MAX_VALUE;
        int iM39904w = Integer.MAX_VALUE;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 2) {
                jM39906y = C9976b.m39906y(parcel, iM39902u);
            } else if (iM39895n == 3) {
                fM39900s = C9976b.m39900s(parcel, iM39902u);
            } else if (iM39895n == 4) {
                jM39906y2 = C9976b.m39906y(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C7990b0(zM39896o, jM39906y, fM39900s, jM39906y2, iM39904w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C7990b0[] newArray(int i10) {
        return new C7990b0[i10];
    }
}
