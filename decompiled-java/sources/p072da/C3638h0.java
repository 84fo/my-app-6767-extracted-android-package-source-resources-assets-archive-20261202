package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3638h0 extends AbstractC9975a {
    public static final Parcelable.Creator<C3638h0> CREATOR = new C3641i0();

    /* JADX INFO: renamed from: f */
    public final long f15666f;

    public C3638h0(long j10) {
        this.f15666f = ((Long) C9177s.m37507l(Long.valueOf(j10))).longValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C3638h0) && this.f15666f == ((C3638h0) obj).f15666f;
    }

    public final int hashCode() {
        return C9171q.m37481c(Long.valueOf(this.f15666f));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        long j10 = this.f15666f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39929r(parcel, 1, j10);
        C9977c.m39913b(parcel, iM39912a);
    }
}
