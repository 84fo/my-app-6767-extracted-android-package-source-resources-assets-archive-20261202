package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: a9.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0134v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        C0123k c0123k = null;
        String strM39889h = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                c0123k = (C0123k) C9976b.m39888g(parcel, iM39902u, C0123k.CREATOR);
            } else if (iM39895n == 2) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C0119g(c0123k, strM39889h, iM39904w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0119g[i10];
    }
}
