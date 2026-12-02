package com.google.android.gms.games;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import p100ea.C4151t;
import p100ea.InterfaceC4133e;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class GameEntity extends GamesDowngradeableSafeParcel implements InterfaceC4133e {

    @NonNull
    public static final Parcelable.Creator<GameEntity> CREATOR = new C4151t();

    /* JADX INFO: renamed from: A */
    public final String f8062A;

    /* JADX INFO: renamed from: B */
    public final boolean f8063B;

    /* JADX INFO: renamed from: C */
    public final boolean f8064C;

    /* JADX INFO: renamed from: D */
    public final boolean f8065D;

    /* JADX INFO: renamed from: E */
    public final String f8066E;

    /* JADX INFO: renamed from: F */
    public final boolean f8067F;

    /* JADX INFO: renamed from: G */
    public final boolean f8068G;

    /* JADX INFO: renamed from: h */
    public final String f8069h;

    /* JADX INFO: renamed from: i */
    public final String f8070i;

    /* JADX INFO: renamed from: j */
    public final String f8071j;

    /* JADX INFO: renamed from: k */
    public final String f8072k;

    /* JADX INFO: renamed from: l */
    public final String f8073l;

    /* JADX INFO: renamed from: m */
    public final String f8074m;

    /* JADX INFO: renamed from: n */
    public final Uri f8075n;

    /* JADX INFO: renamed from: o */
    public final Uri f8076o;

    /* JADX INFO: renamed from: p */
    public final Uri f8077p;

    /* JADX INFO: renamed from: q */
    public final boolean f8078q;

    /* JADX INFO: renamed from: r */
    public final boolean f8079r;

    /* JADX INFO: renamed from: s */
    public final String f8080s;

    /* JADX INFO: renamed from: t */
    public final int f8081t;

    /* JADX INFO: renamed from: u */
    public final int f8082u;

    /* JADX INFO: renamed from: v */
    public final int f8083v;

    /* JADX INFO: renamed from: w */
    public final boolean f8084w;

    /* JADX INFO: renamed from: x */
    public final boolean f8085x;

    /* JADX INFO: renamed from: y */
    public final String f8086y;

    /* JADX INFO: renamed from: z */
    public final String f8087z;

    public GameEntity(@NonNull InterfaceC4133e interfaceC4133e) {
        this.f8069h = interfaceC4133e.mo9814T1();
        this.f8071j = interfaceC4133e.mo9816d0();
        this.f8072k = interfaceC4133e.mo9813R0();
        this.f8073l = interfaceC4133e.getDescription();
        this.f8074m = interfaceC4133e.mo9819k0();
        this.f8070i = interfaceC4133e.mo9820m();
        this.f8075n = interfaceC4133e.mo9817h();
        this.f8086y = interfaceC4133e.getIconImageUrl();
        this.f8076o = interfaceC4133e.mo9808E();
        this.f8087z = interfaceC4133e.getHiResImageUrl();
        this.f8077p = interfaceC4133e.mo9810E1();
        this.f8062A = interfaceC4133e.getFeaturedImageUrl();
        this.f8078q = interfaceC4133e.zza();
        this.f8079r = interfaceC4133e.zze();
        this.f8080s = interfaceC4133e.zzf();
        this.f8081t = 1;
        this.f8082u = interfaceC4133e.mo9812Q0();
        this.f8083v = interfaceC4133e.mo9818h2();
        this.f8084w = interfaceC4133e.mo9815c();
        this.f8085x = interfaceC4133e.zzh();
        this.f8063B = interfaceC4133e.zzb();
        this.f8064C = interfaceC4133e.zzc();
        this.f8065D = interfaceC4133e.mo9811G0();
        this.f8066E = interfaceC4133e.mo9809E0();
        this.f8067F = interfaceC4133e.mo9821u1();
        this.f8068G = interfaceC4133e.zzd();
    }

    /* JADX INFO: renamed from: D3 */
    public static int m9802D3(InterfaceC4133e interfaceC4133e) {
        return C9171q.m37481c(interfaceC4133e.mo9814T1(), interfaceC4133e.mo9820m(), interfaceC4133e.mo9816d0(), interfaceC4133e.mo9813R0(), interfaceC4133e.getDescription(), interfaceC4133e.mo9819k0(), interfaceC4133e.mo9817h(), interfaceC4133e.mo9808E(), interfaceC4133e.mo9810E1(), Boolean.valueOf(interfaceC4133e.zza()), Boolean.valueOf(interfaceC4133e.zze()), interfaceC4133e.zzf(), Integer.valueOf(interfaceC4133e.mo9812Q0()), Integer.valueOf(interfaceC4133e.mo9818h2()), Boolean.valueOf(interfaceC4133e.mo9815c()), Boolean.valueOf(interfaceC4133e.zzh()), Boolean.valueOf(interfaceC4133e.zzb()), Boolean.valueOf(interfaceC4133e.zzc()), Boolean.valueOf(interfaceC4133e.mo9811G0()), interfaceC4133e.mo9809E0(), Boolean.valueOf(interfaceC4133e.mo9821u1()), Boolean.valueOf(interfaceC4133e.zzd()));
    }

    /* JADX INFO: renamed from: E3 */
    public static boolean m9803E3(InterfaceC4133e interfaceC4133e, Object obj) {
        if (!(obj instanceof InterfaceC4133e)) {
            return false;
        }
        if (interfaceC4133e == obj) {
            return true;
        }
        InterfaceC4133e interfaceC4133e2 = (InterfaceC4133e) obj;
        return C9171q.m37480b(interfaceC4133e2.mo9814T1(), interfaceC4133e.mo9814T1()) && C9171q.m37480b(interfaceC4133e2.mo9820m(), interfaceC4133e.mo9820m()) && C9171q.m37480b(interfaceC4133e2.mo9816d0(), interfaceC4133e.mo9816d0()) && C9171q.m37480b(interfaceC4133e2.mo9813R0(), interfaceC4133e.mo9813R0()) && C9171q.m37480b(interfaceC4133e2.getDescription(), interfaceC4133e.getDescription()) && C9171q.m37480b(interfaceC4133e2.mo9819k0(), interfaceC4133e.mo9819k0()) && C9171q.m37480b(interfaceC4133e2.mo9817h(), interfaceC4133e.mo9817h()) && C9171q.m37480b(interfaceC4133e2.mo9808E(), interfaceC4133e.mo9808E()) && C9171q.m37480b(interfaceC4133e2.mo9810E1(), interfaceC4133e.mo9810E1()) && C9171q.m37480b(Boolean.valueOf(interfaceC4133e2.zza()), Boolean.valueOf(interfaceC4133e.zza())) && C9171q.m37480b(Boolean.valueOf(interfaceC4133e2.zze()), Boolean.valueOf(interfaceC4133e.zze())) && C9171q.m37480b(interfaceC4133e2.zzf(), interfaceC4133e.zzf()) && C9171q.m37480b(Integer.valueOf(interfaceC4133e2.mo9812Q0()), Integer.valueOf(interfaceC4133e.mo9812Q0())) && C9171q.m37480b(Integer.valueOf(interfaceC4133e2.mo9818h2()), Integer.valueOf(interfaceC4133e.mo9818h2())) && C9171q.m37480b(Boolean.valueOf(interfaceC4133e2.mo9815c()), Boolean.valueOf(interfaceC4133e.mo9815c())) && C9171q.m37480b(Boolean.valueOf(interfaceC4133e2.zzh()), Boolean.valueOf(interfaceC4133e.zzh())) && C9171q.m37480b(Boolean.valueOf(interfaceC4133e2.zzb()), Boolean.valueOf(interfaceC4133e.zzb())) && C9171q.m37480b(Boolean.valueOf(interfaceC4133e2.zzc()), Boolean.valueOf(interfaceC4133e.zzc())) && C9171q.m37480b(Boolean.valueOf(interfaceC4133e2.mo9811G0()), Boolean.valueOf(interfaceC4133e.mo9811G0())) && C9171q.m37480b(interfaceC4133e2.mo9809E0(), interfaceC4133e.mo9809E0()) && C9171q.m37480b(Boolean.valueOf(interfaceC4133e2.mo9821u1()), Boolean.valueOf(interfaceC4133e.mo9821u1())) && C9171q.m37480b(Boolean.valueOf(interfaceC4133e2.zzd()), Boolean.valueOf(interfaceC4133e.zzd()));
    }

    /* JADX INFO: renamed from: F3 */
    public static String m9804F3(InterfaceC4133e interfaceC4133e) {
        return C9171q.m37482d(interfaceC4133e).m37483a("ApplicationId", interfaceC4133e.mo9814T1()).m37483a("DisplayName", interfaceC4133e.mo9820m()).m37483a("PrimaryCategory", interfaceC4133e.mo9816d0()).m37483a("SecondaryCategory", interfaceC4133e.mo9813R0()).m37483a("Description", interfaceC4133e.getDescription()).m37483a("DeveloperName", interfaceC4133e.mo9819k0()).m37483a("IconImageUri", interfaceC4133e.mo9817h()).m37483a("IconImageUrl", interfaceC4133e.getIconImageUrl()).m37483a("HiResImageUri", interfaceC4133e.mo9808E()).m37483a("HiResImageUrl", interfaceC4133e.getHiResImageUrl()).m37483a("FeaturedImageUri", interfaceC4133e.mo9810E1()).m37483a("FeaturedImageUrl", interfaceC4133e.getFeaturedImageUrl()).m37483a("PlayEnabledGame", Boolean.valueOf(interfaceC4133e.zza())).m37483a("InstanceInstalled", Boolean.valueOf(interfaceC4133e.zze())).m37483a("InstancePackageName", interfaceC4133e.zzf()).m37483a("AchievementTotalCount", Integer.valueOf(interfaceC4133e.mo9812Q0())).m37483a("LeaderboardCount", Integer.valueOf(interfaceC4133e.mo9818h2())).m37483a("AreSnapshotsEnabled", Boolean.valueOf(interfaceC4133e.mo9811G0())).m37483a("ThemeColor", interfaceC4133e.mo9809E0()).m37483a("HasGamepadSupport", Boolean.valueOf(interfaceC4133e.mo9821u1())).toString();
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    /* JADX INFO: renamed from: E */
    public Uri mo9808E() {
        return this.f8076o;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    /* JADX INFO: renamed from: E0 */
    public String mo9809E0() {
        return this.f8066E;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    /* JADX INFO: renamed from: E1 */
    public Uri mo9810E1() {
        return this.f8077p;
    }

    @Override // p100ea.InterfaceC4133e
    /* JADX INFO: renamed from: G0 */
    public boolean mo9811G0() {
        return this.f8065D;
    }

    @Override // p100ea.InterfaceC4133e
    /* JADX INFO: renamed from: Q0 */
    public int mo9812Q0() {
        return this.f8082u;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    /* JADX INFO: renamed from: R0 */
    public String mo9813R0() {
        return this.f8072k;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    /* JADX INFO: renamed from: T1 */
    public String mo9814T1() {
        return this.f8069h;
    }

    @Override // p100ea.InterfaceC4133e
    /* JADX INFO: renamed from: c */
    public final boolean mo9815c() {
        return this.f8084w;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    /* JADX INFO: renamed from: d0 */
    public String mo9816d0() {
        return this.f8071j;
    }

    public boolean equals(Object obj) {
        return m9803E3(this, obj);
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    public String getDescription() {
        return this.f8073l;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    public String getFeaturedImageUrl() {
        return this.f8062A;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    public String getHiResImageUrl() {
        return this.f8087z;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    public String getIconImageUrl() {
        return this.f8086y;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    /* JADX INFO: renamed from: h */
    public Uri mo9817h() {
        return this.f8075n;
    }

    @Override // p100ea.InterfaceC4133e
    /* JADX INFO: renamed from: h2 */
    public int mo9818h2() {
        return this.f8083v;
    }

    public int hashCode() {
        return m9802D3(this);
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    /* JADX INFO: renamed from: k0 */
    public String mo9819k0() {
        return this.f8074m;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    /* JADX INFO: renamed from: m */
    public String mo9820m() {
        return this.f8070i;
    }

    @NonNull
    public String toString() {
        return m9804F3(this);
    }

    @Override // p100ea.InterfaceC4133e
    /* JADX INFO: renamed from: u1 */
    public boolean mo9821u1() {
        return this.f8067F;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        if (m9784B3()) {
            parcel.writeString(this.f8069h);
            parcel.writeString(this.f8070i);
            parcel.writeString(this.f8071j);
            parcel.writeString(this.f8072k);
            parcel.writeString(this.f8073l);
            parcel.writeString(this.f8074m);
            Uri uri = this.f8075n;
            parcel.writeString(uri == null ? null : uri.toString());
            Uri uri2 = this.f8076o;
            parcel.writeString(uri2 == null ? null : uri2.toString());
            Uri uri3 = this.f8077p;
            parcel.writeString(uri3 != null ? uri3.toString() : null);
            parcel.writeInt(this.f8078q ? 1 : 0);
            parcel.writeInt(this.f8079r ? 1 : 0);
            parcel.writeString(this.f8080s);
            parcel.writeInt(this.f8081t);
            parcel.writeInt(this.f8082u);
            parcel.writeInt(this.f8083v);
            return;
        }
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, mo9814T1(), false);
        C9977c.m39933v(parcel, 2, mo9820m(), false);
        C9977c.m39933v(parcel, 3, mo9816d0(), false);
        C9977c.m39933v(parcel, 4, mo9813R0(), false);
        C9977c.m39933v(parcel, 5, getDescription(), false);
        C9977c.m39933v(parcel, 6, mo9819k0(), false);
        C9977c.m39931t(parcel, 7, mo9817h(), i10, false);
        C9977c.m39931t(parcel, 8, mo9808E(), i10, false);
        C9977c.m39931t(parcel, 9, mo9810E1(), i10, false);
        C9977c.m39914c(parcel, 10, this.f8078q);
        C9977c.m39914c(parcel, 11, this.f8079r);
        C9977c.m39933v(parcel, 12, this.f8080s, false);
        C9977c.m39925n(parcel, 13, this.f8081t);
        C9977c.m39925n(parcel, 14, mo9812Q0());
        C9977c.m39925n(parcel, 15, mo9818h2());
        C9977c.m39914c(parcel, 16, this.f8084w);
        C9977c.m39914c(parcel, 17, this.f8085x);
        C9977c.m39933v(parcel, 18, getIconImageUrl(), false);
        C9977c.m39933v(parcel, 19, getHiResImageUrl(), false);
        C9977c.m39933v(parcel, 20, getFeaturedImageUrl(), false);
        C9977c.m39914c(parcel, 21, this.f8063B);
        C9977c.m39914c(parcel, 22, this.f8064C);
        C9977c.m39914c(parcel, 23, mo9811G0());
        C9977c.m39933v(parcel, 24, mo9809E0(), false);
        C9977c.m39914c(parcel, 25, mo9821u1());
        C9977c.m39914c(parcel, 28, this.f8068G);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // p100ea.InterfaceC4133e
    public final boolean zza() {
        return this.f8078q;
    }

    @Override // p100ea.InterfaceC4133e
    public final boolean zzb() {
        return this.f8063B;
    }

    @Override // p100ea.InterfaceC4133e
    public final boolean zzc() {
        return this.f8064C;
    }

    @Override // p100ea.InterfaceC4133e
    public final boolean zzd() {
        return this.f8068G;
    }

    @Override // p100ea.InterfaceC4133e
    public final boolean zze() {
        return this.f8079r;
    }

    @Override // p100ea.InterfaceC4133e
    @NonNull
    public final String zzf() {
        return this.f8080s;
    }

    @Override // p100ea.InterfaceC4133e
    public final boolean zzh() {
        return this.f8085x;
    }

    public GameEntity(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Uri uri2, Uri uri3, boolean z10, boolean z11, String str7, int i10, int i11, int i12, boolean z12, boolean z13, String str8, String str9, String str10, boolean z14, boolean z15, boolean z16, String str11, boolean z17, boolean z18) {
        this.f8069h = str;
        this.f8070i = str2;
        this.f8071j = str3;
        this.f8072k = str4;
        this.f8073l = str5;
        this.f8074m = str6;
        this.f8075n = uri;
        this.f8086y = str8;
        this.f8076o = uri2;
        this.f8087z = str9;
        this.f8077p = uri3;
        this.f8062A = str10;
        this.f8078q = z10;
        this.f8079r = z11;
        this.f8080s = str7;
        this.f8081t = i10;
        this.f8082u = i11;
        this.f8083v = i12;
        this.f8084w = z12;
        this.f8085x = z13;
        this.f8063B = z14;
        this.f8064C = z15;
        this.f8065D = z16;
        this.f8066E = str11;
        this.f8067F = z17;
        this.f8068G = z18;
    }
}
