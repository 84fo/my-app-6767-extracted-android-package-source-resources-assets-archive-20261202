package p524w7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.AbstractC2505s0;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: w7.k */
/* JADX INFO: loaded from: classes.dex */
public class C12462k {

    /* JADX INFO: renamed from: a */
    public final String f45756a;

    /* JADX INFO: renamed from: b */
    public final String f45757b;

    /* JADX INFO: renamed from: c */
    public final JSONObject f45758c;

    public C12462k(@NonNull String str, @NonNull String str2) {
        this.f45756a = str;
        this.f45757b = str2;
        this.f45758c = new JSONObject(str);
        AbstractC2505s0.m12086j();
    }

    /* JADX INFO: renamed from: a */
    public C12424a m48016a() {
        JSONObject jSONObject = this.f45758c;
        String strOptString = jSONObject.optString("obfuscatedAccountId");
        String strOptString2 = jSONObject.optString("obfuscatedProfileId");
        if (strOptString == null && strOptString2 == null) {
            return null;
        }
        return new C12424a(strOptString, strOptString2);
    }

    /* JADX INFO: renamed from: b */
    public String m48017b() {
        String strOptString = this.f45758c.optString("orderId");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        return strOptString;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public String m48018c() {
        return this.f45756a;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public String m48019d() {
        return this.f45758c.optString("packageName");
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public List<String> m48020e() {
        return m48025j();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12462k)) {
            return false;
        }
        C12462k c12462k = (C12462k) obj;
        return TextUtils.equals(this.f45756a, c12462k.m48018c()) && TextUtils.equals(this.f45757b, c12462k.m48023h());
    }

    /* JADX INFO: renamed from: f */
    public int m48021f() {
        return this.f45758c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public String m48022g() {
        JSONObject jSONObject = this.f45758c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public String m48023h() {
        return this.f45757b;
    }

    public int hashCode() {
        return this.f45756a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m48024i() {
        return this.f45758c.optBoolean("acknowledged", true);
    }

    /* JADX INFO: renamed from: j */
    public final ArrayList m48025j() {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f45758c;
        if (jSONObject.has("productIds")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i10));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayList.add(jSONObject.optString("productId"));
        }
        return arrayList;
    }

    @NonNull
    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f45756a));
    }
}
