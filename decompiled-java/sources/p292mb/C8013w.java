package p292mb;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: mb.w */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C8013w extends AbstractC9975a {
    public static final Parcelable.Creator<C8013w> CREATOR = new C8014x();

    /* JADX INFO: renamed from: f */
    public final String f30073f;

    /* JADX INFO: renamed from: g */
    public final String f30074g;

    /* JADX INFO: renamed from: h */
    public final String f30075h;

    public C8013w(String str, String str2, String str3) {
        this.f30075h = str;
        this.f30073f = str2;
        this.f30074g = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, this.f30073f, false);
        C9977c.m39933v(parcel, 2, this.f30074g, false);
        C9977c.m39933v(parcel, 5, this.f30075h, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
