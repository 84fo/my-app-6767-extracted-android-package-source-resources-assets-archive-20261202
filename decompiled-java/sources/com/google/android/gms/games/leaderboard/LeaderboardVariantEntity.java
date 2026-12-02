package com.google.android.gms.games.leaderboard;

import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import gb.C5832m2;
import na.InterfaceC8661c;
import p329o9.C9171q;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class LeaderboardVariantEntity implements InterfaceC8661c {

    /* JADX INFO: renamed from: a */
    public final int f8204a;

    /* JADX INFO: renamed from: b */
    public final int f8205b;

    /* JADX INFO: renamed from: c */
    public final boolean f8206c;

    /* JADX INFO: renamed from: d */
    public final long f8207d;

    /* JADX INFO: renamed from: e */
    public final String f8208e;

    /* JADX INFO: renamed from: f */
    public final long f8209f;

    /* JADX INFO: renamed from: g */
    public final String f8210g;

    /* JADX INFO: renamed from: h */
    public final long f8211h;

    /* JADX INFO: renamed from: i */
    public final String f8212i;

    /* JADX INFO: renamed from: j */
    public final String f8213j;

    /* JADX INFO: renamed from: k */
    public final String f8214k;

    /* JADX INFO: renamed from: a */
    public static int m9900a(InterfaceC8661c interfaceC8661c) {
        return C9171q.m37481c(Integer.valueOf(interfaceC8661c.mo9908Y2()), Integer.valueOf(interfaceC8661c.mo9904B1()), Boolean.valueOf(interfaceC8661c.mo9907T()), Long.valueOf(interfaceC8661c.mo9909l1()), interfaceC8661c.mo9905L(), Long.valueOf(interfaceC8661c.mo9906Q2()), interfaceC8661c.mo9910n1(), Long.valueOf(interfaceC8661c.mo9903A2()), interfaceC8661c.zza(), interfaceC8661c.zzc(), interfaceC8661c.zzb());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9901b(InterfaceC8661c interfaceC8661c, Object obj) {
        if (!(obj instanceof InterfaceC8661c)) {
            return false;
        }
        if (interfaceC8661c == obj) {
            return true;
        }
        InterfaceC8661c interfaceC8661c2 = (InterfaceC8661c) obj;
        return C9171q.m37480b(Integer.valueOf(interfaceC8661c2.mo9908Y2()), Integer.valueOf(interfaceC8661c.mo9908Y2())) && C9171q.m37480b(Integer.valueOf(interfaceC8661c2.mo9904B1()), Integer.valueOf(interfaceC8661c.mo9904B1())) && C9171q.m37480b(Boolean.valueOf(interfaceC8661c2.mo9907T()), Boolean.valueOf(interfaceC8661c.mo9907T())) && C9171q.m37480b(Long.valueOf(interfaceC8661c2.mo9909l1()), Long.valueOf(interfaceC8661c.mo9909l1())) && C9171q.m37480b(interfaceC8661c2.mo9905L(), interfaceC8661c.mo9905L()) && C9171q.m37480b(Long.valueOf(interfaceC8661c2.mo9906Q2()), Long.valueOf(interfaceC8661c.mo9906Q2())) && C9171q.m37480b(interfaceC8661c2.mo9910n1(), interfaceC8661c.mo9910n1()) && C9171q.m37480b(Long.valueOf(interfaceC8661c2.mo9903A2()), Long.valueOf(interfaceC8661c.mo9903A2())) && C9171q.m37480b(interfaceC8661c2.zza(), interfaceC8661c.zza()) && C9171q.m37480b(interfaceC8661c2.zzc(), interfaceC8661c.zzc()) && C9171q.m37480b(interfaceC8661c2.zzb(), interfaceC8661c.zzb());
    }

    /* JADX INFO: renamed from: f */
    public static String m9902f(InterfaceC8661c interfaceC8661c) {
        String str;
        C9171q.a aVarM37483a = C9171q.m37482d(interfaceC8661c).m37483a("TimeSpan", C5832m2.m26044a(interfaceC8661c.mo9908Y2()));
        int iMo9904B1 = interfaceC8661c.mo9904B1();
        if (iMo9904B1 == -1) {
            str = "UNKNOWN";
        } else if (iMo9904B1 == 0) {
            str = "PUBLIC";
        } else if (iMo9904B1 != 1) {
            str = "SOCIAL_1P";
            if (iMo9904B1 != 2) {
                if (iMo9904B1 == 3) {
                    str = "FRIENDS";
                } else if (iMo9904B1 != 4) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iMo9904B1).length() + 32);
                    sb2.append("Unknown leaderboard collection: ");
                    sb2.append(iMo9904B1);
                    throw new IllegalArgumentException(sb2.toString());
                }
            }
        } else {
            str = "SOCIAL";
        }
        C9171q.a aVarM37483a2 = aVarM37483a.m37483a("Collection", str);
        boolean zMo9907T = interfaceC8661c.mo9907T();
        String strMo9910n1 = PayloadNotificationChannel.SOUND_NONE;
        C9171q.a aVarM37483a3 = aVarM37483a2.m37483a("RawPlayerScore", zMo9907T ? Long.valueOf(interfaceC8661c.mo9909l1()) : PayloadNotificationChannel.SOUND_NONE).m37483a("DisplayPlayerScore", interfaceC8661c.mo9907T() ? interfaceC8661c.mo9905L() : PayloadNotificationChannel.SOUND_NONE).m37483a("PlayerRank", interfaceC8661c.mo9907T() ? Long.valueOf(interfaceC8661c.mo9906Q2()) : PayloadNotificationChannel.SOUND_NONE);
        if (interfaceC8661c.mo9907T()) {
            strMo9910n1 = interfaceC8661c.mo9910n1();
        }
        return aVarM37483a3.m37483a("DisplayPlayerRank", strMo9910n1).m37483a("NumScores", Long.valueOf(interfaceC8661c.mo9903A2())).m37483a("TopPageNextToken", interfaceC8661c.zza()).m37483a("WindowPageNextToken", interfaceC8661c.zzc()).m37483a("WindowPagePrevToken", interfaceC8661c.zzb()).toString();
    }

    @Override // na.InterfaceC8661c
    /* JADX INFO: renamed from: A2 */
    public final long mo9903A2() {
        return this.f8211h;
    }

    @Override // na.InterfaceC8661c
    /* JADX INFO: renamed from: B1 */
    public final int mo9904B1() {
        return this.f8205b;
    }

    @Override // na.InterfaceC8661c
    @NonNull
    /* JADX INFO: renamed from: L */
    public final String mo9905L() {
        return this.f8208e;
    }

    @Override // na.InterfaceC8661c
    /* JADX INFO: renamed from: Q2 */
    public final long mo9906Q2() {
        return this.f8209f;
    }

    @Override // na.InterfaceC8661c
    /* JADX INFO: renamed from: T */
    public final boolean mo9907T() {
        return this.f8206c;
    }

    @Override // na.InterfaceC8661c
    /* JADX INFO: renamed from: Y2 */
    public final int mo9908Y2() {
        return this.f8204a;
    }

    public final boolean equals(Object obj) {
        return m9901b(this, obj);
    }

    public final int hashCode() {
        return m9900a(this);
    }

    @Override // na.InterfaceC8661c
    /* JADX INFO: renamed from: l1 */
    public final long mo9909l1() {
        return this.f8207d;
    }

    @Override // na.InterfaceC8661c
    @NonNull
    /* JADX INFO: renamed from: n1 */
    public final String mo9910n1() {
        return this.f8210g;
    }

    @NonNull
    public final String toString() {
        return m9902f(this);
    }

    @Override // na.InterfaceC8661c
    @NonNull
    public final String zza() {
        return this.f8212i;
    }

    @Override // na.InterfaceC8661c
    @NonNull
    public final String zzb() {
        return this.f8213j;
    }

    @Override // na.InterfaceC8661c
    @NonNull
    public final String zzc() {
        return this.f8214k;
    }
}
