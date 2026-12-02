package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3674t0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        byte[] bArrM39884c = null;
        C3637h c3637h = null;
        C3634g c3634g = null;
        C3640i c3640i = null;
        C3627e c3627e = null;
        String strM39889h3 = null;
        String strM39889h4 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 2:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    bArrM39884c = C9976b.m39884c(parcel, iM39902u);
                    break;
                case 4:
                    c3637h = (C3637h) C9976b.m39888g(parcel, iM39902u, C3637h.CREATOR);
                    break;
                case 5:
                    c3634g = (C3634g) C9976b.m39888g(parcel, iM39902u, C3634g.CREATOR);
                    break;
                case 6:
                    c3640i = (C3640i) C9976b.m39888g(parcel, iM39902u, C3640i.CREATOR);
                    break;
                case 7:
                    c3627e = (C3627e) C9976b.m39888g(parcel, iM39902u, C3627e.CREATOR);
                    break;
                case 8:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3664q(strM39889h, strM39889h2, bArrM39884c, c3637h, c3634g, c3640i, c3627e, strM39889h3, strM39889h4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3664q[i10];
    }
}
