package p586y8;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: y8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C13172d extends AbstractC9975a {
    public static final Parcelable.Creator<C13172d> CREATOR = new C13173e();

    /* JADX INFO: renamed from: f */
    public final String f48330f;

    /* JADX INFO: renamed from: g */
    public final String f48331g;

    public C13172d(String str, String str2) {
        this.f48330f = str;
        this.f48331g = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, this.f48330f, false);
        C9977c.m39933v(parcel, 2, this.f48331g, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
