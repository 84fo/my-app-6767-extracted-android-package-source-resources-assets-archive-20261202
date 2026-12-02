package p524w7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import org.json.JSONObject;

/* JADX INFO: renamed from: w7.p */
/* JADX INFO: loaded from: classes.dex */
public final class C12477p {

    /* JADX INFO: renamed from: a */
    public final String f45780a;

    /* JADX INFO: renamed from: b */
    public final String f45781b;

    /* JADX INFO: renamed from: c */
    public final String f45782c;

    /* JADX INFO: renamed from: d */
    public final int f45783d;

    /* JADX INFO: renamed from: e */
    public final String f45784e;

    public C12477p(String str) {
        this.f45780a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f45781b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString(Payload.TYPE);
        this.f45782c = strOptString;
        this.f45783d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f45784e = jSONObject.optString("serializedDocid");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12477p) {
            return TextUtils.equals(this.f45780a, ((C12477p) obj).f45780a);
        }
        return false;
    }

    public int hashCode() {
        return this.f45780a.hashCode();
    }

    @NonNull
    public String toString() {
        return "UnfetchedProduct{productId='" + this.f45781b + "', productType='" + this.f45782c + "', statusCode=" + this.f45783d + "}";
    }
}
