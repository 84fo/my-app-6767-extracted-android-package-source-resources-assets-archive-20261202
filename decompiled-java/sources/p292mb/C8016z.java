package p292mb;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: mb.z */
/* JADX INFO: loaded from: classes.dex */
public final class C8016z extends AbstractC9975a {
    public static final Parcelable.Creator<C8016z> CREATOR = new C7988a0();

    /* JADX INFO: renamed from: f */
    public final int f30076f;

    /* JADX INFO: renamed from: g */
    public final int f30077g;

    /* JADX INFO: renamed from: h */
    public final long f30078h;

    /* JADX INFO: renamed from: i */
    public final long f30079i;

    public C8016z(int i10, int i11, long j10, long j11) {
        this.f30076f = i10;
        this.f30077g = i11;
        this.f30078h = j10;
        this.f30079i = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8016z) {
            C8016z c8016z = (C8016z) obj;
            if (this.f30076f == c8016z.f30076f && this.f30077g == c8016z.f30077g && this.f30078h == c8016z.f30078h && this.f30079i == c8016z.f30079i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f30077g), Integer.valueOf(this.f30076f), Long.valueOf(this.f30079i), Long.valueOf(this.f30078h));
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f30076f + " Cell status: " + this.f30077g + " elapsed time NS: " + this.f30079i + " system time ms: " + this.f30078h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f30076f);
        C9977c.m39925n(parcel, 2, this.f30077g);
        C9977c.m39929r(parcel, 3, this.f30078h);
        C9977c.m39929r(parcel, 4, this.f30079i);
        C9977c.m39913b(parcel, iM39912a);
    }
}
