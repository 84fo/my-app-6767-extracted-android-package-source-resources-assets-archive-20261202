package p331ob;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: ob.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9323h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Bundle bundleM39883b = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 2) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9306g0(bundleM39883b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9306g0[i10];
    }
}
