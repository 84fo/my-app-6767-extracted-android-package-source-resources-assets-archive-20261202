package p242k9;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: k9.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7051h0 extends AbstractC9975a {
    public static final Parcelable.Creator<C7051h0> CREATOR = new C7053i0();

    /* JADX INFO: renamed from: f */
    public final boolean f27744f;

    /* JADX INFO: renamed from: g */
    public final String f27745g;

    /* JADX INFO: renamed from: h */
    public final int f27746h;

    /* JADX INFO: renamed from: i */
    public final int f27747i;

    /* JADX INFO: renamed from: j */
    public final long f27748j;

    public C7051h0(boolean z10, String str, int i10, int i11, long j10) {
        this.f27744f = z10;
        this.f27745g = str;
        this.f27746h = C7067p0.m29599a(i10) - 1;
        this.f27747i = C7070s.m29600a(i11) - 1;
        this.f27748j = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, this.f27744f);
        C9977c.m39933v(parcel, 2, this.f27745g, false);
        C9977c.m39925n(parcel, 3, this.f27746h);
        C9977c.m39925n(parcel, 4, this.f27747i);
        C9977c.m39929r(parcel, 5, this.f27748j);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final boolean zza() {
        return this.f27744f;
    }

    public final String zzb() {
        return this.f27745g;
    }

    public final long zzc() {
        return this.f27748j;
    }

    public final int zzd() {
        return C7067p0.m29599a(this.f27746h);
    }

    public final int zze() {
        return C7070s.m29600a(this.f27747i);
    }
}
