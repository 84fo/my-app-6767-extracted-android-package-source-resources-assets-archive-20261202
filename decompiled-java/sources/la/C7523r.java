package la;

import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: la.r */
/* JADX INFO: loaded from: classes.dex */
public final class C7523r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        ComponentName componentName = null;
        String strM39889h2 = null;
        int iM39904w = 0;
        long jM39906y = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                jM39906y = C9976b.m39906y(parcel, iM39902u);
            } else if (iM39895n == 2) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 3) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 4) {
                componentName = (ComponentName) C9976b.m39888g(parcel, iM39902u, ComponentName.CREATOR);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C7522q(jM39906y, strM39889h, iM39904w, componentName, strM39889h2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7522q[i10];
    }
}
