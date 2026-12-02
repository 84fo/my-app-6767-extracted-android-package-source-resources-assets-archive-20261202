package fm;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import org.json.JSONException;
import org.json.JSONObject;
import p016an.C0213a;

/* JADX INFO: renamed from: fm.p */
/* JADX INFO: loaded from: classes2.dex */
public class C5258p {

    /* JADX INFO: renamed from: a */
    public C5259q f20781a;

    /* JADX INFO: renamed from: b */
    public C5260r f20782b;

    /* JADX INFO: renamed from: c */
    public Connection f20783c;

    /* JADX INFO: renamed from: d */
    public Connection f20784d;

    /* JADX INFO: renamed from: e */
    public Application.ActivityLifecycleCallbacks f20785e;

    /* JADX INFO: renamed from: fm.p$a */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
            C5258p.this.m24326f();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
        }
    }

    /* JADX INFO: renamed from: fm.p$b */
    public enum b {
        ACTIVE,
        INACTIVE,
        PAUSED
    }

    public C5258p(MessageBus messageBus) {
        this.f20783c = messageBus.subscribe(C0213a.m708n(), new Callback() { // from class: fm.n
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f20779a.m24324d(jSONObject);
            }
        });
        this.f20784d = messageBus.subscribe("ConnectivityProtocol.NetworkStatusChanged.Broadcast", new Callback() { // from class: fm.o
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f20780a.m24325e(jSONObject);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m24324d(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString(C0213a.m706l());
            switch (string.hashCode()) {
                case -2132901938:
                    if (string.equals("stopDiscovery")) {
                        this.f20781a.m24340k();
                    }
                    break;
                case -688395069:
                    if (string.equals("startAdvertisement")) {
                        this.f20782b.m24348h();
                    }
                    break;
                case -475549842:
                    if (string.equals("startDiscovery")) {
                        this.f20781a.m24339j();
                    }
                    break;
                case 488548045:
                    if (string.equals("requestConnection")) {
                        this.f20781a.m24336g(jSONObject.getString(C0213a.m701g()), jSONObject.getString(C0213a.m697c()), jSONObject.getString(C0213a.m695a()));
                    }
                    break;
                case 1636797731:
                    if (string.equals("stopAdvertisement")) {
                        this.f20782b.m24349i();
                    }
                    break;
                default:
                    break;
            }
        } catch (JSONException e10) {
            Log.e("MagicLoginManager", "JSONException while handling MagicLogin request: " + e10.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m24325e(JSONObject jSONObject) {
        try {
            int i10 = jSONObject.getInt("networkStatus");
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                m24326f();
                return;
            }
            C5259q c5259q = this.f20781a;
            if (c5259q != null) {
                c5259q.m24337h();
            }
            C5260r c5260r = this.f20782b;
            if (c5260r != null) {
                c5260r.m24346f();
            }
        } catch (JSONException e10) {
            Log.e("MagicLoginManager", "JSONException while handling MagicLoginNetwork request: " + e10.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m24326f() {
        C5259q c5259q = this.f20781a;
        if (c5259q != null) {
            c5259q.m24335f();
        }
        C5260r c5260r = this.f20782b;
        if (c5260r != null) {
            c5260r.m24344d();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24327g(Application application) {
        a aVar = new a();
        this.f20785e = aVar;
        application.registerActivityLifecycleCallbacks(aVar);
    }

    /* JADX INFO: renamed from: h */
    public void m24328h(Application application) {
        if (this.f20781a == null) {
            this.f20781a = new C5259q(application);
        }
        if (this.f20782b == null) {
            this.f20782b = new C5260r(application);
        }
        if (this.f20785e == null) {
            m24327g(application);
        }
    }
}
