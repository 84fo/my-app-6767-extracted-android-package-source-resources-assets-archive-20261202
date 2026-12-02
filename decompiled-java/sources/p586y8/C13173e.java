package p586y8;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: y8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13173e implements Parcelable.Creator<C13172d> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C13172d createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 2) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C13172d(strM39889h, strM39889h2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C13172d[] newArray(int i10) {
        return new C13172d[i10];
    }
}
