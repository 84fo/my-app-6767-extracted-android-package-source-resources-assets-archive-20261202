package p215ja;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.internal.game.ScreenshotEntity;
import p361p9.C9976b;

/* JADX INFO: renamed from: ja.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6813d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        Uri uri = null;
        int iM39904w2 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
            } else if (iM39895n == 2) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new ScreenshotEntity(uri, iM39904w, iM39904w2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ScreenshotEntity[i10];
    }
}
