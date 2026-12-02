package p100ea;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: ea.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4130c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C4143l c4143l = null;
        C4143l c4143l2 = null;
        long jM39906y = 0;
        long jM39906y2 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                jM39906y = C9976b.m39906y(parcel, iM39902u);
            } else if (iM39895n == 2) {
                jM39906y2 = C9976b.m39906y(parcel, iM39902u);
            } else if (iM39895n == 3) {
                c4143l = (C4143l) C9976b.m39888g(parcel, iM39902u, C4143l.CREATOR);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c4143l2 = (C4143l) C9976b.m39888g(parcel, iM39902u, C4143l.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C4144m(jM39906y, jM39906y2, c4143l, c4143l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4144m[i10];
    }
}
