package p100ea;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.internal.DowngradeableSafeParcel;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;

/* JADX INFO: renamed from: ea.t */
/* JADX INFO: loaded from: classes.dex */
public final class C4151t extends C4152u {
    @Override // p100ea.C4152u
    /* JADX INFO: renamed from: a */
    public final GameEntity mo20532a(Parcel parcel) {
        if (GamesDowngradeableSafeParcel.m9860C3(DowngradeableSafeParcel.m9782A3()) || DowngradeableSafeParcel.m9783a(GameEntity.class.getCanonicalName())) {
            return super.mo20532a(parcel);
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        Uri uri = string7 == null ? null : Uri.parse(string7);
        String string8 = parcel.readString();
        Uri uri2 = string8 == null ? null : Uri.parse(string8);
        String string9 = parcel.readString();
        Uri uri3 = string9 != null ? Uri.parse(string9) : null;
        boolean z10 = true;
        if (parcel.readInt() <= 0) {
            z10 = false;
        }
        return new GameEntity(string, string2, string3, string4, string5, string6, uri, uri2, uri3, z10, parcel.readInt() > 0, parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), false, false, null, null, null, false, false, false, null, false, false);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return mo20532a(parcel);
    }
}
