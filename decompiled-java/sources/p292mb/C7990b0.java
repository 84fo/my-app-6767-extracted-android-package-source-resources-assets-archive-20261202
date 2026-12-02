package p292mb;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: mb.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7990b0 extends AbstractC9975a {
    public static final Parcelable.Creator<C7990b0> CREATOR = new C7992c0();

    /* JADX INFO: renamed from: f */
    public boolean f30056f;

    /* JADX INFO: renamed from: g */
    public long f30057g;

    /* JADX INFO: renamed from: h */
    public float f30058h;

    /* JADX INFO: renamed from: i */
    public long f30059i;

    /* JADX INFO: renamed from: j */
    public int f30060j;

    public C7990b0() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7990b0)) {
            return false;
        }
        C7990b0 c7990b0 = (C7990b0) obj;
        return this.f30056f == c7990b0.f30056f && this.f30057g == c7990b0.f30057g && Float.compare(this.f30058h, c7990b0.f30058h) == 0 && this.f30059i == c7990b0.f30059i && this.f30060j == c7990b0.f30060j;
    }

    public final int hashCode() {
        return C9171q.m37481c(Boolean.valueOf(this.f30056f), Long.valueOf(this.f30057g), Float.valueOf(this.f30058h), Long.valueOf(this.f30059i), Integer.valueOf(this.f30060j));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DeviceOrientationRequest[mShouldUseMag=");
        sb2.append(this.f30056f);
        sb2.append(" mMinimumSamplingPeriodMs=");
        sb2.append(this.f30057g);
        sb2.append(" mSmallestAngleChangeRadians=");
        sb2.append(this.f30058h);
        long j10 = this.f30059i;
        if (j10 != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j10 - jElapsedRealtime);
            sb2.append("ms");
        }
        if (this.f30060j != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(this.f30060j);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, this.f30056f);
        C9977c.m39929r(parcel, 2, this.f30057g);
        C9977c.m39922k(parcel, 3, this.f30058h);
        C9977c.m39929r(parcel, 4, this.f30059i);
        C9977c.m39925n(parcel, 5, this.f30060j);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C7990b0(boolean z10, long j10, float f10, long j11, int i10) {
        this.f30056f = z10;
        this.f30057g = j10;
        this.f30058h = f10;
        this.f30059i = j11;
        this.f30060j = i10;
    }
}
