package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3613a1 extends AbstractC9975a {
    public static final Parcelable.Creator<C3613a1> CREATOR = new C3617b1();

    /* JADX INFO: renamed from: f */
    public final String f15606f;

    public C3613a1(String str) {
        this.f15606f = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3613a1) {
            return C9171q.m37480b(this.f15606f, ((C3613a1) obj).f15606f);
        }
        return false;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f15606f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f15606f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
