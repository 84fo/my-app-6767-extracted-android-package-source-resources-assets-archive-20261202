package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3614a2 extends AbstractC9975a {
    public static final Parcelable.Creator<C3614a2> CREATOR = new C3618b2();

    public C3614a2(boolean z10) {
    }

    public final boolean equals(Object obj) {
        return obj instanceof C3614a2;
    }

    public final int hashCode() {
        return C9171q.m37481c(Boolean.FALSE);
    }

    public final String toString() {
        return "DevicePublicKeyExtension{devicePublicKey=false}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
