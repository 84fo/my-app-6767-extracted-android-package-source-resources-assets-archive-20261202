package com.google.android.gms.games.internal.player;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import p169ha.AbstractC6164p;
import p243ka.C7088k;
import p243ka.InterfaceC7078a;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class StockProfileImageEntity extends AbstractC6164p implements InterfaceC7078a {

    @NonNull
    public static final Parcelable.Creator<StockProfileImageEntity> CREATOR = new C7088k();

    /* JADX INFO: renamed from: f */
    public final String f8180f;

    /* JADX INFO: renamed from: g */
    public final Uri f8181g;

    /* JADX INFO: renamed from: h */
    public final String f8182h;

    public StockProfileImageEntity(@NonNull String str, @NonNull Uri uri, @NonNull String str2) {
        this.f8180f = str;
        this.f8181g = uri;
        this.f8182h = str2;
    }

    @Override // p243ka.InterfaceC7078a
    @NonNull
    /* JADX INFO: renamed from: F0 */
    public String mo9876F0() {
        return this.f8180f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC7078a)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        InterfaceC7078a interfaceC7078a = (InterfaceC7078a) obj;
        return C9171q.m37480b(this.f8180f, interfaceC7078a.mo9876F0()) && C9171q.m37480b(this.f8181g, interfaceC7078a.zza()) && C9171q.m37480b(this.f8182h, interfaceC7078a.zzb());
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f8180f, this.f8181g);
    }

    @NonNull
    public final String toString() {
        return C9171q.m37482d(this).m37483a("ImageId", this.f8180f).m37483a("ImageUri", this.f8181g).m37483a("A11yLabel", this.f8182h).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, mo9876F0(), false);
        C9977c.m39931t(parcel, 2, this.f8181g, i10, false);
        C9977c.m39933v(parcel, 3, this.f8182h, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // p243ka.InterfaceC7078a
    @NonNull
    public final Uri zza() {
        return this.f8181g;
    }

    @Override // p243ka.InterfaceC7078a
    @NonNull
    public final String zzb() {
        return this.f8182h;
    }
}
