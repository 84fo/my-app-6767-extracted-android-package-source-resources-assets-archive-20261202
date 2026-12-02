package p341ol;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ol.a */
/* JADX INFO: loaded from: classes2.dex */
public class C9735a {

    /* JADX INFO: renamed from: a */
    public final int f36546a;

    /* JADX INFO: renamed from: b */
    public final String f36547b;

    /* JADX INFO: renamed from: c */
    public final String f36548c;

    /* JADX INFO: renamed from: d */
    public final String f36549d;

    /* JADX INFO: renamed from: e */
    public final boolean f36550e;

    public C9735a(String str) {
        JSONObject jSONObject;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        this.f36549d = str;
        String strOptString2 = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        int iOptInt = -1;
        if (jSONObject != null) {
            this.f36550e = true;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("errors");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                strOptString2 = jSONObjectOptJSONObject.optString("message");
                strOptString = jSONObjectOptJSONObject.optString("userFacingMessage");
            }
            this.f36546a = iOptInt;
            this.f36547b = strOptString2;
            this.f36548c = strOptString;
        }
        this.f36550e = false;
        strOptString = null;
        this.f36546a = iOptInt;
        this.f36547b = strOptString2;
        this.f36548c = strOptString;
    }
}
