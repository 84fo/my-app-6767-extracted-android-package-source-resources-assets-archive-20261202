package p195ib;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;
import p329o9.C9135e;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ib.p */
/* JADX INFO: loaded from: classes.dex */
public final class C6480p extends AbstractC9975a {

    /* JADX INFO: renamed from: f */
    public final LocationRequest f25085f;

    /* JADX INFO: renamed from: g */
    public final List<C9135e> f25086g;

    /* JADX INFO: renamed from: h */
    public final String f25087h;

    /* JADX INFO: renamed from: i */
    public final boolean f25088i;

    /* JADX INFO: renamed from: j */
    public final boolean f25089j;

    /* JADX INFO: renamed from: k */
    public final boolean f25090k;

    /* JADX INFO: renamed from: l */
    public final String f25091l;

    /* JADX INFO: renamed from: m */
    public final boolean f25092m;

    /* JADX INFO: renamed from: n */
    public boolean f25093n;

    /* JADX INFO: renamed from: o */
    public String f25094o;

    /* JADX INFO: renamed from: p */
    public long f25095p;

    /* JADX INFO: renamed from: q */
    public static final List<C9135e> f25084q = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<C6480p> CREATOR = new C6481q();

    public C6480p(LocationRequest locationRequest, List<C9135e> list, String str, boolean z10, boolean z11, boolean z12, String str2, boolean z13, boolean z14, String str3, long j10) {
        this.f25085f = locationRequest;
        this.f25086g = list;
        this.f25087h = str;
        this.f25088i = z10;
        this.f25089j = z11;
        this.f25090k = z12;
        this.f25091l = str2;
        this.f25092m = z13;
        this.f25093n = z14;
        this.f25094o = str3;
        this.f25095p = j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6480p) {
            C6480p c6480p = (C6480p) obj;
            if (C9171q.m37480b(this.f25085f, c6480p.f25085f) && C9171q.m37480b(this.f25086g, c6480p.f25086g) && C9171q.m37480b(this.f25087h, c6480p.f25087h) && this.f25088i == c6480p.f25088i && this.f25089j == c6480p.f25089j && this.f25090k == c6480p.f25090k && C9171q.m37480b(this.f25091l, c6480p.f25091l) && this.f25092m == c6480p.f25092m && this.f25093n == c6480p.f25093n && C9171q.m37480b(this.f25094o, c6480p.f25094o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f25085f.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f25085f);
        if (this.f25087h != null) {
            sb2.append(" tag=");
            sb2.append(this.f25087h);
        }
        if (this.f25091l != null) {
            sb2.append(" moduleId=");
            sb2.append(this.f25091l);
        }
        if (this.f25094o != null) {
            sb2.append(" contextAttributionTag=");
            sb2.append(this.f25094o);
        }
        sb2.append(" hideAppOps=");
        sb2.append(this.f25088i);
        sb2.append(" clients=");
        sb2.append(this.f25086g);
        sb2.append(" forceCoarseLocation=");
        sb2.append(this.f25089j);
        if (this.f25090k) {
            sb2.append(" exemptFromBackgroundThrottle");
        }
        if (this.f25092m) {
            sb2.append(" locationSettingsIgnored");
        }
        if (this.f25093n) {
            sb2.append(" inaccurateLocationsDelayed");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, this.f25085f, i10, false);
        C9977c.m39937z(parcel, 5, this.f25086g, false);
        C9977c.m39933v(parcel, 6, this.f25087h, false);
        C9977c.m39914c(parcel, 7, this.f25088i);
        C9977c.m39914c(parcel, 8, this.f25089j);
        C9977c.m39914c(parcel, 9, this.f25090k);
        C9977c.m39933v(parcel, 10, this.f25091l, false);
        C9977c.m39914c(parcel, 11, this.f25092m);
        C9977c.m39914c(parcel, 12, this.f25093n);
        C9977c.m39933v(parcel, 13, this.f25094o, false);
        C9977c.m39929r(parcel, 14, this.f25095p);
        C9977c.m39913b(parcel, iM39912a);
    }
}
