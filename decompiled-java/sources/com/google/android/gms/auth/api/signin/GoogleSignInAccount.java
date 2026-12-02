package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p071d9.C3604e;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p501v9.C12002h;
import p501v9.InterfaceC11999e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractC9975a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C3604e();

    /* JADX INFO: renamed from: s */
    @NonNull
    public static final InterfaceC11999e f7917s = C12002h.m46540d();

    /* JADX INFO: renamed from: f */
    public final int f7918f;

    /* JADX INFO: renamed from: g */
    public final String f7919g;

    /* JADX INFO: renamed from: h */
    public final String f7920h;

    /* JADX INFO: renamed from: i */
    public final String f7921i;

    /* JADX INFO: renamed from: j */
    public final String f7922j;

    /* JADX INFO: renamed from: k */
    public final Uri f7923k;

    /* JADX INFO: renamed from: l */
    public String f7924l;

    /* JADX INFO: renamed from: m */
    public final long f7925m;

    /* JADX INFO: renamed from: n */
    public final String f7926n;

    /* JADX INFO: renamed from: o */
    public final List f7927o;

    /* JADX INFO: renamed from: p */
    public final String f7928p;

    /* JADX INFO: renamed from: q */
    public final String f7929q;

    /* JADX INFO: renamed from: r */
    public final Set f7930r = new HashSet();

    public GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, List list, String str7, String str8) {
        this.f7918f = i10;
        this.f7919g = str;
        this.f7920h = str2;
        this.f7921i = str3;
        this.f7922j = str4;
        this.f7923k = uri;
        this.f7924l = str5;
        this.f7925m = j10;
        this.f7926n = str6;
        this.f7927o = list;
        this.f7928p = str7;
        this.f7929q = str8;
    }

    @NonNull
    /* JADX INFO: renamed from: I3 */
    public static GoogleSignInAccount m9693I3(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l10, @NonNull String str7, @NonNull Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l10.longValue(), C9177s.m37501f(str7), new ArrayList((Collection) C9177s.m37507l(set)), str5, str6);
    }

    /* JADX INFO: renamed from: J3 */
    public static GoogleSignInAccount m9694J3(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        GoogleSignInAccount googleSignInAccountM9693I3 = m9693I3(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j10), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountM9693I3.f7924l = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountM9693I3;
    }

    /* JADX INFO: renamed from: A3 */
    public String m9695A3() {
        return this.f7921i;
    }

    /* JADX INFO: renamed from: B3 */
    public String m9696B3() {
        return this.f7929q;
    }

    /* JADX INFO: renamed from: C3 */
    public String m9697C3() {
        return this.f7928p;
    }

    /* JADX INFO: renamed from: D3 */
    public String m9698D3() {
        return this.f7919g;
    }

    /* JADX INFO: renamed from: E3 */
    public String m9699E3() {
        return this.f7920h;
    }

    /* JADX INFO: renamed from: F3 */
    public Uri m9700F3() {
        return this.f7923k;
    }

    @NonNull
    /* JADX INFO: renamed from: G3 */
    public Set<Scope> m9701G3() {
        HashSet hashSet = new HashSet(this.f7927o);
        hashSet.addAll(this.f7930r);
        return hashSet;
    }

    /* JADX INFO: renamed from: H3 */
    public String m9702H3() {
        return this.f7924l;
    }

    /* JADX INFO: renamed from: K2 */
    public Account m9703K2() {
        String str = this.f7921i;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    @NonNull
    /* JADX INFO: renamed from: K3 */
    public final String m9704K3() {
        return this.f7926n;
    }

    @NonNull
    /* JADX INFO: renamed from: L3 */
    public final String m9705L3() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (m9698D3() != null) {
                jSONObject.put("id", m9698D3());
            }
            if (m9699E3() != null) {
                jSONObject.put("tokenId", m9699E3());
            }
            if (m9695A3() != null) {
                jSONObject.put("email", m9695A3());
            }
            if (m9706m() != null) {
                jSONObject.put("displayName", m9706m());
            }
            if (m9697C3() != null) {
                jSONObject.put("givenName", m9697C3());
            }
            if (m9696B3() != null) {
                jSONObject.put("familyName", m9696B3());
            }
            Uri uriM9700F3 = m9700F3();
            if (uriM9700F3 != null) {
                jSONObject.put("photoUrl", uriM9700F3.toString());
            }
            if (m9702H3() != null) {
                jSONObject.put("serverAuthCode", m9702H3());
            }
            jSONObject.put("expirationTime", this.f7925m);
            jSONObject.put("obfuscatedIdentifier", this.f7926n);
            JSONArray jSONArray = new JSONArray();
            List list = this.f7927o;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: d9.d
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).m9743A3().compareTo(((Scope) obj2).m9743A3());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.m9743A3());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f7926n.equals(this.f7926n) && googleSignInAccount.m9701G3().equals(m9701G3());
    }

    public int hashCode() {
        return ((this.f7926n.hashCode() + 527) * 31) + m9701G3().hashCode();
    }

    /* JADX INFO: renamed from: m */
    public String m9706m() {
        return this.f7922j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f7918f);
        C9977c.m39933v(parcel, 2, m9698D3(), false);
        C9977c.m39933v(parcel, 3, m9699E3(), false);
        C9977c.m39933v(parcel, 4, m9695A3(), false);
        C9977c.m39933v(parcel, 5, m9706m(), false);
        C9977c.m39931t(parcel, 6, m9700F3(), i10, false);
        C9977c.m39933v(parcel, 7, m9702H3(), false);
        C9977c.m39929r(parcel, 8, this.f7925m);
        C9977c.m39933v(parcel, 9, this.f7926n, false);
        C9977c.m39937z(parcel, 10, this.f7927o, false);
        C9977c.m39933v(parcel, 11, m9697C3(), false);
        C9977c.m39933v(parcel, 12, m9696B3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
