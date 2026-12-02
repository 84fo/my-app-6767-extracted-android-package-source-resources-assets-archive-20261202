package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p128fb.AbstractC5072m0;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.C9977c;
import p501v9.C11997c;

/* JADX INFO: renamed from: da.r */
/* JADX INFO: loaded from: classes.dex */
public class C3667r extends AbstractC3688y {

    @NonNull
    public static final Parcelable.Creator<C3667r> CREATOR = new C3671s0();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final C3676u f15728f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final C3682w f15729g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final byte[] f15730h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final List f15731i;

    /* JADX INFO: renamed from: j */
    public final Double f15732j;

    /* JADX INFO: renamed from: k */
    public final List f15733k;

    /* JADX INFO: renamed from: l */
    public final C3646k f15734l;

    /* JADX INFO: renamed from: m */
    public final Integer f15735m;

    /* JADX INFO: renamed from: n */
    public final C3612a0 f15736n;

    /* JADX INFO: renamed from: o */
    public final EnumC3619c f15737o;

    /* JADX INFO: renamed from: p */
    public final C3623d f15738p;

    /* JADX INFO: renamed from: q */
    public final String f15739q;

    /* JADX INFO: renamed from: r */
    public ResultReceiver f15740r;

    /* JADX INFO: renamed from: da.r$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C3676u f15741a;

        /* JADX INFO: renamed from: b */
        public C3682w f15742b;

        /* JADX INFO: renamed from: c */
        public byte[] f15743c;

        /* JADX INFO: renamed from: d */
        public List f15744d;

        /* JADX INFO: renamed from: e */
        public Double f15745e;

        /* JADX INFO: renamed from: f */
        public List f15746f;

        /* JADX INFO: renamed from: g */
        public C3646k f15747g;

        /* JADX INFO: renamed from: h */
        public Integer f15748h;

        /* JADX INFO: renamed from: i */
        public C3612a0 f15749i;

        /* JADX INFO: renamed from: j */
        public EnumC3619c f15750j;

