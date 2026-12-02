package p415rb;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9175r0;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: rb.j */
/* JADX INFO: loaded from: classes.dex */
public final class C10650j extends AbstractC9975a {
    public static final Parcelable.Creator<C10650j> CREATOR = new C10651k();

    /* JADX INFO: renamed from: f */
    public final int f39651f;

    /* JADX INFO: renamed from: g */
    public final C9175r0 f39652g;

    public C10650j(int i10, C9175r0 c9175r0) {
        this.f39651f = i10;
        this.f39652g = c9175r0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f39651f);
        C9977c.m39931t(parcel, 2, this.f39652g, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
