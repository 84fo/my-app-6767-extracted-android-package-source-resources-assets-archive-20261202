package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C3616b0 extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3616b0> CREATOR = new C3633f1();

    /* JADX INFO: renamed from: f */
    public final boolean f15611f;

    public C3616b0(boolean z10) {
        this.f15611f = z10;
    }

    /* JADX INFO: renamed from: A3 */
    public boolean m19112A3() {
        return this.f15611f;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3616b0) && this.f15611f == ((C3616b0) obj).f15611f;
    }

    public int hashCode() {
        return C9171q.m37481c(Boolean.valueOf(this.f15611f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, m19112A3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
