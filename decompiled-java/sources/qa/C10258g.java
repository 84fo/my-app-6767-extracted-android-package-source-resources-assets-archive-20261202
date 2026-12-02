package qa;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.snapshot.SnapshotMetadataEntity;
import p361p9.C9976b;

/* JADX INFO: renamed from: qa.g */
/* JADX INFO: loaded from: classes.dex */
public final class C10258g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        GameEntity gameEntity = null;
        PlayerEntity playerEntity = null;
        String strM39889h = null;
        Uri uri = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        String strM39889h4 = null;
        String strM39889h5 = null;
        String strM39889h6 = null;
        long jM39906y = 0;
        long jM39906y2 = 0;
        long jM39906y3 = 0;
        boolean zM39896o = false;
        float fM39900s = 0.0f;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    gameEntity = (GameEntity) C9976b.m39888g(parcel, iM39902u, GameEntity.CREATOR);
                    break;
                case 2:
                    playerEntity = (PlayerEntity) C9976b.m39888g(parcel, iM39902u, PlayerEntity.CREATOR);
                    break;
                case 3:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
                case 5:
                    uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 6:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 7:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 10:
                    jM39906y2 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 11:
                    fM39900s = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 12:
                    strM39889h5 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 13:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 14:
                    jM39906y3 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 15:
                    strM39889h6 = C9976b.m39889h(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new SnapshotMetadataEntity(gameEntity, playerEntity, strM39889h, uri, strM39889h2, strM39889h3, strM39889h4, jM39906y, jM39906y2, fM39900s, strM39889h5, zM39896o, jM39906y3, strM39889h6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SnapshotMetadataEntity[i10];
    }
}
