package qa;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.snapshot.SnapshotContentsEntity;
import com.google.android.gms.games.snapshot.SnapshotEntity;
import com.google.android.gms.games.snapshot.SnapshotMetadataEntity;
import p361p9.C9976b;

/* JADX INFO: renamed from: qa.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10256e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        SnapshotMetadataEntity snapshotMetadataEntity = null;
        SnapshotContentsEntity snapshotContentsEntity = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                snapshotMetadataEntity = (SnapshotMetadataEntity) C9976b.m39888g(parcel, iM39902u, SnapshotMetadataEntity.CREATOR);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                snapshotContentsEntity = (SnapshotContentsEntity) C9976b.m39888g(parcel, iM39902u, SnapshotContentsEntity.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new SnapshotEntity(snapshotMetadataEntity, snapshotContentsEntity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SnapshotEntity[i10];
    }
}
