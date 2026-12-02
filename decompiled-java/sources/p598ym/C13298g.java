package p598ym;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import bi.C1336h;
import com.roblox.universalapp.linking.JNILinkingProtocol;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MakeRequestContract;
import com.roblox.universalapp.messagebus.MessageBus;
import com.roblox.universalapp.messagebus.NewCallback;
import com.roblox.universalapp.messagebus.RequestHandler;
import com.roblox.universalapp.messagebus.RequestHandlerContract;
import com.roblox.universalapp.messagebus.Response;
import com.roblox.universalapp.messagebus.SubscriptionContract;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ym.g */
/* JADX INFO: loaded from: classes2.dex */
public class C13298g {

    /* JADX INFO: renamed from: a */
    public final MessageBus f48652a;

    /* JADX INFO: renamed from: b */
    public Context f48653b;

    /* JADX INFO: renamed from: c */
    public boolean f48654c;

    /* JADX INFO: renamed from: d */
    public final ArrayList<Connection> f48655d;

    /* JADX INFO: renamed from: e */
    public Connection f48656e;

    /* JADX INFO: renamed from: f */
    public final AtomicReference<Intent> f48657f;

    /* JADX INFO: renamed from: g */
    public boolean f48658g;

    /* JADX INFO: renamed from: h */
    public final Object f48659h;

    /* JADX INFO: renamed from: i */
    public JSONObject f48660i;

    /* JADX INFO: renamed from: j */
    public Optional<i> f48661j;

    /* JADX INFO: renamed from: k */
    public Optional<h> f48662k;

    /* JADX INFO: renamed from: l */
    public C13300i f48663l;

    /* JADX INFO: renamed from: ym.g$a */
    public class a implements RequestHandler {
        public a() {
        }

        @Override // com.roblox.universalapp.messagebus.RequestHandler
        public Response run(JSONObject jSONObject) {
            return C13298g.this.m50790J(jSONObject);
        }
    }

    /* JADX INFO: renamed from: ym.g$b */
    public class b implements RequestHandler {
        public b() {
        }

        @Override // com.roblox.universalapp.messagebus.RequestHandler
        public Response run(JSONObject jSONObject) {
            return C13298g.this.m50791K(jSONObject);
        }
    }

    /* JADX INFO: renamed from: ym.g$c */
    public class c implements RequestHandler {
        public c() {
        }

        @Override // com.roblox.universalapp.messagebus.RequestHandler
        public Response run(JSONObject jSONObject) {
            return C13298g.this.m50809v(jSONObject);
        }
    }

    /* JADX INFO: renamed from: ym.g$d */
    public class d implements RequestHandler {
        public d() {
        }

        @Override // com.roblox.universalapp.messagebus.RequestHandler
        public Response run(JSONObject jSONObject) {
            return C13298g.this.m50808u(jSONObject);
        }
    }

