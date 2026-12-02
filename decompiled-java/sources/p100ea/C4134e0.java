package p100ea;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ea.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4134e0 implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static void m20511a(C4132d0 c4132d0, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, c4132d0.mo20510c0());
        C9977c.m39933v(parcel, 2, c4132d0.zza(), false);
        C9977c.m39933v(parcel, 3, c4132d0.zzb(), false);
        C9977c.m39933v(parcel, 4, c4132d0.zzc(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        int iM39904w = 0;
        String strM39889h3 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 3) {
                strM39889h3 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C4132d0(iM39904w, strM39889h, strM39889h3, strM39889h2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4132d0[i10];
    }
}
