package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Objects;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1997j2 extends AbstractC9975a {
    public static final Parcelable.Creator<C1997j2> CREATOR = new C2016k2();

    /* JADX INFO: renamed from: f */
    public final int f8513f;

    /* JADX INFO: renamed from: g */
    public final String f8514g;

    /* JADX INFO: renamed from: h */
    public final Intent f8515h;

    public C1997j2(int i10, String str, Intent intent) {
        this.f8513f = i10;
        this.f8514g = str;
        this.f8515h = intent;
    }

    /* JADX INFO: renamed from: a */
    public static C1997j2 m10681a(Activity activity) {
        return new C1997j2(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1997j2)) {
            return false;
        }
        C1997j2 c1997j2 = (C1997j2) obj;
        return this.f8513f == c1997j2.f8513f && Objects.equals(this.f8514g, c1997j2.f8514g) && Objects.equals(this.f8515h, c1997j2.f8515h);
    }

    public final int hashCode() {
        return this.f8513f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int i11 = this.f8513f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39933v(parcel, 2, this.f8514g, false);
        C9977c.m39931t(parcel, 3, this.f8515h, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
