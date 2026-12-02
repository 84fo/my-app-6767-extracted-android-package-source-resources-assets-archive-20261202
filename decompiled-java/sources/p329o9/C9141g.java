package p329o9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: o9.g */
/* JADX INFO: loaded from: classes.dex */
public class C9141g extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C9141g> CREATOR = new C9164n1();

    /* JADX INFO: renamed from: f */
    public final C9183u f34850f;

    /* JADX INFO: renamed from: g */
    public final boolean f34851g;

    /* JADX INFO: renamed from: h */
    public final boolean f34852h;

    /* JADX INFO: renamed from: i */
    public final int[] f34853i;

    /* JADX INFO: renamed from: j */
    public final int f34854j;

    /* JADX INFO: renamed from: k */
    public final int[] f34855k;

    public C9141g(@NonNull C9183u c9183u, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f34850f = c9183u;
        this.f34851g = z10;
        this.f34852h = z11;
        this.f34853i = iArr;
        this.f34854j = i10;
        this.f34855k = iArr2;
    }

    /* JADX INFO: renamed from: A3 */
    public int m37434A3() {
        return this.f34854j;
    }

    /* JADX INFO: renamed from: B3 */
    public int[] m37435B3() {
        return this.f34853i;
    }

    /* JADX INFO: renamed from: C3 */
    public int[] m37436C3() {
        return this.f34855k;
    }

    /* JADX INFO: renamed from: D3 */
    public boolean m37437D3() {
        return this.f34851g;
    }

    /* JADX INFO: renamed from: E3 */
    public boolean m37438E3() {
        return this.f34852h;
    }

    @NonNull
    /* JADX INFO: renamed from: F3 */
    public final C9183u m37439F3() {
        return this.f34850f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, this.f34850f, i10, false);
        C9977c.m39914c(parcel, 2, m37437D3());
        C9977c.m39914c(parcel, 3, m37438E3());
        C9977c.m39926o(parcel, 4, m37435B3(), false);
        C9977c.m39925n(parcel, 5, m37434A3());
        C9977c.m39926o(parcel, 6, m37436C3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
