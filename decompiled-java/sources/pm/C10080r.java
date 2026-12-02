package pm;

import android.app.Activity;
import android.util.Log;
import bi.C1336h;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p340ok.C9715k;

/* JADX INFO: renamed from: pm.r */
/* JADX INFO: loaded from: classes2.dex */
public class C10080r {

    /* JADX INFO: renamed from: a */
    public final MessageBus f37846a;

    /* JADX INFO: renamed from: b */
    public final Connection f37847b;

    /* JADX INFO: renamed from: c */
    public final Connection f37848c;

    /* JADX INFO: renamed from: d */
    public final Connection f37849d;

    /* JADX INFO: renamed from: e */
    public final Connection f37850e;

    /* JADX INFO: renamed from: f */
    public WeakReference<Activity> f37851f;

    /* JADX INFO: renamed from: g */
    public final C10082t f37852g;

    /* JADX INFO: renamed from: pm.r$a */
    public class a implements C10082t.d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MessageBus f37853a;

        public a(MessageBus messageBus) {
            this.f37853a = messageBus;
        }

        @Override // pm.C10082t.d
        /* JADX INFO: renamed from: a */
        public void mo40210a(String str, String str2) {
            this.f37853a.publish("Credentials.registerCredentialsResponse", C10080r.this.m40208w(str));
        }

