package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p128fb.AbstractC5075m3;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3657n1 extends AbstractC9975a {
    public static final Parcelable.Creator<C3657n1> CREATOR = new C3660o1();

    /* JADX INFO: renamed from: f */
    public final AbstractC5075m3 f15703f;

    /* JADX INFO: renamed from: g */
    public final AbstractC5075m3 f15704g;

    public C3657n1(AbstractC5075m3 abstractC5075m3, AbstractC5075m3 abstractC5075m4) {
        this.f15703f = abstractC5075m3;
        this.f15704g = abstractC5075m4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3657n1)) {
            return false;
        }
        C3657n1 c3657n1 = (C3657n1) obj;
        return C9171q.m37480b(this.f15703f, c3657n1.f15703f) && C9171q.m37480b(this.f15704g, c3657n1.f15704g);
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f15703f, this.f15704g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        AbstractC5075m3 abstractC5075m3 = this.f15703f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39918g(parcel, 1, abstractC5075m3 == null ? null : abstractC5075m3.m23994n(), false);
        AbstractC5075m3 abstractC5075m4 = this.f15704g;
        C9977c.m39918g(parcel, 2, abstractC5075m4 != null ? abstractC5075m4.m23994n() : null, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
