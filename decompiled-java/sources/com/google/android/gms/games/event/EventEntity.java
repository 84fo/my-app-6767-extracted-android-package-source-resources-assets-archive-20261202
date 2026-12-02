package com.google.android.gms.games.event;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.PlayerEntity;
import ga.C5780b;
import ga.InterfaceC5779a;
import p100ea.InterfaceC4142k;
import p169ha.AbstractC6164p;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("GamesGmsClientImpl.java")
public final class EventEntity extends AbstractC6164p implements InterfaceC5779a {

    @NonNull
    public static final Parcelable.Creator<EventEntity> CREATOR = new C5780b();

    /* JADX INFO: renamed from: f */
    public final String f8131f;

    /* JADX INFO: renamed from: g */
    public final String f8132g;

    /* JADX INFO: renamed from: h */
    public final String f8133h;

    /* JADX INFO: renamed from: i */
    public final Uri f8134i;

    /* JADX INFO: renamed from: j */
    public final String f8135j;

    /* JADX INFO: renamed from: k */
    public final PlayerEntity f8136k;

    /* JADX INFO: renamed from: l */
    public final long f8137l;

    /* JADX INFO: renamed from: m */
    public final String f8138m;

    /* JADX INFO: renamed from: n */
    public final boolean f8139n;

    public EventEntity(String str, String str2, String str3, Uri uri, String str4, InterfaceC4142k interfaceC4142k, long j10, String str5, boolean z10) {
        this.f8131f = str;
        this.f8132g = str2;
        this.f8133h = str3;
        this.f8134i = uri;
        this.f8135j = str4;
        this.f8136k = new PlayerEntity(interfaceC4142k);
        this.f8137l = j10;
        this.f8138m = str5;
        this.f8139n = z10;
    }

    /* JADX INFO: renamed from: A3 */
    public static boolean m9853A3(InterfaceC5779a interfaceC5779a, Object obj) {
        if (!(obj instanceof InterfaceC5779a)) {
            return false;
        }
        if (interfaceC5779a == obj) {
            return true;
        }
        InterfaceC5779a interfaceC5779a2 = (InterfaceC5779a) obj;
        return C9171q.m37480b(interfaceC5779a2.mo9857V0(), interfaceC5779a.mo9857V0()) && C9171q.m37480b(interfaceC5779a2.getName(), interfaceC5779a.getName()) && C9171q.m37480b(interfaceC5779a2.getDescription(), interfaceC5779a.getDescription()) && C9171q.m37480b(interfaceC5779a2.mo9858h(), interfaceC5779a.mo9858h()) && C9171q.m37480b(interfaceC5779a2.getIconImageUrl(), interfaceC5779a.getIconImageUrl()) && C9171q.m37480b(interfaceC5779a2.mo9856Q1(), interfaceC5779a.mo9856Q1()) && C9171q.m37480b(Long.valueOf(interfaceC5779a2.getValue()), Long.valueOf(interfaceC5779a.getValue())) && C9171q.m37480b(interfaceC5779a2.mo9859p3(), interfaceC5779a.mo9859p3()) && C9171q.m37480b(Boolean.valueOf(interfaceC5779a2.isVisible()), Boolean.valueOf(interfaceC5779a.isVisible()));
    }

    /* JADX INFO: renamed from: B3 */
    public static String m9854B3(InterfaceC5779a interfaceC5779a) {
        return C9171q.m37482d(interfaceC5779a).m37483a("Id", interfaceC5779a.mo9857V0()).m37483a("Name", interfaceC5779a.getName()).m37483a("Description", interfaceC5779a.getDescription()).m37483a("IconImageUri", interfaceC5779a.mo9858h()).m37483a("IconImageUrl", interfaceC5779a.getIconImageUrl()).m37483a("Player", interfaceC5779a.mo9856Q1()).m37483a("Value", Long.valueOf(interfaceC5779a.getValue())).m37483a("FormattedValue", interfaceC5779a.mo9859p3()).m37483a("isVisible", Boolean.valueOf(interfaceC5779a.isVisible())).toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m9855a(InterfaceC5779a interfaceC5779a) {
        return C9171q.m37481c(interfaceC5779a.mo9857V0(), interfaceC5779a.getName(), interfaceC5779a.getDescription(), interfaceC5779a.mo9858h(), interfaceC5779a.getIconImageUrl(), interfaceC5779a.mo9856Q1(), Long.valueOf(interfaceC5779a.getValue()), interfaceC5779a.mo9859p3(), Boolean.valueOf(interfaceC5779a.isVisible()));
    }

    @Override // ga.InterfaceC5779a
    @NonNull
    /* JADX INFO: renamed from: Q1 */
    public InterfaceC4142k mo9856Q1() {
        return this.f8136k;
    }

    @Override // ga.InterfaceC5779a
    @NonNull
    /* JADX INFO: renamed from: V0 */
    public String mo9857V0() {
        return this.f8131f;
    }

    public boolean equals(Object obj) {
        return m9853A3(this, obj);
    }

    @Override // ga.InterfaceC5779a
    @NonNull
    public String getDescription() {
        return this.f8133h;
    }

    @Override // ga.InterfaceC5779a
    @NonNull
    public String getIconImageUrl() {
        return this.f8135j;
    }

    @Override // ga.InterfaceC5779a
    @NonNull
    public String getName() {
        return this.f8132g;
    }

    @Override // ga.InterfaceC5779a
    public long getValue() {
        return this.f8137l;
    }

    @Override // ga.InterfaceC5779a
    @NonNull
    /* JADX INFO: renamed from: h */
    public Uri mo9858h() {
        return this.f8134i;
    }

    public int hashCode() {
        return m9855a(this);
    }

    @Override // ga.InterfaceC5779a
    public boolean isVisible() {
        return this.f8139n;
    }

    @Override // ga.InterfaceC5779a
    @NonNull
    /* JADX INFO: renamed from: p3 */
    public String mo9859p3() {
        return this.f8138m;
    }

    @NonNull
    public String toString() {
        return m9854B3(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, mo9857V0(), false);
        C9977c.m39933v(parcel, 2, getName(), false);
        C9977c.m39933v(parcel, 3, getDescription(), false);
        C9977c.m39931t(parcel, 4, mo9858h(), i10, false);
        C9977c.m39933v(parcel, 5, getIconImageUrl(), false);
        C9977c.m39931t(parcel, 6, mo9856Q1(), i10, false);
        C9977c.m39929r(parcel, 7, getValue());
        C9977c.m39933v(parcel, 8, mo9859p3(), false);
        C9977c.m39914c(parcel, 9, isVisible());
        C9977c.m39913b(parcel, iM39912a);
    }
}
