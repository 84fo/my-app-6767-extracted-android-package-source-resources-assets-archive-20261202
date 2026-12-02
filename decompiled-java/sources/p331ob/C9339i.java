package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.i */
/* JADX INFO: loaded from: classes.dex */
public final class C9339i extends AbstractC9975a {
    public static final Parcelable.Creator<C9339i> CREATOR = new C9355j();

    /* JADX INFO: renamed from: f */
    public String f35496f;

    /* JADX INFO: renamed from: g */
    public String f35497g;

    /* JADX INFO: renamed from: h */
    public C9236bf f35498h;

    /* JADX INFO: renamed from: i */
    public long f35499i;

    /* JADX INFO: renamed from: j */
    public boolean f35500j;

    /* JADX INFO: renamed from: k */
    public String f35501k;

    /* JADX INFO: renamed from: l */
    public final C9340i0 f35502l;

    /* JADX INFO: renamed from: m */
    public long f35503m;

    /* JADX INFO: renamed from: n */
    public C9340i0 f35504n;

    /* JADX INFO: renamed from: o */
    public final long f35505o;

    /* JADX INFO: renamed from: p */
    public final C9340i0 f35506p;

    public C9339i(C9339i c9339i) {
        C9177s.m37507l(c9339i);
        this.f35496f = c9339i.f35496f;
        this.f35497g = c9339i.f35497g;
        this.f35498h = c9339i.f35498h;
        this.f35499i = c9339i.f35499i;
        this.f35500j = c9339i.f35500j;
        this.f35501k = c9339i.f35501k;
        this.f35502l = c9339i.f35502l;
        this.f35503m = c9339i.f35503m;
        this.f35504n = c9339i.f35504n;
        this.f35505o = c9339i.f35505o;
        this.f35506p = c9339i.f35506p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, this.f35496f, false);
        C9977c.m39933v(parcel, 3, this.f35497g, false);
        C9977c.m39931t(parcel, 4, this.f35498h, i10, false);
        C9977c.m39929r(parcel, 5, this.f35499i);
        C9977c.m39914c(parcel, 6, this.f35500j);
        C9977c.m39933v(parcel, 7, this.f35501k, false);
        C9977c.m39931t(parcel, 8, this.f35502l, i10, false);
        C9977c.m39929r(parcel, 9, this.f35503m);
        C9977c.m39931t(parcel, 10, this.f35504n, i10, false);
        C9977c.m39929r(parcel, 11, this.f35505o);
        C9977c.m39931t(parcel, 12, this.f35506p, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C9339i(String str, String str2, C9236bf c9236bf, long j10, boolean z10, String str3, C9340i0 c9340i0, long j11, C9340i0 c9340i1, long j12, C9340i0 c9340i2) {
        this.f35496f = str;
        this.f35497g = str2;
        this.f35498h = c9236bf;
        this.f35499i = j10;
        this.f35500j = z10;
        this.f35501k = str3;
        this.f35502l = c9340i0;
        this.f35503m = j11;
        this.f35504n = c9340i1;
        this.f35505o = j12;
        this.f35506p = c9340i2;
    }
}
