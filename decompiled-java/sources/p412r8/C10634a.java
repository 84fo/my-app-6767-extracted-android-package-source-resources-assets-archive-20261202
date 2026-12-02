package p412r8;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p242k9.C7046f;
import p242k9.C7048g;
import p242k9.ServiceConnectionC7036a;
import p329o9.C9177s;
import p473u9.C11675a;
import va.AbstractBinderC12020e;
import va.InterfaceC12021f;

/* JADX INFO: renamed from: r8.a */
/* JADX INFO: loaded from: classes.dex */
public class C10634a {

    /* JADX INFO: renamed from: a */
    public ServiceConnectionC7036a f39623a;

    /* JADX INFO: renamed from: b */
    public InterfaceC12021f f39624b;

    /* JADX INFO: renamed from: c */
    public boolean f39625c;

    /* JADX INFO: renamed from: d */
    public final Object f39626d = new Object();

    /* JADX INFO: renamed from: e */
    public C10636c f39627e;

    /* JADX INFO: renamed from: f */
    public final Context f39628f;

    /* JADX INFO: renamed from: g */
    public final long f39629g;

    /* JADX INFO: renamed from: r8.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f39630a;

        /* JADX INFO: renamed from: b */
        public final boolean f39631b;

        @Deprecated
        public a(String str, boolean z10) {
            this.f39630a = str;
            this.f39631b = z10;
        }

        /* JADX INFO: renamed from: a */
        public String m42015a() {
            return this.f39630a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m42016b() {
            return this.f39631b;
        }

        @NonNull
        public String toString() {
            String str = this.f39630a;
            boolean z10 = this.f39631b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(z10);
            return sb2.toString();
        }
    }

    @VisibleForTesting
    public C10634a(@NonNull Context context, long j10, boolean z10, boolean z11) {
        Context applicationContext;
        C9177s.m37507l(context);
        if (z10 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f39628f = context;
        this.f39625c = false;
        this.f39629g = j10;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m42008a(@NonNull Context context) {
        C10634a c10634a = new C10634a(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c10634a.m42011d(false);
            a aVarM42013f = c10634a.m42013f(-1);
            c10634a.m42012e(aVarM42013f, true, 0.0f, SystemClock.elapsedRealtime() - jElapsedRealtime, BuildConfig.FLAVOR, null);
            c10634a.m42010c();
            return aVarM42013f;
        } catch (Throwable th2) {
            try {
                c10634a.m42012e(null, true, 0.0f, -1L, BuildConfig.FLAVOR, th2);
                throw th2;
            } catch (Throwable th3) {
                c10634a.m42010c();
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m42009b(boolean z10) {
    }

    /* JADX INFO: renamed from: c */
    public final void m42010c() {
        C9177s.m37506k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f39628f == null || this.f39623a == null) {
                    return;
                }
                try {
                    if (this.f39625c) {
                        C11675a.m45254b().m45259c(this.f39628f, this.f39623a);
                    }
                } catch (Throwable th2) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th2);
                }
                this.f39625c = false;
                this.f39624b = null;
                this.f39623a = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: d */
    public final void m42011d(boolean z10) {
        C9177s.m37506k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f39625c) {
                    m42010c();
                }
                Context context = this.f39628f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iMo29541h = C7046f.m29562f().mo29541h(context, 12451000);
                    if (iMo29541h != 0 && iMo29541h != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC7036a serviceConnectionC7036a = new ServiceConnectionC7036a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!C11675a.m45254b().m45258a(context, intent, serviceConnectionC7036a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f39623a = serviceConnectionC7036a;
                        try {
                            this.f39624b = AbstractBinderC12020e.m46582r2(serviceConnectionC7036a.m29522a(10000L, TimeUnit.MILLISECONDS));
                            this.f39625c = true;
                            if (z10) {
                                m42014g();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } catch (Throwable th3) {
                        throw new IOException(th3);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new C7048g(9);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: e */
    public final boolean m42012e(a aVar, boolean z10, float f10, long j10, String str, Throwable th2) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (aVar != null) {
            map.put("limit_ad_tracking", true != aVar.m42016b() ? "0" : "1");
            String strM42015a = aVar.m42015a();
            if (strM42015a != null) {
                map.put("ad_id_size", Integer.toString(strM42015a.length()));
            }
        }
        if (th2 != null) {
            map.put("error", th2.getClass().getName());
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j10));
        new C10635b(this, map).start();
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final a m42013f(int i10) {
        a aVar;
        C9177s.m37506k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f39625c) {
                    synchronized (this.f39626d) {
                        C10636c c10636c = this.f39627e;
                        if (c10636c == null || !c10636c.f39636d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        m42011d(false);
                        if (!this.f39625c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                C9177s.m37507l(this.f39623a);
                C9177s.m37507l(this.f39624b);
                try {
                    aVar = new a(this.f39624b.zzc(), this.f39624b.mo46581D(true));
                } catch (RemoteException e11) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m42014g();
        return aVar;
    }

    public final void finalize() throws Throwable {
        m42010c();
        super.finalize();
    }

    /* JADX INFO: renamed from: g */
    public final void m42014g() {
        synchronized (this.f39626d) {
            C10636c c10636c = this.f39627e;
            if (c10636c != null) {
                c10636c.f39635c.countDown();
                try {
                    this.f39627e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j10 = this.f39629g;
            if (j10 > 0) {
                this.f39627e = new C10636c(this, j10);
            }
        }
    }
}
