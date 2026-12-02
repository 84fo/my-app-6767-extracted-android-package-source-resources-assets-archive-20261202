package gb;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: gb.l2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5828l2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 1) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                intent = (Intent) C9976b.m39888g(parcel, iM39902u, Intent.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C5824k2(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C5824k2[i10];
    }
}
