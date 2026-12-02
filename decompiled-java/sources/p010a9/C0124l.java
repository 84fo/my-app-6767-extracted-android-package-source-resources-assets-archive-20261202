package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: a9.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0124l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        int iM39904w = 0;
        boolean zM39896o2 = false;
        C0113a.e eVar = null;
        C0113a.b bVar = null;
        String strM39889h = null;
        C0113a.d dVar = null;
        C0113a.c cVar = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    eVar = (C0113a.e) C9976b.m39888g(parcel, iM39902u, C0113a.e.CREATOR);
                    break;
                case 2:
                    bVar = (C0113a.b) C9976b.m39888g(parcel, iM39902u, C0113a.b.CREATOR);
                    break;
                case 3:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 5:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 6:
                    dVar = (C0113a.d) C9976b.m39888g(parcel, iM39902u, C0113a.d.CREATOR);
                    break;
                case 7:
                    cVar = (C0113a.c) C9976b.m39888g(parcel, iM39902u, C0113a.c.CREATOR);
                    break;
                case 8:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C0113a(eVar, bVar, strM39889h, zM39896o, iM39904w, dVar, cVar, zM39896o2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0113a[i10];
    }
}
