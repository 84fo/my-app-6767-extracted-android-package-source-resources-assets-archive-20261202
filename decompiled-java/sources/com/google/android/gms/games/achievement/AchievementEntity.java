package com.google.android.gms.games.achievement;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.PlayerEntity;
import p100ea.InterfaceC4142k;
import p127fa.C4998d;
import p127fa.InterfaceC4995a;
import p169ha.AbstractC6164p;
import p329o9.C9129c;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class AchievementEntity extends AbstractC6164p implements InterfaceC4995a {

    @NonNull
    public static final Parcelable.Creator<AchievementEntity> CREATOR = new C4998d();

    /* JADX INFO: renamed from: f */
    public final String f8113f;

    /* JADX INFO: renamed from: g */
    public final int f8114g;

    /* JADX INFO: renamed from: h */
    public final String f8115h;

    /* JADX INFO: renamed from: i */
    public final String f8116i;

    /* JADX INFO: renamed from: j */
    public final Uri f8117j;

    /* JADX INFO: renamed from: k */
    public final String f8118k;

    /* JADX INFO: renamed from: l */
    public final Uri f8119l;

    /* JADX INFO: renamed from: m */
    public final String f8120m;

    /* JADX INFO: renamed from: n */
    public final int f8121n;

    /* JADX INFO: renamed from: o */
    public final String f8122o;

    /* JADX INFO: renamed from: p */
    public final PlayerEntity f8123p;

    /* JADX INFO: renamed from: q */
    public final int f8124q;

    /* JADX INFO: renamed from: r */
    public final int f8125r;

    /* JADX INFO: renamed from: s */
    public final String f8126s;

    /* JADX INFO: renamed from: t */
    public final long f8127t;

    /* JADX INFO: renamed from: u */
    public final long f8128u;

    /* JADX INFO: renamed from: v */
    public final float f8129v;

    /* JADX INFO: renamed from: w */
    public final String f8130w;

    public AchievementEntity(@NonNull InterfaceC4995a interfaceC4995a) {
        String strMo9845I0 = interfaceC4995a.mo9845I0();
        this.f8113f = strMo9845I0;
        this.f8114g = interfaceC4995a.getType();
        this.f8115h = interfaceC4995a.getName();
        String description = interfaceC4995a.getDescription();
        this.f8116i = description;
        this.f8117j = interfaceC4995a.mo9846K();
        this.f8118k = interfaceC4995a.getUnlockedImageUrl();
        this.f8119l = interfaceC4995a.mo9844G2();
        this.f8120m = interfaceC4995a.getRevealedImageUrl();
        InterfaceC4142k interfaceC4142kZzb = interfaceC4995a.zzb();
        if (interfaceC4142kZzb != null) {
            this.f8123p = new PlayerEntity(interfaceC4142kZzb);
        } else {
            this.f8123p = null;
        }
        this.f8124q = interfaceC4995a.getState();
        this.f8127t = interfaceC4995a.mo9850g1();
        this.f8128u = interfaceC4995a.mo9852r2();
        this.f8129v = interfaceC4995a.zzc();
        this.f8130w = interfaceC4995a.zza();
        if (interfaceC4995a.getType() == 1) {
            this.f8121n = interfaceC4995a.mo9851p1();
            this.f8122o = interfaceC4995a.mo9847L1();
            this.f8125r = interfaceC4995a.mo9848M2();
            this.f8126s = interfaceC4995a.mo9849Z1();
        } else {
            this.f8121n = 0;
            this.f8122o = null;
            this.f8125r = 0;
            this.f8126s = null;
        }
        C9129c.m37399a(strMo9845I0);
        C9129c.m37399a(description);
    }

    /* JADX INFO: renamed from: A3 */
    public static boolean m9841A3(InterfaceC4995a interfaceC4995a, Object obj) {
        if (!(obj instanceof InterfaceC4995a)) {
            return false;
        }
        if (interfaceC4995a == obj) {
            return true;
        }
        InterfaceC4995a interfaceC4995a2 = (InterfaceC4995a) obj;
        if (interfaceC4995a2.getType() != interfaceC4995a.getType()) {
            return false;
        }
        return (interfaceC4995a.getType() != 1 || (interfaceC4995a2.mo9848M2() == interfaceC4995a.mo9848M2() && interfaceC4995a2.mo9851p1() == interfaceC4995a.mo9851p1())) && interfaceC4995a2.mo9852r2() == interfaceC4995a.mo9852r2() && interfaceC4995a2.getState() == interfaceC4995a.getState() && interfaceC4995a2.mo9850g1() == interfaceC4995a.mo9850g1() && C9171q.m37480b(interfaceC4995a2.mo9845I0(), interfaceC4995a.mo9845I0()) && C9171q.m37480b(interfaceC4995a2.zza(), interfaceC4995a.zza()) && C9171q.m37480b(interfaceC4995a2.getName(), interfaceC4995a.getName()) && C9171q.m37480b(interfaceC4995a2.getDescription(), interfaceC4995a.getDescription()) && C9171q.m37480b(interfaceC4995a2.zzb(), interfaceC4995a.zzb()) && interfaceC4995a2.zzc() == interfaceC4995a.zzc();
    }

    /* JADX INFO: renamed from: B3 */
    public static String m9842B3(InterfaceC4995a interfaceC4995a) {
        C9171q.a aVarM37483a = C9171q.m37482d(interfaceC4995a).m37483a("Id", interfaceC4995a.mo9845I0()).m37483a("Game Id", interfaceC4995a.zza()).m37483a("Type", Integer.valueOf(interfaceC4995a.getType())).m37483a("Name", interfaceC4995a.getName()).m37483a("Description", interfaceC4995a.getDescription()).m37483a("Player", interfaceC4995a.zzb()).m37483a("State", Integer.valueOf(interfaceC4995a.getState())).m37483a("Rarity Percent", Float.valueOf(interfaceC4995a.zzc()));
        if (interfaceC4995a.getType() == 1) {
            aVarM37483a.m37483a("CurrentSteps", Integer.valueOf(interfaceC4995a.mo9848M2()));
            aVarM37483a.m37483a("TotalSteps", Integer.valueOf(interfaceC4995a.mo9851p1()));
        }
        return aVarM37483a.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m9843a(InterfaceC4995a interfaceC4995a) {
        int iMo9848M2;
        int iMo9851p1;
        if (interfaceC4995a.getType() == 1) {
            iMo9848M2 = interfaceC4995a.mo9848M2();
            iMo9851p1 = interfaceC4995a.mo9851p1();
        } else {
            iMo9848M2 = 0;
            iMo9851p1 = 0;
        }
        return C9171q.m37481c(interfaceC4995a.mo9845I0(), interfaceC4995a.zza(), interfaceC4995a.getName(), Integer.valueOf(interfaceC4995a.getType()), interfaceC4995a.getDescription(), Long.valueOf(interfaceC4995a.mo9852r2()), Integer.valueOf(interfaceC4995a.getState()), Long.valueOf(interfaceC4995a.mo9850g1()), interfaceC4995a.zzb(), Integer.valueOf(iMo9848M2), Integer.valueOf(iMo9851p1));
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: G2 */
    public Uri mo9844G2() {
        return this.f8119l;
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    /* JADX INFO: renamed from: I0 */
    public String mo9845I0() {
        return this.f8113f;
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: K */
    public Uri mo9846K() {
        return this.f8117j;
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: L1 */
    public String mo9847L1() {
        C9129c.m37400b(getType() == 1);
        return this.f8122o;
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: M2 */
    public int mo9848M2() {
        C9129c.m37400b(getType() == 1);
        return this.f8125r;
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: Z1 */
    public String mo9849Z1() {
        C9129c.m37400b(getType() == 1);
        return this.f8126s;
    }

    public boolean equals(Object obj) {
        return m9841A3(this, obj);
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: g1 */
    public long mo9850g1() {
        return this.f8127t;
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    public String getDescription() {
        return this.f8116i;
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    public String getName() {
        return this.f8115h;
    }

    @Override // p127fa.InterfaceC4995a
    public String getRevealedImageUrl() {
        return this.f8120m;
    }

    @Override // p127fa.InterfaceC4995a
    public int getState() {
        return this.f8124q;
    }

    @Override // p127fa.InterfaceC4995a
    public int getType() {
        return this.f8114g;
    }

    @Override // p127fa.InterfaceC4995a
    public String getUnlockedImageUrl() {
        return this.f8118k;
    }

    public int hashCode() {
        return m9843a(this);
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: p1 */
    public int mo9851p1() {
        C9129c.m37400b(getType() == 1);
        return this.f8121n;
    }

    @Override // p127fa.InterfaceC4995a
    /* JADX INFO: renamed from: r2 */
    public long mo9852r2() {
        return this.f8128u;
    }

    @NonNull
    public String toString() {
        return m9842B3(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, mo9845I0(), false);
        C9977c.m39925n(parcel, 2, getType());
        C9977c.m39933v(parcel, 3, getName(), false);
        C9977c.m39933v(parcel, 4, getDescription(), false);
        C9977c.m39931t(parcel, 5, mo9846K(), i10, false);
        C9977c.m39933v(parcel, 6, getUnlockedImageUrl(), false);
        C9977c.m39931t(parcel, 7, mo9844G2(), i10, false);
        C9977c.m39933v(parcel, 8, getRevealedImageUrl(), false);
        C9977c.m39925n(parcel, 9, this.f8121n);
        C9977c.m39933v(parcel, 10, this.f8122o, false);
        C9977c.m39931t(parcel, 11, this.f8123p, i10, false);
        C9977c.m39925n(parcel, 12, getState());
        C9977c.m39925n(parcel, 13, this.f8125r);
        C9977c.m39933v(parcel, 14, this.f8126s, false);
        C9977c.m39929r(parcel, 15, mo9850g1());
        C9977c.m39929r(parcel, 16, mo9852r2());
        C9977c.m39922k(parcel, 17, this.f8129v);
        C9977c.m39933v(parcel, 18, this.f8130w, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // p127fa.InterfaceC4995a
    @NonNull
    public final String zza() {
        return this.f8130w;
    }

    @Override // p127fa.InterfaceC4995a
    public final InterfaceC4142k zzb() {
        return this.f8123p;
    }

    @Override // p127fa.InterfaceC4995a
    public final float zzc() {
        return this.f8129v;
    }

    public AchievementEntity(String str, int i10, String str2, String str3, Uri uri, String str4, Uri uri2, String str5, int i11, String str6, PlayerEntity playerEntity, int i12, int i13, String str7, long j10, long j11, float f10, String str8) {
        this.f8113f = str;
        this.f8114g = i10;
        this.f8115h = str2;
        this.f8116i = str3;
        this.f8117j = uri;
        this.f8118k = str4;
        this.f8119l = uri2;
        this.f8120m = str5;
        this.f8121n = i11;
        this.f8122o = str6;
        this.f8123p = playerEntity;
        this.f8124q = i12;
        this.f8125r = i13;
        this.f8126s = str7;
        this.f8127t = j10;
        this.f8128u = j11;
        this.f8129v = f10;
        this.f8130w = str8;
    }
}
