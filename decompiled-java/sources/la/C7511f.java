package la;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: la.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7511f extends AbstractC9975a {
    public static final Parcelable.Creator<C7511f> CREATOR = new C7512g();

    /* JADX INFO: renamed from: f */
    public final List f28728f;

    /* JADX INFO: renamed from: g */
    public final List f28729g;

    /* JADX INFO: renamed from: h */
    public final List f28730h;

    /* JADX INFO: renamed from: i */
    public final List f28731i;

    public C7511f(List list, List list2, List list3, List list4) {
        this.f28728f = list;
        this.f28729g = list2;
        this.f28730h = list3;
        this.f28731i = list4;
    }

    /* JADX INFO: renamed from: A3 */
    public final List m31245A3() {
        return this.f28730h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f28728f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39935x(parcel, 1, list, false);
        C9977c.m39937z(parcel, 2, this.f28729g, false);
        C9977c.m39935x(parcel, 3, this.f28730h, false);
        C9977c.m39935x(parcel, 4, this.f28731i, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final List zza() {
        return this.f28728f;
    }

    public final List zzb() {
        return this.f28729g;
    }

    public final List zzd() {
        return this.f28731i;
    }
}
