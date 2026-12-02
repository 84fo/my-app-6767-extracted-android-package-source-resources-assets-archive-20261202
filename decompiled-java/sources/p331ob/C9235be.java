package p331ob;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: ob.be */
/* JADX INFO: loaded from: classes.dex */
public final class C9235be implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        byte[] bArrM39884c = null;
        String strM39889h = null;
        Bundle bundleM39883b = null;
        String strM39889h2 = null;
        long jM39906y = 0;
        long jM39906y2 = 0;
        int iM39904w = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 2:
                    bArrM39884c = C9976b.m39884c(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    bundleM39883b = C9976b.m39883b(parcel, iM39902u);
                    break;
                case 5:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 6:
                    jM39906y2 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 7:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9218ae(jM39906y, bArrM39884c, strM39889h, bundleM39883b, iM39904w, jM39906y2, strM39889h2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9218ae[i10];
    }
}
