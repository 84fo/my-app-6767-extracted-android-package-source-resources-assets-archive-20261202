package hm;

import android.util.Log;
import jm.EnumC6893a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: hm.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6218d {

    /* JADX INFO: renamed from: a */
    public static final String f23683a = "d";

    /* JADX INFO: renamed from: a */
    public static EnumC6893a m26906a(JSONObject jSONObject, String str) {
        try {
            return EnumC6893a.valueOf(jSONObject.getString(str));
        } catch (IllegalArgumentException | NullPointerException | JSONException e10) {
            Log.e(f23683a, "safeGetDurationNeededEnum: ", e10);
            return EnumC6893a.Completion;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m26907b(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e10) {
            Log.e(f23683a, "safeParseJSON: ", e10);
            return new JSONObject();
        }
    }
}
