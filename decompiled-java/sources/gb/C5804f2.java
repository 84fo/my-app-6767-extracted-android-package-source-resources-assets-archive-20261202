package gb;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: gb.f2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5804f2 extends AbstractC9975a {
    public static final Parcelable.Creator<C5804f2> CREATOR = new C5808g2();

    /* JADX INFO: renamed from: f */
    public final String f22861f;

    public C5804f2(String str) {
        this.f22861f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5804f2) {
            return C9171q.m37480b(this.f22861f, ((C5804f2) obj).f22861f);
        }
        return false;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f22861f);
    }

    public final String toString() {
        return C9171q.m37482d(this).m37483a("gameRunToken", this.f22861f).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f22861f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final String zza() {
        return this.f22861f;
    }
}
