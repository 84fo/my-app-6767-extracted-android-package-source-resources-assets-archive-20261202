package com.google.android.gms.games.internal.player;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import p169ha.AbstractC6164p;
import p243ka.C7080c;
import p243ka.InterfaceC7079b;
import p329o9.C9171q;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class MostRecentGameInfoEntity extends AbstractC6164p implements InterfaceC7079b {

    @NonNull
    public static final Parcelable.Creator<MostRecentGameInfoEntity> CREATOR = new C7080c();

    /* JADX INFO: renamed from: f */
    public final String f8158f;

    /* JADX INFO: renamed from: g */
    public final String f8159g;

    /* JADX INFO: renamed from: h */
    public final long f8160h;

    /* JADX INFO: renamed from: i */
    public final Uri f8161i;

    /* JADX INFO: renamed from: j */
    public final Uri f8162j;

    /* JADX INFO: renamed from: k */
    public final Uri f8163k;

    public MostRecentGameInfoEntity(InterfaceC7079b interfaceC7079b) {
        this.f8158f = interfaceC7079b.zza();
        this.f8159g = interfaceC7079b.zzb();
        this.f8160h = interfaceC7079b.zzc();
        this.f8161i = interfaceC7079b.zzd();
        this.f8162j = interfaceC7079b.zze();
        this.f8163k = interfaceC7079b.zzf();
    }

    /* JADX INFO: renamed from: A3 */
    public static boolean m9867A3(InterfaceC7079b interfaceC7079b, Object obj) {
        if (!(obj instanceof InterfaceC7079b)) {
            return false;
        }
        if (interfaceC7079b == obj) {
            return true;
        }
        InterfaceC7079b interfaceC7079b2 = (InterfaceC7079b) obj;
        return C9171q.m37480b(interfaceC7079b2.zza(), interfaceC7079b.zza()) && C9171q.m37480b(interfaceC7079b2.zzb(), interfaceC7079b.zzb()) && C9171q.m37480b(Long.valueOf(interfaceC7079b2.zzc()), Long.valueOf(interfaceC7079b.zzc())) && C9171q.m37480b(interfaceC7079b2.zzd(), interfaceC7079b.zzd()) && C9171q.m37480b(interfaceC7079b2.zze(), interfaceC7079b.zze()) && C9171q.m37480b(interfaceC7079b2.zzf(), interfaceC7079b.zzf());
    }

    /* JADX INFO: renamed from: B3 */
    public static String m9868B3(InterfaceC7079b interfaceC7079b) {
        return C9171q.m37482d(interfaceC7079b).m37483a("GameId", interfaceC7079b.zza()).m37483a("GameName", interfaceC7079b.zzb()).m37483a("ActivityTimestampMillis", Long.valueOf(interfaceC7079b.zzc())).m37483a("GameIconUri", interfaceC7079b.zzd()).m37483a("GameHiResUri", interfaceC7079b.zze()).m37483a("GameFeaturedUri", interfaceC7079b.zzf()).toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m9869a(InterfaceC7079b interfaceC7079b) {
        return C9171q.m37481c(interfaceC7079b.zza(), interfaceC7079b.zzb(), Long.valueOf(interfaceC7079b.zzc()), interfaceC7079b.zzd(), interfaceC7079b.zze(), interfaceC7079b.zzf());
    }

    public final boolean equals(Object obj) {
        return m9867A3(this, obj);
    }

    public final int hashCode() {
        return m9869a(this);
    }

    @NonNull
    public final String toString() {
        return m9868B3(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        C7080c.m29602a(this, parcel, i10);
    }

    @Override // p243ka.InterfaceC7079b
    @NonNull
    public final String zza() {
        return this.f8158f;
    }

    @Override // p243ka.InterfaceC7079b
    @NonNull
    public final String zzb() {
        return this.f8159g;
    }

    @Override // p243ka.InterfaceC7079b
    public final long zzc() {
        return this.f8160h;
    }

    @Override // p243ka.InterfaceC7079b
    @NonNull
    public final Uri zzd() {
        return this.f8161i;
    }

    @Override // p243ka.InterfaceC7079b
    @NonNull
    public final Uri zze() {
        return this.f8162j;
    }

    @Override // p243ka.InterfaceC7079b
    @NonNull
    public final Uri zzf() {
        return this.f8163k;
    }

    public MostRecentGameInfoEntity(String str, String str2, long j10, Uri uri, Uri uri2, Uri uri3) {
        this.f8158f = str;
        this.f8159g = str2;
        this.f8160h = j10;
        this.f8161i = uri;
        this.f8162j = uri2;
        this.f8163k = uri3;
    }
}
