package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: renamed from: ob.fe */
/* JADX INFO: loaded from: classes.dex */
public final class C9303fe implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        ArrayList arrayListM39893l = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 1) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                arrayListM39893l = C9976b.m39893l(parcel, iM39902u, C9218ae.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9286ee(arrayListM39893l);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9286ee[i10];
    }
}
