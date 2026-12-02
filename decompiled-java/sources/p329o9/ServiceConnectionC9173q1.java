package p329o9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p242k9.C7038b;
import p473u9.C11675a;
import p501v9.C12014t;

/* JADX INFO: renamed from: o9.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC9173q1 implements ServiceConnection, InterfaceC9182t1 {

    /* JADX INFO: renamed from: a */
    public final Map f34926a;

    /* JADX INFO: renamed from: b */
    public int f34927b;

    /* JADX INFO: renamed from: c */
    public boolean f34928c;

    /* JADX INFO: renamed from: d */
    public IBinder f34929d;

    /* JADX INFO: renamed from: e */
    public final C9170p1 f34930e;

    /* JADX INFO: renamed from: f */
    public ComponentName f34931f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9179s1 f34932g;

    public ServiceConnectionC9173q1(C9179s1 c9179s1, C9170p1 c9170p1) {
        Objects.requireNonNull(c9179s1);
        this.f34932g = c9179s1;
        this.f34930e = c9170p1;
        this.f34926a = new HashMap();
        this.f34927b = 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m37484a(String str) {
        C9170p1 c9170p1 = this.f34930e;
        C9179s1 c9179s1 = this.f34932g;
        c9179s1.m37516h().removeMessages(1, c9170p1);
        c9179s1.m37517i().m45259c(c9179s1.m37515g(), this);
        this.f34928c = false;
        this.f34927b = 2;
    }

    /* JADX INFO: renamed from: b */
    public final void m37485b(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f34926a.put(serviceConnection, serviceConnection2);
    }

    /* JADX INFO: renamed from: c */
    public final void m37486c(ServiceConnection serviceConnection, String str) {
        this.f34926a.remove(serviceConnection);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m37487d() {
        return this.f34928c;
    }

    /* JADX INFO: renamed from: e */
    public final int m37488e() {
        return this.f34927b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m37489f(ServiceConnection serviceConnection) {
        return this.f34926a.containsKey(serviceConnection);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m37490g() {
        return this.f34926a.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public final IBinder m37491h() {
        return this.f34929d;
    }

    /* JADX INFO: renamed from: i */
    public final ComponentName m37492i() {
        return this.f34931f;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C7038b m37493j(String str, Executor executor) throws Throwable {
        try {
            Intent intentM37401a = C9134d1.m37401a(this.f34932g.m37515g(), this.f34930e);
            this.f34927b = 3;
            StrictMode.VmPolicy vmPolicyM46575a = C12014t.m46575a();
            try {
                C9179s1 c9179s1 = this.f34932g;
                C11675a c11675aM37517i = c9179s1.m37517i();
                Context contextM37515g = c9179s1.m37515g();
                C9170p1 c9170p1 = this.f34930e;
                try {
                    boolean zM45260d = c11675aM37517i.m45260d(contextM37515g, str, intentM37401a, this, 4225, executor);
                    this.f34928c = zM45260d;
                    if (zM45260d) {
                        c9179s1.m37516h().sendMessageDelayed(c9179s1.m37516h().obtainMessage(1, c9170p1), c9179s1.m37518j());
                        C7038b c7038b = C7038b.f27699k;
                        StrictMode.setVmPolicy(vmPolicyM46575a);
                        return c7038b;
                    }
                    this.f34927b = 2;
                    try {
                        c9179s1.m37517i().m45259c(c9179s1.m37515g(), this);
                    } catch (IllegalArgumentException unused) {
                    }
                    C7038b c7038b2 = new C7038b(16);
                    StrictMode.setVmPolicy(vmPolicyM46575a);
                    return c7038b2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    StrictMode.setVmPolicy(vmPolicyM46575a);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (C9128b1 e10) {
            return e10.f34823a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C9179s1 c9179s1 = this.f34932g;
        synchronized (c9179s1.m37514f()) {
            try {
                c9179s1.m37516h().removeMessages(1, this.f34930e);
                this.f34929d = iBinder;
                this.f34931f = componentName;
                Iterator it = this.f34926a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f34927b = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C9179s1 c9179s1 = this.f34932g;
        synchronized (c9179s1.m37514f()) {
            try {
                c9179s1.m37516h().removeMessages(1, this.f34930e);
                this.f34929d = null;
                this.f34931f = componentName;
                Iterator it = this.f34926a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f34927b = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
