package mm;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.Log;
import androidx.annotation.NonNull;
import com.roblox.universalapp.messagebus.MessageBus;
import com.roblox.universalapp.messagebus.RequestHandler;
import com.roblox.universalapp.messagebus.Response;
import java.lang.ref.WeakReference;
import java.util.Optional;
import org.json.JSONException;
import org.json.JSONObject;
import p340ok.C9723s;

/* JADX INFO: renamed from: mm.c */
/* JADX INFO: loaded from: classes2.dex */
public class C8112c {

    /* JADX INFO: renamed from: a */
    public final MessageBus f30309a;

    /* JADX INFO: renamed from: b */
    public final Object f30310b = new Object();

    /* JADX INFO: renamed from: c */
    public volatile b f30311c = new b();

    /* JADX INFO: renamed from: d */
    public Optional<c> f30312d = Optional.empty();

    /* JADX INFO: renamed from: e */
    public WeakReference<Context> f30313e = new WeakReference<>(null);

    /* JADX INFO: renamed from: mm.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C8112c f30314a = new C8112c(MessageBus.getInstance());
    }

    /* JADX INFO: renamed from: mm.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f30315a = 0;
    }

    /* JADX INFO: renamed from: mm.c$c */
    public class c extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            C8112c.this.m32957g(1);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            C8112c.this.m32957g(C9723s.m38969b(networkCapabilities) ? 1 : 2);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            C8112c.this.m32957g(2);
        }

        public c() {
        }
    }

    public C8112c(MessageBus messageBus) {
        this.f30309a = messageBus;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Response m32949b(JSONObject jSONObject) {
        Response response = new Response();
        try {
            response.params.put("isNetworkStatusAvailable", true);
            return response;
        } catch (JSONException e10) {
            Log.e("ConnectivityProtocol", "JSON exception on onIsNetworkStatusAvailable: ", e10);
            return response;
        }
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m32951d(b bVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("networkStatus", bVar.f30315a);
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("ConnectivityProtocol", "JSON exception on get network status: ", e10);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m32952h(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }

    /* JADX INFO: renamed from: i */
    public static C8112c m32953i() {
        return a.f30314a;
    }

    /* JADX INFO: renamed from: l */
    public static void m32954l(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }

    /* JADX INFO: renamed from: e */
    public void m32955e() {
        this.f30309a.setRequestHandler("ConnectivityProtocol", "GetNetworkStatus", new RequestHandler() { // from class: mm.a
            @Override // com.roblox.universalapp.messagebus.RequestHandler
            public final Response run(JSONObject jSONObject) {
                return this.f30308a.m32956f(jSONObject);
            }
        });
        this.f30309a.setRequestHandler("ConnectivityProtocol", "IsNetworkStatusAvailable", new RequestHandler() { // from class: mm.b
            @Override // com.roblox.universalapp.messagebus.RequestHandler
            public final Response run(JSONObject jSONObject) {
                return C8112c.m32949b(jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Response m32956f(JSONObject jSONObject) {
        b bVar;
        synchronized (this.f30310b) {
            try {
                Context context = this.f30313e.get();
                if (this.f30311c.f30315a == 0 && context != null) {
                    this.f30311c.f30315a = C9723s.m38968a(context) ? 1 : 2;
                }
                bVar = this.f30311c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Response response = new Response();
        response.params = m32951d(bVar);
        return response;
    }

    /* JADX INFO: renamed from: g */
    public final void m32957g(int i10) {
        synchronized (this.f30310b) {
            try {
                if (this.f30311c.f30315a == i10) {
                    return;
                }
                this.f30311c.f30315a = i10;
                b bVar = this.f30311c;
                Log.d("ConnectivityProtocol", "Published network status change with new status: " + bVar.f30315a);
                this.f30309a.publish("ConnectivityProtocol.NetworkStatusChanged.Broadcast", m32951d(bVar));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m32958j(Context context) {
        this.f30313e = new WeakReference<>(context);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            Log.d("ConnectivityProtocol", "ConnectivityManager unavailable for monitoring");
            m32957g(2);
        } else {
            Optional<c> optionalOf = Optional.of(new c());
            this.f30312d = optionalOf;
            m32952h(connectivityManager, optionalOf.get());
        }
    }

    /* JADX INFO: renamed from: k */
    public void m32959k(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                Log.d("ConnectivityProtocol", "ConnectivityManager unavailable for monitoring clean up");
                synchronized (this.f30310b) {
                    this.f30313e = new WeakReference<>(null);
                    this.f30312d = Optional.empty();
                    this.f30311c = new b();
                }
                return;
            }
            if (this.f30312d.isPresent()) {
                m32954l(connectivityManager, this.f30312d.get());
            }
            synchronized (this.f30310b) {
                this.f30313e = new WeakReference<>(null);
                this.f30312d = Optional.empty();
                this.f30311c = new b();
            }
        } catch (Throwable th2) {
            synchronized (this.f30310b) {
                this.f30313e = new WeakReference<>(null);
                this.f30312d = Optional.empty();
                this.f30311c = new b();
                throw th2;
            }
        }
    }
}
