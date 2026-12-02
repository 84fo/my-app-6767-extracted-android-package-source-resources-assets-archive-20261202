package ga;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.event.EventEntity;
import p361p9.C9976b;

/* JADX INFO: renamed from: ga.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5780b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        String strM39889h = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        Uri uri = null;
        String strM39889h4 = null;
        PlayerEntity playerEntity = null;
        String strM39889h5 = null;
        long jM39906y = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 2:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 5:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 6:
                    playerEntity = (PlayerEntity) C9976b.m39888g(parcel, iM39902u, PlayerEntity.CREATOR);
                    break;
                case 7:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 8:
                    strM39889h5 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new EventEntity(strM39889h, strM39889h2, strM39889h3, uri, strM39889h4, playerEntity, jM39906y, strM39889h5, zM39896o);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new EventEntity[i10];
    }
}
