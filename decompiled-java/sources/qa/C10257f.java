package qa;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.games.snapshot.SnapshotMetadataChangeEntity;
import p361p9.C9976b;

/* JADX INFO: renamed from: qa.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10257f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        Long lM39907z = null;
        BitmapTeleporter bitmapTeleporter = null;
        Uri uri = null;
        Long lM39907z2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 2) {
                lM39907z = C9976b.m39907z(parcel, iM39902u);
            } else if (iM39895n == 4) {
                uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
            } else if (iM39895n == 5) {
                bitmapTeleporter = (BitmapTeleporter) C9976b.m39888g(parcel, iM39902u, BitmapTeleporter.CREATOR);
            } else if (iM39895n != 6) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                lM39907z2 = C9976b.m39907z(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new SnapshotMetadataChangeEntity(strM39889h, lM39907z, bitmapTeleporter, uri, lM39907z2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SnapshotMetadataChangeEntity[i10];
    }
}
