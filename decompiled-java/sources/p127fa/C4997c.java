package p127fa;

import android.net.Uri;
import android.os.Parcel;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.achievement.AchievementEntity;
import p100ea.C4145n;
import p100ea.InterfaceC4142k;
import p306n9.AbstractC8654d;
import p329o9.C9129c;

/* JADX INFO: renamed from: fa.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4997c extends AbstractC8654d implements InterfaceC4995a {
    public C4997c(DataHolder dataHolder, int i10) {
        super(dataHolder, i10);
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    /* JADX INFO: renamed from: G2 */
    public final Uri mo9844G2() {
        return m35593n("revealed_icon_image_uri");
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    /* JADX INFO: renamed from: I0 */
    public final String mo9845I0() {
        return m35590j("external_achievement_id");
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    /* JADX INFO: renamed from: K */
    public final Uri mo9846K() {
        return m35593n("unlocked_icon_image_uri");
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    /* JADX INFO: renamed from: L1 */
    public final String mo9847L1() {
        C9129c.m37400b(m35588g(Payload.TYPE) == 1);
        return m35590j("formatted_total_steps");
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: M2 */
    public final int mo9848M2() {
        C9129c.m37400b(m35588g(Payload.TYPE) == 1);
        return m35588g("current_steps");
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    /* JADX INFO: renamed from: Z1 */
    public final String mo9849Z1() {
        C9129c.m37400b(m35588g(Payload.TYPE) == 1);
        return m35590j("formatted_current_steps");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return AchievementEntity.m9841A3(this, obj);
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: g1 */
    public final long mo9850g1() {
        return m35589i("last_updated_timestamp");
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    public final String getDescription() {
        return m35590j("description");
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    public final String getName() {
        return m35590j("name");
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    public String getRevealedImageUrl() {
        return m35590j("revealed_icon_image_url");
    }

    @Override // p127fa.InterfaceC4995a
    public final int getState() {
        return m35588g("state");
    }

    @Override // p127fa.InterfaceC4995a
    public final int getType() {
        return m35588g(Payload.TYPE);
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    public String getUnlockedImageUrl() {
        return m35590j("unlocked_icon_image_url");
    }

    public final int hashCode() {
        return AchievementEntity.m9843a(this);
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: p1 */
    public final int mo9851p1() {
        C9129c.m37400b(m35588g(Payload.TYPE) == 1);
        return m35588g("total_steps");
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: r2 */
    public final long mo9852r2() {
        return (!m35591k("instance_xp_value") || m35592l("instance_xp_value")) ? m35589i("definition_xp_value") : m35589i("instance_xp_value");
    }

    @NonNull
    public final String toString() {
        return AchievementEntity.m9842B3(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        new AchievementEntity(this).writeToParcel(parcel, i10);
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    public final String zza() {
        return m35590j("external_game_id");
    }

    @Override // p127fa.InterfaceC4995a
    public final InterfaceC4142k zzb() {
        if (m35592l("external_player_id")) {
            return null;
        }
        return new C4145n(this.f33092a, this.f33093b, null);
    }

    @Override // p127fa.InterfaceC4995a
    public final float zzc() {
        if (!m35591k("rarity_percent") || m35592l("rarity_percent")) {
            return -1.0f;
        }
        return m35587f("rarity_percent");
    }
}
