package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1979i2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Bundle bundleM39883b = null;
        String strM39889h = null;
        boolean zM39896o = false;
        long jM39906y = 0;
        long jM39906y2 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                jM39906y = C9976b.m39906y(parcel, iM39902u);
            } else if (iM39895n == 2) {
                jM39906y2 = C9976b.m39906y(parcel, iM39902u);
            } else if (iM39895n == 3) {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            } else if (iM39895n == 7) {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            } else if (iM39895n != 8) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C1960h2(jM39906y, jM39906y2, zM39896o, bundleM39883b, strM39889h);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1960h2[i10];
    }
}
