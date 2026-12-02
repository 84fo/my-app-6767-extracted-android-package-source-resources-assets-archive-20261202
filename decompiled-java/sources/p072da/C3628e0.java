package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C3628e0 extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3628e0> CREATOR = new C3645j1();

    /* JADX INFO: renamed from: f */
    public final int f15652f;

    /* JADX INFO: renamed from: g */
    public final short f15653g;

    /* JADX INFO: renamed from: h */
    public final short f15654h;

    public C3628e0(int i10, short s8, short s10) {
        this.f15652f = i10;
        this.f15653g = s8;
        this.f15654h = s10;
    }

    /* JADX INFO: renamed from: A3 */
    public short m19135A3() {
        return this.f15653g;
    }

    /* JADX INFO: renamed from: B3 */
    public short m19136B3() {
        return this.f15654h;
    }

    /* JADX INFO: renamed from: C3 */
    public int m19137C3() {
        return this.f15652f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3628e0)) {
            return false;
        }
        C3628e0 c3628e0 = (C3628e0) obj;
        return this.f15652f == c3628e0.f15652f && this.f15653g == c3628e0.f15653g && this.f15654h == c3628e0.f15654h;
    }

    public int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f15652f), Short.valueOf(this.f15653g), Short.valueOf(this.f15654h));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, m19137C3());
        C9977c.m39932u(parcel, 2, m19135A3());
        C9977c.m39932u(parcel, 3, m19136B3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
