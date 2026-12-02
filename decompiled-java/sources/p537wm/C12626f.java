package p537wm;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.logging.LoggingProtocol;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p089e.ActivityC3984p;
import p109em.C4342e;
import p143g.AbstractC5477d;
import p143g.C5474a;
import p143g.C5482i;
import p143g.InterfaceC5475b;
import p158h.C6071j;

/* JADX INFO: renamed from: wm.f */
/* JADX INFO: loaded from: classes2.dex */
public class C12626f {

    /* JADX INFO: renamed from: a */
    public MessageBus f46121a;

    /* JADX INFO: renamed from: b */
    public Context f46122b;

    /* JADX INFO: renamed from: c */
    public WeakReference<AbstractC5477d<C5482i>> f46123c;

    /* JADX INFO: renamed from: d */
    public Connection f46124d;

    /* JADX INFO: renamed from: e */
    public Connection f46125e;

    /* JADX INFO: renamed from: f */
    public Connection f46126f;

    /* JADX INFO: renamed from: g */
    public Connection f46127g;

    /* JADX INFO: renamed from: wm.f$a */
    public class a implements C12632l.b {
        public a() {
        }

        @Override // p537wm.C12632l.b
        public void onFailure(String str) {
            LoggingProtocol.m16514g("supportsGetSMSOTP_" + str);
            C12626f.this.m48283v("supportsGetSMSOTP", "support", false);
        }

        @Override // p537wm.C12632l.b
        public void onSuccess() {
            C12626f.this.m48283v("supportsGetSMSOTP", "support", true);
        }
    }

    /* JADX INFO: renamed from: wm.f$b */
    public class b implements C12632l.b {
        public b() {
        }

        @Override // p537wm.C12632l.b
        public void onFailure(String str) {
            LoggingProtocol.m16514g("getPhoneNumber_" + str);
            C12626f.this.m48282u("getPhoneNumber");
        }

        @Override // p537wm.C12632l.b
        public void onSuccess() {
        }
    }

    /* JADX INFO: renamed from: wm.f$c */
    public class c implements C12632l.b {
        public c() {
        }

        @Override // p537wm.C12632l.b
        public void onFailure(String str) {
            LoggingProtocol.m16514g("supportsGetPhoneNumber_" + str);
            C12626f.this.m48283v("supportsGetPhoneNumber", "support", false);
        }

        @Override // p537wm.C12632l.b
        public void onSuccess() {
            C12626f.this.m48283v("supportsGetPhoneNumber", "support", true);
        }
    }

    /* JADX INFO: renamed from: wm.f$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public static C12626f f46131a = new C12626f(MessageBus.getInstance());
    }

    /* JADX INFO: renamed from: z */
    public static C12626f m48268z() {
        return d.f46131a;
    }