        @Override // pm.C10082t.d
        /* JADX INFO: renamed from: b */
        public void mo40211b(int i10, String str) {
            this.f37853a.publish("Credentials.registerCredentialsResponse", C10080r.this.m40193h(i10, str));
        }
    }

    /* JADX INFO: renamed from: pm.r$b */
    public class b implements C10082t.d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MessageBus f37855a;

        public b(MessageBus messageBus) {
            this.f37855a = messageBus;
        }

        @Override // pm.C10082t.d
        /* JADX INFO: renamed from: a */
        public void mo40210a(String str, String str2) {
            this.f37855a.publish("Credentials.getCredentialsResponse", C10080r.this.m40192g(str, str2));
        }

        @Override // pm.C10082t.d
        /* JADX INFO: renamed from: b */
        public void mo40211b(int i10, String str) {
            this.f37855a.publish("Credentials.getCredentialsResponse", C10080r.this.m40193h(i10, str));
        }
    }

    /* JADX INFO: renamed from: pm.r$c */
    public class c implements C10082t.d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MessageBus f37857a;

        public c(MessageBus messageBus) {
            this.f37857a = messageBus;
        }

        @Override // pm.C10082t.d
        /* JADX INFO: renamed from: a */
        public void mo40210a(String str, String str2) {
            this.f37857a.publish("Credentials.deleteKeystoreCredentialsResponse", C10080r.this.m40191f(str));
        }

        @Override // pm.C10082t.d
        /* JADX INFO: renamed from: b */
        public void mo40211b(int i10, String str) {
            this.f37857a.publish("Credentials.deleteKeystoreCredentialsResponse", C10080r.this.m40193h(i10, str));
        }
    }

    /* JADX INFO: renamed from: pm.r$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public static final C10080r f37859a = new C10080r(MessageBus.getInstance());
    }

    /* JADX INFO: renamed from: y */
    public static C10080r m40190y() {
        return d.f37859a;
    }

    /* JADX INFO: renamed from: f */
    public JSONObject m40191f(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorCode", BuildConfig.FLAVOR);
            jSONObject.put("errorMsg", BuildConfig.FLAVOR);
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("CredentialsProtocol", "JSON exception on registering credentials: ", e10);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m40192g(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                JSONObject jSONObject3 = new JSONObject();
                if (jSONObject2.has("id")) {
                    jSONObject3.put("id", jSONObject2.getString("id"));
                }
                if (jSONObject2.has("rawId")) {
                    jSONObject3.put("rawId", jSONObject2.getString("rawId"));
                }
                if (jSONObject2.has(Payload.TYPE)) {
                    jSONObject3.put(Payload.TYPE, jSONObject2.getString(Payload.TYPE));
                }
                if (jSONObject2.has(Payload.RESPONSE)) {
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONObject2.getJSONObject(Payload.RESPONSE);
                    if (jSONObject5.has("authenticatorData")) {
                        jSONObject4.put("authenticatorData", jSONObject5.getString("authenticatorData"));
                    }
                    if (jSONObject5.has("clientDataJSON")) {
                        jSONObject4.put("clientDataJSON", jSONObject5.getString("clientDataJSON"));
                    }
                    if (jSONObject5.has("signature")) {
                        jSONObject4.put("signature", jSONObject5.getString("signature"));
                    }
                    if (jSONObject5.has("userHandle")) {
                        jSONObject4.put("userHandle", jSONObject5.getString("userHandle"));
                    }
                    jSONObject3.put(Payload.RESPONSE, jSONObject4);
                }
                if (str2 != null && str2.equalsIgnoreCase("all")) {
                    JSONObject jSONObject6 = new JSONObject();
                    if (jSONObject2.has("username")) {
                        jSONObject6.put("username", jSONObject2.getString("username"));
                    }
                    if (jSONObject2.has("password")) {
                        jSONObject6.put("password", jSONObject2.getString("password"));
                    }
                    if (jSONObject6.length() > 0) {
                        jSONObject.put("credentialType", "password");
                        jSONObject.put(Payload.RESPONSE, jSONObject6);
                        return jSONObject;
                    }
                    if (jSONObject3.length() > 0) {
                        jSONObject.put("credentialType", "FIDO2");
                        jSONObject.put(Payload.RESPONSE, jSONObject3);
                        return jSONObject;
                    }
                } else {
                    if (str2 == null || !str2.equalsIgnoreCase("keystore")) {
                        return jSONObject3;
                    }
                    JSONObject jSONObject7 = new JSONObject();
                    JSONObject jSONObject8 = jSONObject2.getJSONObject("parameters");
                    if (jSONObject8.has("username")) {
                        jSONObject7.put("username", jSONObject8.getString("username"));
                    }
                    if (jSONObject8.has("password")) {
                        jSONObject7.put("password", jSONObject8.getString("password"));
                    }
                    if (jSONObject8.has("userId")) {
                        jSONObject7.put("userId", jSONObject8.getString("userId"));
                    }
                    if (jSONObject8.has("experimentGroup")) {
                        jSONObject7.put("experimentGroup", jSONObject8.getString("experimentGroup"));
                    }
                    if (jSONObject7.length() > 0) {
                        jSONObject7.put("errorCode", BuildConfig.FLAVOR);
                        jSONObject7.put("errorMsg", BuildConfig.FLAVOR);
                        Object objPut = new JSONArray().put(jSONObject7);
                        jSONObject.put("credentialType", "keystore");
                        jSONObject.put(Payload.RESPONSE, objPut);
                        return jSONObject;
                    }
                }
            } catch (JSONException e10) {
                Log.e("CredentialsProtocol", "JSON exception on getting credentials: ", e10);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: h */
    public final JSONObject m40193h(int i10, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorCode", i10);
            if (str != null) {
                jSONObject.put("errorMsg", str);
            }
            return jSONObject;
        } catch (JSONException unused) {
            Log.e("CredentialsProtocol", "JSON exception when creating error response!");
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: i */
    public final JSONObject m40194i(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isAvailable", z10);
            jSONObject.put("supportsDeviceBoundOnly", z11);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("isAvailable", z10);
            jSONObject2.put("supportsDeviceBoundOnly", z11);
            if (C1336h.m7066a().mo7103F0()) {
                jSONObject2.put("supportsSilentPasskeyUpgrade", z13);
            }
            if (C1336h.m7066a().mo7319j3()) {
                jSONObject2.put("supportsPasskeyCreationOnDevice", z14);
            }
            jSONObject.put("FIDO2", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("isAvailable", z12);
            jSONObject.put("password", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("isAvailable", true);
            jSONObject.put("keystore", jSONObject4);
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("CredentialsProtocol", "JSON exception on checking credentials availability: " + e10);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m40195j(WeakReference<Activity> weakReference, C10082t c10082t) {
        if (weakReference != null && weakReference.get() != null) {
            return c10082t.m40223k(weakReference.get());
        }
        Log.e("CredentialsProtocol", "Activity is not available!");
        return false;
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void m40199n(JSONObject jSONObject) {
        if (m40195j(this.f37851f, this.f37852g)) {
            m40201p(jSONObject, this.f37851f, this.f37852g, this.f37846a);
        } else {
            this.f37846a.publish("Credentials.deleteKeystoreCredentialsResponse", m40193h(5, null));
        }
    }

    /* JADX INFO: renamed from: p */
    public void m40201p(JSONObject jSONObject, WeakReference<Activity> weakReference, C10082t c10082t, MessageBus messageBus) {
        c10082t.m40216d(weakReference.get(), jSONObject, new c(messageBus));
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void m40198m(JSONObject jSONObject) {
        Log.v("CredentialsProtocol", "getCredentials request: " + jSONObject.toString());
        if (m40195j(this.f37851f, this.f37852g)) {
            m40203r(jSONObject, this.f37851f, this.f37852g, this.f37846a);
        } else {
            Log.e("CredentialsProtocol", "CredentialManager not available while getting credentials.");
            this.f37846a.publish("Credentials.getCredentialsResponse", m40193h(5, null));
        }
    }

    /* JADX INFO: renamed from: r */
    public void m40203r(JSONObject jSONObject, WeakReference<Activity> weakReference, C10082t c10082t, MessageBus messageBus) {
        c10082t.m40218f(weakReference.get(), jSONObject, new b(messageBus));
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void m40196k(JSONObject jSONObject) {
        Log.v("CredentialsProtocol", "isAvailable request: " + jSONObject.toString());
        m40205t(jSONObject, this.f37851f, this.f37852g, this.f37846a);
    }

    /* JADX INFO: renamed from: t */
    public void m40205t(JSONObject jSONObject, WeakReference<Activity> weakReference, C10082t c10082t, MessageBus messageBus) {
        if (!m40195j(weakReference, c10082t)) {
            messageBus.publish("Credentials.isAvailableResponse", m40194i(false, false, false, false, false));
            return;
        }
        boolean zM40226n = c10082t.m40226n();
        boolean zM40225m = c10082t.m40225m();
        boolean z10 = false;
        if (C1336h.m7066a().mo7319j3() && zM40226n && c10082t.m40224l(weakReference.get())) {
            z10 = true;
        }
        messageBus.publish("Credentials.isAvailableResponse", m40194i(zM40226n, zM40226n, zM40225m, zM40226n, z10));
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void m40197l(JSONObject jSONObject) {
        Log.v("CredentialsProtocol", "registerCredentials request: " + jSONObject.toString());
        if (m40195j(this.f37851f, this.f37852g)) {
            m40207v(jSONObject, this.f37851f, this.f37852g, this.f37846a);
        } else {
            Log.e("CredentialsProtocol", "CredentialManager not available while registering credentials.");
            this.f37846a.publish("Credentials.registerCredentialsResponse", m40193h(5, null));
        }
    }

    /* JADX INFO: renamed from: v */
    public void m40207v(JSONObject jSONObject, WeakReference<Activity> weakReference, C10082t c10082t, MessageBus messageBus) {
        Activity activity = weakReference.get();
        try {
            if (jSONObject.has("credentialType")) {
                String string = jSONObject.getString("credentialType");
                if (!string.isEmpty()) {
                    if (string.equalsIgnoreCase("FIDO2") && !c10082t.m40226n()) {
                        messageBus.publish("Credentials.registerCredentialsResponse", m40193h(5, null));
                        return;
                    }
                    if (!C1336h.m7066a().mo7105F2() || !string.equalsIgnoreCase("password") || !C9715k.m38932a(activity)) {
                        c10082t.m40214b(activity, jSONObject, string, new a(messageBus));
                        return;
                    } else {
                        Log.i("CredentialsProtocol", "Password credentials are not supported on TV.");
                        messageBus.publish("Credentials.registerCredentialsResponse", m40193h(5, null));
                        return;
                    }
                }
            }
            messageBus.publish("Credentials.registerCredentialsResponse", m40193h(3, "Credential type not specified!"));
        } catch (JSONException unused) {
            messageBus.publish("Credentials.registerCredentialsResponse", m40193h(4, null));
        }
    }

    /* JADX INFO: renamed from: w */
    public JSONObject m40208w(String str) {
        JSONObject jSONObject = new JSONObject();
        Log.v("CredentialsProtocol", "register credential result: " + str);
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                if (jSONObject2.has("id")) {
                    jSONObject.put("id", jSONObject2.getString("id"));
                }
                if (jSONObject2.has("rawId")) {
                    jSONObject.put("rawId", jSONObject2.getString("rawId"));
                }
                if (jSONObject2.has(Payload.TYPE)) {
                    jSONObject.put(Payload.TYPE, jSONObject2.getString(Payload.TYPE));
                }
                if (jSONObject2.has(Payload.RESPONSE)) {
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(Payload.RESPONSE);
                    if (jSONObject4.has("clientDataJSON")) {
                        jSONObject3.put("clientDataJSON", jSONObject4.getString("clientDataJSON"));
                    }
                    if (jSONObject4.has("attestationObject")) {
                        jSONObject3.put("attestationObject", jSONObject4.getString("attestationObject"));
                    }
                    jSONObject.put(Payload.RESPONSE, jSONObject3);
                }
                if (jSONObject2.has("authenticatorAttachment")) {
                    jSONObject.put("authenticatorAttachment", jSONObject2.getString("authenticatorAttachment"));
                    return jSONObject;
                }
            } catch (JSONException e10) {
                Log.e("CredentialsProtocol", "JSON exception on registering credentials: ", e10);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: x */
    public void m40209x(Activity activity) {
        this.f37851f = new WeakReference<>(activity);
    }

    public C10080r(MessageBus messageBus) {
        this.f37846a = messageBus;
        this.f37852g = new C10082t();
        this.f37847b = messageBus.subscribe("Credentials.isAvailableRequest", new Callback() { // from class: pm.n
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f37842a.m40196k(jSONObject);
            }
        });
        this.f37848c = messageBus.subscribe("Credentials.registerCredentialsRequest", new Callback() { // from class: pm.o
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f37843a.m40197l(jSONObject);
            }
        });
        this.f37849d = messageBus.subscribe("Credentials.getCredentialsRequest", new Callback() { // from class: pm.p
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f37844a.m40198m(jSONObject);
            }
        });
        this.f37850e = messageBus.subscribe("Credentials.deleteKeystoreCredentialsRequest", new Callback() { // from class: pm.q
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f37845a.m40199n(jSONObject);
            }
        });
    }
}
