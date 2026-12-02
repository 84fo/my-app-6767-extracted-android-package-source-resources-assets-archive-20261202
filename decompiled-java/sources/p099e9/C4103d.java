package p099e9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: e9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4103d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Bundle bundleM39883b = null;
        int iM39904w = 0;
        int iM39904w2 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C4100a(iM39904w, iM39904w2, bundleM39883b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4100a[i10];
    }
}
