package p329o9;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p242k9.C7038b;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: o9.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9181t0 extends AbstractC9975a {
    public static final Parcelable.Creator<C9181t0> CREATOR = new C9184u0();

    /* JADX INFO: renamed from: f */
    public final int f34950f;

    /* JADX INFO: renamed from: g */
    public final IBinder f34951g;

    /* JADX INFO: renamed from: h */
    public final C7038b f34952h;

    /* JADX INFO: renamed from: i */
    public final boolean f34953i;

    /* JADX INFO: renamed from: j */
    public final boolean f34954j;

    public C9181t0(int i10, IBinder iBinder, C7038b c7038b, boolean z10, boolean z11) {
        this.f34950f = i10;
        this.f34951g = iBinder;
        this.f34952h = c7038b;
        this.f34953i = z10;
        this.f34954j = z11;
    }

    /* JADX INFO: renamed from: A3 */
    public final C7038b m37522A3() {
        return this.f34952h;
    }

    /* JADX INFO: renamed from: B3 */
    public final InterfaceC9156l m37523B3() {
        IBinder iBinder = this.f34951g;
        if (iBinder == null) {
            return null;
        }
        return InterfaceC9156l.a.m37467s2(iBinder);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9181t0)) {
            return false;
        }
        C9181t0 c9181t0 = (C9181t0) obj;
        return this.f34952h.equals(c9181t0.f34952h) && C9171q.m37480b(m37523B3(), c9181t0.m37523B3());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f34950f);
        C9977c.m39924m(parcel, 2, this.f34951g, false);
        C9977c.m39931t(parcel, 3, this.f34952h, i10, false);
        C9977c.m39914c(parcel, 4, this.f34953i);
        C9977c.m39914c(parcel, 5, this.f34954j);
        C9977c.m39913b(parcel, iM39912a);
    }
}
