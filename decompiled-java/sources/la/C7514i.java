package la;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import p361p9.C9976b;

/* JADX INFO: renamed from: la.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7514i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        PersistableBundle persistableBundle = null;
        Boolean boolM39897p = null;
        Boolean boolM39897p2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 2) {
                persistableBundle = (PersistableBundle) C9976b.m39888g(parcel, iM39902u, PersistableBundle.CREATOR);
            } else if (iM39895n == 3) {
                boolM39897p = C9976b.m39897p(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                boolM39897p2 = C9976b.m39897p(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C7513h(strM39889h, persistableBundle, boolM39897p, boolM39897p2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7513h[i10];
    }
}
