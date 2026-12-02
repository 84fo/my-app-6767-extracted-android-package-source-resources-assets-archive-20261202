package nf;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.Thing;
import p361p9.C9976b;

/* JADX INFO: renamed from: nf.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C8679k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        Bundle bundleM39883b = null;
        C8678j c8678j = null;
        String strM39889h = null;
        String strM39889h2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            } else if (iM39895n == 2) {
                c8678j = (C8678j) C9976b.m39888g(parcel, iM39902u, C8678j.CREATOR);
            } else if (iM39895n == 3) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 4) {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 1000) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new Thing(iM39904w, bundleM39883b, c8678j, strM39889h, strM39889h2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Thing[i10];
    }
}
