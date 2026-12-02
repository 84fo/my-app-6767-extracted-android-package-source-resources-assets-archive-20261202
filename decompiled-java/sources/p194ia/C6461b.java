package p194ia;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.internal.experience.ExperienceEventEntity;
import p361p9.C9976b;

/* JADX INFO: renamed from: ia.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6461b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        int iM39904w2 = 0;
        long jM39906y = 0;
        long jM39906y2 = 0;
        long jM39906y3 = 0;
        String strM39889h = null;
        GameEntity gameEntity = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        String strM39889h4 = null;
        Uri uri = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 2:
                    gameEntity = (GameEntity) C9976b.m39888g(parcel, iM39902u, GameEntity.CREATOR);
                    break;
                case 3:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 6:
                    uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 7:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 8:
                    jM39906y2 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 9:
                    jM39906y3 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 10:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 11:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new ExperienceEventEntity(strM39889h, gameEntity, strM39889h2, strM39889h3, strM39889h4, uri, jM39906y, jM39906y2, jM39906y3, iM39904w, iM39904w2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ExperienceEventEntity[i10];
    }
}
