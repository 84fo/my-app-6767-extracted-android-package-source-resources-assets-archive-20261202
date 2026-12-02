package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p128fb.AbstractC5075m3;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3666q1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        byte[] bArrM39884c = null;
        boolean zM39896o = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n != 2) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                bArrM39884c = C9976b.m39884c(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3663p1(zM39896o, bArrM39884c != null ? AbstractC5075m3.m23992m(bArrM39884c, 0, bArrM39884c.length) : null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3663p1[i10];
    }
}
