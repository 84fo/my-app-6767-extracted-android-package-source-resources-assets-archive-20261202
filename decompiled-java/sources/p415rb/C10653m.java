package p415rb;

import android.os.Parcel;
import android.os.Parcelable;
import p242k9.C7038b;
import p329o9.C9181t0;
import p361p9.C9976b;

/* JADX INFO: renamed from: rb.m */
/* JADX INFO: loaded from: classes.dex */
public final class C10653m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C7038b c7038b = null;
        int iM39904w = 0;
        C9181t0 c9181t0 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                c7038b = (C7038b) C9976b.m39888g(parcel, iM39902u, C7038b.CREATOR);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c9181t0 = (C9181t0) C9976b.m39888g(parcel, iM39902u, C9181t0.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C10652l(iM39904w, c7038b, c9181t0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10652l[i10];
    }
}
