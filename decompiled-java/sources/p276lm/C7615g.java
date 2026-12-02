package p276lm;

import android.util.Log;
import androidx.annotation.NonNull;
import com.roblox.universalapp.call.JNICallProtocol;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: lm.g */
/* JADX INFO: loaded from: classes2.dex */
public class C7615g {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final MessageBus f29034a;

    /* JADX INFO: renamed from: b */
    public Connection f29035b;

    /* JADX INFO: renamed from: c */
    public Connection f29036c;

    /* JADX INFO: renamed from: d */
    public Connection f29037d;

    /* JADX INFO: renamed from: e */
    public Connection f29038e;

    /* JADX INFO: renamed from: f */
    public Connection f29039f;

    /* JADX INFO: renamed from: g */
    public Connection f29040g;

    /* JADX INFO: renamed from: h */
    public boolean f29041h;

    /* JADX INFO: renamed from: i */
    public boolean f29042i;

    /* JADX INFO: renamed from: j */
    public Set<a> f29043j = new HashSet();

    /* JADX INFO: renamed from: lm.g$a */
    public interface a {
        /* JADX INFO: renamed from: C */
        void mo15153C(String str, boolean z10);

        /* JADX INFO: renamed from: U */
        void mo15157U(String str);

        /* JADX INFO: renamed from: m0 */
        void mo15158m0(String str);

        /* JADX INFO: renamed from: o */
        void mo15159o(String str, String str2, String str3, String str4, String str5, String str6);

        /* JADX INFO: renamed from: p */
        void mo15160p(String str, String str2, String str3, String str4, String str5, String str6);

        /* JADX INFO: renamed from: u */
        void mo15161u(String str, String str2);
    }

