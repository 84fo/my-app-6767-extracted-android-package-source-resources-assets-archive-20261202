package mk;

import org.json.JSONObject;

/* JADX INFO: renamed from: mk.b */
/* JADX INFO: loaded from: classes2.dex */
public class C8107b {

    /* JADX INFO: renamed from: a */
    public String f30307a;

    public C8107b(JSONObject jSONObject) {
        this.f30307a = jSONObject.isNull("themeType") ? null : jSONObject.getString("themeType");
    }

    /* JADX INFO: renamed from: a */
    public String m32947a() {
        return this.f30307a;
    }
}
