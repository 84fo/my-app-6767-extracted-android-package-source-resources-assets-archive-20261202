package p414ra;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.stats.PlayerStatsEntity;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ra.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10640b implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static void m42023a(PlayerStatsEntity playerStatsEntity, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39922k(parcel, 1, playerStatsEntity.mo9945y3());
        C9977c.m39922k(parcel, 2, playerStatsEntity.mo9936I());
        C9977c.m39925n(parcel, 3, playerStatsEntity.mo9944v1());
        C9977c.m39925n(parcel, 4, playerStatsEntity.mo9939P0());
        C9977c.m39925n(parcel, 5, playerStatsEntity.mo9940W1());
        C9977c.m39922k(parcel, 6, playerStatsEntity.mo9937K0());
        C9977c.m39922k(parcel, 7, playerStatsEntity.mo9941b0());
        C9977c.m39917f(parcel, 8, playerStatsEntity.m9935A3(), false);
        C9977c.m39922k(parcel, 9, playerStatsEntity.mo9938M0());
        C9977c.m39922k(parcel, 10, playerStatsEntity.mo9943k3());
        C9977c.m39922k(parcel, 11, playerStatsEntity.mo9942f2());
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        float fM39900s = 0.0f;
        float fM39900s2 = 0.0f;
        float fM39900s3 = 0.0f;
        float fM39900s4 = 0.0f;
        float fM39900s5 = 0.0f;
        float fM39900s6 = 0.0f;
        float fM39900s7 = 0.0f;
        Bundle bundleM39883b = null;
        int iM39904w = 0;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    fM39900s = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 2:
                    fM39900s2 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 3:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 4:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 5:
                    iM39904w3 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 6:
                    fM39900s3 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 7:
                    fM39900s4 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 8:
                    bundleM39883b = C9976b.m39883b(parcel, iM39902u);
                    break;
                case 9:
                    fM39900s5 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 10:
                    fM39900s6 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 11:
                    fM39900s7 = C9976b.m39900s(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new PlayerStatsEntity(fM39900s, fM39900s2, iM39904w, iM39904w2, iM39904w3, fM39900s3, fM39900s4, bundleM39883b, fM39900s5, fM39900s6, fM39900s7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PlayerStatsEntity[i10];
    }
}
