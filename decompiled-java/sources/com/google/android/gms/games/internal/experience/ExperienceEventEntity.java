package com.google.android.gms.games.internal.experience;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.GameEntity;
import p100ea.InterfaceC4133e;
import p169ha.AbstractC6164p;
import p194ia.C6461b;
import p194ia.InterfaceC6460a;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class ExperienceEventEntity extends AbstractC6164p implements InterfaceC6460a {

    @NonNull
    public static final Parcelable.Creator<ExperienceEventEntity> CREATOR = new C6461b();

    /* JADX INFO: renamed from: f */
    public final String f8140f;

    /* JADX INFO: renamed from: g */
    public final GameEntity f8141g;

    /* JADX INFO: renamed from: h */
    public final String f8142h;

    /* JADX INFO: renamed from: i */
    public final String f8143i;

    /* JADX INFO: renamed from: j */
    public final String f8144j;

    /* JADX INFO: renamed from: k */
    public final Uri f8145k;

    /* JADX INFO: renamed from: l */
    public final long f8146l;

    /* JADX INFO: renamed from: m */
    public final long f8147m;

    /* JADX INFO: renamed from: n */
    public final long f8148n;

    /* JADX INFO: renamed from: o */
    public final int f8149o;

    /* JADX INFO: renamed from: p */
    public final int f8150p;

    public ExperienceEventEntity(String str, GameEntity gameEntity, String str2, String str3, String str4, Uri uri, long j10, long j11, long j12, int i10, int i11) {
        this.f8140f = str;
        this.f8141g = gameEntity;
        this.f8142h = str2;
        this.f8143i = str3;
        this.f8144j = str4;
        this.f8145k = uri;
        this.f8146l = j10;
        this.f8147m = j11;
        this.f8148n = j12;
        this.f8149o = i10;
        this.f8150p = i11;
    }

    @Override // p194ia.InterfaceC6460a
    /* JADX INFO: renamed from: c */
    public final long mo9861c() {
        return this.f8147m;
    }

    @Override // p194ia.InterfaceC6460a
    /* JADX INFO: renamed from: d */
    public final int mo9862d() {
        return this.f8149o;
    }

    @Override // p194ia.InterfaceC6460a
    /* JADX INFO: renamed from: e */
    public final int mo9863e() {
        return this.f8150p;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC6460a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        InterfaceC6460a interfaceC6460a = (InterfaceC6460a) obj;
        return C9171q.m37480b(interfaceC6460a.zza(), this.f8140f) && C9171q.m37480b(interfaceC6460a.zzb(), this.f8141g) && C9171q.m37480b(interfaceC6460a.zzc(), this.f8142h) && C9171q.m37480b(interfaceC6460a.zzd(), this.f8143i) && C9171q.m37480b(interfaceC6460a.getIconImageUrl(), getIconImageUrl()) && C9171q.m37480b(interfaceC6460a.zze(), this.f8145k) && C9171q.m37480b(Long.valueOf(interfaceC6460a.zzf()), Long.valueOf(this.f8146l)) && C9171q.m37480b(Long.valueOf(interfaceC6460a.mo9861c()), Long.valueOf(this.f8147m)) && C9171q.m37480b(Long.valueOf(interfaceC6460a.zzh()), Long.valueOf(this.f8148n)) && C9171q.m37480b(Integer.valueOf(interfaceC6460a.mo9862d()), Integer.valueOf(this.f8149o)) && C9171q.m37480b(Integer.valueOf(interfaceC6460a.mo9863e()), Integer.valueOf(this.f8150p));
    }

    @Override // p194ia.InterfaceC6460a
    @NonNull
    public String getIconImageUrl() {
        return this.f8144j;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f8140f, this.f8141g, this.f8142h, this.f8143i, getIconImageUrl(), this.f8145k, Long.valueOf(this.f8146l), Long.valueOf(this.f8147m), Long.valueOf(this.f8148n), Integer.valueOf(this.f8149o), Integer.valueOf(this.f8150p));
    }

    @NonNull
    public final String toString() {
        return C9171q.m37482d(this).m37483a("ExperienceId", this.f8140f).m37483a("Game", this.f8141g).m37483a("DisplayTitle", this.f8142h).m37483a("DisplayDescription", this.f8143i).m37483a("IconImageUrl", getIconImageUrl()).m37483a("IconImageUri", this.f8145k).m37483a("CreatedTimestamp", Long.valueOf(this.f8146l)).m37483a("XpEarned", Long.valueOf(this.f8147m)).m37483a("CurrentXp", Long.valueOf(this.f8148n)).m37483a("Type", Integer.valueOf(this.f8149o)).m37483a("NewLevel", Integer.valueOf(this.f8150p)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String str = this.f8140f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        C9977c.m39931t(parcel, 2, this.f8141g, i10, false);
        C9977c.m39933v(parcel, 3, this.f8142h, false);
        C9977c.m39933v(parcel, 4, this.f8143i, false);
        C9977c.m39933v(parcel, 5, getIconImageUrl(), false);
        C9977c.m39931t(parcel, 6, this.f8145k, i10, false);
        C9977c.m39929r(parcel, 7, this.f8146l);
        C9977c.m39929r(parcel, 8, this.f8147m);
        C9977c.m39929r(parcel, 9, this.f8148n);
        C9977c.m39925n(parcel, 10, this.f8149o);
        C9977c.m39925n(parcel, 11, this.f8150p);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // p194ia.InterfaceC6460a
    @NonNull
    public final String zza() {
        return this.f8140f;
    }

    @Override // p194ia.InterfaceC6460a
    @NonNull
    public final InterfaceC4133e zzb() {
        return this.f8141g;
    }

    @Override // p194ia.InterfaceC6460a
    @NonNull
    public final String zzc() {
        return this.f8142h;
    }

    @Override // p194ia.InterfaceC6460a
    @NonNull
    public final String zzd() {
        return this.f8143i;
    }

    @Override // p194ia.InterfaceC6460a
    @NonNull
    public final Uri zze() {
        return this.f8145k;
    }

    @Override // p194ia.InterfaceC6460a
    public final long zzf() {
        return this.f8146l;
    }

    @Override // p194ia.InterfaceC6460a
    public final long zzh() {
        return this.f8148n;
    }
}
