package p242k9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: k9.d */
/* JADX INFO: loaded from: classes.dex */
public class C7042d extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C7042d> CREATOR = new C7069r();

    /* JADX INFO: renamed from: f */
    public final String f27713f;

    /* JADX INFO: renamed from: g */
    @Deprecated
    public final int f27714g;

    /* JADX INFO: renamed from: h */
    public final long f27715h;

    /* JADX INFO: renamed from: i */
    public final boolean f27716i;

    public C7042d(@NonNull String str, int i10, long j10, boolean z10) {
        this.f27713f = str;
        this.f27714g = i10;
        this.f27715h = j10;
        this.f27716i = z10;
    }

    /* JADX INFO: renamed from: A3 */
    public boolean m29533A3() {
        return this.f27716i;
    }

    /* JADX INFO: renamed from: B3 */
    public long m29534B3() {
        long j10 = this.f27715h;
        return j10 == -1 ? this.f27714g : j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7042d) {
            C7042d c7042d = (C7042d) obj;
            if (C9171q.m37480b(getName(), c7042d.getName()) && m29534B3() == c7042d.m29534B3() && m29533A3() == c7042d.m29533A3()) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public String getName() {
        return this.f27713f;
    }

    public final int hashCode() {
        return C9171q.m37481c(getName(), Long.valueOf(m29534B3()), Boolean.valueOf(m29533A3()));
    }

    @NonNull
    public final String toString() {
        C9171q.a aVarM37482d = C9171q.m37482d(this);
        aVarM37482d.m37483a("name", getName());
        aVarM37482d.m37483a("version", Long.valueOf(m29534B3()));
        aVarM37482d.m37483a("is_fully_rolled_out", Boolean.valueOf(m29533A3()));
        return aVarM37482d.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, getName(), false);
        C9977c.m39925n(parcel, 2, this.f27714g);
        C9977c.m39929r(parcel, 3, m29534B3());
        C9977c.m39914c(parcel, 4, m29533A3());
        C9977c.m39913b(parcel, iM39912a);
    }

    public C7042d(@NonNull String str, long j10) {
        this(str, -1, j10, false);
    }
}
