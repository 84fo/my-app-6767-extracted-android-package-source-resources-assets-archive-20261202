package com.google.android.gms.games.stats;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import p169ha.AbstractC6164p;
import p329o9.C9171q;
import p414ra.C10640b;
import p414ra.InterfaceC10639a;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public class PlayerStatsEntity extends AbstractC6164p implements InterfaceC10639a {

    @NonNull
    public static final Parcelable.Creator<PlayerStatsEntity> CREATOR = new C10640b();

    /* JADX INFO: renamed from: f */
    public final float f8238f;

    /* JADX INFO: renamed from: g */
    public final float f8239g;

    /* JADX INFO: renamed from: h */
    public final int f8240h;

    /* JADX INFO: renamed from: i */
    public final int f8241i;

    /* JADX INFO: renamed from: j */
    public final int f8242j;

    /* JADX INFO: renamed from: k */
    public final float f8243k;

    /* JADX INFO: renamed from: l */
    public final float f8244l;

    /* JADX INFO: renamed from: m */
    public final Bundle f8245m;

    /* JADX INFO: renamed from: n */
    public final float f8246n;

    /* JADX INFO: renamed from: o */
    public final float f8247o;

    /* JADX INFO: renamed from: p */
    public final float f8248p;

    public PlayerStatsEntity(float f10, float f11, int i10, int i11, int i12, float f12, float f13, Bundle bundle, float f14, float f15, float f16) {
        this.f8238f = f10;
        this.f8239g = f11;
        this.f8240h = i10;
        this.f8241i = i11;
        this.f8242j = i12;
        this.f8243k = f12;
        this.f8244l = f13;
        this.f8245m = bundle;
        this.f8246n = f14;
        this.f8247o = f15;
        this.f8248p = f16;
    }

    /* JADX INFO: renamed from: B3 */
    public static int m9932B3(InterfaceC10639a interfaceC10639a) {
        return C9171q.m37481c(Float.valueOf(interfaceC10639a.mo9945y3()), Float.valueOf(interfaceC10639a.mo9936I()), Integer.valueOf(interfaceC10639a.mo9944v1()), Integer.valueOf(interfaceC10639a.mo9939P0()), Integer.valueOf(interfaceC10639a.mo9940W1()), Float.valueOf(interfaceC10639a.mo9937K0()), Float.valueOf(interfaceC10639a.mo9941b0()), Float.valueOf(interfaceC10639a.mo9938M0()), Float.valueOf(interfaceC10639a.mo9943k3()), Float.valueOf(interfaceC10639a.mo9942f2()));
    }

    /* JADX INFO: renamed from: C3 */
    public static boolean m9933C3(InterfaceC10639a interfaceC10639a, Object obj) {
        if (!(obj instanceof InterfaceC10639a)) {
            return false;
        }
        if (interfaceC10639a == obj) {
            return true;
        }
        InterfaceC10639a interfaceC10639a2 = (InterfaceC10639a) obj;
        return C9171q.m37480b(Float.valueOf(interfaceC10639a2.mo9945y3()), Float.valueOf(interfaceC10639a.mo9945y3())) && C9171q.m37480b(Float.valueOf(interfaceC10639a2.mo9936I()), Float.valueOf(interfaceC10639a.mo9936I())) && C9171q.m37480b(Integer.valueOf(interfaceC10639a2.mo9944v1()), Integer.valueOf(interfaceC10639a.mo9944v1())) && C9171q.m37480b(Integer.valueOf(interfaceC10639a2.mo9939P0()), Integer.valueOf(interfaceC10639a.mo9939P0())) && C9171q.m37480b(Integer.valueOf(interfaceC10639a2.mo9940W1()), Integer.valueOf(interfaceC10639a.mo9940W1())) && C9171q.m37480b(Float.valueOf(interfaceC10639a2.mo9937K0()), Float.valueOf(interfaceC10639a.mo9937K0())) && C9171q.m37480b(Float.valueOf(interfaceC10639a2.mo9941b0()), Float.valueOf(interfaceC10639a.mo9941b0())) && C9171q.m37480b(Float.valueOf(interfaceC10639a2.mo9938M0()), Float.valueOf(interfaceC10639a.mo9938M0())) && C9171q.m37480b(Float.valueOf(interfaceC10639a2.mo9943k3()), Float.valueOf(interfaceC10639a.mo9943k3())) && C9171q.m37480b(Float.valueOf(interfaceC10639a2.mo9942f2()), Float.valueOf(interfaceC10639a.mo9942f2()));
    }

    /* JADX INFO: renamed from: D3 */
    public static String m9934D3(InterfaceC10639a interfaceC10639a) {
        return C9171q.m37482d(interfaceC10639a).m37483a("AverageSessionLength", Float.valueOf(interfaceC10639a.mo9945y3())).m37483a("ChurnProbability", Float.valueOf(interfaceC10639a.mo9936I())).m37483a("DaysSinceLastPlayed", Integer.valueOf(interfaceC10639a.mo9944v1())).m37483a("NumberOfPurchases", Integer.valueOf(interfaceC10639a.mo9939P0())).m37483a("NumberOfSessions", Integer.valueOf(interfaceC10639a.mo9940W1())).m37483a("SessionPercentile", Float.valueOf(interfaceC10639a.mo9937K0())).m37483a("SpendPercentile", Float.valueOf(interfaceC10639a.mo9941b0())).m37483a("SpendProbability", Float.valueOf(interfaceC10639a.mo9938M0())).m37483a("HighSpenderProbability", Float.valueOf(interfaceC10639a.mo9943k3())).m37483a("TotalSpendNext28Days", Float.valueOf(interfaceC10639a.mo9942f2())).toString();
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public final Bundle m9935A3() {
        return this.f8245m;
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: I */
    public final float mo9936I() {
        return this.f8239g;
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: K0 */
    public final float mo9937K0() {
        return this.f8243k;
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: M0 */
    public final float mo9938M0() {
        return this.f8246n;
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: P0 */
    public final int mo9939P0() {
        return this.f8241i;
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: W1 */
    public final int mo9940W1() {
        return this.f8242j;
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: b0 */
    public final float mo9941b0() {
        return this.f8244l;
    }

    public final boolean equals(Object obj) {
        return m9933C3(this, obj);
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: f2 */
    public final float mo9942f2() {
        return this.f8248p;
    }

    public final int hashCode() {
        return m9932B3(this);
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: k3 */
    public final float mo9943k3() {
        return this.f8247o;
    }

    @NonNull
    public final String toString() {
        return m9934D3(this);
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: v1 */
    public final int mo9944v1() {
        return this.f8240h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        C10640b.m42023a(this, parcel, i10);
    }

    @Override // p414ra.InterfaceC10639a
    /* JADX INFO: renamed from: y3 */
    public final float mo9945y3() {
        return this.f8238f;
    }
}
