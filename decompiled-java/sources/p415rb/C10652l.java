package p415rb;

import android.os.Parcel;
import android.os.Parcelable;
import p242k9.C7038b;
import p329o9.C9181t0;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: rb.l */
/* JADX INFO: loaded from: classes.dex */
public final class C10652l extends AbstractC9975a {
    public static final Parcelable.Creator<C10652l> CREATOR = new C10653m();

    /* JADX INFO: renamed from: f */
    public final int f39653f;

    /* JADX INFO: renamed from: g */
    public final C7038b f39654g;

    /* JADX INFO: renamed from: h */
    public final C9181t0 f39655h;

    public C10652l(int i10, C7038b c7038b, C9181t0 c9181t0) {
        this.f39653f = i10;
        this.f39654g = c7038b;
        this.f39655h = c9181t0;
    }

    /* JADX INFO: renamed from: A3 */
    public final C7038b m42026A3() {
        return this.f39654g;
    }

    /* JADX INFO: renamed from: B3 */
    public final C9181t0 m42027B3() {
        return this.f39655h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f39653f);
        C9977c.m39931t(parcel, 2, this.f39654g, i10, false);
        C9977c.m39931t(parcel, 3, this.f39655h, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
