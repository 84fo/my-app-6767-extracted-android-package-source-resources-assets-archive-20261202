package p425rm;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: rm.a */
/* JADX INFO: loaded from: classes2.dex */
public class C10772a {

    /* JADX INFO: renamed from: a */
    public long f39837a;

    /* JADX INFO: renamed from: b */
    public final long f39838b;

    public C10772a(JSONObject jSONObject, long j10) {
        this.f39837a = -1L;
        this.f39838b = j10;
        if (jSONObject == null) {
            Log.e("BackgroundExperiment", "Background experiment constructed with null JSON payload.");
            return;
        }
        try {
            this.f39837a = jSONObject.getLong("background_delay");
        } catch (JSONException e10) {
            Log.e("BackgroundExperiment", "Failed to get background delay from JSON payload. Error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public long m42367a() {
        long j10 = this.f39837a;
        return j10 == -1 ? this.f39838b : j10;
    }
}
