package p243ka;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.games.internal.player.StockProfileImageEntity;
import p361p9.C9976b;

/* JADX INFO: renamed from: ka.k */
/* JADX INFO: loaded from: classes.dex */
public final class C7088k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = BuildConfig.FLAVOR;
        String strM39889h2 = null;
        Uri uri = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 2) {
                uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new StockProfileImageEntity(strM39889h2, uri, strM39889h);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new StockProfileImageEntity[i10];
    }
}
