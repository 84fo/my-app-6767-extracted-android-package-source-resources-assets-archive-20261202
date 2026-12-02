package p243ka;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.internal.player.MostRecentGameInfoEntity;
import p306n9.AbstractC8654d;

/* JADX INFO: renamed from: ka.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7081d extends AbstractC8654d implements InterfaceC7079b {

    /* JADX INFO: renamed from: d */
    public final C7082e f27783d;

    public C7081d(DataHolder dataHolder, int i10, C7082e c7082e) {
        super(dataHolder, i10);
        this.f27783d = c7082e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return MostRecentGameInfoEntity.m9867A3(this, obj);
    }

    public final int hashCode() {
        return MostRecentGameInfoEntity.m9869a(this);
    }

    public final String toString() {
        return MostRecentGameInfoEntity.m9868B3(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C7080c.m29602a(new MostRecentGameInfoEntity(this), parcel, i10);
    }

    @Override // p243ka.InterfaceC7079b
    public final String zza() {
        return m35590j(this.f27783d.f27816t);
    }

    @Override // p243ka.InterfaceC7079b
    public final String zzb() {
        return m35590j(this.f27783d.f27817u);
    }

    @Override // p243ka.InterfaceC7079b
    public final long zzc() {
        return m35589i(this.f27783d.f27818v);
    }

    @Override // p243ka.InterfaceC7079b
    public final Uri zzd() {
        return m35593n(this.f27783d.f27819w);
    }

    @Override // p243ka.InterfaceC7079b
    public final Uri zze() {
        return m35593n(this.f27783d.f27820x);
    }

    @Override // p243ka.InterfaceC7079b
    public final Uri zzf() {
        return m35593n(this.f27783d.f27821y);
    }
}
