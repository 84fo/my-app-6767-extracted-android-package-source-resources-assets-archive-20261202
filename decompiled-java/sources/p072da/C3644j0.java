package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3644j0 extends AbstractC9975a {
    public static final Parcelable.Creator<C3644j0> CREATOR = new C3647k0();

    /* JADX INFO: renamed from: f */
    public final boolean f15670f;

    public C3644j0(boolean z10) {
        this.f15670f = ((Boolean) C9177s.m37507l(Boolean.valueOf(z10))).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C3644j0) && this.f15670f == ((C3644j0) obj).f15670f;
    }

    public final int hashCode() {
        return C9171q.m37481c(Boolean.valueOf(this.f15670f));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        boolean z10 = this.f15670f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, z10);
        C9977c.m39913b(parcel, iM39912a);
    }
}
