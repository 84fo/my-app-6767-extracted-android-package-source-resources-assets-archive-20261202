package p243ka;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.internal.player.MostRecentGameInfoEntity;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ka.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7080c implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static void m29602a(MostRecentGameInfoEntity mostRecentGameInfoEntity, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, mostRecentGameInfoEntity.zza(), false);
        C9977c.m39933v(parcel, 2, mostRecentGameInfoEntity.zzb(), false);
        C9977c.m39929r(parcel, 3, mostRecentGameInfoEntity.zzc());
        C9977c.m39931t(parcel, 4, mostRecentGameInfoEntity.zzd(), i10, false);
        C9977c.m39931t(parcel, 5, mostRecentGameInfoEntity.zze(), i10, false);
        C9977c.m39931t(parcel, 6, mostRecentGameInfoEntity.zzf(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        Uri uri = null;
        Uri uri2 = null;
        Uri uri3 = null;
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
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 4:
                    uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 5:
                    uri2 = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 6:
                    uri3 = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new MostRecentGameInfoEntity(strM39889h, strM39889h2, jM39906y, uri, uri2, uri3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MostRecentGameInfoEntity[i10];
    }
}
