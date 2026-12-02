package p292mb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationAvailability;
import p361p9.C9976b;

/* JADX INFO: renamed from: mb.s */
/* JADX INFO: loaded from: classes.dex */
public final class C8009s implements Parcelable.Creator<LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 1000;
        int iM39904w2 = 1;
        int iM39904w3 = 1;
        long jM39906y = 0;
        C8016z[] c8016zArr = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                iM39904w3 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 3) {
                jM39906y = C9976b.m39906y(parcel, iM39902u);
            } else if (iM39895n == 4) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c8016zArr = (C8016z[]) C9976b.m39892k(parcel, iM39902u, C8016z.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new LocationAvailability(iM39904w, iM39904w2, iM39904w3, jM39906y, c8016zArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability[] newArray(int i10) {
        return new LocationAvailability[i10];
    }
}
