package com.google.android.gms.games.leaderboard;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import java.util.ArrayList;
import na.InterfaceC8659a;
import na.InterfaceC8661c;
import p329o9.C9171q;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class LeaderboardEntity implements InterfaceC8659a {

    /* JADX INFO: renamed from: a */
    public final String f8186a;

    /* JADX INFO: renamed from: b */
    public final String f8187b;

    /* JADX INFO: renamed from: c */
    public final Uri f8188c;

    /* JADX INFO: renamed from: d */
    public final int f8189d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f8190e;

    /* JADX INFO: renamed from: f */
    public final String f8191f;

    /* JADX INFO: renamed from: a */
    public static int m9879a(InterfaceC8659a interfaceC8659a) {
        return C9171q.m37481c(interfaceC8659a.mo9882X2(), interfaceC8659a.mo9885m(), interfaceC8659a.mo9884h(), Integer.valueOf(interfaceC8659a.mo9886x0()), interfaceC8659a.mo9883e2());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9880b(InterfaceC8659a interfaceC8659a, Object obj) {
        if (!(obj instanceof InterfaceC8659a)) {
            return false;
        }
        if (interfaceC8659a == obj) {
            return true;
        }
        InterfaceC8659a interfaceC8659a2 = (InterfaceC8659a) obj;
        return C9171q.m37480b(interfaceC8659a2.mo9882X2(), interfaceC8659a.mo9882X2()) && C9171q.m37480b(interfaceC8659a2.mo9885m(), interfaceC8659a.mo9885m()) && C9171q.m37480b(interfaceC8659a2.mo9884h(), interfaceC8659a.mo9884h()) && C9171q.m37480b(Integer.valueOf(interfaceC8659a2.mo9886x0()), Integer.valueOf(interfaceC8659a.mo9886x0())) && C9171q.m37480b(interfaceC8659a2.mo9883e2(), interfaceC8659a.mo9883e2());
    }

    /* JADX INFO: renamed from: f */
    public static String m9881f(InterfaceC8659a interfaceC8659a) {
        return C9171q.m37482d(interfaceC8659a).m37483a("LeaderboardId", interfaceC8659a.mo9882X2()).m37483a("DisplayName", interfaceC8659a.mo9885m()).m37483a("IconImageUri", interfaceC8659a.mo9884h()).m37483a("IconImageUrl", interfaceC8659a.getIconImageUrl()).m37483a("ScoreOrder", Integer.valueOf(interfaceC8659a.mo9886x0())).m37483a("Variants", interfaceC8659a.mo9883e2()).toString();
    }

    @Override // na.InterfaceC8659a
    @NonNull
    /* JADX INFO: renamed from: X2 */
    public final String mo9882X2() {
        return this.f8186a;
    }

    @Override // na.InterfaceC8659a
    @NonNull
    /* JADX INFO: renamed from: e2 */
    public final ArrayList<InterfaceC8661c> mo9883e2() {
        return new ArrayList<>(this.f8190e);
    }

    public final boolean equals(Object obj) {
        return m9880b(this, obj);
    }

    @Override // na.InterfaceC8659a
    @NonNull
    public String getIconImageUrl() {
        return this.f8191f;
    }

    @Override // na.InterfaceC8659a
    @NonNull
    /* JADX INFO: renamed from: h */
    public final Uri mo9884h() {
        return this.f8188c;
    }

    public final int hashCode() {
        return m9879a(this);
    }

    @Override // na.InterfaceC8659a
    @NonNull
    /* JADX INFO: renamed from: m */
    public final String mo9885m() {
        return this.f8187b;
    }

    @NonNull
    public final String toString() {
        return m9881f(this);
    }

    @Override // na.InterfaceC8659a
    /* JADX INFO: renamed from: x0 */
    public final int mo9886x0() {
        return this.f8189d;
    }
}
