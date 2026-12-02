package sa;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: sa.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10907b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean[] zArrM39882a = null;
        boolean[] zArrM39882a2 = null;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        boolean zM39896o3 = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 2) {
                zM39896o2 = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 3) {
                zM39896o3 = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 4) {
                zArrM39882a = C9976b.m39882a(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                zArrM39882a2 = C9976b.m39882a(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C10906a(zM39896o, zM39896o2, zM39896o3, zArrM39882a, zArrM39882a2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10906a[i10];
    }
}
