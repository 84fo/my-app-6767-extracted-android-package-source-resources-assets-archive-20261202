package p329o9;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p242k9.C7038b;
import p361p9.C9976b;

/* JADX INFO: renamed from: o9.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9184u0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        IBinder iBinderM39903v = null;
        C7038b c7038b = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                iBinderM39903v = C9976b.m39903v(parcel, iM39902u);
            } else if (iM39895n == 3) {
                c7038b = (C7038b) C9976b.m39888g(parcel, iM39902u, C7038b.CREATOR);
            } else if (iM39895n == 4) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                zM39896o2 = C9976b.m39896o(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9181t0(iM39904w, iBinderM39903v, c7038b, zM39896o, zM39896o2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9181t0[i10];
    }
}
