package p015ak;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ak.b */
/* JADX INFO: loaded from: classes2.dex */
public class C0198b {

    /* JADX INFO: renamed from: a */
    public final boolean f610a;

    /* JADX INFO: renamed from: b */
    public Map<String, Long> f611b;

    /* JADX INFO: renamed from: ak.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C0198b f612a = new C0198b();
    }

    /* JADX INFO: renamed from: a */
    public static C0198b m658a() {
        return a.f612a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized JSONObject m659b() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        for (String str : this.f611b.keySet()) {
            try {
                jSONObject.put(str, this.f611b.get(str));
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public C0198b() {
        this.f610a = false;
        this.f611b = new HashMap();
    }
}
