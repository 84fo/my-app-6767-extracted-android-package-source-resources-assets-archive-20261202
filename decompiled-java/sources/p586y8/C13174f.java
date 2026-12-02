package p586y8;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: y8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13174f extends AbstractC9975a {
    public static final Parcelable.Creator<C13174f> CREATOR = new C13175g();

    /* JADX INFO: renamed from: f */
    public final String f48332f;

    /* JADX INFO: renamed from: g */
    public final int f48333g;

    public C13174f(String str, int i10) {
        this.f48332f = str;
        this.f48333g = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, this.f48332f, false);
        C9977c.m39925n(parcel, 2, this.f48333g);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final int zza() {
        return this.f48333g;
    }

    public final String zzb() {
        return this.f48332f;
    }
}
