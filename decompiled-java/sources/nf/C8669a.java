package nf;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: nf.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8669a extends AbstractC9975a {

    /* JADX INFO: renamed from: f */
    public final int f33111f;

    /* JADX INFO: renamed from: g */
    public static final C8669a f33108g = new C8669a(1);

    /* JADX INFO: renamed from: h */
    public static final C8669a f33109h = new C8669a(2);

    /* JADX INFO: renamed from: i */
    public static final C8669a f33110i = new C8669a(3);
    public static final Parcelable.Creator<C8669a> CREATOR = new C8670b();

    public C8669a(int i10) {
        this.f33111f = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f33111f);
        C9977c.m39913b(parcel, iM39912a);
    }
}
