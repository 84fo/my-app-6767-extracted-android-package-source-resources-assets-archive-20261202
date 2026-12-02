package p080dn;

import android.util.Log;
import com.roblox.universalapp.messagebus.MessageBus;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: dn.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3876a {

    /* JADX INFO: renamed from: b */
    public static final String f16283b = MessageBus.getMessageId("Screen", "safeAreaInsets");

    /* JADX INFO: renamed from: a */
    public final MessageBus f16284a = MessageBus.getInstance();

    /* JADX INFO: renamed from: dn.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C3876a f16285a = new C3876a();
    }

    /* JADX INFO: renamed from: b */
    public static C3876a m19818b() {
        return a.f16285a;
    }

    /* JADX INFO: renamed from: a */
    public void m19819a(float f10, float f11, float f12, float f13) {
        Log.d("ScreenProtocol", String.format("Sending safe area insets: left: %f, top: %f, right: %f, bottom: %f", Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13)));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("left", f10);
            jSONObject.put("top", f11);
            jSONObject.put("right", f12);
            jSONObject.put("bottom", f13);
            this.f16284a.publish(f16283b, jSONObject);
        } catch (JSONException e10) {
            Log.e("ScreenProtocol", "Sending safe area insets failed with error: " + e10.getMessage());
        }
    }
}
