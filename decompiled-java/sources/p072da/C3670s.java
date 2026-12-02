package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.android.gms.fido.common.Transport;
import java.util.List;
import org.json.JSONObject;
import p128fb.AbstractC5043h1;
import p128fb.AbstractC5075m3;
import p128fb.C5093p3;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p501v9.C11997c;

/* JADX INFO: renamed from: da.s */
/* JADX INFO: loaded from: classes.dex */
public class C3670s extends AbstractC9975a {

    /* JADX INFO: renamed from: f */
    @NonNull
    public final EnumC3679v f15753f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final AbstractC5075m3 f15754g;

    /* JADX INFO: renamed from: h */
    public final List f15755h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC5043h1 f15752i = AbstractC5043h1.m23929n(C5093p3.f20334a, C5093p3.f20335b);

    @NonNull
    public static final Parcelable.Creator<C3670s> CREATOR = new C3677u0();

    public C3670s(String str, AbstractC5075m3 abstractC5075m3, List<Transport> list) {
        C9177s.m37507l(str);
        try {
            this.f15753f = EnumC3679v.m19219a(str);
            this.f15754g = (AbstractC5075m3) C9177s.m37507l(abstractC5075m3);
            this.f15755h = list;
        } catch (EnumC3679v.a e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: D3 */
    public static C3670s m19211D3(@NonNull JSONObject jSONObject) {
        return new C3670s(jSONObject.getString(Payload.TYPE), Base64.decode(jSONObject.getString("id"), 11), jSONObject.has("transports") ? Transport.m9801k(jSONObject.getJSONArray("transports")) : null);
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public byte[] m19212A3() {
        return this.f15754g.m23994n();
    }

    /* JADX INFO: renamed from: B3 */
    public List<Transport> m19213B3() {
        return this.f15755h;
    }

    @NonNull
    /* JADX INFO: renamed from: C3 */
    public String m19214C3() {
        return this.f15753f.toString();
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof C3670s)) {
            return false;
        }
        C3670s c3670s = (C3670s) obj;
        if (!this.f15753f.equals(c3670s.f15753f) || !C9171q.m37480b(this.f15754g, c3670s.f15754g)) {
            return false;
        }
        List list2 = this.f15755h;
        if (list2 == null && c3670s.f15755h == null) {
            return true;
        }
        return list2 != null && (list = c3670s.f15755h) != null && list2.containsAll(list) && c3670s.f15755h.containsAll(this.f15755h);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15753f, this.f15754g, this.f15755h);
    }

    @NonNull
    public final String toString() {
        return "PublicKeyCredentialDescriptor{\n type=" + String.valueOf(this.f15753f) + ", \n id=" + C11997c.m46531b(m19212A3()) + ", \n transports=" + String.valueOf(this.f15755h) + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, m19214C3(), false);
        C9977c.m39918g(parcel, 3, m19212A3(), false);
        C9977c.m39937z(parcel, 4, m19213B3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3670s(@NonNull String str, @NonNull byte[] bArr, List<Transport> list) {
        this(str, AbstractC5075m3.m23992m(bArr, 0, bArr.length), list);
        AbstractC5075m3 abstractC5075m3 = AbstractC5075m3.f20299b;
    }
}
