package bj;

import org.json.JSONObject;

/* JADX INFO: renamed from: bj.a */
/* JADX INFO: loaded from: classes2.dex */
public class C1338a {

    /* JADX INFO: renamed from: a */
    public String f5725a;

    /* JADX INFO: renamed from: b */
    public String f5726b;

    /* JADX INFO: renamed from: c */
    public String f5727c;

    public C1338a(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject.isNull("signupAndLogin") ? null : jSONObject.getJSONObject("signupAndLogin");
        if (jSONObject2 != null) {
            m7439e(jSONObject2.isNull("locale") ? null : jSONObject2.getString("locale"));
        }
        JSONObject jSONObject3 = jSONObject.isNull("generalExperience") ? null : jSONObject.getJSONObject("generalExperience");
        if (jSONObject3 != null) {
            m7438d(jSONObject3.isNull("locale") ? null : jSONObject3.getString("locale"));
        }
        JSONObject jSONObject4 = jSONObject.isNull("ugc") ? null : jSONObject.getJSONObject("ugc");
        if (jSONObject4 != null) {
            m7440f(jSONObject4.isNull("locale") ? null : jSONObject4.getString("locale"));
        }
    }

    /* JADX INFO: renamed from: a */
    public String m7435a() {
        return this.f5726b;
    }

    /* JADX INFO: renamed from: b */
    public String m7436b() {
        return this.f5725a;
    }

    /* JADX INFO: renamed from: c */
    public String m7437c() {
        return this.f5727c;
    }

    /* JADX INFO: renamed from: d */
    public final void m7438d(String str) {
        this.f5726b = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m7439e(String str) {
        this.f5725a = str;
    }

    /* JADX INFO: renamed from: f */
    public void m7440f(String str) {
        this.f5727c = str;
    }
}
