package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.cf */
/* JADX INFO: loaded from: classes.dex */
public final class C9253cf implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static void m37686a(C9236bf c9236bf, Parcel parcel, int i10) {
        int i11 = c9236bf.f35051f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39933v(parcel, 2, c9236bf.f35052g, false);
        C9977c.m39929r(parcel, 3, c9236bf.f35053h);
        C9977c.m39930s(parcel, 4, c9236bf.f35054i, false);
        C9977c.m39923l(parcel, 5, null, false);
        C9977c.m39933v(parcel, 6, c9236bf.f35055j, false);
        C9977c.m39933v(parcel, 7, c9236bf.f35056k, false);
        C9977c.m39921j(parcel, 8, c9236bf.f35057l, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        Long lM39907z = null;
        Float fM39901t = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        Double dM39899r = null;
        long jM39906y = 0;
        int iM39904w = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 4:
                    lM39907z = C9976b.m39907z(parcel, iM39902u);
                    break;
                case 5:
                    fM39901t = C9976b.m39901t(parcel, iM39902u);
                    break;
                case 6:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 7:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    dM39899r = C9976b.m39899r(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9236bf(iM39904w, strM39889h, jM39906y, lM39907z, fM39901t, strM39889h2, strM39889h3, dM39899r);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9236bf[i10];
    }
}
