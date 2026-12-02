package com.google.android.gms.games.internal.game;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import p215ja.C6811b;
import p215ja.InterfaceC6810a;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class GameBadgeEntity extends GamesDowngradeableSafeParcel implements InterfaceC6810a {

    @NonNull
    public static final Parcelable.Creator<GameBadgeEntity> CREATOR = new C6811b();

    /* JADX INFO: renamed from: h */
    public final int f8151h;

    /* JADX INFO: renamed from: i */
    public final String f8152i;

    /* JADX INFO: renamed from: j */
    public final String f8153j;

    /* JADX INFO: renamed from: k */
    public final Uri f8154k;

    public GameBadgeEntity(int i10, String str, String str2, Uri uri) {
        this.f8151h = i10;
        this.f8152i = str;
        this.f8153j = str2;
        this.f8154k = uri;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC6810a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        InterfaceC6810a interfaceC6810a = (InterfaceC6810a) obj;
        return C9171q.m37480b(Integer.valueOf(interfaceC6810a.zza()), this.f8152i) && C9171q.m37480b(interfaceC6810a.zzb(), this.f8154k);
    }

    public final int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f8151h), this.f8152i, this.f8153j, this.f8154k);
    }

    @NonNull
    public final String toString() {
        return C9171q.m37482d(this).m37483a("Type", Integer.valueOf(this.f8151h)).m37483a("Title", this.f8152i).m37483a("Description", this.f8153j).m37483a("IconImageUri", this.f8154k).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        if (m9784B3()) {
            parcel.writeInt(this.f8151h);
            parcel.writeString(this.f8152i);
            parcel.writeString(this.f8153j);
            Uri uri = this.f8154k;
            parcel.writeString(uri == null ? null : uri.toString());
            return;
        }
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f8151h);
        C9977c.m39933v(parcel, 2, this.f8152i, false);
        C9977c.m39933v(parcel, 3, this.f8153j, false);
        C9977c.m39931t(parcel, 4, this.f8154k, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // p215ja.InterfaceC6810a
    public final int zza() {
        return this.f8151h;
    }

    @Override // p215ja.InterfaceC6810a
    @NonNull
    public final String zzb() {
        return this.f8153j;
    }
}
