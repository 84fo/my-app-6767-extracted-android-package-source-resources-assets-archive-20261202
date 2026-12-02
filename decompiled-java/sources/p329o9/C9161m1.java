package p329o9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p242k9.C7042d;
import p361p9.C9976b;

/* JADX INFO: renamed from: o9.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9161m1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Bundle bundleM39883b = null;
        C9141g c9141g = null;
        int iM39904w = 0;
        C7042d[] c7042dArr = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            } else if (iM39895n == 2) {
                c7042dArr = (C7042d[]) C9976b.m39892k(parcel, iM39902u, C7042d.CREATOR);
            } else if (iM39895n == 3) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c9141g = (C9141g) C9976b.m39888g(parcel, iM39902u, C9141g.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9158l1(bundleM39883b, c7042dArr, iM39904w, c9141g);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9158l1[i10];
    }
}
