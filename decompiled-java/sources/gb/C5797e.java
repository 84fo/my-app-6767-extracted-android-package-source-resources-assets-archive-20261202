package gb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p169ha.AbstractC6164p;
import p361p9.C9977c;

/* JADX INFO: renamed from: gb.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5797e extends AbstractC6164p {
    public static final Parcelable.Creator<C5797e> CREATOR = new C5801f();

    /* JADX INFO: renamed from: f */
    public final Bundle f22853f;

    /* JADX INFO: renamed from: g */
    public final IBinder f22854g;

    public C5797e(Bundle bundle, IBinder iBinder) {
        this.f22853f = bundle;
        this.f22854g = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Bundle bundle = this.f22853f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39917f(parcel, 1, bundle, false);
        C9977c.m39924m(parcel, 2, this.f22854g, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C5797e(C5793d c5793d) {
        this.f22853f = c5793d.m25998a();
        this.f22854g = c5793d.f22844a;
    }
}
