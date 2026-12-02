package p126f9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: renamed from: f9.j */
/* JADX INFO: loaded from: classes.dex */
public final class C4993j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Bundle bundleM39883b = null;
        ArrayList arrayListM39893l = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            } else if (iM39895n != 2) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                arrayListM39893l = C9976b.m39893l(parcel, iM39902u, C4988e.a.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C4988e(bundleM39883b, arrayListM39893l);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4988e[i10];
    }
}
