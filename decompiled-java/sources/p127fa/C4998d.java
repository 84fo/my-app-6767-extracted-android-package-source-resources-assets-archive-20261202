package p127fa;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.achievement.AchievementEntity;
import com.google.mlkit.common.MlKitException;
import p361p9.C9976b;

/* JADX INFO: renamed from: fa.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4998d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        Uri uri = null;
        String strM39889h4 = null;
        Uri uri2 = null;
        String strM39889h5 = null;
        String strM39889h6 = null;
        PlayerEntity playerEntity = null;
        String strM39889h7 = null;
        String strM39889h8 = null;
        float fM39900s = -1.0f;
        long jM39906y = 0;
        long jM39906y2 = 0;
        int iM39904w = 0;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        int iM39904w4 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 2:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 6:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 7:
                    uri2 = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 8:
                    strM39889h5 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 10:
                    strM39889h6 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 11:
                    playerEntity = (PlayerEntity) C9976b.m39888g(parcel, iM39902u, PlayerEntity.CREATOR);
                    break;
                case 12:
                    iM39904w3 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 13:
                    iM39904w4 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 14:
                    strM39889h7 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 15:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 16:
                    jM39906y2 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 17:
                    fM39900s = C9976b.m39900s(parcel, iM39902u);
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    strM39889h8 = C9976b.m39889h(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new AchievementEntity(strM39889h, iM39904w, strM39889h2, strM39889h3, uri, strM39889h4, uri2, strM39889h5, iM39904w2, strM39889h6, playerEntity, iM39904w3, iM39904w4, strM39889h7, jM39906y, jM39906y2, fM39900s, strM39889h8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new AchievementEntity[i10];
    }
}
