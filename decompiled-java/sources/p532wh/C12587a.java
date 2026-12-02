package p532wh;

import android.content.Context;
import com.roblox.client.flags.C2962a;
import org.json.JSONObject;
import ph.C10050c;
import ph.C10051d;

/* JADX INFO: renamed from: wh.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12587a {

    /* JADX INFO: renamed from: a */
    public final String f46000a = "configure_dev_settings";

    /* JADX INFO: renamed from: b */
    public final String f46001b = "config_json";

    /* JADX INFO: renamed from: c */
    public C10051d f46002c;

    /* JADX INFO: renamed from: d */
    public JSONObject f46003d;

    /* JADX INFO: renamed from: e */
    public Context f46004e;

    public C12587a(Context context) {
        this.f46004e = context;
        C10051d c10051d = new C10051d(context);
        this.f46002c = c10051d;
        C10050c c10050cM40136a = c10051d.m40136a(context);
        this.f46003d = c10050cM40136a != null ? c10050cM40136a.m40125i() : new JSONObject();
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m48183b(Context context) {
        if (context != null) {
            return new C12587a(context).m48186a();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m48184c(JSONObject jSONObject, String str, C2962a c2962a) {
        String strM48185d = m48185d(str, c2962a);
        if (jSONObject.has(strM48185d)) {
            return strM48185d;
        }
        if (jSONObject.has(str)) {
            return str;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static String m48185d(String str, C2962a c2962a) {
        if (c2962a instanceof C2962a.d) {
            return "FFlag" + str;
        }
        if (c2962a instanceof C2962a.f) {
            return "FInt" + str;
        }
        if (!(c2962a instanceof C2962a.g)) {
            return str;
        }
        return "FString" + str;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m48186a() {
        return this.f46003d;
    }
}
