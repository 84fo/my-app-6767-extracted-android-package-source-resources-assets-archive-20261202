package p215ja;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.internal.DowngradeableSafeParcel;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import com.google.android.gms.games.internal.game.GameBadgeEntity;

/* JADX INFO: renamed from: ja.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6811b extends C6812c {
    @Override // p215ja.C6812c
    /* JADX INFO: renamed from: a */
    public final GameBadgeEntity mo28758a(Parcel parcel) {
        if (GamesDowngradeableSafeParcel.m9860C3(DowngradeableSafeParcel.m9782A3()) || DowngradeableSafeParcel.m9783a(GameBadgeEntity.class.getCanonicalName())) {
            return super.mo28758a(parcel);
        }
        int i10 = parcel.readInt();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        return new GameBadgeEntity(i10, string, string2, string3 == null ? null : Uri.parse(string3));
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return mo28758a(parcel);
    }
}
