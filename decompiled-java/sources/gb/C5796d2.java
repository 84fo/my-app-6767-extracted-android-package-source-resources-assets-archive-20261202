package gb;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: gb.d2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5796d2 extends AbstractC9975a {
    public static final Parcelable.Creator<C5796d2> CREATOR = new C5800e2();

    /* JADX INFO: renamed from: f */
    public final int f22851f;

    /* JADX INFO: renamed from: g */
    public final C5824k2 f22852g;

    public C5796d2(int i10, C5824k2 c5824k2) {
        this.f22851f = i10;
        this.f22852g = c5824k2;
    }

    /* JADX INFO: renamed from: A3 */
    public static C5796d2 m26000A3(int i10) {
        return new C5796d2(i10, null);
    }

    /* JADX INFO: renamed from: B3 */
    public static C5796d2 m26001B3(int i10, C5824k2 c5824k2) {
        return new C5796d2(i10, c5824k2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5796d2)) {
            return false;
        }
        C5796d2 c5796d2 = (C5796d2) obj;
        return this.f22851f == c5796d2.f22851f && C9171q.m37480b(this.f22852g, c5796d2.f22852g);
    }

    public final int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f22851f), this.f22852g);
    }

    public final String toString() {
        return C9171q.m37482d(this).m37483a("signInType", Integer.valueOf(this.f22851f)).m37483a("previousStepResolutionResult", this.f22852g).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f22851f);
        C9977c.m39931t(parcel, 2, this.f22852g, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final int zzc() {
        return this.f22851f;
    }

    public final boolean zzd() {
        return this.f22852g == null;
    }
}