        /* JADX INFO: renamed from: k */
        public C3623d f15751k;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C3667r m19201a() {
            C3676u c3676u = this.f15741a;
            C3682w c3682w = this.f15742b;
            byte[] bArr = this.f15743c;
            List list = this.f15744d;
            Double d10 = this.f15745e;
            List list2 = this.f15746f;
            C3646k c3646k = this.f15747g;
            Integer num = this.f15748h;
            C3612a0 c3612a0 = this.f15749i;
            EnumC3619c enumC3619c = this.f15750j;
            return new C3667r(c3676u, c3682w, bArr, list, d10, list2, c3646k, num, c3612a0, enumC3619c == null ? null : enumC3619c.toString(), this.f15751k, null, null);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m19202b(EnumC3619c enumC3619c) {
            this.f15750j = enumC3619c;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m19203c(C3623d c3623d) {
            this.f15751k = c3623d;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a m19204d(C3646k c3646k) {
            this.f15747g = c3646k;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: e */
        public a m19205e(@NonNull byte[] bArr) {
            this.f15743c = (byte[]) C9177s.m37507l(bArr);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: f */
        public a m19206f(List<C3670s> list) {
            this.f15746f = list;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: g */
        public a m19207g(@NonNull List<C3673t> list) {
            this.f15744d = (List) C9177s.m37507l(list);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: h */
        public a m19208h(@NonNull C3676u c3676u) {
            this.f15741a = (C3676u) C9177s.m37507l(c3676u);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: i */
        public a m19209i(Double d10) {
            this.f15745e = d10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: j */
        public a m19210j(@NonNull C3682w c3682w) {
            this.f15742b = (C3682w) C9177s.m37507l(c3682w);
            return this;
        }
    }

    public C3667r(@NonNull C3676u c3676u, @NonNull C3682w c3682w, @NonNull byte[] bArr, @NonNull List list, Double d10, List list2, C3646k c3646k, Integer num, C3612a0 c3612a0, String str, C3623d c3623d, String str2, ResultReceiver resultReceiver) {
        this.f15740r = resultReceiver;
        if (str2 != null) {
            try {
                C3667r c3667rM19188M3 = m19188M3(new JSONObject(str2));
                this.f15728f = c3667rM19188M3.f15728f;
                this.f15729g = c3667rM19188M3.f15729g;
                this.f15730h = c3667rM19188M3.f15730h;
                this.f15731i = c3667rM19188M3.f15731i;
                this.f15732j = c3667rM19188M3.f15732j;
                this.f15733k = c3667rM19188M3.f15733k;
                this.f15734l = c3667rM19188M3.f15734l;
                this.f15735m = c3667rM19188M3.f15735m;
                this.f15736n = c3667rM19188M3.f15736n;
                this.f15737o = c3667rM19188M3.f15737o;
                this.f15738p = c3667rM19188M3.f15738p;
                this.f15739q = str2;
                return;
            } catch (JSONException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        this.f15728f = (C3676u) C9177s.m37507l(c3676u);
        this.f15729g = (C3682w) C9177s.m37507l(c3682w);
        this.f15730h = (byte[]) C9177s.m37507l(bArr);
        this.f15731i = (List) C9177s.m37507l(list);
        this.f15732j = d10;
        this.f15733k = list2;
        this.f15734l = c3646k;
        this.f15735m = num;
        this.f15736n = c3612a0;
        if (str != null) {
            try {
                this.f15737o = EnumC3619c.m19113a(str);
            } catch (EnumC3619c.a e11) {
                throw new IllegalArgumentException(e11);
            }
        } else {
            this.f15737o = null;
        }
        this.f15738p = c3623d;
        this.f15739q = null;
    }

    @NonNull
    /* JADX INFO: renamed from: M3 */
    public static C3667r m19188M3(@NonNull JSONObject jSONObject) throws JSONException {
        AbstractC5072m0 abstractC5072m0M23979c;
        a aVar = new a();
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        Parcelable.Creator<C3676u> creator = C3676u.CREATOR;
        aVar.m19208h(new C3676u(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null));
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        Parcelable.Creator<C3682w> creator2 = C3682w.CREATOR;
        aVar.m19210j(new C3682w(C11997c.m46530a(jSONObject3.getString("id")), jSONObject3.getString("name"), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName")));
        aVar.m19205e(C11997c.m46530a(jSONObject.getString("challenge")));
        JSONArray jSONArray = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i10);
            try {
                abstractC5072m0M23979c = AbstractC5072m0.m23980d(new C3673t(jSONObject4.getString(Payload.TYPE), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                abstractC5072m0M23979c = AbstractC5072m0.m23979c();
            }
            if (abstractC5072m0M23979c.mo23982b()) {
                arrayList.add(abstractC5072m0M23979c.mo23981a());
            }
        }
        aVar.m19207g(arrayList);
        if (jSONObject.has("timeout")) {
            aVar.m19209i(Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d));
        }
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("excludeCredentials");
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                arrayList2.add(C3670s.m19211D3(jSONArray2.getJSONObject(i11)));
            }
            aVar.m19206f(arrayList2);
        }
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject5 = jSONObject.getJSONObject("authenticatorSelection");
            Parcelable.Creator<C3646k> creator3 = C3646k.CREATOR;
            aVar.m19204d(new C3646k(jSONObject5.has("authenticatorAttachment") ? jSONObject5.optString("authenticatorAttachment") : null, jSONObject5.has("requireResidentKey") ? Boolean.valueOf(jSONObject5.optBoolean("requireResidentKey")) : null, jSONObject5.has("userVerification") ? jSONObject5.optString("userVerification") : null, jSONObject5.has("residentKey") ? jSONObject5.optString("residentKey") : null));
        }
        if (jSONObject.has("extensions")) {
            aVar.m19203c(C3623d.m19115C3(jSONObject.getJSONObject("extensions")));
        }
        if (jSONObject.has("attestation")) {
            try {
                aVar.m19202b(EnumC3619c.m19113a(jSONObject.getString("attestation")));
            } catch (EnumC3619c.a e10) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e10);
                aVar.m19202b(EnumC3619c.NONE);
            }
        }
        return aVar.m19201a();
    }

    /* JADX INFO: renamed from: A3 */
    public String m19189A3() {
        EnumC3619c enumC3619c = this.f15737o;
        if (enumC3619c == null) {
            return null;
        }
        return enumC3619c.toString();
    }

    /* JADX INFO: renamed from: B3 */
    public C3623d m19190B3() {
        return this.f15738p;
    }

    /* JADX INFO: renamed from: C3 */
    public C3646k m19191C3() {
        return this.f15734l;
    }

    @NonNull
    /* JADX INFO: renamed from: D3 */
    public byte[] m19192D3() {
        return this.f15730h;
    }

    /* JADX INFO: renamed from: E3 */
    public List<C3670s> m19193E3() {
        return this.f15733k;
    }

    /* JADX INFO: renamed from: F3 */
    public String m19194F3() {
        return this.f15739q;
    }

    @NonNull
    /* JADX INFO: renamed from: G3 */
    public List<C3673t> m19195G3() {
        return this.f15731i;
    }

    /* JADX INFO: renamed from: H3 */
    public Integer m19196H3() {
        return this.f15735m;
    }

    @NonNull
    /* JADX INFO: renamed from: I3 */
    public C3676u m19197I3() {
        return this.f15728f;
    }

    /* JADX INFO: renamed from: J3 */
    public Double m19198J3() {
        return this.f15732j;
    }

    /* JADX INFO: renamed from: K3 */
    public C3612a0 m19199K3() {
        return this.f15736n;
    }

    @NonNull
    /* JADX INFO: renamed from: L3 */
    public C3682w m19200L3() {
        return this.f15729g;
    }

    public boolean equals(@NonNull Object obj) {
        List list;
        List list2;
        if (!(obj instanceof C3667r)) {
            return false;
        }
        C3667r c3667r = (C3667r) obj;
        return C9171q.m37480b(this.f15728f, c3667r.f15728f) && C9171q.m37480b(this.f15729g, c3667r.f15729g) && Arrays.equals(this.f15730h, c3667r.f15730h) && C9171q.m37480b(this.f15732j, c3667r.f15732j) && this.f15731i.containsAll(c3667r.f15731i) && c3667r.f15731i.containsAll(this.f15731i) && (((list = this.f15733k) == null && c3667r.f15733k == null) || (list != null && (list2 = c3667r.f15733k) != null && list.containsAll(list2) && c3667r.f15733k.containsAll(this.f15733k))) && C9171q.m37480b(this.f15734l, c3667r.f15734l) && C9171q.m37480b(this.f15735m, c3667r.f15735m) && C9171q.m37480b(this.f15736n, c3667r.f15736n) && C9171q.m37480b(this.f15737o, c3667r.f15737o) && C9171q.m37480b(this.f15738p, c3667r.f15738p) && C9171q.m37480b(this.f15739q, c3667r.f15739q);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15728f, this.f15729g, Integer.valueOf(Arrays.hashCode(this.f15730h)), this.f15731i, this.f15732j, this.f15733k, this.f15734l, this.f15735m, this.f15736n, this.f15737o, this.f15738p, this.f15739q);
    }

    @NonNull
    public final String toString() {
        C3623d c3623d = this.f15738p;
        EnumC3619c enumC3619c = this.f15737o;
        C3612a0 c3612a0 = this.f15736n;
        C3646k c3646k = this.f15734l;
        List list = this.f15733k;
        List list2 = this.f15731i;
        byte[] bArr = this.f15730h;
        C3682w c3682w = this.f15729g;
        return "PublicKeyCredentialCreationOptions{\n rp=" + String.valueOf(this.f15728f) + ", \n user=" + String.valueOf(c3682w) + ", \n challenge=" + C11997c.m46531b(bArr) + ", \n parameters=" + String.valueOf(list2) + ", \n timeoutSeconds=" + this.f15732j + ", \n excludeList=" + String.valueOf(list) + ", \n authenticatorSelection=" + String.valueOf(c3646k) + ", \n requestId=" + this.f15735m + ", \n tokenBinding=" + String.valueOf(c3612a0) + ", \n attestationConveyancePreference=" + String.valueOf(enumC3619c) + ", \n authenticationExtensions=" + String.valueOf(c3623d) + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 2, m19197I3(), i10, false);
        C9977c.m39931t(parcel, 3, m19200L3(), i10, false);
        C9977c.m39918g(parcel, 4, m19192D3(), false);
        C9977c.m39937z(parcel, 5, m19195G3(), false);
        C9977c.m39921j(parcel, 6, m19198J3(), false);
        C9977c.m39937z(parcel, 7, m19193E3(), false);
        C9977c.m39931t(parcel, 8, m19191C3(), i10, false);
        C9977c.m39928q(parcel, 9, m19196H3(), false);
        C9977c.m39931t(parcel, 10, m19199K3(), i10, false);
        C9977c.m39933v(parcel, 11, m19189A3(), false);
        C9977c.m39931t(parcel, 12, m19190B3(), i10, false);
        C9977c.m39933v(parcel, 13, m19194F3(), false);
        C9977c.m39931t(parcel, 14, this.f15740r, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C3667r(@NonNull String str) {
        try {
            C3667r c3667rM19188M3 = m19188M3(new JSONObject(str));
            this.f15728f = c3667rM19188M3.f15728f;
            this.f15729g = c3667rM19188M3.f15729g;
            this.f15730h = c3667rM19188M3.f15730h;
            this.f15731i = c3667rM19188M3.f15731i;
            this.f15732j = c3667rM19188M3.f15732j;
            this.f15733k = c3667rM19188M3.f15733k;
            this.f15734l = c3667rM19188M3.f15734l;
            this.f15735m = c3667rM19188M3.f15735m;
            this.f15736n = c3667rM19188M3.f15736n;
            this.f15737o = c3667rM19188M3.f15737o;
            this.f15738p = c3667rM19188M3.f15738p;
            this.f15739q = str;
        } catch (JSONException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
