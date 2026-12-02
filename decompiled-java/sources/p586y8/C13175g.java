package p586y8;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: y8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C13175g implements Parcelable.Creator<C13174f> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C13174f createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        int iM39904w = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 2) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C13174f(strM39889h, iM39904w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C13174f[] newArray(int i10) {
        return new C13174f[i10];
    }
}
