package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.o */
/* JADX INFO: loaded from: classes.dex */
public class C3658o extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3658o> CREATOR = new C3626d2();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final String f15705f;

    public C3658o(@NonNull String str) {
        this.f15705f = (String) C9177s.m37507l(str);
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public String m19167A3() {
        return this.f15705f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3658o) {
            return this.f15705f.equals(((C3658o) obj).f15705f);
        }
        return false;
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15705f);
    }

    @NonNull
    public final String toString() {
        return "FidoAppIdExtension{appid='" + this.f15705f + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, m19167A3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
