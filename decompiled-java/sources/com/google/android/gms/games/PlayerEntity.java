package com.google.android.gms.games;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import com.google.android.gms.games.internal.player.MostRecentGameInfoEntity;
import p100ea.C4132d0;
import p100ea.C4144m;
import p100ea.C4147p;
import p100ea.C4157z;
import p100ea.InterfaceC4131d;
import p100ea.InterfaceC4142k;
import p100ea.InterfaceC4146o;
import p243ka.InterfaceC7079b;
import p329o9.C9129c;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class PlayerEntity extends GamesDowngradeableSafeParcel implements InterfaceC4142k {

    @NonNull
    public static final Parcelable.Creator<PlayerEntity> CREATOR = new C4157z();

    /* JADX INFO: renamed from: A */
    public final String f8088A;

    /* JADX INFO: renamed from: B */
    public final long f8089B;

    /* JADX INFO: renamed from: C */
    public final C4132d0 f8090C;

    /* JADX INFO: renamed from: D */
    public final C4147p f8091D;

    /* JADX INFO: renamed from: E */
    public final boolean f8092E;

    /* JADX INFO: renamed from: F */
    public final String f8093F;

    /* JADX INFO: renamed from: h */
    public final String f8094h;

    /* JADX INFO: renamed from: i */
    public final String f8095i;

    /* JADX INFO: renamed from: j */
    public final Uri f8096j;

    /* JADX INFO: renamed from: k */
    public final Uri f8097k;

    /* JADX INFO: renamed from: l */
    public final long f8098l;

    /* JADX INFO: renamed from: m */
    public final int f8099m;

    /* JADX INFO: renamed from: n */
    public final long f8100n;

    /* JADX INFO: renamed from: o */
    public final String f8101o;

    /* JADX INFO: renamed from: p */
    public final String f8102p;

    /* JADX INFO: renamed from: q */
    public final String f8103q;

    /* JADX INFO: renamed from: r */
    public final MostRecentGameInfoEntity f8104r;

    /* JADX INFO: renamed from: s */
    public final C4144m f8105s;

    /* JADX INFO: renamed from: t */
    public final boolean f8106t;

    /* JADX INFO: renamed from: u */
    public final boolean f8107u;

    /* JADX INFO: renamed from: v */
    public final String f8108v;

    /* JADX INFO: renamed from: w */
    public final String f8109w;

    /* JADX INFO: renamed from: x */
    public final Uri f8110x;

    /* JADX INFO: renamed from: y */
    public final String f8111y;

    /* JADX INFO: renamed from: z */
    public final Uri f8112z;

    public PlayerEntity(@NonNull InterfaceC4142k interfaceC4142k) {
        String strMo9838r3 = interfaceC4142k.mo9838r3();
        this.f8094h = strMo9838r3;
        String strMo9837m = interfaceC4142k.mo9837m();
        this.f8095i = strMo9837m;
        this.f8096j = interfaceC4142k.mo9835h();
        this.f8101o = interfaceC4142k.getIconImageUrl();
        this.f8097k = interfaceC4142k.mo9828E();
        this.f8102p = interfaceC4142k.getHiResImageUrl();
        long jMo9833e0 = interfaceC4142k.mo9833e0();
        this.f8098l = jMo9833e0;
        this.f8099m = interfaceC4142k.zze();
        this.f8100n = interfaceC4142k.mo9839s0();
        this.f8103q = interfaceC4142k.getTitle();
        this.f8106t = interfaceC4142k.zzf();
        InterfaceC7079b interfaceC7079bZzh = interfaceC4142k.zzh();
        this.f8104r = interfaceC7079bZzh == null ? null : new MostRecentGameInfoEntity(interfaceC7079bZzh);
        this.f8105s = interfaceC4142k.mo9840z0();
        this.f8107u = interfaceC4142k.zzd();
        this.f8108v = interfaceC4142k.zzb();
        this.f8109w = interfaceC4142k.zzc();
        this.f8110x = interfaceC4142k.mo9829I1();
        this.f8111y = interfaceC4142k.getBannerImageLandscapeUrl();
        this.f8112z = interfaceC4142k.mo9836h0();
        this.f8088A = interfaceC4142k.getBannerImagePortraitUrl();
        this.f8089B = interfaceC4142k.mo9832d();
        InterfaceC4146o interfaceC4146oMo9831c1 = interfaceC4142k.mo9831c1();
        this.f8090C = interfaceC4146oMo9831c1 == null ? null : new C4132d0(interfaceC4146oMo9831c1.freeze());
        InterfaceC4131d interfaceC4131dMo9834g2 = interfaceC4142k.mo9834g2();
        this.f8091D = interfaceC4131dMo9834g2 != null ? (C4147p) interfaceC4131dMo9834g2.freeze() : null;
        this.f8092E = interfaceC4142k.mo9830c();
        this.f8093F = interfaceC4142k.zza();
        C9129c.m37399a(strMo9838r3);
        C9129c.m37399a(strMo9837m);
        C9129c.m37400b(jMo9833e0 > 0);
    }

    /* JADX INFO: renamed from: D3 */
    public static int m9822D3(InterfaceC4142k interfaceC4142k) {
        return C9171q.m37481c(interfaceC4142k.mo9838r3(), interfaceC4142k.mo9837m(), Boolean.valueOf(interfaceC4142k.zzd()), interfaceC4142k.mo9835h(), interfaceC4142k.mo9828E(), Long.valueOf(interfaceC4142k.mo9833e0()), interfaceC4142k.getTitle(), interfaceC4142k.mo9840z0(), interfaceC4142k.zzb(), interfaceC4142k.zzc(), interfaceC4142k.mo9829I1(), interfaceC4142k.mo9836h0(), Long.valueOf(interfaceC4142k.mo9832d()), interfaceC4142k.mo9831c1(), interfaceC4142k.mo9834g2(), Boolean.valueOf(interfaceC4142k.mo9830c()), interfaceC4142k.zza());
    }

    /* JADX INFO: renamed from: E3 */
    public static boolean m9823E3(InterfaceC4142k interfaceC4142k, Object obj) {
        if (!(obj instanceof InterfaceC4142k)) {
            return false;
        }
        if (interfaceC4142k == obj) {
            return true;
        }
        InterfaceC4142k interfaceC4142k2 = (InterfaceC4142k) obj;
        return C9171q.m37480b(interfaceC4142k2.mo9838r3(), interfaceC4142k.mo9838r3()) && C9171q.m37480b(interfaceC4142k2.mo9837m(), interfaceC4142k.mo9837m()) && C9171q.m37480b(Boolean.valueOf(interfaceC4142k2.zzd()), Boolean.valueOf(interfaceC4142k.zzd())) && C9171q.m37480b(interfaceC4142k2.mo9835h(), interfaceC4142k.mo9835h()) && C9171q.m37480b(interfaceC4142k2.mo9828E(), interfaceC4142k.mo9828E()) && C9171q.m37480b(Long.valueOf(interfaceC4142k2.mo9833e0()), Long.valueOf(interfaceC4142k.mo9833e0())) && C9171q.m37480b(interfaceC4142k2.getTitle(), interfaceC4142k.getTitle()) && C9171q.m37480b(interfaceC4142k2.mo9840z0(), interfaceC4142k.mo9840z0()) && C9171q.m37480b(interfaceC4142k2.zzb(), interfaceC4142k.zzb()) && C9171q.m37480b(interfaceC4142k2.zzc(), interfaceC4142k.zzc()) && C9171q.m37480b(interfaceC4142k2.mo9829I1(), interfaceC4142k.mo9829I1()) && C9171q.m37480b(interfaceC4142k2.mo9836h0(), interfaceC4142k.mo9836h0()) && C9171q.m37480b(Long.valueOf(interfaceC4142k2.mo9832d()), Long.valueOf(interfaceC4142k.mo9832d())) && C9171q.m37480b(interfaceC4142k2.mo9834g2(), interfaceC4142k.mo9834g2()) && C9171q.m37480b(interfaceC4142k2.mo9831c1(), interfaceC4142k.mo9831c1()) && C9171q.m37480b(Boolean.valueOf(interfaceC4142k2.mo9830c()), Boolean.valueOf(interfaceC4142k.mo9830c())) && C9171q.m37480b(interfaceC4142k2.zza(), interfaceC4142k.zza());
    }

    /* JADX INFO: renamed from: F3 */
    public static String m9824F3(InterfaceC4142k interfaceC4142k) {
        C9171q.a aVarM37483a = C9171q.m37482d(interfaceC4142k).m37483a("PlayerId", interfaceC4142k.mo9838r3()).m37483a("DisplayName", interfaceC4142k.mo9837m()).m37483a("HasDebugAccess", Boolean.valueOf(interfaceC4142k.zzd())).m37483a("IconImageUri", interfaceC4142k.mo9835h()).m37483a("IconImageUrl", interfaceC4142k.getIconImageUrl()).m37483a("HiResImageUri", interfaceC4142k.mo9828E()).m37483a("HiResImageUrl", interfaceC4142k.getHiResImageUrl()).m37483a("RetrievedTimestamp", Long.valueOf(interfaceC4142k.mo9833e0())).m37483a("Title", interfaceC4142k.getTitle()).m37483a("LevelInfo", interfaceC4142k.mo9840z0()).m37483a("GamerTag", interfaceC4142k.zzb()).m37483a("Name", interfaceC4142k.zzc()).m37483a("BannerImageLandscapeUri", interfaceC4142k.mo9829I1()).m37483a("BannerImageLandscapeUrl", interfaceC4142k.getBannerImageLandscapeUrl()).m37483a("BannerImagePortraitUri", interfaceC4142k.mo9836h0()).m37483a("BannerImagePortraitUrl", interfaceC4142k.getBannerImagePortraitUrl()).m37483a("CurrentPlayerInfo", interfaceC4142k.mo9834g2()).m37483a("TotalUnlockedAchievement", Long.valueOf(interfaceC4142k.mo9832d()));
        if (interfaceC4142k.mo9830c()) {
            aVarM37483a.m37483a("AlwaysAutoSignIn", Boolean.valueOf(interfaceC4142k.mo9830c()));
        }
        if (interfaceC4142k.mo9831c1() != null) {
            aVarM37483a.m37483a("RelationshipInfo", interfaceC4142k.mo9831c1());
        }
        if (interfaceC4142k.zza() != null) {
            aVarM37483a.m37483a("GamePlayerId", interfaceC4142k.zza());
        }
        return aVarM37483a.toString();
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: E */
    public Uri mo9828E() {
        return this.f8097k;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: I1 */
    public Uri mo9829I1() {
        return this.f8110x;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: c */
    public final boolean mo9830c() {
        return this.f8092E;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: c1 */
    public InterfaceC4146o mo9831c1() {
        return this.f8090C;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: d */
    public final long mo9832d() {
        return this.f8089B;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: e0 */
    public long mo9833e0() {
        return this.f8098l;
    }

    public boolean equals(Object obj) {
        return m9823E3(this, obj);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: g2 */
    public InterfaceC4131d mo9834g2() {
        return this.f8091D;
    }

    @Override // p100ea.InterfaceC4142k
    public String getBannerImageLandscapeUrl() {
        return this.f8111y;
    }

    @Override // p100ea.InterfaceC4142k
    public String getBannerImagePortraitUrl() {
        return this.f8088A;
    }

    @Override // p100ea.InterfaceC4142k
    public String getHiResImageUrl() {
        return this.f8102p;
    }

    @Override // p100ea.InterfaceC4142k
    public String getIconImageUrl() {
        return this.f8101o;
    }

    @Override // p100ea.InterfaceC4142k
    public String getTitle() {
        return this.f8103q;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: h */
    public Uri mo9835h() {
        return this.f8096j;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: h0 */
    public Uri mo9836h0() {
        return this.f8112z;
    }

    public int hashCode() {
        return m9822D3(this);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: m */
    public String mo9837m() {
        return this.f8095i;
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: r3 */
    public String mo9838r3() {
        return this.f8094h;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: s0 */
    public long mo9839s0() {
        return this.f8100n;
    }

    @NonNull
    public String toString() {
        return m9824F3(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        if (m9784B3()) {
            parcel.writeString(this.f8094h);
            parcel.writeString(this.f8095i);
            Uri uri = this.f8096j;
            parcel.writeString(uri == null ? null : uri.toString());
            Uri uri2 = this.f8097k;
            parcel.writeString(uri2 != null ? uri2.toString() : null);
            parcel.writeLong(this.f8098l);
            return;
        }
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, mo9838r3(), false);
        C9977c.m39933v(parcel, 2, mo9837m(), false);
        C9977c.m39931t(parcel, 3, mo9835h(), i10, false);
        C9977c.m39931t(parcel, 4, mo9828E(), i10, false);
        C9977c.m39929r(parcel, 5, mo9833e0());
        C9977c.m39925n(parcel, 6, this.f8099m);
        C9977c.m39929r(parcel, 7, mo9839s0());
        C9977c.m39933v(parcel, 8, getIconImageUrl(), false);
        C9977c.m39933v(parcel, 9, getHiResImageUrl(), false);
        C9977c.m39933v(parcel, 14, getTitle(), false);
        C9977c.m39931t(parcel, 15, this.f8104r, i10, false);
        C9977c.m39931t(parcel, 16, mo9840z0(), i10, false);
        C9977c.m39914c(parcel, 18, this.f8106t);
        C9977c.m39914c(parcel, 19, this.f8107u);
        C9977c.m39933v(parcel, 20, this.f8108v, false);
        C9977c.m39933v(parcel, 21, this.f8109w, false);
        C9977c.m39931t(parcel, 22, mo9829I1(), i10, false);
        C9977c.m39933v(parcel, 23, getBannerImageLandscapeUrl(), false);
        C9977c.m39931t(parcel, 24, mo9836h0(), i10, false);
        C9977c.m39933v(parcel, 25, getBannerImagePortraitUrl(), false);
        C9977c.m39929r(parcel, 29, this.f8089B);
        C9977c.m39931t(parcel, 33, mo9831c1(), i10, false);
        C9977c.m39931t(parcel, 35, mo9834g2(), i10, false);
        C9977c.m39914c(parcel, 36, this.f8092E);
        C9977c.m39933v(parcel, 37, this.f8093F, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: z0 */
    public C4144m mo9840z0() {
        return this.f8105s;
    }

    @Override // p100ea.InterfaceC4142k
    public final String zza() {
        return this.f8093F;
    }

    @Override // p100ea.InterfaceC4142k
    public final String zzb() {
        return this.f8108v;
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    public final String zzc() {
        return this.f8109w;
    }

    @Override // p100ea.InterfaceC4142k
    public final boolean zzd() {
        return this.f8107u;
    }

    @Override // p100ea.InterfaceC4142k
    public final int zze() {
        return this.f8099m;
    }

    @Override // p100ea.InterfaceC4142k
    public final boolean zzf() {
        return this.f8106t;
    }

    @Override // p100ea.InterfaceC4142k
    public final InterfaceC7079b zzh() {
        return this.f8104r;
    }

    public PlayerEntity(String str, String str2, Uri uri, Uri uri2, long j10, int i10, long j11, String str3, String str4, String str5, MostRecentGameInfoEntity mostRecentGameInfoEntity, C4144m c4144m, boolean z10, boolean z11, String str6, String str7, Uri uri3, String str8, Uri uri4, String str9, long j12, C4132d0 c4132d0, C4147p c4147p, boolean z12, String str10) {
        this.f8094h = str;
        this.f8095i = str2;
        this.f8096j = uri;
        this.f8101o = str3;
        this.f8097k = uri2;
        this.f8102p = str4;
        this.f8098l = j10;
        this.f8099m = i10;
        this.f8100n = j11;
        this.f8103q = str5;
        this.f8106t = z10;
        this.f8104r = mostRecentGameInfoEntity;
        this.f8105s = c4144m;
        this.f8107u = z11;
        this.f8108v = str6;
        this.f8109w = str7;
        this.f8110x = uri3;
        this.f8111y = str8;
        this.f8112z = uri4;
        this.f8088A = str9;
        this.f8089B = j12;
        this.f8090C = c4132d0;
        this.f8091D = c4147p;
        this.f8092E = z12;
        this.f8093F = str10;
    }
}
