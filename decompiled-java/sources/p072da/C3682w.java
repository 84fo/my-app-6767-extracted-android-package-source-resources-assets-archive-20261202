package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p128fb.AbstractC5075m3;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p501v9.C11997c;

/* JADX INFO: renamed from: da.w */
/* JADX INFO: loaded from: classes.dex */
public class C3682w extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3682w> CREATOR = new C3689y0();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final AbstractC5075m3 f15764f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final String f15765g;

    /* JADX INFO: renamed from: h */
    public final String f15766h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final String f15767i;

    public C3682w(AbstractC5075m3 abstractC5075m3, String str, String str2, String str3) {
        this.f15764f = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3);
        this.f15765g = (String) C9177s.m37507l(str);
        this.f15766h = str2;
        this.f15767i = (String) C9177s.m37507l(str3);
    }

    /* JADX INFO: renamed from: A3 */
    public String m19220A3() {
        return this.f15766h;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public byte[] m19221B3() {
        return this.f15764f.m23994n();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3682w)) {
            return false;
        }
        C3682w c3682w = (C3682w) obj;
        return C9171q.m37480b(this.f15764f, c3682w.f15764f) && C9171q.m37480b(this.f15765g, c3682w.f15765g) && C9171q.m37480b(this.f15766h, c3682w.f15766h) && C9171q.m37480b(this.f15767i, c3682w.f15767i);
    }

    @NonNull
    public String getName() {
        return this.f15765g;
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15764f, this.f15765g, this.f15766h, this.f15767i);
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public String m19222m() {
        return this.f15767i;
    }

    @NonNull
    public final String toString() {
        return "PublicKeyCredentialUserEntity{\n id=" + C11997c.m46531b(this.f15764f.m23994n()) + ", \n name='" + this.f15765g + "', \n icon='" + this.f15766h + "', \n displayName='" + this.f15767i + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39918g(parcel, 2, m19221B3(), false);
        C9977c.m39933v(parcel, 3, getName(), false);
        C9977c.m39933v(parcel, 4, m19220A3(), false);
        C9977c.m39933v(parcel, 5, m19222m(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3682w(@NonNull byte[] bArr, @NonNull String str, String str2, @NonNull String str3) {
        byte[] bArr2 = (byte[]) C9177s.m37507l(bArr);
        AbstractC5075m3 abstractC5075m3 = AbstractC5075m3.f20299b;
        this(AbstractC5075m3.m23992m(bArr2, 0, bArr2.length), str, str2, str3);
    }
}
