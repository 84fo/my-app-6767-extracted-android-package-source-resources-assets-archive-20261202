package p329o9;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: o9.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9164n1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C9183u c9183u = null;
        int[] iArrM39886e = null;
        int[] iArrM39886e2 = null;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        int iM39904w = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    c9183u = (C9183u) C9976b.m39888g(parcel, iM39902u, C9183u.CREATOR);
                    break;
                case 2:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 3:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 4:
                    iArrM39886e = C9976b.m39886e(parcel, iM39902u);
                    break;
                case 5:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 6:
                    iArrM39886e2 = C9976b.m39886e(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9141g(c9183u, zM39896o, zM39896o2, iArrM39886e, iM39904w, iArrM39886e2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9141g[i10];
    }
}
