package p329o9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p242k9.C7042d;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: o9.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9158l1 extends AbstractC9975a {
    public static final Parcelable.Creator<C9158l1> CREATOR = new C9161m1();

    /* JADX INFO: renamed from: f */
    public Bundle f34899f;

    /* JADX INFO: renamed from: g */
    public C7042d[] f34900g;

    /* JADX INFO: renamed from: h */
    public int f34901h;

    /* JADX INFO: renamed from: i */
    public C9141g f34902i;

    public C9158l1() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39917f(parcel, 1, this.f34899f, false);
        C9977c.m39936y(parcel, 2, this.f34900g, i10, false);
        C9977c.m39925n(parcel, 3, this.f34901h);
        C9977c.m39931t(parcel, 4, this.f34902i, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C9158l1(Bundle bundle, C7042d[] c7042dArr, int i10, C9141g c9141g) {
        this.f34899f = bundle;
        this.f34900g = c7042dArr;
        this.f34901h = i10;
        this.f34902i = c9141g;
    }
}
