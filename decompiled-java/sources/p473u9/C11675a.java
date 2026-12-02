package p473u9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p329o9.C9177s;
import p329o9.InterfaceC9182t1;
import p501v9.C12007m;
import p555x9.C12811c;

/* JADX INFO: renamed from: u9.a */
/* JADX INFO: loaded from: classes.dex */
public class C11675a {

    /* JADX INFO: renamed from: b */
    public static final Object f42803b = new Object();

    /* JADX INFO: renamed from: c */
    public static volatile C11675a f42804c;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConcurrentHashMap f42805a = new ConcurrentHashMap();

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C11675a m45254b() {
        if (f42804c == null) {
            synchronized (f42803b) {
                try {
                    if (f42804c == null) {
                        f42804c = new C11675a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C11675a c11675a = f42804c;
        C9177s.m37507l(c11675a);
        return c11675a;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m45255f(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof InterfaceC9182t1);
    }

    /* JADX INFO: renamed from: g */
    public static void m45256g(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m45257h(Context context, Intent intent, ServiceConnection serviceConnection, int i10, Executor executor) {
        if (executor == null) {
            executor = null;
        }
        return (!C12007m.m46562i() || executor == null) ? context.bindService(intent, serviceConnection, i10) : context.bindService(intent, i10, executor, serviceConnection);
    }

    /* JADX INFO: renamed from: a */
    public boolean m45258a(@NonNull Context context, @NonNull Intent intent, @NonNull ServiceConnection serviceConnection, int i10) {
        return m45261e(context, context.getClass().getName(), intent, serviceConnection, i10, true, null);
    }

    /* JADX INFO: renamed from: c */
    public void m45259c(@NonNull Context context, @NonNull ServiceConnection serviceConnection) {
        if (m45255f(serviceConnection)) {
            ConcurrentHashMap concurrentHashMap = this.f42805a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    m45256g(context, (ServiceConnection) concurrentHashMap.get(serviceConnection));
                    return;
                } finally {
                    this.f42805a.remove(serviceConnection);
                }
            }
        }
        m45256g(context, serviceConnection);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m45260d(@NonNull Context context, @NonNull String str, @NonNull Intent intent, @NonNull ServiceConnection serviceConnection, int i10, Executor executor) {
        return m45261e(context, str, intent, serviceConnection, 4225, true, executor);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m45261e(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i10, boolean z10, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C12811c.m49091a(context).m49086c(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!m45255f(serviceConnection)) {
            return m45257h(context, intent, serviceConnection, i10, executor);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) this.f42805a.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean zM45257h = m45257h(context, intent, serviceConnection, i10, executor);
            if (zM45257h) {
                return zM45257h;
            }
            this.f42805a.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th2) {
            this.f42805a.remove(serviceConnection, serviceConnection);
            throw th2;
        }
    }
}
