package p292mb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import p361p9.C9976b;

/* JADX INFO: renamed from: mb.t */
/* JADX INFO: loaded from: classes.dex */
public final class C8010t implements Parcelable.Creator<LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 102;
        long jM39906y = 3600000;
        long jM39906y2 = 600000;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        long jM39906y3 = Long.MAX_VALUE;
        int iM39904w2 = Integer.MAX_VALUE;
        float fM39900s = 0.0f;
        long jM39906y4 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 3:
                    jM39906y2 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 4:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 5:
                    jM39906y3 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 6:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 7:
                    fM39900s = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 8:
                    jM39906y4 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 9:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new LocationRequest(iM39904w, jM39906y, jM39906y2, zM39896o, jM39906y3, iM39904w2, fM39900s, jM39906y4, zM39896o2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest[] newArray(int i10) {
        return new LocationRequest[i10];
    }
}
