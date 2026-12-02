package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9356j0 implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static void m37970a(C9340i0 c9340i0, Parcel parcel, int i10) {
        String str = c9340i0.f35507f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, str, false);
        C9977c.m39931t(parcel, 3, c9340i0.f35508g, i10, false);
        C9977c.m39933v(parcel, 4, c9340i0.f35509h, false);
        C9977c.m39929r(parcel, 5, c9340i0.f35510i);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        long jM39906y = 0;
        String strM39889h = null;
        C9306g0 c9306g0 = null;
        String strM39889h2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 2) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 3) {
                c9306g0 = (C9306g0) C9976b.m39888g(parcel, iM39902u, C9306g0.CREATOR);
            } else if (iM39895n == 4) {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                jM39906y = C9976b.m39906y(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9340i0(strM39889h, c9306g0, strM39889h2, jM39906y);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9340i0[i10];
    }
}
