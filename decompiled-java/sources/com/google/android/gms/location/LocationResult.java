package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p292mb.C8011u;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class LocationResult extends AbstractC9975a implements ReflectedParcelable {

    /* JADX INFO: renamed from: f */
    public final List<Location> f9628f;

    /* JADX INFO: renamed from: g */
    public static final List<Location> f9627g = Collections.EMPTY_LIST;

    @NonNull
    public static final Parcelable.Creator<LocationResult> CREATOR = new C8011u();

    public LocationResult(List<Location> list) {
        this.f9628f = list;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public List<Location> m12245A3() {
        return this.f9628f;
    }

    public boolean equals(@NonNull Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (locationResult.f9628f.size() != this.f9628f.size()) {
            return false;
        }
        Iterator<Location> it = locationResult.f9628f.iterator();
        Iterator<Location> it2 = this.f9628f.iterator();
        while (it.hasNext()) {
            if (it2.next().getTime() != it.next().getTime()) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        Iterator<Location> it = this.f9628f.iterator();
        int i10 = 17;
        while (it.hasNext()) {
            long time = it.next().getTime();
            i10 = (i10 * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i10;
    }

    @NonNull
    public String toString() {
        String strValueOf = String.valueOf(this.f9628f);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 27);
        sb2.append("LocationResult[locations: ");
        sb2.append(strValueOf);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39937z(parcel, 1, m12245A3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
