package p331ob;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.ae */
/* JADX INFO: loaded from: classes.dex */
public final class C9218ae extends AbstractC9975a {
    public static final Parcelable.Creator<C9218ae> CREATOR = new C9235be();

    /* JADX INFO: renamed from: f */
    public final long f35008f;

    /* JADX INFO: renamed from: g */
    public byte[] f35009g;

    /* JADX INFO: renamed from: h */
    public final String f35010h;

    /* JADX INFO: renamed from: i */
    public final Bundle f35011i;

    /* JADX INFO: renamed from: j */
    public final int f35012j;

    /* JADX INFO: renamed from: k */
    public final long f35013k;

    /* JADX INFO: renamed from: l */
    public String f35014l;

    public C9218ae(long j10, byte[] bArr, String str, Bundle bundle, int i10, long j11, String str2) {
        this.f35008f = j10;
        this.f35009g = bArr;
        this.f35010h = str;
        this.f35011i = bundle;
        this.f35012j = i10;
        this.f35013k = j11;
        this.f35014l = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        long j10 = this.f35008f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39929r(parcel, 1, j10);
        C9977c.m39918g(parcel, 2, this.f35009g, false);
        C9977c.m39933v(parcel, 3, this.f35010h, false);
        C9977c.m39917f(parcel, 4, this.f35011i, false);
        C9977c.m39925n(parcel, 5, this.f35012j);
        C9977c.m39929r(parcel, 6, this.f35013k);
        C9977c.m39933v(parcel, 7, this.f35014l, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
