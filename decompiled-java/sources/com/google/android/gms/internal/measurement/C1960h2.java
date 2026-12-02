package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1960h2 extends AbstractC9975a {
    public static final Parcelable.Creator<C1960h2> CREATOR = new C1979i2();

    /* JADX INFO: renamed from: f */
    public final long f8481f;

    /* JADX INFO: renamed from: g */
    public final long f8482g;

    /* JADX INFO: renamed from: h */
    public final boolean f8483h;

    /* JADX INFO: renamed from: i */
    public final Bundle f8484i;

    /* JADX INFO: renamed from: j */
    public final String f8485j;

    public C1960h2(long j10, long j11, boolean z10, Bundle bundle, String str) {
        this.f8481f = j10;
        this.f8482g = j11;
        this.f8483h = z10;
        this.f8484i = bundle;
        this.f8485j = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        long j10 = this.f8481f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39929r(parcel, 1, j10);
        C9977c.m39929r(parcel, 2, this.f8482g);
        C9977c.m39914c(parcel, 3, this.f8483h);
        C9977c.m39917f(parcel, 7, this.f8484i, false);
        C9977c.m39933v(parcel, 8, this.f8485j, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
