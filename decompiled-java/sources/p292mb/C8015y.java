package p292mb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: renamed from: mb.y */
/* JADX INFO: loaded from: classes.dex */
public final class C8015y implements Parcelable.Creator<LocationSettingsRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationSettingsRequest createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        ArrayList arrayListM39893l = null;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        C8013w c8013w = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                arrayListM39893l = C9976b.m39893l(parcel, iM39902u, LocationRequest.CREATOR);
            } else if (iM39895n == 2) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 3) {
                zM39896o2 = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c8013w = (C8013w) C9976b.m39888g(parcel, iM39902u, C8013w.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new LocationSettingsRequest(arrayListM39893l, zM39896o, zM39896o2, c8013w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationSettingsRequest[] newArray(int i10) {
        return new LocationSettingsRequest[i10];
    }
}
