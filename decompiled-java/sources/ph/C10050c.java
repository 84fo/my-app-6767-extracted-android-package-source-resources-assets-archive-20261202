package ph;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ph.c */
/* JADX INFO: loaded from: classes2.dex */
public class C10050c {

    /* JADX INFO: renamed from: a */
    public JSONObject f37800a;

    /* JADX INFO: renamed from: b */
    public String f37801b;

    /* JADX INFO: renamed from: c */
    public String f37802c;

    /* JADX INFO: renamed from: d */
    public String f37803d;

    /* JADX INFO: renamed from: e */
    public String f37804e;

    /* JADX INFO: renamed from: f */
    public String f37805f;

    /* JADX INFO: renamed from: g */
    public String f37806g;

    /* JADX INFO: renamed from: h */
    public String f37807h;

    /* JADX INFO: renamed from: i */
    public String f37808i;

    /* JADX INFO: renamed from: j */
    public String f37809j;

    /* JADX INFO: renamed from: k */
    public String f37810k;

    /* JADX INFO: renamed from: ph.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo29943a(String str);

        /* JADX INFO: renamed from: b */
        void mo29944b(String str);

        /* JADX INFO: renamed from: c */
        void mo29945c(String str);

        /* JADX INFO: renamed from: d */
        void mo29946d(String str);

        /* JADX INFO: renamed from: e */
        void mo29947e(String str);

        /* JADX INFO: renamed from: f */
        void mo29948f(String str);

        /* JADX INFO: renamed from: g */
        void mo29949g(String str);

        C10050c read();
    }

    public C10050c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.f37801b = str;
        this.f37802c = str2;
        this.f37803d = str3;
        this.f37804e = str4;
        m40128l(str5);
        this.f37805f = str6;
        this.f37806g = str7;
        this.f37807h = str8;
        this.f37808i = str9;
        this.f37809j = str10;
    }

    /* JADX INFO: renamed from: a */
    public String m40117a() {
        return this.f37803d;
    }

    /* JADX INFO: renamed from: b */
    public String m40118b() {
        return this.f37804e;
    }

    /* JADX INFO: renamed from: c */
    public String m40119c() {
        return this.f37802c;
    }

    /* JADX INFO: renamed from: d */
    public String m40120d() {
        return this.f37806g;
    }

    /* JADX INFO: renamed from: e */
    public String m40121e() {
        return this.f37808i;
    }

    /* JADX INFO: renamed from: f */
    public String m40122f() {
        return this.f37809j;
    }

    /* JADX INFO: renamed from: g */
    public String m40123g() {
        return this.f37807h;
    }

    /* JADX INFO: renamed from: h */
    public String m40124h() {
        return this.f37801b;
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m40125i() {
        return this.f37800a;
    }

    /* JADX INFO: renamed from: j */
    public String m40126j() {
        return this.f37800a.toString();
    }

    /* JADX INFO: renamed from: k */
    public String m40127k() {
        return this.f37805f;
    }

    /* JADX INFO: renamed from: l */
    public void m40128l(String str) {
        if (str != null && str.length() >= 2) {
            try {
                this.f37800a = new JSONObject(str);
            } catch (JSONException unused) {
                Log.w("rbx.config", "Settings parse error");
            }
        }
        if (this.f37800a == null) {
            this.f37800a = new JSONObject();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m40129m(String str) {
        this.f37803d = str;
    }

    /* JADX INFO: renamed from: n */
    public void m40130n(String str) {
        this.f37810k = str;
    }

    /* JADX INFO: renamed from: o */
    public void m40131o(String str) {
        this.f37808i = str;
    }

    /* JADX INFO: renamed from: p */
    public void m40132p(String str) {
        this.f37809j = str;
    }

    /* JADX INFO: renamed from: q */
    public void m40133q(String str) {
        this.f37807h = str;
    }

    /* JADX INFO: renamed from: r */
    public void m40134r(String str) {
        this.f37801b = str;
    }

    /* JADX INFO: renamed from: s */
    public void m40135s(String str) {
        this.f37805f = str;
    }
}
