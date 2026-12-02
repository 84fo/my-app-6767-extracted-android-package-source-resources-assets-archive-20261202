package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.t */
/* JADX INFO: loaded from: classes.dex */
public class C3673t extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3673t> CREATOR = new C3680v0();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final EnumC3679v f15756f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final C3649l f15757g;

    public C3673t(@NonNull String str, int i10) {
        C9177s.m37507l(str);
        try {
            this.f15756f = EnumC3679v.m19219a(str);
            C9177s.m37507l(Integer.valueOf(i10));
            try {
                this.f15757g = C3649l.m19163a(i10);
            } catch (C3649l.a e10) {
                throw new IllegalArgumentException(e10);
            }
        } catch (EnumC3679v.a e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* JADX INFO: renamed from: A3 */
    public int m19215A3() {
        return this.f15757g.m19164f();
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public String m19216B3() {
        return this.f15756f.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3673t)) {
            return false;
        }
        C3673t c3673t = (C3673t) obj;
        return this.f15756f.equals(c3673t.f15756f) && this.f15757g.equals(c3673t.f15757g);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15756f, this.f15757g);
    }

    @NonNull
    public final String toString() {
        C3649l c3649l = this.f15757g;
        return "PublicKeyCredentialParameters{\n type=" + String.valueOf(this.f15756f) + ", \n algorithm=" + String.valueOf(c3649l) + "\n }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, m19216B3(), false);
        C9977c.m39928q(parcel, 3, Integer.valueOf(m19215A3()), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
