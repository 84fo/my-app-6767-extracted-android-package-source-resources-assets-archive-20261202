package la;

import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: la.q */
/* JADX INFO: loaded from: classes.dex */
public final class C7522q extends AbstractC9975a {
    public static final Parcelable.Creator<C7522q> CREATOR = new C7523r();

    /* JADX INFO: renamed from: f */
    public final long f28747f;

    /* JADX INFO: renamed from: g */
    public final String f28748g;

    /* JADX INFO: renamed from: h */
    public final int f28749h;

    /* JADX INFO: renamed from: i */
    public final ComponentName f28750i;

    /* JADX INFO: renamed from: j */
    public final String f28751j;

    public C7522q(long j10, String str, int i10, ComponentName componentName, String str2) {
        this.f28747f = j10;
        this.f28748g = str;
        this.f28749h = i10;
        this.f28750i = componentName;
        this.f28751j = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39929r(parcel, 1, this.f28747f);
        C9977c.m39933v(parcel, 2, this.f28748g, false);
        C9977c.m39925n(parcel, 3, this.f28749h);
        C9977c.m39931t(parcel, 4, this.f28750i, i10, false);
        C9977c.m39933v(parcel, 5, this.f28751j, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final int zza() {
        return this.f28749h;
    }

    public final String zzb() {
        return this.f28751j;
    }
}
