package p329o9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: o9.u */
/* JADX INFO: loaded from: classes.dex */
public class C9183u extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C9183u> CREATOR = new C9131c1();

    /* JADX INFO: renamed from: f */
    public final int f34955f;

    /* JADX INFO: renamed from: g */
    public final boolean f34956g;

    /* JADX INFO: renamed from: h */
    public final boolean f34957h;

    /* JADX INFO: renamed from: i */
    public final int f34958i;

    /* JADX INFO: renamed from: j */
    public final int f34959j;

    public C9183u(int i10, boolean z10, boolean z11, int i11, int i12) {
        this.f34955f = i10;
        this.f34956g = z10;
        this.f34957h = z11;
        this.f34958i = i11;
        this.f34959j = i12;
    }

    /* JADX INFO: renamed from: A3 */
    public int m37524A3() {
        return this.f34958i;
    }

    /* JADX INFO: renamed from: B3 */
    public int m37525B3() {
        return this.f34959j;
    }

    /* JADX INFO: renamed from: C3 */
    public boolean m37526C3() {
        return this.f34956g;
    }

    /* JADX INFO: renamed from: D3 */
    public boolean m37527D3() {
        return this.f34957h;
    }

    /* JADX INFO: renamed from: E3 */
    public int m37528E3() {
        return this.f34955f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, m37528E3());
        C9977c.m39914c(parcel, 2, m37526C3());
        C9977c.m39914c(parcel, 3, m37527D3());
        C9977c.m39925n(parcel, 4, m37524A3());
        C9977c.m39925n(parcel, 5, m37525B3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
