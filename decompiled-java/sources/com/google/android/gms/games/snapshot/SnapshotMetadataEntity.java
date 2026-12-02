package com.google.android.gms.games.snapshot;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.PlayerEntity;
import p100ea.InterfaceC4133e;
import p100ea.InterfaceC4142k;
import p169ha.AbstractC6164p;
import p329o9.C9171q;
import p361p9.C9977c;
import qa.C10258g;
import qa.InterfaceC10254c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class SnapshotMetadataEntity extends AbstractC6164p implements InterfaceC10254c {

    @NonNull
    public static final Parcelable.Creator<SnapshotMetadataEntity> CREATOR = new C10258g();

    /* JADX INFO: renamed from: f */
    public final GameEntity f8224f;

    /* JADX INFO: renamed from: g */
    public final PlayerEntity f8225g;

    /* JADX INFO: renamed from: h */
    public final String f8226h;

    /* JADX INFO: renamed from: i */
    public final Uri f8227i;

    /* JADX INFO: renamed from: j */
    public final String f8228j;

    /* JADX INFO: renamed from: k */
    public final String f8229k;

    /* JADX INFO: renamed from: l */
    public final String f8230l;

    /* JADX INFO: renamed from: m */
    public final long f8231m;

    /* JADX INFO: renamed from: n */
    public final long f8232n;

    /* JADX INFO: renamed from: o */
    public final float f8233o;

    /* JADX INFO: renamed from: p */
    public final String f8234p;

    /* JADX INFO: renamed from: q */
    public final boolean f8235q;

    /* JADX INFO: renamed from: r */
    public final long f8236r;

    /* JADX INFO: renamed from: s */
    public final String f8237s;

    public SnapshotMetadataEntity(GameEntity gameEntity, PlayerEntity playerEntity, String str, Uri uri, String str2, String str3, String str4, long j10, long j11, float f10, String str5, boolean z10, long j12, String str6) {
        this.f8224f = gameEntity;
        this.f8225g = playerEntity;
        this.f8226h = str;
        this.f8227i = uri;
        this.f8228j = str2;
        this.f8233o = f10;
        this.f8229k = str3;
        this.f8230l = str4;
        this.f8231m = j10;
        this.f8232n = j11;
        this.f8234p = str5;
        this.f8235q = z10;
        this.f8236r = j12;
        this.f8237s = str6;
    }

    /* JADX INFO: renamed from: A3 */
    public static boolean m9918A3(InterfaceC10254c interfaceC10254c, Object obj) {
        if (!(obj instanceof InterfaceC10254c)) {
            return false;
        }
        if (interfaceC10254c == obj) {
            return true;
        }
        InterfaceC10254c interfaceC10254c2 = (InterfaceC10254c) obj;
        return C9171q.m37480b(interfaceC10254c2.mo9931z3(), interfaceC10254c.mo9931z3()) && C9171q.m37480b(interfaceC10254c2.mo9927Z0(), interfaceC10254c.mo9927Z0()) && C9171q.m37480b(interfaceC10254c2.mo9930v3(), interfaceC10254c.mo9930v3()) && C9171q.m37480b(interfaceC10254c2.mo9924T0(), interfaceC10254c.mo9924T0()) && C9171q.m37480b(Float.valueOf(interfaceC10254c2.mo9929o3()), Float.valueOf(interfaceC10254c.mo9929o3())) && C9171q.m37480b(interfaceC10254c2.zza(), interfaceC10254c.zza()) && C9171q.m37480b(interfaceC10254c2.getDescription(), interfaceC10254c.getDescription()) && C9171q.m37480b(Long.valueOf(interfaceC10254c2.mo9928i0()), Long.valueOf(interfaceC10254c.mo9928i0())) && C9171q.m37480b(Long.valueOf(interfaceC10254c2.mo9926Y1()), Long.valueOf(interfaceC10254c.mo9926Y1())) && C9171q.m37480b(interfaceC10254c2.mo9922D1(), interfaceC10254c.mo9922D1()) && C9171q.m37480b(Boolean.valueOf(interfaceC10254c2.mo9925U2()), Boolean.valueOf(interfaceC10254c.mo9925U2())) && C9171q.m37480b(Long.valueOf(interfaceC10254c2.mo9921A0()), Long.valueOf(interfaceC10254c.mo9921A0())) && C9171q.m37480b(interfaceC10254c2.mo9923F2(), interfaceC10254c.mo9923F2());
    }

    /* JADX INFO: renamed from: B3 */
    public static String m9919B3(InterfaceC10254c interfaceC10254c) {
        return C9171q.m37482d(interfaceC10254c).m37483a("Game", interfaceC10254c.mo9931z3()).m37483a("Owner", interfaceC10254c.mo9927Z0()).m37483a("SnapshotId", interfaceC10254c.mo9930v3()).m37483a("CoverImageUri", interfaceC10254c.mo9924T0()).m37483a("CoverImageUrl", interfaceC10254c.getCoverImageUrl()).m37483a("CoverImageAspectRatio", Float.valueOf(interfaceC10254c.mo9929o3())).m37483a("Description", interfaceC10254c.getDescription()).m37483a("LastModifiedTimestamp", Long.valueOf(interfaceC10254c.mo9928i0())).m37483a("PlayedTime", Long.valueOf(interfaceC10254c.mo9926Y1())).m37483a("UniqueName", interfaceC10254c.mo9922D1()).m37483a("ChangePending", Boolean.valueOf(interfaceC10254c.mo9925U2())).m37483a("ProgressValue", Long.valueOf(interfaceC10254c.mo9921A0())).m37483a("DeviceName", interfaceC10254c.mo9923F2()).toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m9920a(InterfaceC10254c interfaceC10254c) {
        return C9171q.m37481c(interfaceC10254c.mo9931z3(), interfaceC10254c.mo9927Z0(), interfaceC10254c.mo9930v3(), interfaceC10254c.mo9924T0(), Float.valueOf(interfaceC10254c.mo9929o3()), interfaceC10254c.zza(), interfaceC10254c.getDescription(), Long.valueOf(interfaceC10254c.mo9928i0()), Long.valueOf(interfaceC10254c.mo9926Y1()), interfaceC10254c.mo9922D1(), Boolean.valueOf(interfaceC10254c.mo9925U2()), Long.valueOf(interfaceC10254c.mo9921A0()), interfaceC10254c.mo9923F2());
    }

    @Override // qa.InterfaceC10254c
    /* JADX INFO: renamed from: A0 */
    public long mo9921A0() {
        return this.f8236r;
    }

    @Override // qa.InterfaceC10254c
    @NonNull
    /* JADX INFO: renamed from: D1 */
    public String mo9922D1() {
        return this.f8234p;
    }

    @Override // qa.InterfaceC10254c
    @NonNull
    /* JADX INFO: renamed from: F2 */
    public String mo9923F2() {
        return this.f8237s;
    }

    @Override // qa.InterfaceC10254c
    /* JADX INFO: renamed from: T0 */
    public Uri mo9924T0() {
        return this.f8227i;
    }

    @Override // qa.InterfaceC10254c
    /* JADX INFO: renamed from: U2 */
    public boolean mo9925U2() {
        return this.f8235q;
    }

    @Override // qa.InterfaceC10254c
    /* JADX INFO: renamed from: Y1 */
    public long mo9926Y1() {
        return this.f8232n;
    }

    @Override // qa.InterfaceC10254c
    @NonNull
    /* JADX INFO: renamed from: Z0 */
    public InterfaceC4142k mo9927Z0() {
        return this.f8225g;
    }

    public boolean equals(Object obj) {
        return m9918A3(this, obj);
    }

    @Override // qa.InterfaceC10254c
    public String getCoverImageUrl() {
        return this.f8228j;
    }

    @Override // qa.InterfaceC10254c
    @NonNull
    public String getDescription() {
        return this.f8230l;
    }

    public int hashCode() {
        return m9920a(this);
    }

    @Override // qa.InterfaceC10254c
    /* JADX INFO: renamed from: i0 */
    public long mo9928i0() {
        return this.f8231m;
    }

    @Override // qa.InterfaceC10254c
    /* JADX INFO: renamed from: o3 */
    public float mo9929o3() {
        return this.f8233o;
    }

    @NonNull
    public String toString() {
        return m9919B3(this);
    }

    @Override // qa.InterfaceC10254c
    @NonNull
    /* JADX INFO: renamed from: v3 */
    public String mo9930v3() {
        return this.f8226h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, mo9931z3(), i10, false);
        C9977c.m39931t(parcel, 2, mo9927Z0(), i10, false);
        C9977c.m39933v(parcel, 3, mo9930v3(), false);
        C9977c.m39931t(parcel, 5, mo9924T0(), i10, false);
        C9977c.m39933v(parcel, 6, getCoverImageUrl(), false);
        C9977c.m39933v(parcel, 7, this.f8229k, false);
        C9977c.m39933v(parcel, 8, getDescription(), false);
        C9977c.m39929r(parcel, 9, mo9928i0());
        C9977c.m39929r(parcel, 10, mo9926Y1());
        C9977c.m39922k(parcel, 11, mo9929o3());
        C9977c.m39933v(parcel, 12, mo9922D1(), false);
        C9977c.m39914c(parcel, 13, mo9925U2());
        C9977c.m39929r(parcel, 14, mo9921A0());
        C9977c.m39933v(parcel, 15, mo9923F2(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // qa.InterfaceC10254c
    @NonNull
    /* JADX INFO: renamed from: z3 */
    public InterfaceC4133e mo9931z3() {
        return this.f8224f;
    }

    @Override // qa.InterfaceC10254c
    @NonNull
    public final String zza() {
        return this.f8229k;
    }

    public SnapshotMetadataEntity(@NonNull InterfaceC10254c interfaceC10254c) {
        PlayerEntity playerEntity = new PlayerEntity(interfaceC10254c.mo9927Z0());
        this.f8224f = new GameEntity(interfaceC10254c.mo9931z3());
        this.f8225g = playerEntity;
        this.f8226h = interfaceC10254c.mo9930v3();
        this.f8227i = interfaceC10254c.mo9924T0();
        this.f8228j = interfaceC10254c.getCoverImageUrl();
        this.f8233o = interfaceC10254c.mo9929o3();
        this.f8229k = interfaceC10254c.zza();
        this.f8230l = interfaceC10254c.getDescription();
        this.f8231m = interfaceC10254c.mo9928i0();
        this.f8232n = interfaceC10254c.mo9926Y1();
        this.f8234p = interfaceC10254c.mo9922D1();
        this.f8235q = interfaceC10254c.mo9925U2();
        this.f8236r = interfaceC10254c.mo9921A0();
        this.f8237s = interfaceC10254c.mo9923F2();
    }
}
