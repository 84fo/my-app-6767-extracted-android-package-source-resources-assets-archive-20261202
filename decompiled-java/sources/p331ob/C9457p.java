package p331ob;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.p */
/* JADX INFO: loaded from: classes.dex */
public final class C9457p extends AbstractC9975a {
    public static final Parcelable.Creator<C9457p> CREATOR = new C9474q();

    /* JADX INFO: renamed from: f */
    public final Bundle f35769f;

    public C9457p(Bundle bundle) {
        this.f35769f = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Bundle bundle = this.f35769f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39917f(parcel, 1, bundle, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
