package sa;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p169ha.AbstractC6164p;
import p329o9.C9171q;
import p361p9.C9977c;

/* JADX INFO: renamed from: sa.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10906a extends AbstractC6164p {

    @NonNull
    public static final Parcelable.Creator<C10906a> CREATOR = new C10907b();

    /* JADX INFO: renamed from: f */
    public final boolean f40396f;

    /* JADX INFO: renamed from: g */
    public final boolean f40397g;

    /* JADX INFO: renamed from: h */
    public final boolean f40398h;

    /* JADX INFO: renamed from: i */
    public final boolean[] f40399i;

    /* JADX INFO: renamed from: j */
    public final boolean[] f40400j;

    public C10906a(boolean z10, boolean z11, boolean z12, @NonNull boolean[] zArr, @NonNull boolean[] zArr2) {
        this.f40396f = z10;
        this.f40397g = z11;
        this.f40398h = z12;
        this.f40399i = zArr;
        this.f40400j = zArr2;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public boolean[] m43063A3() {
        return this.f40399i;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public boolean[] m43064B3() {
        return this.f40400j;
    }

    /* JADX INFO: renamed from: C3 */
    public boolean m43065C3() {
        return this.f40396f;
    }

    /* JADX INFO: renamed from: D3 */
    public boolean m43066D3() {
        return this.f40397g;
    }

    /* JADX INFO: renamed from: E3 */
    public boolean m43067E3() {
        return this.f40398h;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C10906a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C10906a c10906a = (C10906a) obj;
        return C9171q.m37480b(c10906a.m43063A3(), m43063A3()) && C9171q.m37480b(c10906a.m43064B3(), m43064B3()) && C9171q.m37480b(Boolean.valueOf(c10906a.m43065C3()), Boolean.valueOf(m43065C3())) && C9171q.m37480b(Boolean.valueOf(c10906a.m43066D3()), Boolean.valueOf(m43066D3())) && C9171q.m37480b(Boolean.valueOf(c10906a.m43067E3()), Boolean.valueOf(m43067E3()));
    }

    public int hashCode() {
        return C9171q.m37481c(m43063A3(), m43064B3(), Boolean.valueOf(m43065C3()), Boolean.valueOf(m43066D3()), Boolean.valueOf(m43067E3()));
    }

    @NonNull
    public String toString() {
        return C9171q.m37482d(this).m37483a("SupportedCaptureModes", m43063A3()).m37483a("SupportedQualityLevels", m43064B3()).m37483a("CameraSupported", Boolean.valueOf(m43065C3())).m37483a("MicSupported", Boolean.valueOf(m43066D3())).m37483a("StorageWriteSupported", Boolean.valueOf(m43067E3())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, m43065C3());
        C9977c.m39914c(parcel, 2, m43066D3());
        C9977c.m39914c(parcel, 3, m43067E3());
        C9977c.m39915d(parcel, 4, m43063A3(), false);
        C9977c.m39915d(parcel, 5, m43064B3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
