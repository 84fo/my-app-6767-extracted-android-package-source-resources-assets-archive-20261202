package pa;

import android.os.Parcel;
import com.google.android.gms.common.internal.DowngradeableSafeParcel;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import com.google.android.gms.games.multiplayer.realtime.RoomEntity;

/* JADX INFO: renamed from: pa.c */
/* JADX INFO: loaded from: classes.dex */
public final class C9981c extends C9982d {
    @Override // pa.C9982d
    /* JADX INFO: renamed from: a */
    public final RoomEntity mo39940a(Parcel parcel) {
        return (GamesDowngradeableSafeParcel.m9860C3(DowngradeableSafeParcel.m9782A3()) || DowngradeableSafeParcel.m9783a(RoomEntity.class.getCanonicalName())) ? super.mo39940a(parcel) : new RoomEntity();
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return mo39940a(parcel);
    }
}
