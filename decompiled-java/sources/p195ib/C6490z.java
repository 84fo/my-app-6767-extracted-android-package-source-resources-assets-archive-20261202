package p195ib;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p292mb.C7990b0;
import p329o9.C9135e;
import p361p9.C9976b;

/* JADX INFO: renamed from: ib.z */
/* JADX INFO: loaded from: classes.dex */
public final class C6490z implements Parcelable.Creator<C6489y> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C6489y createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C7990b0 c7990b0 = C6489y.f25107j;
        List<C9135e> listM39893l = C6489y.f25106i;
        String strM39889h = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                c7990b0 = (C7990b0) C9976b.m39888g(parcel, iM39902u, C7990b0.CREATOR);
            } else if (iM39895n == 2) {
                listM39893l = C9976b.m39893l(parcel, iM39902u, C9135e.CREATOR);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C6489y(c7990b0, listM39893l, strM39889h);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C6489y[] newArray(int i10) {
        return new C6489y[i10];
    }
}
