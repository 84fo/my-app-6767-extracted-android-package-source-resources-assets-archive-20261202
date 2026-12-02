package nf;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.Thing;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p527wa.C12561u;

/* JADX INFO: renamed from: nf.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C8678j extends AbstractC9975a {
    public static final Parcelable.Creator<C8678j> CREATOR = new C8674f();

    /* JADX INFO: renamed from: f */
    public final boolean f33120f;

    /* JADX INFO: renamed from: g */
    public final int f33121g;

    /* JADX INFO: renamed from: h */
    public final String f33122h;

    /* JADX INFO: renamed from: i */
    public final Bundle f33123i;

    /* JADX INFO: renamed from: j */
    public final Bundle f33124j;

    public C8678j(boolean z10, int i10, String str, Bundle bundle, Bundle bundle2) {
        this.f33120f = z10;
        this.f33121g = i10;
        this.f33122h = str;
        this.f33123i = bundle == null ? new Bundle() : bundle;
        this.f33124j = bundle2;
        ClassLoader classLoader = C8678j.class.getClassLoader();
        C12561u.m48115a(classLoader);
        bundle2.setClassLoader(classLoader);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8678j)) {
            return false;
        }
        C8678j c8678j = (C8678j) obj;
        return C9171q.m37480b(Boolean.valueOf(this.f33120f), Boolean.valueOf(c8678j.f33120f)) && C9171q.m37480b(Integer.valueOf(this.f33121g), Integer.valueOf(c8678j.f33121g)) && C9171q.m37480b(this.f33122h, c8678j.f33122h) && Thing.m14746E3(this.f33123i, c8678j.f33123i) && Thing.m14746E3(this.f33124j, c8678j.f33124j);
    }

    public final int hashCode() {
        return C9171q.m37481c(Boolean.valueOf(this.f33120f), Integer.valueOf(this.f33121g), this.f33122h, Integer.valueOf(Thing.m14744C3(this.f33123i)), Integer.valueOf(Thing.m14744C3(this.f33124j)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("worksOffline: ");
        sb2.append(this.f33120f);
        sb2.append(", score: ");
        sb2.append(this.f33121g);
        if (!this.f33122h.isEmpty()) {
            sb2.append(", accountEmail: ");
            sb2.append(this.f33122h);
        }
        Bundle bundle = this.f33123i;
        if (bundle != null && !bundle.isEmpty()) {
            sb2.append(", Properties { ");
            Thing.m14745D3(this.f33123i, sb2);
            sb2.append("}");
        }
        if (!this.f33124j.isEmpty()) {
            sb2.append(", embeddingProperties { ");
            Thing.m14745D3(this.f33124j, sb2);
            sb2.append("}");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, this.f33120f);
        C9977c.m39925n(parcel, 2, this.f33121g);
        C9977c.m39933v(parcel, 3, this.f33122h, false);
        C9977c.m39917f(parcel, 4, this.f33123i, false);
        C9977c.m39917f(parcel, 5, this.f33124j, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
