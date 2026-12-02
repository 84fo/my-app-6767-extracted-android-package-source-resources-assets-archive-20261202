package al;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: renamed from: al.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0201a {

    /* JADX INFO: renamed from: a */
    public String f613a;

    /* JADX INFO: renamed from: b */
    public String f614b;

    /* JADX INFO: renamed from: c */
    public JSONObject f615c;

    /* JADX INFO: renamed from: d */
    public String f616d;

    /* JADX INFO: renamed from: a */
    public abstract void mo660a(boolean z10, JSONObject jSONObject);

    /* JADX INFO: renamed from: b */
    public String m661b() {
        return this.f616d;
    }

    /* JADX INFO: renamed from: c */
    public abstract Context mo662c();

    /* JADX INFO: renamed from: d */
    public String m663d() {
        return this.f614b;
    }

    /* JADX INFO: renamed from: e */
    public String m664e() {
        return this.f613a;
    }

    /* JADX INFO: renamed from: f */
    public JSONObject m665f() {
        if (this.f615c == null) {
            this.f615c = new JSONObject();
        }
        return this.f615c;
    }

    /* JADX INFO: renamed from: g */
    public void m666g(String str) {
        this.f616d = str;
    }

    /* JADX INFO: renamed from: h */
    public void m667h(String str) {
        this.f614b = str;
    }

    /* JADX INFO: renamed from: i */
    public void m668i(String str) {
        this.f613a = str;
    }

    /* JADX INFO: renamed from: j */
    public void m669j(JSONObject jSONObject) {
        this.f615c = jSONObject;
    }
}
