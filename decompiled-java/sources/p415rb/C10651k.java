package p415rb;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9175r0;
import p361p9.C9976b;

/* JADX INFO: renamed from: rb.k */
/* JADX INFO: loaded from: classes.dex */
public final class C10651k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C9175r0 c9175r0 = null;
        int iM39904w = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n != 2) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c9175r0 = (C9175r0) C9976b.m39888g(parcel, iM39902u, C9175r0.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C10650j(iM39904w, c9175r0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10650j[i10];
    }
}
