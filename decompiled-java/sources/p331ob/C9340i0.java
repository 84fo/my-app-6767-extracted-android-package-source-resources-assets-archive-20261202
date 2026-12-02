package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9177s;
import p361p9.AbstractC9975a;

/* JADX INFO: renamed from: ob.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9340i0 extends AbstractC9975a {
    public static final Parcelable.Creator<C9340i0> CREATOR = new C9356j0();

    /* JADX INFO: renamed from: f */
    public final String f35507f;

    /* JADX INFO: renamed from: g */
    public final C9306g0 f35508g;

    /* JADX INFO: renamed from: h */
    public final String f35509h;

    /* JADX INFO: renamed from: i */
    public final long f35510i;

    public C9340i0(C9340i0 c9340i0, long j10) {
        C9177s.m37507l(c9340i0);
        this.f35507f = c9340i0.f35507f;
        this.f35508g = c9340i0.f35508g;
        this.f35509h = c9340i0.f35509h;
        this.f35510i = j10;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f35508g);
        String str = this.f35509h;
        int length = String.valueOf(str).length();
        String str2 = this.f35507f;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        sb2.append("origin=");
        sb2.append(str);
        sb2.append(",name=");
        sb2.append(str2);
        sb2.append(",params=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C9356j0.m37970a(this, parcel, i10);
    }

    public C9340i0(String str, C9306g0 c9306g0, String str2, long j10) {
        this.f35507f = str;
        this.f35508g = c9306g0;
        this.f35509h = str2;
        this.f35510i = j10;
    }
}
