package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: ob.j */
/* JADX INFO: loaded from: classes.dex */
public final class C9355j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        C9236bf c9236bf = null;
        String strM39889h3 = null;
        C9340i0 c9340i0 = null;
        C9340i0 c9340i1 = null;
        C9340i0 c9340i2 = null;
        long jM39906y = 0;
        long jM39906y2 = 0;
        long jM39906y3 = 0;
        boolean zM39896o = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 2:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    c9236bf = (C9236bf) C9976b.m39888g(parcel, iM39902u, C9236bf.CREATOR);
                    break;
                case 5:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 6:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 7:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    c9340i0 = (C9340i0) C9976b.m39888g(parcel, iM39902u, C9340i0.CREATOR);
                    break;
                case 9:
                    jM39906y2 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 10:
                    c9340i1 = (C9340i0) C9976b.m39888g(parcel, iM39902u, C9340i0.CREATOR);
                    break;
                case 11:
                    jM39906y3 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 12:
                    c9340i2 = (C9340i0) C9976b.m39888g(parcel, iM39902u, C9340i0.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9339i(strM39889h, strM39889h2, c9236bf, jM39906y, zM39896o, strM39889h3, c9340i0, jM39906y2, c9340i1, jM39906y3, c9340i2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9339i[i10];
    }
}
