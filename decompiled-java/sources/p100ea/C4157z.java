package p100ea;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.internal.DowngradeableSafeParcel;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;

/* JADX INFO: renamed from: ea.z */
/* JADX INFO: loaded from: classes.dex */
public final class C4157z extends C4126a0 {
    @Override // p100ea.C4126a0
    /* JADX INFO: renamed from: a */
    public final PlayerEntity mo20503a(Parcel parcel) {
        if (GamesDowngradeableSafeParcel.m9860C3(DowngradeableSafeParcel.m9782A3()) || DowngradeableSafeParcel.m9783a(PlayerEntity.class.getCanonicalName())) {
            return super.mo20503a(parcel);
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        return new PlayerEntity(string, string2, string3 == null ? null : Uri.parse(string3), string4 != null ? Uri.parse(string4) : null, parcel.readLong(), -1, -1L, null, null, null, null, null, true, false, parcel.readString(), parcel.readString(), null, null, null, null, -1L, null, null, false, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return mo20503a(parcel);
    }
}
