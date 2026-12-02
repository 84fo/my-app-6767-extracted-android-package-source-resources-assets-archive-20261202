package p243ka;

import android.os.Parcel;
import android.os.Parcelable;
import p169ha.AbstractC6164p;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: renamed from: ka.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7086i extends AbstractC6164p {
    public static final Parcelable.Creator<C7086i> CREATOR = new C7087j();

    /* JADX INFO: renamed from: f */
    public final String f27833f;

    public C7086i(String str) {
        this.f27833f = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7086i)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return C9171q.m37480b(this.f27833f, ((C7086i) obj).f27833f);
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f27833f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f27833f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
