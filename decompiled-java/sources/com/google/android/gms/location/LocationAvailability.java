package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import p292mb.C8009s;
import p292mb.C8016z;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class LocationAvailability extends AbstractC9975a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new C8009s();

    /* JADX INFO: renamed from: f */
    @Deprecated
    public int f9613f;

    /* JADX INFO: renamed from: g */
    @Deprecated
    public int f9614g;

    /* JADX INFO: renamed from: h */
    public long f9615h;

    /* JADX INFO: renamed from: i */
    public int f9616i;

    /* JADX INFO: renamed from: j */
    public C8016z[] f9617j;

    public LocationAvailability(int i10, int i11, int i12, long j10, C8016z[] c8016zArr) {
        this.f9616i = i10;
        this.f9613f = i11;
        this.f9614g = i12;
        this.f9615h = j10;
        this.f9617j = c8016zArr;
    }

    /* JADX INFO: renamed from: A3 */
    public boolean m12243A3() {
        return this.f9616i < 1000;
    }

    public boolean equals(@NonNull Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f9613f == locationAvailability.f9613f && this.f9614g == locationAvailability.f9614g && this.f9615h == locationAvailability.f9615h && this.f9616i == locationAvailability.f9616i && Arrays.equals(this.f9617j, locationAvailability.f9617j)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f9616i), Integer.valueOf(this.f9613f), Integer.valueOf(this.f9614g), Long.valueOf(this.f9615h), this.f9617j);
    }

    @NonNull
    public String toString() {
        boolean zM12243A3 = m12243A3();
        StringBuilder sb2 = new StringBuilder(48);
        sb2.append("LocationAvailability[isLocationAvailable: ");
        sb2.append(zM12243A3);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f9613f);
        C9977c.m39925n(parcel, 2, this.f9614g);
        C9977c.m39929r(parcel, 3, this.f9615h);
        C9977c.m39925n(parcel, 4, this.f9616i);
        C9977c.m39936y(parcel, 5, this.f9617j, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
