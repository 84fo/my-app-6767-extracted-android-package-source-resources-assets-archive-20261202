package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.p */
/* JADX INFO: loaded from: classes.dex */
public class C3661p extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3661p> CREATOR = new C3650l0();

    /* JADX INFO: renamed from: f */
    public final boolean f15714f;

    public C3661p(boolean z10) {
        this.f15714f = z10;
    }

    /* JADX INFO: renamed from: A3 */
    public boolean m19171A3() {
        return this.f15714f;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3661p) && this.f15714f == ((C3661p) obj).m19171A3();
    }

    public int hashCode() {
        return C9171q.m37481c(Boolean.valueOf(this.f15714f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, m19171A3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
