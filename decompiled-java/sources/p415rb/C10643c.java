package p415rb;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: rb.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10643c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Intent intent = null;
        int iM39904w = 0;
        int iM39904w2 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                intent = (Intent) C9976b.m39888g(parcel, iM39902u, Intent.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C10642b(iM39904w, iM39904w2, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10642b[i10];
    }
}
