package com.google.android.gms.games.leaderboard;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.PlayerEntity;
import na.InterfaceC8660b;
import p100ea.InterfaceC4142k;
import p329o9.C9171q;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class LeaderboardScoreEntity implements InterfaceC8660b {

    /* JADX INFO: renamed from: a */
    public final long f8192a;

    /* JADX INFO: renamed from: b */
    public final String f8193b;

    /* JADX INFO: renamed from: c */
    public final String f8194c;

    /* JADX INFO: renamed from: d */
    public final long f8195d;

    /* JADX INFO: renamed from: e */
    public final long f8196e;

    /* JADX INFO: renamed from: f */
    public final String f8197f;

    /* JADX INFO: renamed from: g */
    public final Uri f8198g;

    /* JADX INFO: renamed from: h */
    public final Uri f8199h;

    /* JADX INFO: renamed from: i */
    public final PlayerEntity f8200i;

    /* JADX INFO: renamed from: j */
    public final String f8201j;

    /* JADX INFO: renamed from: k */
    public final String f8202k;

    /* JADX INFO: renamed from: l */
    public final String f8203l;

    /* JADX INFO: renamed from: a */
    public static int m9887a(InterfaceC8660b interfaceC8660b) {
        return C9171q.m37481c(Long.valueOf(interfaceC8660b.mo9898p2()), interfaceC8660b.mo9899x1(), Long.valueOf(interfaceC8660b.mo9897n2()), interfaceC8660b.mo9894h1(), Long.valueOf(interfaceC8660b.mo9896j2()), interfaceC8660b.mo9891S2(), interfaceC8660b.mo9892a3(), interfaceC8660b.mo9895i3(), interfaceC8660b.mo9890N());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9888b(InterfaceC8660b interfaceC8660b, Object obj) {
        if (!(obj instanceof InterfaceC8660b)) {
            return false;
        }
        if (interfaceC8660b == obj) {
            return true;
        }
        InterfaceC8660b interfaceC8660b2 = (InterfaceC8660b) obj;
        return C9171q.m37480b(Long.valueOf(interfaceC8660b2.mo9898p2()), Long.valueOf(interfaceC8660b.mo9898p2())) && C9171q.m37480b(interfaceC8660b2.mo9899x1(), interfaceC8660b.mo9899x1()) && C9171q.m37480b(Long.valueOf(interfaceC8660b2.mo9897n2()), Long.valueOf(interfaceC8660b.mo9897n2())) && C9171q.m37480b(interfaceC8660b2.mo9894h1(), interfaceC8660b.mo9894h1()) && C9171q.m37480b(Long.valueOf(interfaceC8660b2.mo9896j2()), Long.valueOf(interfaceC8660b.mo9896j2())) && C9171q.m37480b(interfaceC8660b2.mo9891S2(), interfaceC8660b.mo9891S2()) && C9171q.m37480b(interfaceC8660b2.mo9892a3(), interfaceC8660b.mo9892a3()) && C9171q.m37480b(interfaceC8660b2.mo9895i3(), interfaceC8660b.mo9895i3()) && C9171q.m37480b(interfaceC8660b2.mo9890N(), interfaceC8660b.mo9890N()) && C9171q.m37480b(interfaceC8660b2.mo9893f0(), interfaceC8660b.mo9893f0());
    }

    /* JADX INFO: renamed from: f */
    public static String m9889f(InterfaceC8660b interfaceC8660b) {
        return C9171q.m37482d(interfaceC8660b).m37483a("Rank", Long.valueOf(interfaceC8660b.mo9898p2())).m37483a("DisplayRank", interfaceC8660b.mo9899x1()).m37483a("Score", Long.valueOf(interfaceC8660b.mo9897n2())).m37483a("DisplayScore", interfaceC8660b.mo9894h1()).m37483a("Timestamp", Long.valueOf(interfaceC8660b.mo9896j2())).m37483a("DisplayName", interfaceC8660b.mo9891S2()).m37483a("IconImageUri", interfaceC8660b.mo9892a3()).m37483a("IconImageUrl", interfaceC8660b.getScoreHolderIconImageUrl()).m37483a("HiResImageUri", interfaceC8660b.mo9895i3()).m37483a("HiResImageUrl", interfaceC8660b.getScoreHolderHiResImageUrl()).m37483a("Player", interfaceC8660b.mo9890N() == null ? null : interfaceC8660b.mo9890N()).m37483a("ScoreTag", interfaceC8660b.mo9893f0()).toString();
    }

    @Override // na.InterfaceC8660b
    @NonNull
    /* JADX INFO: renamed from: N */
    public final InterfaceC4142k mo9890N() {
        return this.f8200i;
    }

    @Override // na.InterfaceC8660b
    @NonNull
    /* JADX INFO: renamed from: S2 */
    public final String mo9891S2() {
        PlayerEntity playerEntity = this.f8200i;
        return playerEntity == null ? this.f8197f : playerEntity.mo9837m();
    }

    @Override // na.InterfaceC8660b
    @NonNull
    /* JADX INFO: renamed from: a3 */
    public final Uri mo9892a3() {
        PlayerEntity playerEntity = this.f8200i;
        return playerEntity == null ? this.f8198g : playerEntity.mo9835h();
    }

    public final boolean equals(Object obj) {
        return m9888b(this, obj);
    }

    @Override // na.InterfaceC8660b
    @NonNull
    /* JADX INFO: renamed from: f0 */
    public final String mo9893f0() {
        return this.f8201j;
    }

    @Override // na.InterfaceC8660b
    @NonNull
    public String getScoreHolderHiResImageUrl() {
        PlayerEntity playerEntity = this.f8200i;
        return playerEntity == null ? this.f8203l : playerEntity.getHiResImageUrl();
    }

    @Override // na.InterfaceC8660b
    @NonNull
    public String getScoreHolderIconImageUrl() {
        PlayerEntity playerEntity = this.f8200i;
        return playerEntity == null ? this.f8202k : playerEntity.getIconImageUrl();
    }

    @Override // na.InterfaceC8660b
    @NonNull
    /* JADX INFO: renamed from: h1 */
    public final String mo9894h1() {
        return this.f8194c;
    }

    public final int hashCode() {
        return m9887a(this);
    }

    @Override // na.InterfaceC8660b
    @NonNull
    /* JADX INFO: renamed from: i3 */
    public final Uri mo9895i3() {
        PlayerEntity playerEntity = this.f8200i;
        return playerEntity == null ? this.f8199h : playerEntity.mo9828E();
    }

    @Override // na.InterfaceC8660b
    /* JADX INFO: renamed from: j2 */
    public final long mo9896j2() {
        return this.f8196e;
    }

    @Override // na.InterfaceC8660b
    /* JADX INFO: renamed from: n2 */
    public final long mo9897n2() {
        return this.f8195d;
    }

    @Override // na.InterfaceC8660b
    /* JADX INFO: renamed from: p2 */
    public final long mo9898p2() {
        return this.f8192a;
    }

    @NonNull
    public final String toString() {
        return m9889f(this);
    }

    @Override // na.InterfaceC8660b
    @NonNull
    /* JADX INFO: renamed from: x1 */
    public final String mo9899x1() {
        return this.f8193b;
    }
}