    /* JADX INFO: renamed from: ym.g$e */
    public class e implements Callback {
        public e() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            C13298g.this.m50786E(jSONObject);
        }
    }

    /* JADX INFO: renamed from: ym.g$f */
    public class f implements Callback {
        public f() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            C13298g.this.m50807t(jSONObject);
        }
    }

    /* JADX INFO: renamed from: ym.g$g */
    public class g implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ k f48670a;

        public g(k kVar) {
            this.f48670a = kVar;
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            try {
                this.f48670a.mo6828a(jSONObject.getBoolean(JNILinkingProtocol.getIsRegisteredKey()));
            } catch (JSONException e10) {
                Log.e("LinkingProtocol", "Failed to check whether this URL is registered due to: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: ym.g$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        void mo26883a(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: ym.g$i */
    public interface i {
        /* JADX INFO: renamed from: a */
        void mo26884a(boolean z10);
    }

    /* JADX INFO: renamed from: ym.g$j */
    public static class j {

        /* JADX INFO: renamed from: a */
        public static final C13298g f48672a = new C13298g();
    }

    /* JADX INFO: renamed from: ym.g$k */
    public interface k {
        /* JADX INFO: renamed from: a */
        void mo6828a(boolean z10);
    }

    /* JADX INFO: renamed from: G */
    public static C13298g m50776G() {
        return j.f48672a;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m50777a(k kVar, JSONObject jSONObject) {
        try {
            kVar.mo6828a(jSONObject.getBoolean(JNILinkingProtocol.getIsRegisteredKey()));
            return true;
        } catch (JSONException e10) {
            Log.e("LinkingProtocol", "Failed to check whether this URL is registered due to: " + e10.getMessage());
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m50778b(k kVar, JSONObject jSONObject) {
        try {
            kVar.mo6828a(jSONObject.getBoolean(JNILinkingProtocol.getIsRegisteredKey()));
            return true;
        } catch (JSONException e10) {
            Log.e("LinkingProtocol", "Failed to check whether this URL is registered due to: " + e10.getMessage());
            return true;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m50782A(String str, String str2, boolean z10) {
        if (str == null || str2 == null) {
            return;
        }
        JNILinkingProtocol.nativeReportReceived(str, str2, z10);
    }

    /* JADX INFO: renamed from: B */
    public void m50783B(Context context) {
        this.f48653b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: C */
    public final void m50784C(JSONObject jSONObject) {
        synchronized (this.f48659h) {
            this.f48660i = jSONObject;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m50785D(Intent intent) {
        this.f48657f.set(intent);
    }

    /* JADX INFO: renamed from: E */
    public void m50786E(JSONObject jSONObject) {
        try {
            boolean z10 = jSONObject.getBoolean(JNILinkingProtocol.getEnableTrackingKey());
            if (this.f48661j.isPresent()) {
                this.f48661j.get().mo26884a(z10);
            } else {
                Log.e("LinkingProtocol", "Recevied attempt to toggle tracking with no implementation available.");
            }
        } catch (JSONException e10) {
            Log.e("LinkingProtocol", "Received exception while trying to check enableTracking value: " + e10.toString());
        }
    }

    /* JADX INFO: renamed from: F */
    public void m50787F(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JNILinkingProtocol.getUIDKey(), str);
            this.f48652a.publish(JNILinkingProtocol.getSetUIDId(), jSONObject);
        } catch (JSONException e10) {
            Log.e("LinkingProtocol", "Constructing JSON params for UID detection failed with error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: H */
    public void m50788H(Context context) {
        if (this.f48654c) {
            Log.w("LinkingProtocol", "Unbalanced calls to start and stop. Already started.");
            return;
        }
        this.f48654c = true;
        if (!this.f48658g) {
            if (C1336h.m7066a().mo7378s()) {
                this.f48652a.setRequestHandler(new RequestHandlerContract(JNILinkingProtocol.getProtocolName(), JNILinkingProtocol.getOpenURLId(), new RequestHandler() { // from class: ym.d
                    @Override // com.roblox.universalapp.messagebus.RequestHandler
                    public final Response run(JSONObject jSONObject) {
                        return this.f48649a.m50809v(jSONObject);
                    }
                }));
            } else {
                this.f48652a.setRequestHandler(JNILinkingProtocol.getProtocolName(), JNILinkingProtocol.getOpenURLId(), new c());
            }
        }
        if (C1336h.m7066a().mo7348n4()) {
            this.f48652a.setRequestHandler(JNILinkingProtocol.getProtocolName(), JNILinkingProtocol.getIsTrackingAvailableId(), new d());
            this.f48655d.add(this.f48652a.subscribe(MessageBus.getMessageId(JNILinkingProtocol.getProtocolName(), JNILinkingProtocol.getSetTrackingEnabledId()), new e()));
        }
        this.f48655d.add(this.f48652a.subscribe(MessageBus.getMessageId("Linking", "adConsentResolved"), new f()));
        this.f48658g = true;
    }

    /* JADX INFO: renamed from: I */
    public void m50789I() {
        if (!this.f48654c) {
            Log.w("LinkingProtocol", "Unbalanced calls to start and stop. Not started.");
            return;
        }
        int i10 = 0;
        this.f48654c = false;
        ArrayList<Connection> arrayList = this.f48655d;
        int size = arrayList.size();
        while (i10 < size) {
            Connection connection = arrayList.get(i10);
            i10++;
            connection.disconnect();
        }
        this.f48655d.clear();
    }

    /* JADX INFO: renamed from: J */
    public Response m50790J(JSONObject jSONObject) {
        Response response = new Response();
        JSONObject jSONObject2 = new JSONObject();
        Log.d("LinkingProtocol", "onSupportsSwitchToSettingsApp: " + jSONObject.toString());
        try {
            jSONObject2.put("support", true);
        } catch (JSONException e10) {
            Log.e("LinkingProtocol", "JSON exception while handling supports switch to settings app request: " + e10.toString());
        }
        response.params = jSONObject2;
        return response;
    }

    /* JADX INFO: renamed from: K */
    public Response m50791K(JSONObject jSONObject) {
        Intent intent;
        Log.d("LinkingProtocol", "switchToSettingsApp: " + jSONObject.toString());
        Response response = new Response();
        new JSONObject();
        try {
            if (C1336h.m7066a().mo7236Y1()) {
                intent = null;
                if (jSONObject.has("route")) {
                    String string = jSONObject.getString("route");
                    int iHashCode = string.hashCode();
                    if (iHashCode != -1367751899) {
                        if (iHashCode != -567451565) {
                            if (iHashCode == 1370921258 && string.equals("microphone")) {
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", this.f48653b.getPackageName(), null));
                                intent = intent2;
                            }
                        } else if (string.equals("contacts")) {
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", this.f48653b.getPackageName(), null));
                            intent = intent3;
                        }
                    } else if (string.equals("camera")) {
                        Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent4.setData(Uri.fromParts("package", this.f48653b.getPackageName(), null));
                        intent = intent4;
                    }
                }
                if (intent == null) {
                    intent = new Intent("android.settings.SETTINGS");
                }
            } else {
                intent = new Intent("android.settings.SETTINGS");
            }
            intent.setFlags(268435456);
            this.f48653b.startActivity(intent);
            return response;
        } catch (ActivityNotFoundException e10) {
            Log.e("LinkingProtocol", "Activity not found exception while handling switch to settings app request Activity Not Found: " + e10.toString());
            return response;
        } catch (Exception e11) {
            Log.e("LinkingProtocol", "Exception while handling switch to settings app request: " + e11.toString());
            return response;
        }
    }

    /* JADX INFO: renamed from: L */
    public void m50792L(JSONObject jSONObject, String str) {
        synchronized (this.f48659h) {
            if (jSONObject != null) {
                if (jSONObject == this.f48660i) {
                    try {
                        jSONObject.put("url", str);
                    } catch (JSONException e10) {
                        Log.e("LinkingProtocol", "Failed to update DLIC seed URL: " + e10.getMessage());
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    /* JADX INFO: renamed from: f */
    public void m50793f(String str, String str2) {
        JSONObject jSONObject;
        if (str == null || str2 == null) {
            return;
        }
        String strNativeCreateAtIngress = JNILinkingProtocol.nativeCreateAtIngress(str, str2);
        if (strNativeCreateAtIngress != null) {
            try {
                if (strNativeCreateAtIngress.isEmpty()) {
                    jSONObject = null;
                } else {
                    jSONObject = new JSONObject(strNativeCreateAtIngress);
                }
            } catch (JSONException e10) {
                Log.e("LinkingProtocol", "Failed to parse DLIC seed JSON: " + e10.getMessage());
                m50784C(null);
                return;
            }
        } else {
            jSONObject = null;
        }
        m50784C(jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX INFO: renamed from: g */
    public void m50794g(String str, String str2) {
        JSONObject jSONObject;
        if (str == null || str2 == null) {
            return;
        }
        JNILinkingProtocol.nativeReportReceived(str, str2);
        if (C1336h.m7066a().mo7335l5()) {
            if (C1336h.m7066a().mo7279e()) {
                m50793f(str, str2);
                return;
            }
            String strNativeCreateAtIngress = JNILinkingProtocol.nativeCreateAtIngress(str, str2);
            if (strNativeCreateAtIngress != null) {
                try {
                    if (strNativeCreateAtIngress.isEmpty()) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(strNativeCreateAtIngress);
                    }
                } catch (JSONException e10) {
                    Log.e("LinkingProtocol", "Failed to parse DLIC seed JSON: " + e10.getMessage());
                    m50784C(null);
                    return;
                }
            } else {
                jSONObject = null;
            }
            m50784C(jSONObject);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX INFO: renamed from: h */
    public void m50795h(String str, String str2, boolean z10) {
        JSONObject jSONObject;
        if (str == null || str2 == null) {
            return;
        }
        JNILinkingProtocol.nativeReportReceived(str, str2, z10);
        if (C1336h.m7066a().mo7335l5()) {
            if (C1336h.m7066a().mo7279e()) {
                m50793f(str, str2);
                return;
            }
            String strNativeCreateAtIngress = JNILinkingProtocol.nativeCreateAtIngress(str, str2);
            if (strNativeCreateAtIngress != null) {
                try {
                    if (strNativeCreateAtIngress.isEmpty()) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(strNativeCreateAtIngress);
                    }
                } catch (JSONException e10) {
                    Log.e("LinkingProtocol", "Failed to parse DLIC seed JSON: " + e10.getMessage());
                    m50784C(null);
                    return;
                }
            } else {
                jSONObject = null;
            }
            m50784C(jSONObject);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m50796i(JSONObject jSONObject) {
        synchronized (this.f48659h) {
            try {
                JSONObject jSONObject2 = this.f48660i;
                if (jSONObject2 != null) {
                    jSONObject.put("dlicSeed", jSONObject2);
                    this.f48660i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX INFO: renamed from: j */
    public JSONObject m50797j(String str, String str2, boolean z10) {
        JSONObject jSONObject;
        if (str != null && str2 != null) {
            m50813z(str, str2);
            String strNativeCreateAtIngressWithOrigin = JNILinkingProtocol.nativeCreateAtIngressWithOrigin(str, str2, z10);
            if (strNativeCreateAtIngressWithOrigin != null) {
                try {
                    if (strNativeCreateAtIngressWithOrigin.isEmpty()) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(strNativeCreateAtIngressWithOrigin);
                    }
                } catch (JSONException e10) {
                    Log.e("LinkingProtocol", "Failed to parse DLIC seed JSON: " + e10.getMessage());
                    m50784C(null);
                }
            } else {
                jSONObject = null;
            }
            m50784C(jSONObject);
            return jSONObject;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public String m50798k(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return JNILinkingProtocol.nativeCreateInternalDlic(str, str2);
    }

    /* JADX INFO: renamed from: l */
    public void m50799l(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (C1336h.m7066a().mo7276d4() && m50804q(JNILinkingProtocol.nativeDlicGetUrl(str))) {
            JNILinkingProtocol.nativeDlicSetTerminated(str, "success", "explicit_report", "external_browser_handoff");
        } else {
            JNILinkingProtocol.nativeDetectDlic(str);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m50800m(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JNILinkingProtocol.getUrlKey(), str);
            m50796i(jSONObject);
            if (C1336h.m7066a().mo7276d4() && m50804q(str)) {
                return;
            }
            this.f48652a.publish(JNILinkingProtocol.getDetectURLId(), jSONObject);
        } catch (JSONException e10) {
            Log.e("LinkingProtocol", "Constructing JSON params for URL detection failed with error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: n */
    public void m50801n(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JNILinkingProtocol.getUrlKey(), str);
            if (str2 != null) {
                jSONObject.put(JNILinkingProtocol.getAttributionUrlKey(), str2);
            }
            if (str3 != null && !str3.isEmpty()) {
                jSONObject.put("attributionAdName", str3);
            }
            m50796i(jSONObject);
            this.f48652a.publish(JNILinkingProtocol.getDetectURLId(), jSONObject);
        } catch (JSONException e10) {
            Log.e("LinkingProtocol", "Constructing JSON params for URL detection failed with error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: o */
    public void m50802o(String str, String str2, String str3) {
        if (str == null || str.isEmpty() || str2 == null || str3 == null) {
            return;
        }
        JNILinkingProtocol.nativeDlicSetTerminated(str, str2, "explicit_report", str3);
    }

    /* JADX INFO: renamed from: p */
    public void m50803p(String str, k kVar) {
        if (C1336h.m7066a().mo7276d4() && m50805r(JNILinkingProtocol.nativeDlicGetUrl(str), false)) {
            kVar.mo6828a(true);
        } else {
            kVar.mo6828a(JNILinkingProtocol.nativeEngineShouldHandleDlic(str));
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m50804q(String str) {
        return m50805r(str, true);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m50805r(String str, boolean z10) {
        String queryParameter;
        if (str == null || !str.regionMatches(true, 0, "roblox://open-external?", 0, 23) || (queryParameter = Uri.parse(str).getQueryParameter("url")) == null || !C13292a.m50767d(queryParameter)) {
            return false;
        }
        if (!z10) {
            return true;
        }
        new C13292a("LinkingProtocol").m50772g(this.f48653b, queryParameter);
        return true;
    }

    /* JADX INFO: renamed from: s */
    public void m50806s(String str, final k kVar) {
        if (C1336h.m7066a().mo7276d4() && m50805r(str, false)) {
            kVar.mo6828a(true);
            return;
        }
        if (C1336h.m7066a().mo7102F()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(JNILinkingProtocol.getUrlKey(), str);
                this.f48652a.makeRequest(new MakeRequestContract(JNILinkingProtocol.getProtocolName(), JNILinkingProtocol.getIsURLRegisteredId(), jSONObject, new NewCallback() { // from class: ym.e
                    @Override // com.roblox.universalapp.messagebus.NewCallback
                    public final boolean run(JSONObject jSONObject2) {
                        return C13298g.m50777a(kVar, jSONObject2);
                    }
                }));
                return;
            } catch (JSONException e10) {
                Log.e("LinkingProtocol", "Failed to construct IsURLRegisteredRequest JSON due to: " + e10.getMessage());
                return;
            }
        }
        if (C1336h.m7066a().mo7378s()) {
            this.f48656e = this.f48652a.subscribe(new SubscriptionContract(JNILinkingProtocol.getIsURLRegisteredResponseId(), new NewCallback() { // from class: ym.f
                @Override // com.roblox.universalapp.messagebus.NewCallback
                public final boolean run(JSONObject jSONObject2) {
                    return C13298g.m50778b(kVar, jSONObject2);
                }
            }));
        } else {
            this.f48656e = this.f48652a.subscribe(JNILinkingProtocol.getIsURLRegisteredResponseId(), new g(kVar), true);
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(JNILinkingProtocol.getUrlKey(), str);
            this.f48652a.publish(JNILinkingProtocol.getIsURLRegisteredRequestId(), jSONObject2);
        } catch (JSONException e11) {
            Log.e("LinkingProtocol", "Failed to construct IsURLRegisteredRequest JSON due to: " + e11.getMessage());
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m50807t(JSONObject jSONObject) {
        if (this.f48662k.isPresent()) {
            this.f48662k.get().mo26883a(jSONObject);
        } else {
            Log.e("LinkingProtocol", "Received adConsentResolved with no implementation available.");
        }
    }

    /* JADX INFO: renamed from: u */
    public Response m50808u(JSONObject jSONObject) {
        Response response = new Response();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(JNILinkingProtocol.getTrackingAvailableKey(), this.f48663l.m50815a());
        } catch (JSONException e10) {
            Log.e("LinkingProtocol", "Failed to write failure JSON", e10);
        }
        response.params = jSONObject2;
        return response;
    }

    /* JADX INFO: renamed from: v */
    public final Response m50809v(JSONObject jSONObject) {
        Response response = new Response();
        JSONObject jSONObject2 = new JSONObject();
        try {
            String string = jSONObject.getString(JNILinkingProtocol.getUrlKey());
            Log.i("LinkingProtocol", "Opening URL: " + string);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
            intent.addFlags(268435456);
            this.f48653b.startActivity(intent);
            jSONObject2.put(JNILinkingProtocol.getSuccessKey(), true);
        } catch (ActivityNotFoundException e10) {
            Log.e("LinkingProtocol", "Activity not found: " + e10.getMessage());
            try {
                jSONObject2.put(JNILinkingProtocol.getSuccessKey(), false);
            } catch (JSONException unused) {
                Log.e("LinkingProtocol", "Failed to write failure JSON with error: " + e10.getMessage());
            }
        } catch (JSONException e11) {
            Log.e("LinkingProtocol", "Retrieving URL from JSON params for Open URL Request failed with error: " + e11.getMessage());
            try {
                jSONObject2.put(JNILinkingProtocol.getSuccessKey(), false);
            } catch (JSONException unused2) {
                Log.e("LinkingProtocol", "Failed to write failure JSON with error: " + e11.getMessage());
            }
        }
        response.params = jSONObject2;
        return response;
    }

    /* JADX INFO: renamed from: w */
    public void m50810w() {
        Intent andSet = this.f48657f.getAndSet(null);
        if (andSet != null) {
            m50800m(andSet.getDataString());
        }
    }

    /* JADX INFO: renamed from: x */
    public void m50811x(h hVar) {
        this.f48662k = Optional.of(hVar);
    }

    /* JADX INFO: renamed from: y */
    public void m50812y(i iVar) {
        this.f48661j = Optional.of(iVar);
    }

    /* JADX INFO: renamed from: z */
    public void m50813z(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        JNILinkingProtocol.nativeReportReceived(str, str2);
    }

    public C13298g() {
        MessageBus messageBus = MessageBus.getInstance();
        this.f48652a = messageBus;
        this.f48654c = false;
        this.f48655d = new ArrayList<>();
        this.f48656e = null;
        this.f48657f = new AtomicReference<>(null);
        this.f48658g = false;
        this.f48659h = new Object();
        this.f48660i = null;
        if (C1336h.m7066a().mo7378s()) {
            messageBus.setRequestHandler(new RequestHandlerContract("Linking", "supportsSwitchToSettingsApp", new RequestHandler() { // from class: ym.b
                @Override // com.roblox.universalapp.messagebus.RequestHandler
                public final Response run(JSONObject jSONObject) {
                    return this.f48647a.m50790J(jSONObject);
                }
            }));
            messageBus.setRequestHandler(new RequestHandlerContract("Linking", "switchToSettingsApp", new RequestHandler() { // from class: ym.c
                @Override // com.roblox.universalapp.messagebus.RequestHandler
                public final Response run(JSONObject jSONObject) {
                    return this.f48648a.m50791K(jSONObject);
                }
            }));
        } else {
            messageBus.setRequestHandler("Linking", "supportsSwitchToSettingsApp", new a());
            messageBus.setRequestHandler("Linking", "switchToSettingsApp", new b());
        }
        this.f48663l = new C13300i();
        this.f48661j = Optional.empty();
        this.f48662k = Optional.empty();
    }
}
