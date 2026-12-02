package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import org.json.JSONException;
import org.json.JSONObject;
import p128fb.AbstractC5075m3;
import p128fb.C5094p4;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p361p9.C9978d;
import p501v9.C11997c;

/* JADX INFO: renamed from: da.q */
/* JADX INFO: loaded from: classes.dex */
public class C3664q extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3664q> CREATOR = new C3674t0();

    /* JADX INFO: renamed from: f */
    public final String f15717f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final String f15718g;

    /* JADX INFO: renamed from: h */
    public final AbstractC5075m3 f15719h;

    /* JADX INFO: renamed from: i */
    public final C3637h f15720i;

    /* JADX INFO: renamed from: j */
    public final C3634g f15721j;

    /* JADX INFO: renamed from: k */
    public final C3640i f15722k;

    /* JADX INFO: renamed from: l */
    public final C3627e f15723l;

    /* JADX INFO: renamed from: m */
    public final String f15724m;

    /* JADX INFO: renamed from: n */
    public String f15725n;

    public C3664q(String str, @NonNull String str2, AbstractC5075m3 abstractC5075m3, C3637h c3637h, C3634g c3634g, C3640i c3640i, C3627e c3627e, String str3, String str4) {
        boolean z10 = false;
        C9177s.m37497b((c3637h != null && c3634g == null && c3640i == null) || (c3637h == null && c3634g != null && c3640i == null) || (c3637h == null && c3634g == null && c3640i != null), "Must provide a response object.");
        if (c3640i != null || (str != null && abstractC5075m3 != null)) {
            z10 = true;
        }
        C9177s.m37497b(z10, "Must provide id and rawId if not an error response.");
        this.f15717f = str;
        this.f15718g = str2;
        this.f15719h = abstractC5075m3;
        this.f15720i = c3637h;
        this.f15721j = c3634g;
        this.f15722k = c3640i;
        this.f15723l = c3627e;
        this.f15724m = str3;
        this.f15725n = null;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C3664q m19174a(@NonNull byte[] bArr) {
        return (C3664q) C9978d.m39938a(bArr, CREATOR);
    }

    /* JADX INFO: renamed from: A3 */
    public String m19175A3() {
        return this.f15724m;
    }

    /* JADX INFO: renamed from: B3 */
    public C3627e m19176B3() {
        return this.f15723l;
    }

    /* JADX INFO: renamed from: C3 */
    public String m19177C3() {
        return this.f15717f;
    }

    /* JADX INFO: renamed from: D3 */
    public byte[] m19178D3() {
        AbstractC5075m3 abstractC5075m3 = this.f15719h;
        if (abstractC5075m3 == null) {
            return null;
        }
        return abstractC5075m3.m23994n();
    }

    @NonNull
    /* JADX INFO: renamed from: E3 */
    public AbstractC3643j m19179E3() {
        C3637h c3637h = this.f15720i;
        if (c3637h != null) {
            return c3637h;
        }
        C3634g c3634g = this.f15721j;
        if (c3634g != null) {
            return c3634g;
        }
        C3640i c3640i = this.f15722k;
        if (c3640i != null) {
            return c3640i;
        }
        throw new IllegalStateException("No response set.");
    }

    @NonNull
    /* JADX INFO: renamed from: F3 */
    public String m19180F3() {
        return this.f15718g;
    }

    @NonNull
    /* JADX INFO: renamed from: G3 */
    public String m19181G3() {
        return m19182H3().toString();
    }

    @NonNull
    /* JADX INFO: renamed from: H3 */
    public final JSONObject m19182H3() {
        JSONObject jSONObjectM19154D3;
        try {
            JSONObject jSONObject = new JSONObject();
            AbstractC5075m3 abstractC5075m3 = this.f15719h;
            if (abstractC5075m3 != null && abstractC5075m3.m23994n().length > 0) {
                jSONObject.put("rawId", C11997c.m46531b(this.f15719h.m23994n()));
            }
            String str = this.f15724m;
            if (str != null) {
                jSONObject.put("authenticatorAttachment", str);
            }
            String str2 = this.f15718g;
            if (str2 != null && this.f15722k == null) {
                jSONObject.put(Payload.TYPE, str2);
            }
            String str3 = this.f15717f;
            if (str3 != null) {
                jSONObject.put("id", str3);
            }
            String str4 = Payload.RESPONSE;
            C3634g c3634g = this.f15721j;
            boolean z10 = true;
            if (c3634g != null) {
                jSONObjectM19154D3 = c3634g.m19145F3();
            } else {
                C3637h c3637h = this.f15720i;
                if (c3637h != null) {
                    jSONObjectM19154D3 = c3637h.m19150E3();
                } else {
                    C3640i c3640i = this.f15722k;
                    z10 = false;
                    if (c3640i != null) {
                        jSONObjectM19154D3 = c3640i.m19154D3();
                        str4 = "error";
                    } else {
                        jSONObjectM19154D3 = null;
                    }
                }
            }
            if (jSONObjectM19154D3 != null) {
                jSONObject.put(str4, jSONObjectM19154D3);
            }
            C3627e c3627e = this.f15723l;
            if (c3627e != null) {
                jSONObject.put("clientExtensionResults", c3627e.m19134C3());
                return jSONObject;
            }
            if (z10) {
                jSONObject.put("clientExtensionResults", new JSONObject());
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3664q)) {
            return false;
        }
        C3664q c3664q = (C3664q) obj;
        return C9171q.m37480b(this.f15717f, c3664q.f15717f) && C9171q.m37480b(this.f15718g, c3664q.f15718g) && C9171q.m37480b(this.f15719h, c3664q.f15719h) && C9171q.m37480b(this.f15720i, c3664q.f15720i) && C9171q.m37480b(this.f15721j, c3664q.f15721j) && C9171q.m37480b(this.f15722k, c3664q.f15722k) && C9171q.m37480b(this.f15723l, c3664q.f15723l) && C9171q.m37480b(this.f15724m, c3664q.f15724m);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15717f, this.f15718g, this.f15719h, this.f15721j, this.f15720i, this.f15722k, this.f15723l, this.f15724m);
    }

    @NonNull
    public final String toString() {
        AbstractC5075m3 abstractC5075m3 = this.f15719h;
        byte[] bArrM23994n = abstractC5075m3 == null ? null : abstractC5075m3.m23994n();
        String str = this.f15718g;
        String str2 = this.f15717f;
        C3637h c3637h = this.f15720i;
        C3634g c3634g = this.f15721j;
        C3640i c3640i = this.f15722k;
        C3627e c3627e = this.f15723l;
        String str3 = this.f15724m;
        return "PublicKeyCredential{\n id='" + str2 + "', \n type='" + str + "', \n rawId=" + C11997c.m46531b(bArrM23994n) + ", \n registerResponse=" + String.valueOf(c3637h) + ", \n signResponse=" + String.valueOf(c3634g) + ", \n errorResponse=" + String.valueOf(c3640i) + ", \n extensionsClientOutputs=" + String.valueOf(c3627e) + ", \n authenticatorAttachment='" + str3 + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        if (C5094p4.m24009b()) {
            this.f15725n = m19182H3().toString();
        }
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, m19177C3(), false);
        C9977c.m39933v(parcel, 2, m19180F3(), false);
        C9977c.m39918g(parcel, 3, m19178D3(), false);
        C9977c.m39931t(parcel, 4, this.f15720i, i10, false);
        C9977c.m39931t(parcel, 5, this.f15721j, i10, false);
        C9977c.m39931t(parcel, 6, this.f15722k, i10, false);
        C9977c.m39931t(parcel, 7, m19176B3(), i10, false);
        C9977c.m39933v(parcel, 8, m19175A3(), false);
        C9977c.m39933v(parcel, 9, this.f15725n, false);
        C9977c.m39913b(parcel, iM39912a);
        this.f15725n = null;
    }

    public C3664q(String str, @NonNull String str2, byte[] bArr, C3637h c3637h, C3634g c3634g, C3640i c3640i, C3627e c3627e, String str3, String str4) {
        this(str, str2, bArr == null ? null : AbstractC5075m3.m23992m(bArr, 0, bArr.length), c3637h, c3634g, c3640i, c3627e, str3, str4);
    }
}
