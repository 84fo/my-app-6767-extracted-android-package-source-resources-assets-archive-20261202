package p425rm;

import android.util.Log;
import bi.C1336h;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: rm.b */
/* JADX INFO: loaded from: classes2.dex */
public class C10773b {

    /* JADX INFO: renamed from: a */
    public final MessageBus f39839a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<Connection> f39840b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<String> f39841c;

    /* JADX INFO: renamed from: d */
    public final Hashtable<String, JSONObject> f39842d;

    /* JADX INFO: renamed from: rm.b$a */
    public class a implements Callback {
        public a() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            try {
                if (jSONObject.getString("status").equals("Initialized")) {
                    C10773b.this.m42371c();
                }
            } catch (JSONException e10) {
                Log.e("ExperimentProtocol", "Loading status of IXP User Layers is not returned from the MessageBus. File a bug to NFDN component. Error: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: rm.b$b */
    public class b implements Callback {
        public b() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            try {
                C10773b.this.f39842d.put(jSONObject.getString("layerName"), new JSONObject(jSONObject.getString("layerVariables")));
            } catch (JSONException e10) {
                Log.e("ExperimentProtocol", "Unable to get variables from layer. Error: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: rm.b$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final C10773b f39845a = new C10773b();
    }

    /* JADX INFO: renamed from: i */
    public static C10773b m42370i() {
        return c.f39845a;
    }

    /* JADX INFO: renamed from: c */
    public final void m42371c() {
        ArrayList<String> arrayList = this.f39841c;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            String str = arrayList.get(i10);
            i10++;
            String str2 = str;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("layerName", str2);
                this.f39839a.publish(C10775d.GET_USER_LAYER_VARIABLES_REQUEST, jSONObject);
            } catch (JSONException e10) {
                Log.e("ExperimentProtocol", "Failed to construct getUserLayerVariables JSON due to: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m42372d(String str) {
        return this.f39842d.get(str);
    }

    /* JADX INFO: renamed from: e */
    public final void m42373e() {
        this.f39840b.add(this.f39839a.subscribe(C10775d.GET_USER_LAYER_VARIABLES_RESPONSE, new b()));
    }

    /* JADX INFO: renamed from: f */
    public final void m42374f() {
        this.f39840b.add(this.f39839a.subscribe(C10775d.USER_LAYER_LOADING_STATUS_CHANGED, new a()));
    }

    /* JADX INFO: renamed from: g */
    public void m42375g() {
        ArrayList arrayList = new ArrayList();
        if (C1336h.m7066a().mo7200T0()) {
            arrayList.add("Backgrounding.General");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m42376h((String[]) arrayList.toArray(new String[0]));
    }

    /* JADX INFO: renamed from: h */
    public final void m42376h(String[] strArr) {
        this.f39841c.addAll(Arrays.asList(strArr));
        try {
            JSONArray jSONArray = new JSONArray(strArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userLayers", jSONArray);
            this.f39839a.publish(C10775d.REGISTER_USER_LAYER, jSONObject);
        } catch (JSONException e10) {
            Log.e("ExperimentProtocol", "Failed to construct registerUserLayers JSON due to: " + e10.getMessage());
        }
    }

    public C10773b() {
        this.f39839a = MessageBus.getInstance();
        this.f39840b = new ArrayList<>();
        this.f39841c = new ArrayList<>();
        this.f39842d = new Hashtable<>();
        m42373e();
        m42374f();
    }
}
