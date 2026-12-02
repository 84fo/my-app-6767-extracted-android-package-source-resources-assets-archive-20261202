package p593yh;

import bh.C1250b1;
import org.json.JSONObject;

/* JADX INFO: renamed from: yh.g */
/* JADX INFO: loaded from: classes2.dex */
public class C13268g {

    /* JADX INFO: renamed from: a */
    public String f48553a;

    /* JADX INFO: renamed from: b */
    public String f48554b;

    /* JADX INFO: renamed from: c */
    public String f48555c;

    /* JADX INFO: renamed from: d */
    public JSONObject f48556d;

    /* JADX INFO: renamed from: e */
    public boolean f48557e = false;

    /* JADX INFO: renamed from: f */
    public boolean f48558f;

    public C13268g(String str) {
        this.f48553a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C13268g m50694a(String str, String str2) {
        C13268g c13268g = new C13268g(str);
        c13268g.m50700g(str2);
        return c13268g;
    }

    /* JADX INFO: renamed from: b */
    public static C13268g m50695b(String str) {
        C13268g c13268g = new C13268g(str);
        c13268g.f48557e = true;
        return c13268g;
    }

    /* JADX INFO: renamed from: c */
    public static String m50696c(long j10) {
        if (j10 == -1) {
            return C1250b1.m6722B0();
        }
        return C1250b1.m6788g() + "users/" + j10 + "/profile/";
    }

    /* JADX INFO: renamed from: d */
    public String m50697d() {
        return this.f48555c;
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m50698e() {
        return this.f48556d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m50699f() {
        return this.f48558f;
    }

    /* JADX INFO: renamed from: g */
    public void m50700g(String str) {
        this.f48555c = str;
    }

    /* JADX INFO: renamed from: h */
    public void m50701h(JSONObject jSONObject) {
        this.f48556d = jSONObject;
    }

    /* JADX INFO: renamed from: i */
    public void m50702i(String str) {
        this.f48554b = str;
    }

    /* JADX INFO: renamed from: j */
    public void m50703j(boolean z10) {
        this.f48558f = z10;
    }
}
