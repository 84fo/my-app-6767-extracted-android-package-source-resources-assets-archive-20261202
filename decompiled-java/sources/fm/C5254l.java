package fm;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;
import p016an.C0213a;

/* JADX INFO: renamed from: fm.l */
/* JADX INFO: loaded from: classes2.dex */
public class C5254l {
    /* JADX INFO: renamed from: a */
    public static JSONObject m24319a(String str, EnumC5255m enumC5255m) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C0213a.m712r(), str);
            jSONObject.put(C0213a.m710p(), enumC5255m);
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("DeviceIntegrityUtil", "JSON exception on retrieving integrity token: " + e10);
            return jSONObject;
        }
    }
}
