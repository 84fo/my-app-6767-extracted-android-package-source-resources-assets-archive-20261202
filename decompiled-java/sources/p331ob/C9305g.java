package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.g */
/* JADX INFO: loaded from: classes.dex */
public final class C9305g extends AbstractC9975a {
    public static final Parcelable.Creator<C9305g> CREATOR = new C9322h();

    /* JADX INFO: renamed from: f */
    public final long f35349f;

    /* JADX INFO: renamed from: g */
    public final int f35350g;

    /* JADX INFO: renamed from: h */
    public final long f35351h;

    public C9305g(long j10, int i10, long j11) {
        this.f35349f = j10;
        this.f35350g = i10;
        this.f35351h = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        long j10 = this.f35349f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39929r(parcel, 1, j10);
        C9977c.m39925n(parcel, 2, this.f35350g);
        C9977c.m39929r(parcel, 3, this.f35351h);
        C9977c.m39913b(parcel, iM39912a);
    }
}
