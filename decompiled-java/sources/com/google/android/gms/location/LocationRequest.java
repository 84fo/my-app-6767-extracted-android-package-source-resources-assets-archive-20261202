package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.mlkit.common.MlKitException;
import p292mb.C8010t;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends AbstractC9975a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new C8010t();

    /* JADX INFO: renamed from: f */
    public int f9618f;

    /* JADX INFO: renamed from: g */
    public long f9619g;

    /* JADX INFO: renamed from: h */
    public long f9620h;

    /* JADX INFO: renamed from: i */
    public boolean f9621i;

    /* JADX INFO: renamed from: j */
    public long f9622j;

    /* JADX INFO: renamed from: k */
    public int f9623k;

    /* JADX INFO: renamed from: l */
    public float f9624l;

    /* JADX INFO: renamed from: m */
    public long f9625m;

    /* JADX INFO: renamed from: n */
    public boolean f9626n;

    @Deprecated
    public LocationRequest() {
        this.f9618f = MlKitException.MODEL_HASH_MISMATCH;
        this.f9619g = 3600000L;
        this.f9620h = 600000L;
        this.f9621i = false;
        this.f9622j = Long.MAX_VALUE;
        this.f9623k = Integer.MAX_VALUE;
        this.f9624l = 0.0f;
        this.f9625m = 0L;
        this.f9626n = false;
    }

    /* JADX INFO: renamed from: A3 */
    public long m12244A3() {
        long j10 = this.f9625m;
        long j11 = this.f9619g;
        return j10 < j11 ? j11 : j10;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f9618f == locationRequest.f9618f && this.f9619g == locationRequest.f9619g && this.f9620h == locationRequest.f9620h && this.f9621i == locationRequest.f9621i && this.f9622j == locationRequest.f9622j && this.f9623k == locationRequest.f9623k && this.f9624l == locationRequest.f9624l && m12244A3() == locationRequest.m12244A3() && this.f9626n == locationRequest.f9626n) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f9618f), Long.valueOf(this.f9619g), Float.valueOf(this.f9624l), Long.valueOf(this.f9625m));
    }

    @NonNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request[");
        int i10 = this.f9618f;
        if (i10 == 100) {
            str = "PRIORITY_HIGH_ACCURACY";
        } else if (i10 == 102) {
            str = "PRIORITY_BALANCED_POWER_ACCURACY";
        } else if (i10 != 104) {
            str = i10 != 105 ? "???" : "PRIORITY_NO_POWER";
        } else {
            str = "PRIORITY_LOW_POWER";
        }
        sb2.append(str);
        if (this.f9618f != 105) {
            sb2.append(" requested=");
            sb2.append(this.f9619g);
            sb2.append("ms");
        }
        sb2.append(" fastest=");
        sb2.append(this.f9620h);
        sb2.append("ms");
        if (this.f9625m > this.f9619g) {
            sb2.append(" maxWait=");
            sb2.append(this.f9625m);
            sb2.append("ms");
        }
        if (this.f9624l > 0.0f) {
            sb2.append(" smallestDisplacement=");
            sb2.append(this.f9624l);
            sb2.append("m");
        }
        long j10 = this.f9622j;
        if (j10 != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j10 - jElapsedRealtime);
            sb2.append("ms");
        }
        if (this.f9623k != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(this.f9623k);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f9618f);
        C9977c.m39929r(parcel, 2, this.f9619g);
        C9977c.m39929r(parcel, 3, this.f9620h);
        C9977c.m39914c(parcel, 4, this.f9621i);
        C9977c.m39929r(parcel, 5, this.f9622j);
        C9977c.m39925n(parcel, 6, this.f9623k);
        C9977c.m39922k(parcel, 7, this.f9624l);
        C9977c.m39929r(parcel, 8, this.f9625m);
        C9977c.m39914c(parcel, 9, this.f9626n);
        C9977c.m39913b(parcel, iM39912a);
    }

    public LocationRequest(int i10, long j10, long j11, boolean z10, long j12, int i11, float f10, long j13, boolean z11) {
        this.f9618f = i10;
        this.f9619g = j10;
        this.f9620h = j11;
        this.f9621i = z10;
        this.f9622j = j12;
        this.f9623k = i11;
        this.f9624l = f10;
        this.f9625m = j13;
        this.f9626n = z11;
    }
}
