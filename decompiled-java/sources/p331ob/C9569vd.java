package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.vd */
/* JADX INFO: loaded from: classes.dex */
public final class C9569vd extends AbstractC9975a {
    public static final Parcelable.Creator<C9569vd> CREATOR = new C9585wd();

    /* JADX INFO: renamed from: f */
    public final String f36054f;

    /* JADX INFO: renamed from: g */
    public final long f36055g;

    /* JADX INFO: renamed from: h */
    public final int f36056h;

    public C9569vd(String str, long j10, int i10) {
        this.f36054f = str;
        this.f36055g = j10;
        this.f36056h = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f36054f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        C9977c.m39929r(parcel, 2, this.f36055g);
        C9977c.m39925n(parcel, 3, this.f36056h);
        C9977c.m39913b(parcel, iM39912a);
    }
}
