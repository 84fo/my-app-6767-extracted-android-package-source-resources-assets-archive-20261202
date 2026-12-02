package p330oa;

import android.os.Parcel;
import com.google.android.gms.common.internal.DowngradeableSafeParcel;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import com.google.android.gms.games.multiplayer.ParticipantEntity;

/* JADX INFO: renamed from: oa.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9201a extends C9202b {
    @Override // p330oa.C9202b
    /* JADX INFO: renamed from: a */
    public final ParticipantEntity mo37549a(Parcel parcel) {
        return (GamesDowngradeableSafeParcel.m9860C3(DowngradeableSafeParcel.m9782A3()) || DowngradeableSafeParcel.m9783a(ParticipantEntity.class.getCanonicalName())) ? super.mo37549a(parcel) : new ParticipantEntity();
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return mo37549a(parcel);
    }
}
