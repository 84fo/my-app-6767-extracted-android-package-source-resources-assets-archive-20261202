package bn;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p235k2.C6947b;
import p235k2.C6959n;
import p261l2.C7418b;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: bn.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1357k {

    /* JADX INFO: renamed from: a */
    public WeakReference<Activity> f5773a;

    /* JADX INFO: renamed from: b */
    public MessageBus f5774b = MessageBus.getInstance();

    /* JADX INFO: renamed from: c */
    public boolean f5775c = false;

    /* JADX INFO: renamed from: d */
    public final Map<Integer, String[]> f5776d = new HashMap();

    /* JADX INFO: renamed from: e */
    public int f5777e = 0;

    /* JADX INFO: renamed from: f */
    public ArrayList<Connection> f5778f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public Map<String, b> f5779g = new HashMap();

    /* JADX INFO: renamed from: bn.k$a */
    public interface a {
        /* JADX INFO: renamed from: e */
        boolean mo7525e(Context context);
    }

    /* JADX INFO: renamed from: bn.k$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7526a(Context context, boolean z10, boolean z11);

        /* JADX INFO: renamed from: b */
        boolean mo7527b(Context context);

        /* JADX INFO: renamed from: c */
        boolean mo7528c(Context context, boolean z10);

        /* JADX INFO: renamed from: d */
        boolean mo7529d(Context context);
    }

    public AbstractC1357k() {
        this.f5778f.add(this.f5774b.subscribeProtocolMethodRequest("PermissionsProtocol", "PermissionsRequest", new Callback() { // from class: bn.a
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f5762a.m7487C(jSONObject);
            }
        }));
        this.f5778f.add(this.f5774b.subscribeProtocolMethodRequest("PermissionsProtocol", "HasPermissions", new Callback() { // from class: bn.b
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f5763a.m7523y(jSONObject);
            }
        }));
        this.f5778f.add(this.f5774b.subscribeProtocolMethodRequest("PermissionsProtocol", "SupportsPermissions", new Callback() { // from class: bn.c
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f5764a.m7494J(jSONObject);
            }
        }));
        this.f5778f.add(this.f5774b.subscribeProtocolMethodRequest("PermissionsProtocol", "ShouldShowPermissionUpsell", new Callback() { // from class: bn.d
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f5765a.m7491G(jSONObject);
            }
        }));
        this.f5778f.add(this.f5774b.subscribeProtocolMethodRequest("PermissionsProtocol", "ShouldShowRequestPermissionRationale", new Callback() { // from class: bn.e
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f5766a.m7493I(jSONObject);
            }
        }));
        if (C1336h.m7066a().mo7158N()) {
            this.f5778f.add(this.f5774b.subscribeProtocolMethodRequest("PermissionsProtocol", "OpenNotificationSettings", new Callback() { // from class: bn.f
                @Override // com.roblox.universalapp.messagebus.Callback
                public final void run(JSONObject jSONObject) {
                    this.f5767a.m7486B(jSONObject);
                }
            }));
            this.f5778f.add(this.f5774b.subscribeProtocolMethodRequest("PermissionsProtocol", "GetPushNotificationsEnabled", new Callback() { // from class: bn.g
                @Override // com.roblox.universalapp.messagebus.Callback
                public final void run(JSONObject jSONObject) {
                    this.f5768a.m7522x(jSONObject);
                }
            }));
        }
    }

    /* JADX INFO: renamed from: M */
    public static List<String> m7479M(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static HashMap<String, String> m7482i(String str, String[] strArr) {
        HashMap<String, String> map = new HashMap<>();
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        if (hashSet.contains("CAMERA_ACCESS")) {
            map.put("missing_camera_access", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("MICROPHONE_ACCESS")) {
            map.put("missing_microphone_access", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("LOCAL_NETWORK")) {
            map.put("missing_local_network", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("CONTACTS_ACCESS")) {
            map.put("missing_contacts_access", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("WRITE_MEDIA_STORAGE")) {
            map.put("missing_write_media_storage", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("POST_NOTIFICATIONS")) {
            map.put("missing_post_notifications", BuildConfig.FLAVOR);
        }
        map.put("status", str);
        return map;
    }

    /* JADX INFO: renamed from: j */
    public static HashMap<String, String> m7483j(String str, String[] strArr) {
        HashMap<String, String> map = new HashMap<>();
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        if (hashSet.contains("CAMERA_ACCESS")) {
            map.put("missing_camera_access", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("MICROPHONE_ACCESS")) {
            map.put("missing_microphone_access", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("LOCAL_NETWORK")) {
            map.put("missing_local_network", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("CONTACTS_ACCESS")) {
            map.put("missing_contacts_access", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("WRITE_MEDIA_STORAGE")) {
            map.put("missing_write_media_storage", BuildConfig.FLAVOR);
        }
        if (hashSet.contains("POST_NOTIFICATIONS")) {
            map.put("missing_post_notifications", BuildConfig.FLAVOR);
        }
        map.put("upsellStatus", str);
        return map;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m7484t() {
        return false;
    }

    /* JADX INFO: renamed from: A */
    public final void m7485A(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", str);
        } catch (JSONException e10) {
            Log.e("PermissionsProtocol", "JSON exception while handling OpenNotificationSettings: " + e10.toString());
        }
        HashMap map = new HashMap();
        map.put("status", str);
        Log.d("PermissionsProtocol", "Open notification settings response: " + jSONObject.toString());
        this.f5774b.publishProtocolMethodResponse("PermissionsProtocol", "OpenNotificationSettings", jSONObject, 0, map);
    }

    /* JADX INFO: renamed from: B */
    public void m7486B(JSONObject jSONObject) {
        Log.d("PermissionsProtocol", "onOpenNotificationSettingsRequest: " + jSONObject.toString());
        WeakReference<Activity> weakReference = this.f5773a;
        final Activity activity = weakReference == null ? null : weakReference.get();
        if (activity != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: bn.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5770a.m7519u(activity);
                }
            });
        } else {
            Log.e("PermissionsProtocol", "No Activity found while opening notification settings");
            m7485A("FAILED");
        }
    }

    /* JADX INFO: renamed from: C */
    public void m7487C(JSONObject jSONObject) {
        Log.d("PermissionsProtocol", "onPermissionRequest: " + jSONObject.toString());
        m7499P(m7509h(jSONObject, "PermissionsRequest"));
    }

    /* JADX INFO: renamed from: D */
    public final void m7488D(String str, String[] strArr) {
        this.f5774b.publishProtocolMethodResponse("PermissionsProtocol", "PermissionsRequest", m7507f(str, strArr, "PermissionsRequest"), 0, m7482i(str, strArr));
    }

    /* JADX INFO: renamed from: E */
    public void m7489E(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        WeakReference<Activity> weakReference;
        b bVar;
        WeakReference<Activity> weakReference2;
        if (this.f5776d.containsKey(Integer.valueOf(i10))) {
            String[] strArrRemove = this.f5776d.remove(Integer.valueOf(i10));
            HashMap map = new HashMap();
            for (int i11 = 0; i11 < strArr.length; i11++) {
                map.put(strArr[i11], Integer.valueOf(iArr[i11]));
            }
            ArrayList arrayList = new ArrayList();
            String str = "AUTHORIZED";
            for (String str2 : strArrRemove) {
                List<String> listM7512m = m7512m(str2);
                for (String str3 : listM7512m) {
                    if (!map.containsKey(str3) || ((Integer) map.get(str3)).equals(-1)) {
                        str = "DENIED";
                        arrayList.add(str2);
                        break;
                    }
                }
                if (str2.equals("POST_NOTIFICATIONS") && listM7512m.size() > 0) {
                    Integer num = (Integer) map.get(listM7512m.get(0));
                    C1364r.m7545e(i10, num != null && num.intValue() == 0);
                }
                if (str2.equals("POST_NOTIFICATIONS") && listM7512m.size() > 0 && (weakReference2 = this.f5773a) != null && weakReference2.get() != null) {
                    Activity activity = this.f5773a.get();
                    synchronized (this) {
                        try {
                            if (this.f5779g.containsKey("POST_NOTIFICATIONS")) {
                                this.f5779g.get("POST_NOTIFICATIONS").mo7526a(activity.getApplicationContext(), C6947b.m29114v(activity, listM7512m.get(0)), str.equals("AUTHORIZED"));
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                }
                if (str2.equals("MEDIA_PICKER") && listM7512m.size() > 0 && (weakReference = this.f5773a) != null && weakReference.get() != null) {
                    Activity activity2 = this.f5773a.get();
                    synchronized (this) {
                        try {
                            bVar = this.f5779g.containsKey("MEDIA_PICKER") ? this.f5779g.get("MEDIA_PICKER") : null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (bVar != null) {
                        try {
                            bVar.mo7526a(activity2.getApplicationContext(), C6947b.m29114v(activity2, listM7512m.get(0)), str.equals("AUTHORIZED"));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
            m7488D(str, (String[]) arrayList.toArray(new String[0]));
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m7490F(String str, String[] strArr) {
        this.f5774b.publishProtocolMethodResponse("PermissionsProtocol", "ShouldShowPermissionUpsell", m7508g(str, strArr, "ShouldShowPermissionUpsell"), 0, m7483j(str, strArr));
    }

    /* JADX INFO: renamed from: G */
    public void m7491G(JSONObject jSONObject) {
        Log.d("PermissionsProtocol", "onShouldShowPermissionUpsellRequest: " + jSONObject.toString());
        m7505d(m7509h(jSONObject, "ShouldShowPermissionUpsell"));
    }

    /* JADX INFO: renamed from: H */
    public final void m7492H(String str, String[] strArr) {
        this.f5774b.publishProtocolMethodResponse("PermissionsProtocol", "ShouldShowRequestPermissionRationale", m7508g(str, strArr, "ShouldShowRequestPermissionRationale"), 0, m7483j(str, strArr));
    }

    /* JADX INFO: renamed from: I */
    public void m7493I(JSONObject jSONObject) {
        Log.d("PermissionsProtocol", "onShouldShowRequestPermissionRationaleRequest: " + jSONObject.toString());
        m7506e(m7509h(jSONObject, "ShouldShowRequestPermissionRationale"));
    }

    /* JADX INFO: renamed from: J */
    public void m7494J(JSONObject jSONObject) {
        Log.d("PermissionsProtocol", "onSupportsPermissionsRequest: " + jSONObject.toString());
        try {
            JSONArray jSONArray = new JSONArray();
            if (!m7484t()) {
                jSONArray.put("CAMERA_ACCESS");
            }
            jSONArray.put("MICROPHONE_ACCESS");
            jSONArray.put("LOCAL_NETWORK");
            if (!m7484t()) {
                jSONArray.put("CONTACTS_ACCESS");
            }
            jSONArray.put("WRITE_MEDIA_STORAGE");
            jSONArray.put("POST_NOTIFICATIONS");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("permissions", jSONArray);
            Log.d("PermissionsProtocol", "Support permissions response: " + jSONObject2.toString());
            HashMap map = new HashMap();
            map.put("CAMERA_ACCESS", BuildConfig.FLAVOR);
            map.put("MICROPHONE_ACCESS", BuildConfig.FLAVOR);
            map.put("LOCAL_NETWORK", BuildConfig.FLAVOR);
            map.put("CONTACTS_ACCESS", BuildConfig.FLAVOR);
            map.put("WRITE_MEDIA_STORAGE", BuildConfig.FLAVOR);
            map.put("POST_NOTIFICATIONS", BuildConfig.FLAVOR);
            this.f5774b.publishProtocolMethodResponse("PermissionsProtocol", "SupportsPermissions", jSONObject2, 0, map);
        } catch (JSONException e10) {
            Log.e("PermissionsProtocol", "JSON exception while handling supports permissions request: " + e10.toString());
            this.f5774b.publishProtocolMethodResponse("PermissionsProtocol", "SupportsPermissions", new JSONObject(), 13, new HashMap());
        }
    }

    /* JADX INFO: renamed from: K */
    public final String m7495K(final Context context) {
        return C1360n.m7536c(context.getPackageName(), Build.VERSION.SDK_INT, new C1360n.a() { // from class: bn.j
            @Override // bn.C1360n.a
            /* JADX INFO: renamed from: a */
            public final void mo7478a(Intent intent) {
                context.startActivity(intent);
            }
        });
    }

    /* JADX INFO: renamed from: L */
    public final String m7496L(Activity activity) {
        boolean zM29305a = C6959n.m29302g(activity).m29305a();
        boolean zMo7525e = false;
        boolean z10 = Build.VERSION.SDK_INT >= 33 && C6947b.m29114v(activity, "android.permission.POST_NOTIFICATIONS");
        synchronized (this) {
            b bVar = this.f5779g.get("POST_NOTIFICATIONS");
            if (bVar instanceof a) {
                try {
                    zMo7525e = ((a) bVar).mo7525e(activity.getApplicationContext());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        return C1364r.m7542b(zM29305a, z10, zMo7525e);
    }

    /* JADX INFO: renamed from: N */
    public void m7497N(String str) {
        synchronized (this) {
            this.f5779g.remove(str);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m7498O(String[] strArr) {
        m7499P(strArr);
    }

    /* JADX INFO: renamed from: P */
    public final void m7499P(String[] strArr) {
        Log.d("PermissionsProtocol", "requestPermissionsForFeatures: " + Arrays.toString(strArr));
        String[] strArrM7513n = m7513n(strArr);
        if (strArrM7513n == null || strArrM7513n.length == 0) {
            Log.e("PermissionsProtocol", "Can't request any permissions");
            m7488D("DENIED", strArr);
            return;
        }
        WeakReference<Activity> weakReference = this.f5773a;
        if (weakReference == null || weakReference.get() == null) {
            Log.e("PermissionsProtocol", "No Activity found while requesting permissions");
            m7488D("DENIED", strArr);
            return;
        }
        Activity activity = this.f5773a.get();
        if (m7516q(strArr, activity).size() == 0) {
            if (strArr[0].equals("MEDIA_PICKER")) {
                return;
            }
            m7488D("AUTHORIZED", new String[0]);
            return;
        }
        if (!C1336h.m7066a().mo7171O5() && Build.VERSION.SDK_INT >= 33 && "android.permission.POST_NOTIFICATIONS".equals(strArrM7513n[0])) {
            synchronized (this) {
                try {
                    if (!this.f5779g.containsKey("POST_NOTIFICATIONS") || !this.f5779g.get("POST_NOTIFICATIONS").mo7528c(activity.getApplicationContext(), C6947b.m29114v(activity, strArrM7513n[0]))) {
                        Log.i("PermissionsProtocol", "... should not request POST_NOTIFICATIONS based on protocol listener checks.");
                        m7488D("DENIED", new String[0]);
                        return;
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    m7488D("DENIED", new String[0]);
                    return;
                }
            }
        }
        int i10 = this.f5777e;
        int i11 = (i10 % 100) + 100;
        this.f5777e = i10 + 1;
        this.f5776d.put(Integer.valueOf(i11), strArr);
        if (m7518s(strArrM7513n)) {
            C1364r.m7544d(i11, m7496L(activity), true);
        }
        C6947b.m29113u(activity, strArrM7513n, i11);
    }

    /* JADX INFO: renamed from: Q */
    public void m7500Q(Context context) {
        Log.i("PermissionsProtocol", "requestPermissionsOnAppReady");
        WeakReference<Activity> weakReference = this.f5773a;
        if (weakReference == null || weakReference.get() == null) {
            Log.e("PermissionsProtocol", "Activity is not set in requestPermissionsOnAppReady");
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            EnumC1361o enumC1361o = EnumC1361o.POST_NOTIFICATIONS;
            if (!m7503T(enumC1361o)) {
                m7498O(new String[]{enumC1361o.toString()});
                return;
            }
        }
        m7517r(context);
    }

    /* JADX INFO: renamed from: R */
    public void m7501R() {
        Log.i("PermissionsProtocol", "requestPermissionsOnStartup: didRequest:" + this.f5775c);
        if (this.f5775c) {
            return;
        }
        this.f5775c = true;
        WeakReference<Activity> weakReference = this.f5773a;
        if (weakReference == null || weakReference.get() == null) {
            throw new IllegalStateException("Activity is not set");
        }
    }

    /* JADX INFO: renamed from: S */
    public void m7502S(Activity activity) {
        this.f5773a = new WeakReference<>(activity);
    }

    /* JADX INFO: renamed from: T */
    public boolean m7503T(EnumC1361o enumC1361o) {
        WeakReference<Activity> weakReference = this.f5773a;
        if (weakReference != null && weakReference.get() != null) {
            return C6947b.m29114v(this.f5773a.get(), mo7510k(enumC1361o));
        }
        Log.e("PermissionsProtocol", "No Activity found while testing permissions");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m7504c(String str, b bVar) {
        synchronized (this) {
            if (bVar != null) {
                try {
                    this.f5779g.put(str, bVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7505d(String[] strArr) {
        Log.d("PermissionsProtocol", "checkShouldShowPermissionUpsellForFeatures: " + Arrays.toString(strArr));
        String[] strArrM7513n = m7513n(strArr);
        if (strArrM7513n == null || strArrM7513n.length == 0) {
            Log.e("PermissionsProtocol", "Can't find permissions while checking should show permission upsell");
            m7490F("HIDE", strArr);
            return;
        }
        WeakReference<Activity> weakReference = this.f5773a;
        if (weakReference == null || weakReference.get() == null) {
            Log.e("PermissionsProtocol", "No Activity found while checking should show permission upsell");
            m7490F("HIDE", strArr);
        } else {
            List<String> listM7514o = m7514o(strArr, this.f5773a.get());
            m7490F(listM7514o.isEmpty() ? "SHOW" : "HIDE", (String[]) listM7514o.toArray(new String[0]));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7506e(String[] strArr) {
        Log.d("PermissionsProtocol", "checkShouldShowRequestPermissionRationaleForFeatures: " + Arrays.toString(strArr));
        String[] strArrM7513n = m7513n(strArr);
        if (strArrM7513n == null || strArrM7513n.length == 0) {
            Log.e("PermissionsProtocol", "Can't find permissions while checking should show permission rationale");
            m7492H("HIDE", strArr);
            return;
        }
        WeakReference<Activity> weakReference = this.f5773a;
        if (weakReference == null || weakReference.get() == null) {
            Log.e("PermissionsProtocol", "No Activity found while checking should show permission rationale");
            m7492H("HIDE", strArr);
        } else {
            List<String> listM7515p = m7515p(strArr, this.f5773a.get());
            m7492H(listM7515p.isEmpty() ? "SHOW" : "HIDE", (String[]) listM7515p.toArray(new String[0]));
        }
    }

    /* JADX INFO: renamed from: f */
    public final JSONObject m7507f(String str, String[] strArr, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", str);
            jSONObject.put("missingPermissions", new JSONArray(strArr));
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("PermissionsProtocol", "JSON exception while handling " + str2 + ": " + e10.toString());
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: g */
    public final JSONObject m7508g(String str, String[] strArr, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("upsellStatus", str);
            jSONObject.put("hiddenUpsellPermissions", new JSONArray(strArr));
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("PermissionsProtocol", "JSON exception while handling " + str2 + ": " + e10.toString());
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: h */
    public final String[] m7509h(JSONObject jSONObject, String str) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("permissions");
            String[] strArr = new String[jSONArray.length()];
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                strArr[i10] = jSONArray.getString(i10);
            }
            return strArr;
        } catch (JSONException e10) {
            Log.e("PermissionsProtocol", "JSON exception while handling " + str + ": " + e10.toString());
            return new String[0];
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract String mo7510k(EnumC1361o enumC1361o);

    /* JADX INFO: renamed from: l */
    public final void m7511l(String[] strArr) {
        WeakReference<Activity> weakReference = this.f5773a;
        if (weakReference == null || weakReference.get() == null) {
            Log.e("PermissionsProtocol", "No Activity found while getting permission status");
            m7524z("DENIED", strArr);
        } else {
            List<String> listM7516q = m7516q(strArr, this.f5773a.get());
            m7524z(listM7516q.isEmpty() ? "AUTHORIZED" : "DENIED", (String[]) listM7516q.toArray(new String[0]));
        }
    }

    /* JADX INFO: renamed from: m */
    public final List<String> m7512m(String str) {
        ArrayList arrayList = new ArrayList();
        str.getClass();
        switch (str) {
            case "CONTACTS_ACCESS":
                arrayList.addAll(Arrays.asList(mo7510k(EnumC1361o.CONTACT)));
                break;
            case "POST_NOTIFICATIONS":
                arrayList.add(mo7510k(EnumC1361o.POST_NOTIFICATIONS));
                break;
            case "WRITE_MEDIA_STORAGE":
                if (Build.VERSION.SDK_INT > 28) {
                    Log.d("PermissionsProtocol", "WRITE_MEDIA_STORAGE requested. Permission granted by default on OS 10 and later.");
                    break;
                } else {
                    arrayList.addAll(Arrays.asList(mo7510k(EnumC1361o.WRITE_EXTERNAL_STORAGE)));
                    break;
                }
                break;
            case "CAMERA_ACCESS":
                arrayList.addAll(Arrays.asList(mo7510k(EnumC1361o.CAMERA)));
                break;
            case "MICROPHONE_ACCESS":
                arrayList.addAll(Arrays.asList(mo7510k(EnumC1361o.MODIFY_AUDIO_SETTINGS), mo7510k(EnumC1361o.RECORD_AUDIO)));
                break;
            case "MEDIA_PICKER":
                if (Build.VERSION.SDK_INT > 28) {
                    Log.d("PermissionsProtocol", "MEDIA_PICKER requested. Permission granted by default on OS 10 and later.");
                    break;
                } else {
                    arrayList.addAll(Arrays.asList(mo7510k(EnumC1361o.READ_EXTERNAL_STORAGE)));
                    break;
                }
                break;
            case "LOCAL_NETWORK":
                break;
            default:
                Log.w("PermissionsProtocol", "Permission " + str + " is not supported.");
                break;
        }
        return m7479M(arrayList);
    }

    /* JADX INFO: renamed from: n */
    public final String[] m7513n(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.addAll(m7512m(str));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public final List<String> m7514o(String[] strArr, Activity activity) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : m7512m(str)) {
                if (C7418b.m30981a(activity, str2) == -1) {
                    if (!"android.permission.POST_NOTIFICATIONS".equals(str2)) {
                        arrayList.add(str);
                        break;
                    }
                    if (Build.VERSION.SDK_INT >= 33 && !C6947b.m29114v(activity, str2)) {
                        synchronized (this) {
                            try {
                                if (!this.f5779g.containsKey("POST_NOTIFICATIONS") || !this.f5779g.get("POST_NOTIFICATIONS").mo7527b(activity.getApplicationContext())) {
                                    arrayList.add(str);
                                }
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                arrayList.add(str);
                            }
                        }
                        break;
                    }
                    arrayList.add(str);
                    break;
                }
                arrayList.add(str);
                break;
            }
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public final List<String> m7515p(String[] strArr, Activity activity) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : m7512m(str)) {
                if (C7418b.m30981a(activity, str2) == -1) {
                    if (!"android.permission.POST_NOTIFICATIONS".equals(str2)) {
                        arrayList.add(str);
                        break;
                    }
                    if (Build.VERSION.SDK_INT >= 33 && C6947b.m29114v(activity, str2)) {
                        synchronized (this) {
                            try {
                                if (!this.f5779g.containsKey("POST_NOTIFICATIONS") || !this.f5779g.get("POST_NOTIFICATIONS").mo7529d(activity.getApplicationContext())) {
                                    arrayList.add(str);
                                }
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                arrayList.add(str);
                            }
                        }
                        break;
                    }
                    arrayList.add(str);
                    break;
                }
                arrayList.add(str);
                break;
            }
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public final List<String> m7516q(String[] strArr, Activity activity) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Iterator<String> it = m7512m(str).iterator();
            while (it.hasNext()) {
                if (C7418b.m30981a(activity, it.next()) == -1) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public final void m7517r(Context context) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        if (Build.VERSION.SDK_INT >= 28) {
            intent.addFlags(268435456);
        }
        intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m7518s(String[] strArr) {
        if (Build.VERSION.SDK_INT >= 33 && strArr != null) {
            for (String str : strArr) {
                if ("android.permission.POST_NOTIFICATIONS".equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m7519u(Activity activity) {
        m7485A(m7495K(activity));
    }

    /* JADX INFO: renamed from: v */
    public final void m7520v(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("enabled", String.valueOf(jSONObject.optBoolean("enabled")));
        Log.d("PermissionsProtocol", "Get push notifications enabled response: " + jSONObject.toString());
        this.f5774b.publishProtocolMethodResponse("PermissionsProtocol", "GetPushNotificationsEnabled", jSONObject, 0, map);
    }

    /* JADX INFO: renamed from: w */
    public final void m7521w() {
        this.f5774b.publishProtocolMethodResponse("PermissionsProtocol", "GetPushNotificationsEnabled", new JSONObject(), 13, new HashMap());
    }

    /* JADX INFO: renamed from: x */
    public void m7522x(JSONObject jSONObject) {
        Log.d("PermissionsProtocol", "onGetPushNotificationsEnabledRequest: " + jSONObject.toString());
        WeakReference<Activity> weakReference = this.f5773a;
        Activity activity = weakReference == null ? null : weakReference.get();
        if (activity == null) {
            Log.e("PermissionsProtocol", "No Activity found while getting push notifications enabled");
            m7521w();
        } else {
            final Context applicationContext = activity.getApplicationContext();
            m7520v(C1365s.m7553a(new Function0() { // from class: bn.h
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C6959n.m29302g(applicationContext).m29305a());
                }
            }));
        }
    }

    /* JADX INFO: renamed from: y */
    public void m7523y(JSONObject jSONObject) {
        Log.d("PermissionsProtocol", "onHasPermissionRequest: " + jSONObject.toString());
        m7511l(m7509h(jSONObject, "HasPermissions"));
    }

    /* JADX INFO: renamed from: z */
    public final void m7524z(String str, String[] strArr) {
        JSONObject jSONObjectM7507f = m7507f(str, strArr, "HasPermissions");
        HashMap<String, String> mapM7482i = m7482i(str, strArr);
        Log.d("PermissionsProtocol", "Has permission response: " + jSONObjectM7507f.toString());
        this.f5774b.publishProtocolMethodResponse("PermissionsProtocol", "HasPermissions", jSONObjectM7507f, 0, mapM7482i);
    }
}