    /* JADX INFO: renamed from: h */
    public void m48269h(Context context, C4342e c4342e) {
        if (context == null) {
            this.f46121a.publishProtocolMethodResponse("IdentityProtocol", "getSMSOTP", new JSONObject(), 13, new HashMap());
        } else {
            c4342e.m21281a(context, "IdentityProtocol");
        }
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m48274m(ActivityC3984p activityC3984p, C5474a c5474a) {
        m48279r(activityC3984p, c5474a.getData());
    }

    /* JADX INFO: renamed from: n */
    public void m48275n(final ActivityC3984p activityC3984p) {
        Log.i("IdentityProtocol", "Registering activity result for IdentityProtocol.");
        this.f46123c = new WeakReference<>(activityC3984p.mo20193h(new C6071j(), new InterfaceC5475b() { // from class: wm.a
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                this.f46115a.m48274m(activityC3984p, (C5474a) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: o */
    public void m48276o(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", str);
            this.f46121a.publishProtocolMethodResponse("IdentityProtocol", "getSMSOTP", jSONObject, 0, new HashMap());
        } catch (JSONException e10) {
            Log.e("IdentityProtocol", "JSON exception while handling supports get sms otp: " + e10.toString());
            m48282u("getSMSOTP");
        }
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void m48272k(JSONObject jSONObject) {
        WeakReference<AbstractC5477d<C5482i>> weakReference;
        Log.d("IdentityProtocol", "onGetPhoneNumber: " + jSONObject.toString());
        if (this.f46122b != null && (weakReference = this.f46123c) != null && weakReference.get() != null) {
            C12632l.m48292f().m48296i(this.f46122b, this.f46123c.get(), new b());
        } else {
            Log.e("IdentityProtocol", "Context or launcher is null while getting phone number!");
            m48285x(BuildConfig.FLAVOR);
        }
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void m48270i(JSONObject jSONObject) {
        Log.d("IdentityProtocol", "onGetSMSOTP: " + jSONObject.toString());
        m48269h(this.f46122b, new C4342e());
    }

    /* JADX INFO: renamed from: r */
    public void m48279r(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        m48285x(C12632l.m48292f().m48293e(context, intent));
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void m48273l(JSONObject jSONObject) {
        Log.d("IdentityProtocol", "onSupportsGetPhoneNumber: " + jSONObject.toString());
        if (this.f46122b == null) {
            m48283v("supportsGetPhoneNumber", "support", false);
        } else {
            C12632l.m48292f().m48294g(this.f46122b, new c());
        }
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void m48271j(JSONObject jSONObject) {
        Log.d("IdentityProtocol", "onSupportsGetSMSOTP: " + jSONObject.toString());
        if (this.f46122b == null) {
            m48283v("supportsGetSMSOTP", "support", false);
        } else {
            C12632l.m48292f().m48294g(this.f46122b, new a());
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m48282u(String str) {
        this.f46121a.publishProtocolMethodResponse("IdentityProtocol", str, new JSONObject(), 13, new HashMap());
    }

    /* JADX INFO: renamed from: v */
    public final void m48283v(String str, String str2, boolean z10) {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str2, z10);
            str3 = str;
            try {
                this.f46121a.publishProtocolMethodResponse("IdentityProtocol", str3, jSONObject, 0, new HashMap());
            } catch (JSONException e10) {
                e = e10;
                Log.e("IdentityProtocol", "JSON exception in " + str3 + ": " + e.toString());
                this.f46121a.publishProtocolMethodResponse("IdentityProtocol", str3, new JSONObject(), 13, new HashMap());
            }
        } catch (JSONException e11) {
            e = e11;
            str3 = str;
        }
    }

    /* JADX INFO: renamed from: w */
    public void m48284w(Context context) {
        this.f46122b = context;
    }

    /* JADX INFO: renamed from: x */
    public void m48285x(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("result", str);
                    this.f46121a.publishProtocolMethodResponse("IdentityProtocol", "getPhoneNumber", jSONObject, 0, new HashMap());
                    return;
                }
            } catch (JSONException e10) {
                Log.e("IdentityProtocol", "Exception while handling get phone number request", e10);
            }
        }
        m48282u("getPhoneNumber");
    }

    @Deprecated
    /* JADX INFO: renamed from: y */
    public void m48286y(AbstractC5477d<C5482i> abstractC5477d) {
        this.f46123c = new WeakReference<>(abstractC5477d);
    }

    public C12626f(MessageBus messageBus) {
        this.f46121a = messageBus;
        this.f46124d = messageBus.subscribeProtocolMethodRequest("IdentityProtocol", "getSMSOTP", new Callback() { // from class: wm.b
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f46117a.m48270i(jSONObject);
            }
        });
        this.f46125e = messageBus.subscribeProtocolMethodRequest("IdentityProtocol", "supportsGetSMSOTP", new Callback() { // from class: wm.c
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f46118a.m48271j(jSONObject);
            }
        });
        this.f46126f = messageBus.subscribeProtocolMethodRequest("IdentityProtocol", "getPhoneNumber", new Callback() { // from class: wm.d
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f46119a.m48272k(jSONObject);
            }
        });
        this.f46127g = messageBus.subscribeProtocolMethodRequest("IdentityProtocol", "supportsGetPhoneNumber", new Callback() { // from class: wm.e
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f46120a.m48273l(jSONObject);
            }
        });
    }
}
