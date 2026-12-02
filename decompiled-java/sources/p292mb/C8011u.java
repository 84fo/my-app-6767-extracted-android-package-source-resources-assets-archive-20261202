package p292mb;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationResult;
import java.util.List;
import p361p9.C9976b;

/* JADX INFO: renamed from: mb.u */
/* JADX INFO: loaded from: classes.dex */
public final class C8011u implements Parcelable.Creator<LocationResult> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationResult createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        List<Location> listM39893l = LocationResult.f9627g;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 1) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                listM39893l = C9976b.m39893l(parcel, iM39902u, Location.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new LocationResult(listM39893l);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationResult[] newArray(int i10) {
        return new LocationResult[i10];
    }
}
