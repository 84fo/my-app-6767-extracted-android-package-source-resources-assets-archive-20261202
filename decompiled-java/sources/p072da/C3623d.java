package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.d */
/* JADX INFO: loaded from: classes.dex */
public class C3623d extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3623d> CREATOR = new C3651l1();

    /* JADX INFO: renamed from: f */
    public final C3658o f15622f;

    /* JADX INFO: renamed from: g */
    public final C3690y1 f15623g;

    /* JADX INFO: renamed from: h */
    public final C3616b0 f15624h;

    /* JADX INFO: renamed from: i */
    public final C3630e2 f15625i;

    /* JADX INFO: renamed from: j */
    public final C3638h0 f15626j;

    /* JADX INFO: renamed from: k */
    public final C3644j0 f15627k;

    /* JADX INFO: renamed from: l */
    public final C3614a2 f15628l;

    /* JADX INFO: renamed from: m */
    public final C3653m0 f15629m;

    /* JADX INFO: renamed from: n */
    public final C3661p f15630n;

    /* JADX INFO: renamed from: o */
    public final C3665q0 f15631o;

    /* JADX INFO: renamed from: p */
    public final C3613a1 f15632p;

    /* JADX INFO: renamed from: q */
    public final C3659o0 f15633q;

    /* JADX INFO: renamed from: da.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C3658o f15634a;

        /* JADX INFO: renamed from: b */
        public C3616b0 f15635b;

        /* JADX INFO: renamed from: c */
        public C3690y1 f15636c;

        /* JADX INFO: renamed from: d */
        public C3630e2 f15637d;

        /* JADX INFO: renamed from: e */
        public C3638h0 f15638e;

        /* JADX INFO: renamed from: f */
        public C3644j0 f15639f;

        /* JADX INFO: renamed from: g */
        public C3614a2 f15640g;

        /* JADX INFO: renamed from: h */
        public C3653m0 f15641h;

        /* JADX INFO: renamed from: i */
        public C3661p f15642i;

        /* JADX INFO: renamed from: j */
        public C3665q0 f15643j;

        /* JADX INFO: renamed from: k */
        public C3613a1 f15644k;

        /* JADX INFO: renamed from: l */
        public C3659o0 f15645l;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C3623d m19118a() {
            return new C3623d(this.f15634a, this.f15636c, this.f15635b, this.f15637d, this.f15638e, this.f15639f, this.f15640g, this.f15641h, this.f15642i, this.f15643j, this.f15644k, this.f15645l);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m19119b(C3658o c3658o) {
            this.f15634a = c3658o;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m19120c(C3661p c3661p) {
            this.f15642i = c3661p;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a m19121d(C3616b0 c3616b0) {
            this.f15635b = c3616b0;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final a m19122e(C3690y1 c3690y1) {
            this.f15636c = c3690y1;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final a m19123f(C3614a2 c3614a2) {
            this.f15640g = c3614a2;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final a m19124g(C3630e2 c3630e2) {
            this.f15637d = c3630e2;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final a m19125h(C3638h0 c3638h0) {
            this.f15638e = c3638h0;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public final a m19126i(C3644j0 c3644j0) {
            this.f15639f = c3644j0;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public final a m19127j(C3653m0 c3653m0) {
            this.f15641h = c3653m0;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public final a m19128k(C3665q0 c3665q0) {
            this.f15643j = c3665q0;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final a m19129l(C3613a1 c3613a1) {
            this.f15644k = c3613a1;
            return this;
        }
    }

    public C3623d(C3658o c3658o, C3690y1 c3690y1, C3616b0 c3616b0, C3630e2 c3630e2, C3638h0 c3638h0, C3644j0 c3644j0, C3614a2 c3614a2, C3653m0 c3653m0, C3661p c3661p, C3665q0 c3665q0, C3613a1 c3613a1, C3659o0 c3659o0) {
        this.f15622f = c3658o;
        this.f15624h = c3616b0;
        this.f15623g = c3690y1;
        this.f15625i = c3630e2;
        this.f15626j = c3638h0;
        this.f15627k = c3644j0;
        this.f15628l = c3614a2;
        this.f15629m = c3653m0;
        this.f15630n = c3661p;
        this.f15631o = c3665q0;
        this.f15632p = c3613a1;
        this.f15633q = c3659o0;
    }

    @NonNull
    /* JADX INFO: renamed from: C3 */
    public static C3623d m19115C3(@NonNull JSONObject jSONObject) throws JSONException {
        a aVar = new a();
        if (jSONObject.has("fidoAppIdExtension")) {
            aVar.m19119b(new C3658o(jSONObject.getJSONObject("fidoAppIdExtension").getString("appid")));
        }
        if (jSONObject.has("appid")) {
            aVar.m19119b(new C3658o(jSONObject.getString("appid")));
        }
        if (jSONObject.has("prf")) {
            if (jSONObject.has("prfAlreadyHashed")) {
                throw new JSONException("both prf and prfAlreadyHashed extensions found");
            }
            aVar.m19128k(C3665q0.m19187a(jSONObject.getJSONObject("prf"), false));
        } else if (jSONObject.has("prfAlreadyHashed")) {
            aVar.m19128k(C3665q0.m19187a(jSONObject.getJSONObject("prfAlreadyHashed"), true));
        }
        if (jSONObject.has("cableAuthenticationExtension")) {
            JSONArray jSONArray = jSONObject.getJSONArray("cableAuthenticationExtension");
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                arrayList.add(new C3684w1(jSONObject2.getLong("version"), Base64.decode(jSONObject2.getString("clientEid"), 11), Base64.decode(jSONObject2.getString("authenticatorEid"), 11), Base64.decode(jSONObject2.getString("sessionPreKey"), 11)));
            }
            aVar.m19122e(new C3690y1(arrayList));
        }
        if (jSONObject.has("userVerificationMethodExtension")) {
            aVar.m19121d(new C3616b0(jSONObject.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")));
        }
        if (jSONObject.has("google_multiAssertionExtension")) {
            aVar.m19124g(new C3630e2(jSONObject.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")));
        }
        if (jSONObject.has("google_sessionIdExtension")) {
            aVar.m19125h(new C3638h0(jSONObject.getJSONObject("google_sessionIdExtension").getInt("sessionId")));
        }
        if (jSONObject.has("google_silentVerificationExtension")) {
            aVar.m19126i(new C3644j0(jSONObject.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")));
        }
        if (jSONObject.has("devicePublicKeyExtension")) {
            aVar.m19123f(new C3614a2(jSONObject.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey")));
        }
        if (jSONObject.has("google_tunnelServerIdExtension")) {
            aVar.m19127j(new C3653m0(jSONObject.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")));
        }
        if (jSONObject.has("google_thirdPartyPaymentExtension")) {
            aVar.m19120c(new C3661p(jSONObject.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")));
        }
        if (jSONObject.has("txAuthSimple")) {
            aVar.m19129l(new C3613a1(jSONObject.getString("txAuthSimple")));
        }
        return aVar.m19118a();
    }

    /* JADX INFO: renamed from: A3 */
    public C3658o m19116A3() {
        return this.f15622f;
    }

    /* JADX INFO: renamed from: B3 */
    public C3616b0 m19117B3() {
        return this.f15624h;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3623d)) {
            return false;
        }
        C3623d c3623d = (C3623d) obj;
        return C9171q.m37480b(this.f15622f, c3623d.f15622f) && C9171q.m37480b(this.f15623g, c3623d.f15623g) && C9171q.m37480b(this.f15624h, c3623d.f15624h) && C9171q.m37480b(this.f15625i, c3623d.f15625i) && C9171q.m37480b(this.f15626j, c3623d.f15626j) && C9171q.m37480b(this.f15627k, c3623d.f15627k) && C9171q.m37480b(this.f15628l, c3623d.f15628l) && C9171q.m37480b(this.f15629m, c3623d.f15629m) && C9171q.m37480b(this.f15630n, c3623d.f15630n) && C9171q.m37480b(this.f15631o, c3623d.f15631o) && C9171q.m37480b(this.f15632p, c3623d.f15632p) && C9171q.m37480b(this.f15633q, c3623d.f15633q);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15622f, this.f15623g, this.f15624h, this.f15625i, this.f15626j, this.f15627k, this.f15628l, this.f15629m, this.f15630n, this.f15631o, this.f15632p, this.f15633q);
    }

    @NonNull
    public final String toString() {
        C3613a1 c3613a1 = this.f15632p;
        C3665q0 c3665q0 = this.f15631o;
        C3661p c3661p = this.f15630n;
        C3653m0 c3653m0 = this.f15629m;
        C3614a2 c3614a2 = this.f15628l;
        C3644j0 c3644j0 = this.f15627k;
        C3638h0 c3638h0 = this.f15626j;
        C3630e2 c3630e2 = this.f15625i;
        C3616b0 c3616b0 = this.f15624h;
        C3690y1 c3690y1 = this.f15623g;
        return "AuthenticationExtensions{\n fidoAppIdExtension=" + String.valueOf(this.f15622f) + ", \n cableAuthenticationExtension=" + String.valueOf(c3690y1) + ", \n userVerificationMethodExtension=" + String.valueOf(c3616b0) + ", \n googleMultiAssertionExtension=" + String.valueOf(c3630e2) + ", \n googleSessionIdExtension=" + String.valueOf(c3638h0) + ", \n googleSilentVerificationExtension=" + String.valueOf(c3644j0) + ", \n devicePublicKeyExtension=" + String.valueOf(c3614a2) + ", \n googleTunnelServerIdExtension=" + String.valueOf(c3653m0) + ", \n googleThirdPartyPaymentExtension=" + String.valueOf(c3661p) + ", \n prfExtension=" + String.valueOf(c3665q0) + ", \n simpleTransactionAuthorizationExtension=" + String.valueOf(c3613a1) + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 2, m19116A3(), i10, false);
        C9977c.m39931t(parcel, 3, this.f15623g, i10, false);
        C9977c.m39931t(parcel, 4, m19117B3(), i10, false);
        C9977c.m39931t(parcel, 5, this.f15625i, i10, false);
        C9977c.m39931t(parcel, 6, this.f15626j, i10, false);
        C9977c.m39931t(parcel, 7, this.f15627k, i10, false);
        C9977c.m39931t(parcel, 8, this.f15628l, i10, false);
        C9977c.m39931t(parcel, 9, this.f15629m, i10, false);
        C9977c.m39931t(parcel, 10, this.f15630n, i10, false);
        C9977c.m39931t(parcel, 11, this.f15631o, i10, false);
        C9977c.m39931t(parcel, 12, this.f15632p, i10, false);
        C9977c.m39931t(parcel, 13, this.f15633q, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
