package p243ka;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.internal.player.ProfileSettingsEntity;
import com.google.android.gms.games.internal.player.StockProfileImageEntity;
import p361p9.C9976b;

/* JADX INFO: renamed from: ka.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7085h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Status status = null;
        String strM39889h = null;
        StockProfileImageEntity stockProfileImageEntity = null;
        C7086i c7086i = null;
        Boolean boolM39897p = null;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        boolean zM39896o3 = false;
        boolean zM39896o4 = false;
        boolean zM39896o5 = false;
        int iM39904w = 0;
        boolean zM39896o6 = false;
        boolean zM39896o7 = false;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        boolean zM39896o8 = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    status = (Status) C9976b.m39888g(parcel, iM39902u, Status.CREATOR);
                    break;
                case 2:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 4:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 5:
                    zM39896o3 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 6:
                    stockProfileImageEntity = (StockProfileImageEntity) C9976b.m39888g(parcel, iM39902u, StockProfileImageEntity.CREATOR);
                    break;
                case 7:
                    zM39896o4 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 8:
                    zM39896o5 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 9:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 10:
                    zM39896o6 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 11:
                    zM39896o7 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 12:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 13:
                    iM39904w3 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 14:
                    zM39896o8 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 15:
                    c7086i = (C7086i) C9976b.m39888g(parcel, iM39902u, C7086i.CREATOR);
                    break;
                case 16:
                    boolM39897p = C9976b.m39897p(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new ProfileSettingsEntity(status, strM39889h, zM39896o, zM39896o2, zM39896o3, stockProfileImageEntity, zM39896o4, zM39896o5, iM39904w, zM39896o6, zM39896o7, iM39904w2, iM39904w3, zM39896o8, c7086i, boolM39897p);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ProfileSettingsEntity[i10];
    }
}
