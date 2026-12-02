package fm;

import android.app.Application;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import java.lang.ref.WeakReference;
import p016an.C0213a;

/* JADX INFO: renamed from: fm.r */
/* JADX INFO: loaded from: classes2.dex */
public class C5260r {

    /* JADX INFO: renamed from: a */
    public NsdManager.RegistrationListener f20798a;

    /* JADX INFO: renamed from: b */
    public C5263u f20799b;

    /* JADX INFO: renamed from: c */
    public final NsdManager f20800c;

    /* JADX INFO: renamed from: d */
    public C5258p.b f20801d = C5258p.b.INACTIVE;

    /* JADX INFO: renamed from: e */
    public final WeakReference<Application> f20802e;

    /* JADX INFO: renamed from: fm.r$a */
    public class a implements NsdManager.RegistrationListener {
        public a() {
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i10) {
            Log.e("MagicLoginNsdHelperServer", "Exception while handling registration: " + i10);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
            C5260r.this.m24347g(C5258p.b.ACTIVE);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
            C5260r c5260r = C5260r.this;
            if (c5260r.f20801d == C5258p.b.ACTIVE) {
                C5258p.b bVar = C5258p.b.INACTIVE;
                c5260r.f20801d = bVar;
                c5260r.m24347g(bVar);
            }
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i10) {
            Log.e("MagicLoginNsdHelperServer", "Exception while handling unregistration: " + i10);
        }
    }

    public C5260r(Application application) {
        this.f20800c = (NsdManager) application.getSystemService("servicediscovery");
        this.f20802e = new WeakReference<>(application);
    }

    /* JADX INFO: renamed from: b */
    public final void m24342b() {
        this.f20798a = new a();
    }

    /* JADX INFO: renamed from: c */
    public final void m24343c() {
        this.f20799b = new C5263u();
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m24344d() {
        if (this.f20801d == C5258p.b.ACTIVE) {
            m24349i();
            this.f20801d = C5258p.b.PAUSED;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m24345e(int i10) {
        String string;
        NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
        if (this.f20802e.get() != null) {
            string = Settings.Secure.getString(this.f20802e.get().getContentResolver(), "bluetooth_name");
        } else {
            Log.e("MagicLoginNsdHelperServer", "weakApplication is null");
            string = BuildConfig.FLAVOR;
        }
        nsdServiceInfo.setServiceName("Roblox-Magic-Login");
        nsdServiceInfo.setServiceType("_scpi-raw._tcp");
        nsdServiceInfo.setPort(i10);
        nsdServiceInfo.setAttribute(C0213a.m704j(), Build.MODEL);
        nsdServiceInfo.setAttribute(C0213a.m703i(), string);
        this.f20800c.registerService(nsdServiceInfo, 1, this.f20798a);
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m24346f() {
        if (this.f20801d == C5258p.b.PAUSED) {
            m24348h();
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m24347g(C5258p.b bVar) {
        this.f20801d = bVar;
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m24348h() {
        try {
            if (this.f20801d != C5258p.b.ACTIVE) {
                try {
                    if (this.f20799b == null) {
                        m24343c();
                    }
                    if (this.f20798a == null) {
                        m24342b();
                    }
                    this.f20799b.m24354d();
                    m24345e(this.f20799b.m24352b());
                } catch (IllegalArgumentException e10) {
                    Log.e("MagicLoginNsdHelperServer", "IllegalArgumentException while handling startAdvertising: " + e10.toString());
                    m24349i();
                } catch (IllegalStateException e11) {
                    Log.e("MagicLoginNsdHelperServer", "IllegalStateException while handling startAdvertising: " + e11.toString());
                    m24349i();
                } catch (SecurityException e12) {
                    Log.e("MagicLoginNsdHelperServer", "SecurityException while handling startAdvertising: " + e12.toString());
                    m24349i();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050 A[Catch: all -> 0x0011, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:15:0x0017, B:16:0x0032, B:17:0x004c, B:19:0x0050), top: B:24:0x0001, inners: #1, #2 }] */
    /* JADX INFO: renamed from: i */
    public synchronized void m24349i() {
        C5263u c5263u;
        NsdManager.RegistrationListener registrationListener;
        if (this.f20801d != C5258p.b.ACTIVE || (registrationListener = this.f20798a) == null) {
            c5263u = this.f20799b;
            if (c5263u != null) {
                c5263u.m24355e();
            }
        } else {
            try {
                try {
                    this.f20800c.unregisterService(registrationListener);
                } catch (IllegalArgumentException e10) {
                    Log.e("MagicLoginNsdHelperServer", "IllegalArgumentException while handling stopAdvertising: " + e10.toString());
                }
            } catch (IllegalStateException e11) {
                Log.e("MagicLoginNsdHelperServer", "IllegalStateException while handling stopAdvertising: " + e11.toString());
            }
            c5263u = this.f20799b;
            if (c5263u != null) {
                c5263u.m24355e();
            }
        }
        throw th;
    }
}
