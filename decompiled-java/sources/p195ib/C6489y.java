package p195ib;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.List;
import p292mb.C7990b0;
import p329o9.C9135e;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ib.y */
/* JADX INFO: loaded from: classes.dex */
public final class C6489y extends AbstractC9975a {

    /* JADX INFO: renamed from: f */
    public final C7990b0 f25108f;

    /* JADX INFO: renamed from: g */
    public final List<C9135e> f25109g;

    /* JADX INFO: renamed from: h */
    public final String f25110h;

    /* JADX INFO: renamed from: i */
    @VisibleForTesting
    public static final List<C9135e> f25106i = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: j */
    public static final C7990b0 f25107j = new C7990b0();
    public static final Parcelable.Creator<C6489y> CREATOR = new C6490z();

    public C6489y(C7990b0 c7990b0, List<C9135e> list, String str) {
        this.f25108f = c7990b0;
        this.f25109g = list;
        this.f25110h = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6489y)) {
            return false;
        }
        C6489y c6489y = (C6489y) obj;
        return C9171q.m37480b(this.f25108f, c6489y.f25108f) && C9171q.m37480b(this.f25109g, c6489y.f25109g) && C9171q.m37480b(this.f25110h, c6489y.f25110h);
    }

    public final int hashCode() {
        return this.f25108f.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f25108f);
        String strValueOf2 = String.valueOf(this.f25109g);
        String str = this.f25110h;
        int length = strValueOf.length();
        StringBuilder sb2 = new StringBuilder(length + 77 + strValueOf2.length() + String.valueOf(str).length());
        sb2.append("DeviceOrientationRequestInternal{deviceOrientationRequest=");
        sb2.append(strValueOf);
        sb2.append(", clients=");
        sb2.append(strValueOf2);
        sb2.append(", tag='");
        sb2.append(str);
        sb2.append("'}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, this.f25108f, i10, false);
        C9977c.m39937z(parcel, 2, this.f25109g, false);
        C9977c.m39933v(parcel, 3, this.f25110h, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
