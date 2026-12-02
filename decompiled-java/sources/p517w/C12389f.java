package p517w;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import p035c.InterfaceC1428a;
import p035c.InterfaceC1429b;

/* JADX INFO: renamed from: w.f */
/* JADX INFO: loaded from: classes.dex */
public final class C12389f {

    /* JADX INFO: renamed from: a */
    public final Object f45562a = new Object();

    /* JADX INFO: renamed from: b */
    public final InterfaceC1429b f45563b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1428a f45564c;

    /* JADX INFO: renamed from: d */
    public final ComponentName f45565d;

    /* JADX INFO: renamed from: e */
    public final PendingIntent f45566e;

    public C12389f(InterfaceC1429b interfaceC1429b, InterfaceC1428a interfaceC1428a, ComponentName componentName, PendingIntent pendingIntent) {
        this.f45563b = interfaceC1429b;
        this.f45564c = interfaceC1428a;
        this.f45565d = componentName;
        this.f45566e = pendingIntent;
    }

    /* JADX INFO: renamed from: a */
    public final void m47821a(Bundle bundle) {
        PendingIntent pendingIntent = this.f45566e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m47822b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        m47821a(bundle2);
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m47823c(Uri uri) {
        Bundle bundle = new Bundle();
        if (uri != null) {
            bundle.putParcelable("target_origin", uri);
        }
        if (this.f45566e != null) {
            m47821a(bundle);
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public IBinder m47824d() {
        return this.f45564c.asBinder();
    }

    /* JADX INFO: renamed from: e */
    public ComponentName m47825e() {
        return this.f45565d;
    }

    /* JADX INFO: renamed from: f */
    public PendingIntent m47826f() {
        return this.f45566e;
    }

    /* JADX INFO: renamed from: g */
    public int m47827g(String str, Bundle bundle) {
        int iMo7695B0;
        Bundle bundleM47822b = m47822b(bundle);
        synchronized (this.f45562a) {
            try {
                try {
                    iMo7695B0 = this.f45563b.mo7695B0(this.f45564c, str, bundleM47822b);
                } catch (RemoteException unused) {
                    return -2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iMo7695B0;
    }

    /* JADX INFO: renamed from: h */
    public boolean m47828h(Uri uri) {
        return m47829i(uri, null, new Bundle());
    }

    /* JADX INFO: renamed from: i */
    public boolean m47829i(Uri uri, Uri uri2, Bundle bundle) {
        try {
            Bundle bundleM47823c = m47823c(uri2);
            if (bundleM47823c == null) {
                return this.f45563b.mo7700r1(this.f45564c, uri);
            }
            bundle.putAll(bundleM47823c);
            return this.f45563b.mo7698m2(this.f45564c, uri, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
