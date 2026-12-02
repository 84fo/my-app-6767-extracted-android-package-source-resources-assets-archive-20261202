package nf;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: nf.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C8674f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        int iM39904w = 0;
        String strM39889h = null;
        Bundle bundleM39883b = null;
        Bundle bundleM39883b2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 2) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 3) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 4) {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                bundleM39883b2 = C9976b.m39883b(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C8678j(zM39896o, iM39904w, strM39889h, bundleM39883b, bundleM39883b2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C8678j[i10];
    }
}
