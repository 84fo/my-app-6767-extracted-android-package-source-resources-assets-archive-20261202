package p292mb;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import p361p9.C9976b;

/* JADX INFO: renamed from: mb.x */
/* JADX INFO: loaded from: classes.dex */
public final class C8014x implements Parcelable.Creator<C8013w> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C8013w createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = BuildConfig.FLAVOR;
        String strM39889h2 = BuildConfig.FLAVOR;
        String strM39889h3 = strM39889h2;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 2) {
                strM39889h3 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C8013w(strM39889h, strM39889h2, strM39889h3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C8013w[] newArray(int i10) {
        return new C8013w[i10];
    }
}
