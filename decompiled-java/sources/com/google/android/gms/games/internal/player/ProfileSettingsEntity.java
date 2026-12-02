package com.google.android.gms.games.internal.player;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.api.Status;
import p100ea.InterfaceC4138g0;
import p169ha.AbstractC6164p;
import p243ka.C7085h;
import p243ka.C7086i;
import p243ka.InterfaceC7078a;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public class ProfileSettingsEntity extends AbstractC6164p implements InterfaceC4138g0 {

    @NonNull
    public static final Parcelable.Creator<ProfileSettingsEntity> CREATOR = new C7085h();

    /* JADX INFO: renamed from: f */
    public final Status f8164f;

    /* JADX INFO: renamed from: g */
    public final String f8165g;

    /* JADX INFO: renamed from: h */
    public final boolean f8166h;

    /* JADX INFO: renamed from: i */
    public final boolean f8167i;

    /* JADX INFO: renamed from: j */
    public final boolean f8168j;

    /* JADX INFO: renamed from: k */
    public final StockProfileImageEntity f8169k;

    /* JADX INFO: renamed from: l */
    public final boolean f8170l;

    /* JADX INFO: renamed from: m */
    public final boolean f8171m;

    /* JADX INFO: renamed from: n */
    public final int f8172n;

    /* JADX INFO: renamed from: o */
    public final boolean f8173o;

    /* JADX INFO: renamed from: p */
    public final boolean f8174p;

    /* JADX INFO: renamed from: q */
    public final int f8175q;

    /* JADX INFO: renamed from: r */
    public final int f8176r;

    /* JADX INFO: renamed from: s */
    public final boolean f8177s;

    /* JADX INFO: renamed from: t */
    public final C7086i f8178t;

    /* JADX INFO: renamed from: u */
    public final Boolean f8179u;

    public ProfileSettingsEntity(Status status, String str, boolean z10, boolean z11, boolean z12, StockProfileImageEntity stockProfileImageEntity, boolean z13, boolean z14, int i10, boolean z15, boolean z16, int i11, int i12, boolean z17, C7086i c7086i, Boolean bool) {
        this.f8164f = status;
        this.f8165g = str;
        this.f8166h = z10;
        this.f8167i = z11;
        this.f8168j = z12;
        this.f8169k = stockProfileImageEntity;
        this.f8170l = z13;
        this.f8171m = z14;
        this.f8172n = i10;
        this.f8173o = z15;
        this.f8174p = z16;
        this.f8175q = i11;
        this.f8176r = i12;
        this.f8177s = z17;
        this.f8178t = c7086i;
        this.f8179u = bool;
    }

    @Override // p100ea.InterfaceC4138g0
    /* JADX INFO: renamed from: c */
    public final boolean mo9870c() {
        return this.f8171m;
    }

    @Override // p100ea.InterfaceC4138g0
    /* JADX INFO: renamed from: d */
    public final boolean mo9871d() {
        return this.f8174p;
    }

    @Override // p100ea.InterfaceC4138g0
    /* JADX INFO: renamed from: e */
    public final int mo9872e() {
        return this.f8172n;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC4138g0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        InterfaceC4138g0 interfaceC4138g0 = (InterfaceC4138g0) obj;
        return C9171q.m37480b(this.f8165g, interfaceC4138g0.zzc()) && C9171q.m37480b(Boolean.valueOf(this.f8166h), Boolean.valueOf(interfaceC4138g0.zze())) && C9171q.m37480b(Boolean.valueOf(this.f8167i), Boolean.valueOf(interfaceC4138g0.zza())) && C9171q.m37480b(Boolean.valueOf(this.f8168j), Boolean.valueOf(interfaceC4138g0.zzb())) && C9171q.m37480b(this.f8164f, interfaceC4138g0.mo9750n()) && C9171q.m37480b(this.f8169k, interfaceC4138g0.zzd()) && C9171q.m37480b(Boolean.valueOf(this.f8170l), Boolean.valueOf(interfaceC4138g0.zzf())) && C9171q.m37480b(Boolean.valueOf(this.f8171m), Boolean.valueOf(interfaceC4138g0.mo9870c())) && this.f8172n == interfaceC4138g0.mo9872e() && this.f8173o == interfaceC4138g0.zzh() && this.f8174p == interfaceC4138g0.mo9871d() && this.f8175q == interfaceC4138g0.mo9874g() && this.f8176r == interfaceC4138g0.mo9873f() && this.f8177s == interfaceC4138g0.mo9875w() && C9171q.m37480b(this.f8179u, interfaceC4138g0.zzo()) && C9171q.m37480b(this.f8178t, interfaceC4138g0.zzn());
    }

    @Override // p100ea.InterfaceC4138g0
    /* JADX INFO: renamed from: f */
    public final int mo9873f() {
        return this.f8176r;
    }

    @Override // p100ea.InterfaceC4138g0
    /* JADX INFO: renamed from: g */
    public final int mo9874g() {
        return this.f8175q;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f8165g, Boolean.valueOf(this.f8166h), Boolean.valueOf(this.f8167i), Boolean.valueOf(this.f8168j), this.f8164f, this.f8169k, Boolean.valueOf(this.f8170l), Boolean.valueOf(this.f8171m), Integer.valueOf(this.f8172n), Boolean.valueOf(this.f8173o), Boolean.valueOf(this.f8174p), Integer.valueOf(this.f8175q), Integer.valueOf(this.f8176r), Boolean.valueOf(this.f8177s), this.f8178t, this.f8179u);
    }

    @Override // p268l9.InterfaceC7495p
    @NonNull
    /* JADX INFO: renamed from: n */
    public final Status mo9750n() {
        return this.f8164f;
    }

    @NonNull
    public final String toString() {
        return C9171q.m37482d(this).m37483a("GamerTag", this.f8165g).m37483a("IsGamerTagExplicitlySet", Boolean.valueOf(this.f8166h)).m37483a("IsProfileVisible", Boolean.valueOf(this.f8167i)).m37483a("IsVisibilityExplicitlySet", Boolean.valueOf(this.f8168j)).m37483a("Status", this.f8164f).m37483a("StockProfileImage", this.f8169k).m37483a("IsProfileDiscoverable", Boolean.valueOf(this.f8170l)).m37483a("AutoSignIn", Boolean.valueOf(this.f8171m)).m37483a("httpErrorCode", Integer.valueOf(this.f8172n)).m37483a("IsSettingsChangesProhibited", Boolean.valueOf(this.f8173o)).m37483a("AllowFriendInvites", Boolean.valueOf(this.f8174p)).m37483a("ProfileVisibility", Integer.valueOf(this.f8175q)).m37483a("global_friends_list_visibility", Integer.valueOf(this.f8176r)).m37483a("always_auto_sign_in", Boolean.valueOf(this.f8177s)).m37483a("profileless_recall_summary", this.f8178t).m37483a("games_streaks_enabled", this.f8179u).toString();
    }

    @Override // p100ea.InterfaceC4138g0
    /* JADX INFO: renamed from: w */
    public final boolean mo9875w() {
        return this.f8177s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, this.f8164f, i10, false);
        C9977c.m39933v(parcel, 2, this.f8165g, false);
        C9977c.m39914c(parcel, 3, this.f8166h);
        C9977c.m39914c(parcel, 4, this.f8167i);
        C9977c.m39914c(parcel, 5, this.f8168j);
        C9977c.m39931t(parcel, 6, this.f8169k, i10, false);
        C9977c.m39914c(parcel, 7, this.f8170l);
        C9977c.m39914c(parcel, 8, this.f8171m);
        C9977c.m39925n(parcel, 9, this.f8172n);
        C9977c.m39914c(parcel, 10, this.f8173o);
        C9977c.m39914c(parcel, 11, this.f8174p);
        C9977c.m39925n(parcel, 12, this.f8175q);
        C9977c.m39925n(parcel, 13, this.f8176r);
        C9977c.m39914c(parcel, 14, this.f8177s);
        C9977c.m39931t(parcel, 15, this.f8178t, i10, false);
        C9977c.m39916e(parcel, 16, this.f8179u, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // p100ea.InterfaceC4138g0
    public final boolean zza() {
        return this.f8167i;
    }

    @Override // p100ea.InterfaceC4138g0
    public final boolean zzb() {
        return this.f8168j;
    }

    @Override // p100ea.InterfaceC4138g0
    @NonNull
    public final String zzc() {
        return this.f8165g;
    }

    @Override // p100ea.InterfaceC4138g0
    @NonNull
    public final InterfaceC7078a zzd() {
        return this.f8169k;
    }

    @Override // p100ea.InterfaceC4138g0
    public final boolean zze() {
        return this.f8166h;
    }

    @Override // p100ea.InterfaceC4138g0
    public final boolean zzf() {
        return this.f8170l;
    }

    @Override // p100ea.InterfaceC4138g0
    public final boolean zzh() {
        return this.f8173o;
    }

    @Override // p100ea.InterfaceC4138g0
    public final C7086i zzn() {
        return this.f8178t;
    }

    @Override // p100ea.InterfaceC4138g0
    public final Boolean zzo() {
        return this.f8179u;
    }
}
