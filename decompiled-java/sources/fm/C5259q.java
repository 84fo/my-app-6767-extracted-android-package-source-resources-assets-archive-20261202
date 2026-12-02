package fm;

import android.app.Application;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.provider.Settings;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.messagebus.MessageBus;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p016an.C0213a;

/* JADX INFO: renamed from: fm.q */
/* JADX INFO: loaded from: classes2.dex */
public class C5259q {

    /* JADX INFO: renamed from: a */
    public final NsdManager f20791a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap<String, NsdServiceInfo> f20792b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    public C5258p.b f20793c = C5258p.b.INACTIVE;

    /* JADX INFO: renamed from: d */
    public NsdManager.DiscoveryListener f20794d;

    /* JADX INFO: renamed from: e */
    public final WeakReference<Application> f20795e;

    /* JADX INFO: renamed from: fm.q$a */
    public class a implements NsdManager.DiscoveryListener {

        /* JADX INFO: renamed from: fm.q$a$a, reason: collision with other inner class name */
        public class C14082a implements NsdManager.ResolveListener {
            public C14082a() {
            }

            @Override // android.net.nsd.NsdManager.ResolveListener
            public void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i10) {
                Log.e("MagicLoginNsdHelperClient", "Resolve failed: " + i10);
            }

            @Override // android.net.nsd.NsdManager.ResolveListener
            public void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
                C5259q.this.m24334e(nsdServiceInfo);
            }
        }

        public a() {
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onDiscoveryStarted(String str) {
            C5259q.this.m24338i(C5258p.b.ACTIVE);
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onDiscoveryStopped(String str) {
            C5259q c5259q = C5259q.this;
            if (c5259q.f20793c == C5258p.b.ACTIVE) {
                c5259q.m24338i(C5258p.b.INACTIVE);
            }
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onServiceFound(NsdServiceInfo nsdServiceInfo) {
            if (!nsdServiceInfo.getServiceType().equals("_scpi-raw._tcp.")) {
                Log.i("MagicLoginNsdHelperClient", "onServiceFound, but service type is mismatch (possibly an unrelated device): " + nsdServiceInfo.toString());
                return;
            }
            if (nsdServiceInfo.getServiceName().contains("Roblox-Magic-Login")) {
                C5259q.this.f20791a.resolveService(nsdServiceInfo, new C14082a());
            } else {
                Log.i("MagicLoginNsdHelperClient", "onServiceFound, but service name is mismatch (possibly an unrelated device): " + nsdServiceInfo.toString());
            }
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onServiceLost(NsdServiceInfo nsdServiceInfo) {
            C5259q.this.m24333d(nsdServiceInfo);
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onStartDiscoveryFailed(String str, int i10) {
            Log.e("MagicLoginNsdHelperClient", "Fail when StartDiscovery: " + i10);
            C5259q.this.f20791a.stopServiceDiscovery(this);
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onStopDiscoveryFailed(String str, int i10) {
            Log.e("MagicLoginNsdHelperClient", "Fail when StopDiscovery: " + i10);
            C5259q.this.f20791a.stopServiceDiscovery(this);
        }
    }

    public C5259q(Application application) {
        this.f20791a = (NsdManager) application.getSystemService("servicediscovery");
        this.f20795e = new WeakReference<>(application);
    }

    /* JADX INFO: renamed from: c */
    public final void m24332c() {
        this.f20794d = new a();
    }

    /* JADX INFO: renamed from: d */
    public void m24333d(NsdServiceInfo nsdServiceInfo) {
        this.f20792b.remove(nsdServiceInfo.getServiceName());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C0213a.m706l(), C0213a.m702h());
            jSONObject.put(C0213a.m701g(), nsdServiceInfo.getServiceName());
            MessageBus messageBus = MessageBus.getInstance();
            if (messageBus != null) {
                messageBus.publish(C0213a.m707m(), jSONObject);
            } else {
                Log.e("MagicLoginNsdHelperClient", "Magic Login could not find message bus on EndpointLost");
            }
        } catch (JSONException e10) {
            Log.e("MagicLoginNsdHelperClient", "JSONException while onServiceLost: " + e10.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public void m24334e(NsdServiceInfo nsdServiceInfo) {
        this.f20792b.put(nsdServiceInfo.getServiceName(), nsdServiceInfo);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C0213a.m706l(), C0213a.m700f());
            jSONObject.put(C0213a.m701g(), nsdServiceInfo.getServiceName());
            String strM703i = C0213a.m703i();
            byte[] bArr = nsdServiceInfo.getAttributes().get(C0213a.m703i());
            Charset charset = StandardCharsets.UTF_8;
            jSONObject.put(strM703i, new String(bArr, charset));
            jSONObject.put(C0213a.m704j(), new String(nsdServiceInfo.getAttributes().get(C0213a.m704j()), charset));
            MessageBus messageBus = MessageBus.getInstance();
            if (messageBus != null) {
                messageBus.publish(C0213a.m707m(), jSONObject);
            } else {
                Log.e("MagicLoginNsdHelperClient", "Magic Login could not find message bus on EndpointFound");
            }
        } catch (IllegalArgumentException e10) {
            Log.e("MagicLoginNsdHelperClient", "IllegalArgumentException while sending EndpointFound: " + e10.toString());
        } catch (JSONException e11) {
            Log.e("MagicLoginNsdHelperClient", "JSONException while sending EndpointFound: " + e11.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m24335f() {
        if (this.f20793c == C5258p.b.ACTIVE) {
            m24340k();
            this.f20793c = C5258p.b.PAUSED;
        }
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m24336g(String str, String str2, String str3) {
        try {
            try {
                NsdServiceInfo nsdServiceInfo = this.f20792b.get(str);
                if (nsdServiceInfo == null) {
                    Log.e("MagicLoginNsdHelperClient", "Service info not found for endpoint: " + str);
                    return;
                }
                int port = nsdServiceInfo.getPort();
                String hostAddress = nsdServiceInfo.getHost().getHostAddress();
                String string = BuildConfig.FLAVOR;
                if (this.f20795e.get() != null) {
                    string = Settings.Secure.getString(this.f20795e.get().getContentResolver(), "bluetooth_name");
                } else {
                    Log.e("MagicLoginNsdHelperClient", "weakApplication is null");
                }
                C5261s.m24350a(hostAddress, port, str2, str3, string);
            } catch (IllegalStateException e10) {
                Log.e("MagicLoginNsdHelperClient", "IllegalStateException in requestConnection: " + e10.toString());
            }
        } catch (IllegalArgumentException e11) {
            Log.e("MagicLoginNsdHelperClient", "IllegalArgumentException in requestConnection: " + e11.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m24337h() {
        try {
            if (this.f20793c == C5258p.b.PAUSED) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(C0213a.m706l(), C0213a.m696b());
                    MessageBus messageBus = MessageBus.getInstance();
                    if (messageBus != null) {
                        messageBus.publish(C0213a.m707m(), jSONObject);
                    } else {
                        Log.e("MagicLoginNsdHelperClient", "Magic Login could not find message bus on clearDeviceList");
                    }
                } catch (JSONException e10) {
                    Log.e("MagicLoginNsdHelperClient", "JSONException while resumeDiscovery: " + e10.toString());
                }
                m24339j();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m24338i(C5258p.b bVar) {
        this.f20793c = bVar;
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m24339j() {
        try {
            if (this.f20793c != C5258p.b.ACTIVE) {
                this.f20792b.clear();
                try {
                    try {
                        if (this.f20794d == null) {
                            m24332c();
                        }
                        this.f20791a.discoverServices("_scpi-raw._tcp.", 1, this.f20794d);
                    } catch (IllegalStateException e10) {
                        Log.e("MagicLoginNsdHelperClient", "IllegalStateException while starting discovery: " + e10.toString());
                    }
                } catch (IllegalArgumentException e11) {
                    Log.e("MagicLoginNsdHelperClient", "IllegalArgumentException while starting discovery: " + e11.toString());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m24340k() {
        NsdManager.DiscoveryListener discoveryListener;
        if (this.f20793c == C5258p.b.ACTIVE && (discoveryListener = this.f20794d) != null) {
            try {
                try {
                    this.f20791a.stopServiceDiscovery(discoveryListener);
                } catch (IllegalArgumentException e10) {
                    Log.e("MagicLoginNsdHelperClient", "IllegalArgumentException while stopping discovery: " + e10.toString());
                }
            } catch (IllegalStateException e11) {
                Log.e("MagicLoginNsdHelperClient", "IllegalStateException while stopping discovery: " + e11.toString());
            }
        }
    }
}
