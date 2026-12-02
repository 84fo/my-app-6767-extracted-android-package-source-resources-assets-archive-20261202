package p455t9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p242k9.C7042d;
import p361p9.C9976b;

/* JADX INFO: renamed from: t9.f */
/* JADX INFO: loaded from: classes.dex */
public final class C11210f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        ArrayList arrayListM39893l = null;
        String strM39889h = null;
        boolean zM39896o = false;
        String strM39889h2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                arrayListM39893l = C9976b.m39893l(parcel, iM39902u, C7042d.CREATOR);
            } else if (iM39895n == 2) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 3) {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11205a(arrayListM39893l, zM39896o, strM39889h2, strM39889h);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C11205a[i10];
    }
}
