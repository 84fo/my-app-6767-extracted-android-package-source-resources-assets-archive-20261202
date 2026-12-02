package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.List;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.y1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3690y1 extends AbstractC9975a {
    public static final Parcelable.Creator<C3690y1> CREATOR = new C3693z1();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final List f15782f;

    public C3690y1(@NonNull List list) {
        this.f15782f = (List) C9177s.m37507l(list);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3690y1)) {
            return false;
        }
        C3690y1 c3690y1 = (C3690y1) obj;
        return this.f15782f.containsAll(c3690y1.f15782f) && c3690y1.f15782f.containsAll(this.f15782f);
    }

    public final int hashCode() {
        return C9171q.m37481c(new HashSet(this.f15782f));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f15782f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39937z(parcel, 1, list, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
