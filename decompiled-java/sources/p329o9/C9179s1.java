package p329o9;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import p101eb.HandlerC4173p;
import p242k9.C7038b;
import p473u9.C11675a;

/* JADX INFO: renamed from: o9.s1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9179s1 extends AbstractC9150j {

    /* JADX INFO: renamed from: g */
    public final HashMap f34939g = new HashMap();

    /* JADX INFO: renamed from: h */
    public final Context f34940h;

    /* JADX INFO: renamed from: i */
    public volatile Handler f34941i;

    /* JADX INFO: renamed from: j */
    public final C9176r1 f34942j;

    /* JADX INFO: renamed from: k */
    public final C11675a f34943k;

    /* JADX INFO: renamed from: l */
    public final long f34944l;

    /* JADX INFO: renamed from: m */
    public final long f34945m;

    /* JADX INFO: renamed from: n */
    public volatile Executor f34946n;

    public C9179s1(Context context, Looper looper, Executor executor) {
        C9176r1 c9176r1 = new C9176r1(this, null);
        this.f34942j = c9176r1;
        this.f34940h = context.getApplicationContext();
        this.f34941i = new HandlerC4173p(looper, c9176r1);
        this.f34943k = C11675a.m45254b();
        this.f34944l = 5000L;
        this.f34945m = 300000L;
        this.f34946n = executor;
    }

    @Override // p329o9.AbstractC9150j
    /* JADX INFO: renamed from: c */
    public final C7038b mo37454c(C9170p1 c9170p1, ServiceConnection serviceConnection, String str, Executor executor) {
        C7038b c7038bM37493j;
        C9177s.m37508m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f34939g;
        synchronized (map) {
            try {
                ServiceConnectionC9173q1 serviceConnectionC9173q1 = (ServiceConnectionC9173q1) map.get(c9170p1);
                if (executor == null) {
                    executor = this.f34946n;
                }
                if (serviceConnectionC9173q1 == null) {
                    serviceConnectionC9173q1 = new ServiceConnectionC9173q1(this, c9170p1);
                    serviceConnectionC9173q1.m37485b(serviceConnection, serviceConnection, str);
                    c7038bM37493j = serviceConnectionC9173q1.m37493j(str, executor);
                    map.put(c9170p1, serviceConnectionC9173q1);
                } else {
                    this.f34941i.removeMessages(0, c9170p1);
                    if (serviceConnectionC9173q1.m37489f(serviceConnection)) {
                        String string = c9170p1.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    serviceConnectionC9173q1.m37485b(serviceConnection, serviceConnection, str);
                    int iM37488e = serviceConnectionC9173q1.m37488e();
                    if (iM37488e == 1) {
                        serviceConnection.onServiceConnected(serviceConnectionC9173q1.m37492i(), serviceConnectionC9173q1.m37491h());
                    } else if (iM37488e == 2) {
                        c7038bM37493j = serviceConnectionC9173q1.m37493j(str, executor);
                    }
                    c7038bM37493j = null;
                }
                if (serviceConnectionC9173q1.m37487d()) {
                    return C7038b.f27699k;
                }
                if (c7038bM37493j == null) {
                    c7038bM37493j = new C7038b(-1);
                }
                return c7038bM37493j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p329o9.AbstractC9150j
    /* JADX INFO: renamed from: e */
    public final void mo37456e(C9170p1 c9170p1, ServiceConnection serviceConnection, String str) {
        C9177s.m37508m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f34939g;
        synchronized (map) {
            try {
                ServiceConnectionC9173q1 serviceConnectionC9173q1 = (ServiceConnectionC9173q1) map.get(c9170p1);
                if (serviceConnectionC9173q1 == null) {
                    String string = c9170p1.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!serviceConnectionC9173q1.m37489f(serviceConnection)) {
                    String string2 = c9170p1.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                serviceConnectionC9173q1.m37486c(serviceConnection, str);
                if (serviceConnectionC9173q1.m37490g()) {
                    this.f34941i.sendMessageDelayed(this.f34941i.obtainMessage(0, c9170p1), this.f34944l);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ HashMap m37514f() {
        return this.f34939g;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Context m37515g() {
        return this.f34940h;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Handler m37516h() {
        return this.f34941i;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C11675a m37517i() {
        return this.f34943k;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long m37518j() {
        return this.f34945m;
    }
}
