package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: a9.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0131s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        boolean zM39896o = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n != 2) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C0113a.c(zM39896o, strM39889h);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0113a.c[i10];
    }
}
