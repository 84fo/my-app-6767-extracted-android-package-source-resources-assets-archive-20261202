package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.u */
/* JADX INFO: loaded from: classes.dex */
public class C3676u extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3676u> CREATOR = new C3683w0();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final String f15758f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final String f15759g;

    /* JADX INFO: renamed from: h */
    public final String f15760h;

    public C3676u(@NonNull String str, @NonNull String str2, String str3) {
        this.f15758f = (String) C9177s.m37507l(str);
        this.f15759g = (String) C9177s.m37507l(str2);
        this.f15760h = str3;
    }

    /* JADX INFO: renamed from: A3 */
    public String m19217A3() {
        return this.f15760h;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public String m19218B3() {
        return this.f15758f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3676u)) {
            return false;
        }
        C3676u c3676u = (C3676u) obj;
        return C9171q.m37480b(this.f15758f, c3676u.f15758f) && C9171q.m37480b(this.f15759g, c3676u.f15759g) && C9171q.m37480b(this.f15760h, c3676u.f15760h);
    }

    @NonNull
    public String getName() {
        return this.f15759g;
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15758f, this.f15759g, this.f15760h);
    }

    @NonNull
    public final String toString() {
        return "PublicKeyCredentialRpEntity{\n id='" + this.f15758f + "', \n name='" + this.f15759g + "', \n icon='" + this.f15760h + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, m19218B3(), false);
        C9977c.m39933v(parcel, 3, getName(), false);
        C9977c.m39933v(parcel, 4, m19217A3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
