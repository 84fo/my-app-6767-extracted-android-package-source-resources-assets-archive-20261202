package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p128fb.AbstractC5075m3;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3662p0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        byte[] bArrM39884c = null;
        byte[] bArrM39884c2 = null;
        byte[] bArrM39884c3 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                bArrM39884c = C9976b.m39884c(parcel, iM39902u);
            } else if (iM39895n == 2) {
                bArrM39884c2 = C9976b.m39884c(parcel, iM39902u);
            } else if (iM39895n == 3) {
                bArrM39884c3 = C9976b.m39884c(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3659o0(bArrM39884c == null ? null : AbstractC5075m3.m23992m(bArrM39884c, 0, bArrM39884c.length), bArrM39884c2 == null ? null : AbstractC5075m3.m23992m(bArrM39884c2, 0, bArrM39884c2.length), bArrM39884c3 != null ? AbstractC5075m3.m23992m(bArrM39884c3, 0, bArrM39884c3.length) : null, iM39904w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3659o0[i10];
    }
}
