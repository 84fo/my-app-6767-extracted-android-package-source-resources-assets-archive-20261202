package p291m9;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p501v9.C12008n;

/* JADX INFO: renamed from: m9.c */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C7912c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e */
    public static final ComponentCallbacks2C7912c f29896e = new ComponentCallbacks2C7912c();

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f29897a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f29898b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    public final ArrayList f29899c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public boolean f29900d = false;

    /* JADX INFO: renamed from: m9.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo26833a(boolean z10);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static ComponentCallbacks2C7912c m32431b() {
        return f29896e;
    }

    /* JADX INFO: renamed from: c */
    public static void m32432c(@NonNull Application application) {
        ComponentCallbacks2C7912c componentCallbacks2C7912c = f29896e;
        synchronized (componentCallbacks2C7912c) {
            try {
                if (!componentCallbacks2C7912c.f29900d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C7912c);
                    application.registerComponentCallbacks(componentCallbacks2C7912c);
                    componentCallbacks2C7912c.f29900d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32433a(@NonNull a aVar) {
        synchronized (f29896e) {
            this.f29899c.add(aVar);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m32434d() {
        return this.f29897a.get();
    }

    /* JADX INFO: renamed from: e */
    public boolean m32435e(boolean z10) {
        AtomicBoolean atomicBoolean = this.f29898b;
        if (!atomicBoolean.get()) {
            if (C12008n.m46566b()) {
                return z10;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f29897a.set(true);
            }
        }
        return m32434d();
    }

    /* JADX INFO: renamed from: f */
    public final void m32436f(boolean z10) {
        synchronized (f29896e) {
            try {
                ArrayList arrayList = this.f29899c;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((a) obj).mo26833a(z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f29898b;
        boolean zCompareAndSet = this.f29897a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m32436f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity activity) {
        AtomicBoolean atomicBoolean = this.f29898b;
        boolean zCompareAndSet = this.f29897a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m32436f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f29897a.compareAndSet(false, true)) {
            this.f29898b.set(true);
            m32436f(true);
        }
    }
}
