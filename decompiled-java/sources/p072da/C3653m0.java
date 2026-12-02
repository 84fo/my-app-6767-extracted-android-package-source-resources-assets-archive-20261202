package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3653m0 extends AbstractC9975a {
    public static final Parcelable.Creator<C3653m0> CREATOR = new C3656n0();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final String f15688f;

    public C3653m0(@NonNull String str) {
        this.f15688f = (String) C9177s.m37507l(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3653m0) {
            return this.f15688f.equals(((C3653m0) obj).f15688f);
        }
        return false;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f15688f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f15688f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