    /* JADX INFO: renamed from: lm.g$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C7615g f29044a = new C7615g(null);
    }

    public C7615g(MessageBus messageBus) {
        messageBus = messageBus == null ? MessageBus.getInstance() : messageBus;
        this.f29034a = messageBus;
        this.f29040g = messageBus.subscribe(JNICallProtocol.getHandleConnectingCallId(), new Callback() { // from class: lm.a
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f29028a.m31504i(jSONObject);
            }
        });
        this.f29035b = messageBus.subscribe(JNICallProtocol.getHandleReceiveCallId(), new Callback() { // from class: lm.b
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f29029a.m31505j(jSONObject);
            }
        });
        this.f29036c = messageBus.subscribe(JNICallProtocol.getHandleAnswerCallId(), new Callback() { // from class: lm.c
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f29030a.m31506k(jSONObject);
            }
        });
        this.f29037d = messageBus.subscribe(JNICallProtocol.getHandleEndCallId(), new Callback() { // from class: lm.d
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f29031a.m31507l(jSONObject);
            }
        });
        this.f29038e = messageBus.subscribe(JNICallProtocol.getHandleActiveCallId(), new Callback() { // from class: lm.e
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f29032a.m31508m(jSONObject);
            }
        });
        this.f29039f = messageBus.subscribe(JNICallProtocol.getHandleRemovePendingReceivedCall(), new Callback() { // from class: lm.f
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f29033a.m31509n(jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public static C7615g m31501x() {
        return b.f29044a;
    }

    /* JADX INFO: renamed from: g */
    public void m31502g(a aVar) {
        synchronized (this) {
            this.f29043j.add(aVar);
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m31503h() {
        return this.f29041h;
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void m31508m(JSONObject jSONObject) {
        this.f29042i = false;
        String strOptString = jSONObject.optString(JNICallProtocol.getCallIdKey());
        String strOptString2 = jSONObject.optString(JNICallProtocol.getNotificationIdKey());
        String strOptString3 = jSONObject.optString(JNICallProtocol.getCallerUserIdKey());
        String strOptString4 = jSONObject.optString(JNICallProtocol.getCallerCombinedNameKey());
        String strOptString5 = jSONObject.optString(JNICallProtocol.getCalleeUserIdKey());
        String strOptString6 = jSONObject.optString(JNICallProtocol.getCalleeCombinedNameKey());
        synchronized (this) {
            try {
                Iterator it = new HashSet(this.f29043j).iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mo15160p(strOptString, strOptString2, strOptString3, strOptString5, strOptString4, strOptString6);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void m31506k(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(JNICallProtocol.getNotificationIdKey());
        synchronized (this) {
            try {
                Iterator it = new HashSet(this.f29043j).iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mo15157U(strOptString);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void m31504i(JSONObject jSONObject) {
        this.f29042i = true;
        this.f29041h = true;
        String strOptString = jSONObject.optString(JNICallProtocol.getCallIdKey());
        String strOptString2 = jSONObject.optString(JNICallProtocol.getNotificationIdKey());
        String strOptString3 = jSONObject.optString(JNICallProtocol.getCallerUserIdKey());
        String strOptString4 = jSONObject.optString(JNICallProtocol.getCallerCombinedNameKey());
        String strOptString5 = jSONObject.optString(JNICallProtocol.getCalleeUserIdKey());
        String strOptString6 = jSONObject.optString(JNICallProtocol.getCalleeCombinedNameKey());
        synchronized (this) {
            try {
                Iterator it = new HashSet(this.f29043j).iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mo15159o(strOptString, strOptString2, strOptString3, strOptString5, strOptString4, strOptString6);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final void m31507l(JSONObject jSONObject) {
        this.f29042i = false;
        this.f29041h = false;
        String strOptString = jSONObject.optString(JNICallProtocol.getCallActionKey());
        String strOptString2 = jSONObject.optString(JNICallProtocol.getNotificationIdKey());
        synchronized (this) {
            try {
                Iterator it = new HashSet(this.f29043j).iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mo15161u(strOptString2, strOptString);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void m31505j(JSONObject jSONObject) {
        this.f29041h = true;
        String strOptString = jSONObject.optString(JNICallProtocol.getNotificationIdKey());
        boolean zOptBoolean = jSONObject.optBoolean(JNICallProtocol.getIsDuplicateKey());
        boolean zOptBoolean2 = jSONObject.optBoolean(JNICallProtocol.getIsExpiredKey());
        synchronized (this) {
            try {
                Iterator it = new HashSet(this.f29043j).iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mo15153C(strOptString, (zOptBoolean || zOptBoolean2) ? false : true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void m31509n(JSONObject jSONObject) {
        synchronized (this) {
            try {
                Iterator it = new HashSet(this.f29043j).iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mo15158m0(jSONObject.optString(JNICallProtocol.getNotificationIdKey()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public void m31516u(String str, long j10, String str2, long j11, String str3, long j12, String str4, String str5, long j13, boolean z10, String str6) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JNICallProtocol.getCallIdKey(), str);
            jSONObject.put(JNICallProtocol.getCallerUserIdKey(), j10);
            jSONObject.put(JNICallProtocol.getCallerCombinedNameKey(), str2);
            jSONObject.put(JNICallProtocol.getCalleeUserIdKey(), j11);
            jSONObject.put(JNICallProtocol.getCalleeCombinedNameKey(), str3);
            jSONObject.put(JNICallProtocol.getPlaceIdKey(), j12);
            jSONObject.put(JNICallProtocol.getGameInstanceIdKey(), str4);
            jSONObject.put(JNICallProtocol.getReservedServerAccessCodeKey(), str5);
            jSONObject.put(JNICallProtocol.getCreatedUtcKey(), j13);
            jSONObject.put(JNICallProtocol.getIsCalleeMicEnabledKey(), z10);
            jSONObject.put(JNICallProtocol.getNotificationIdKey(), str6);
            JNICallProtocol.receiveCall(jSONObject.toString());
        } catch (JSONException e10) {
            Log.e("CallProtocol", "Constructing JSON params for receive call failed with error.", e10);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m31517v(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JNICallProtocol.getCallIdKey(), str);
            this.f29034a.publish(JNICallProtocol.getRejectCallId(), jSONObject);
        } catch (JSONException e10) {
            Log.e("CallProtocol", "Constructing JSON params for reject call failed with error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: w */
    public void m31518w(a aVar) {
        synchronized (this) {
            this.f29043j.remove(aVar);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m31519y(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JNICallProtocol.getCallIdKey(), str);
            this.f29034a.publish(JNICallProtocol.getSuppressCallId(), jSONObject);
        } catch (JSONException e10) {
            Log.e("CallProtocol", "Constructing JSON params for suppress call failed with error: " + e10.getMessage());
        }
    }
}
