package p242k9;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: k9.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7057k0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        String strM39889h = null;
        IBinder iBinderM39903v = null;
        boolean zM39896o2 = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 2) {
                iBinderM39903v = C9976b.m39903v(parcel, iM39902u);
            } else if (iM39895n == 3) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                zM39896o2 = C9976b.m39896o(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C7055j0(strM39889h, iBinderM39903v, zM39896o, zM39896o2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7055j0[i10];
    }
}
