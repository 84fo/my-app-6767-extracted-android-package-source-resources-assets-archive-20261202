package p242k9;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p617z9.BinderC13763b;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: k9.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7047f0 extends AbstractC9975a {
    public static final Parcelable.Creator<C7047f0> CREATOR = new C7049g0();

    /* JADX INFO: renamed from: f */
    public final String f27735f;

    /* JADX INFO: renamed from: g */
    public final boolean f27736g;

    /* JADX INFO: renamed from: h */
    public final boolean f27737h;

    /* JADX INFO: renamed from: i */
    public final Context f27738i;

    /* JADX INFO: renamed from: j */
    public final boolean f27739j;

    /* JADX INFO: renamed from: k */
    public final boolean f27740k;

    /* JADX INFO: renamed from: l */
    public final boolean f27741l;

    public C7047f0(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12, boolean z13, boolean z14) {
        this.f27735f = str;
        this.f27736g = z10;
        this.f27737h = z11;
        this.f27738i = (Context) BinderC13763b.m52295t2(InterfaceC13762a.a.m52294s2(iBinder));
        this.f27739j = z12;
        this.f27740k = z13;
        this.f27741l = z14;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, z9.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f27735f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, str, false);
        C9977c.m39914c(parcel, 2, this.f27736g);
        C9977c.m39914c(parcel, 3, this.f27737h);
        C9977c.m39924m(parcel, 4, BinderC13763b.m52296u2(this.f27738i), false);
        C9977c.m39914c(parcel, 5, this.f27739j);
        C9977c.m39914c(parcel, 6, this.f27740k);
        C9977c.m39914c(parcel, 8, this.f27741l);
        C9977c.m39913b(parcel, iM39912a);
    }
}
