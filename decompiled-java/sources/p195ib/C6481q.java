package p195ib;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.List;
import p329o9.C9135e;
import p361p9.C9976b;

/* JADX INFO: renamed from: ib.q */
/* JADX INFO: loaded from: classes.dex */
public final class C6481q implements Parcelable.Creator<C6480p> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C6480p createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        List<C9135e> listM39893l = C6480p.f25084q;
        LocationRequest locationRequest = null;
        String strM39889h = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        boolean zM39896o3 = false;
        boolean zM39896o4 = false;
        boolean zM39896o5 = false;
        long jM39906y = Long.MAX_VALUE;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n != 1) {
                switch (iM39895n) {
                    case 5:
                        listM39893l = C9976b.m39893l(parcel, iM39902u, C9135e.CREATOR);
                        break;
                    case 6:
                        strM39889h = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 7:
                        zM39896o = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 8:
                        zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 9:
                        zM39896o3 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 10:
                        strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 11:
                        zM39896o4 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 12:
                        zM39896o5 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 13:
                        strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 14:
                        jM39906y = C9976b.m39906y(parcel, iM39902u);
                        break;
                    default:
                        C9976b.m39878C(parcel, iM39902u);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) C9976b.m39888g(parcel, iM39902u, LocationRequest.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C6480p(locationRequest, listM39893l, strM39889h, zM39896o, zM39896o2, zM39896o3, strM39889h2, zM39896o4, zM39896o5, strM39889h3, jM39906y);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C6480p[] newArray(int i10) {
        return new C6480p[i10];
    }
}
