package p235k2;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: k2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6949d {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f27394a;

    /* JADX INFO: renamed from: b */
    public static final Field f27395b;

    /* JADX INFO: renamed from: c */
    public static final Field f27396c;

    /* JADX INFO: renamed from: d */
    public static final Method f27397d;

    /* JADX INFO: renamed from: e */
    public static final Method f27398e;

    /* JADX INFO: renamed from: f */
    public static final Method f27399f;

    /* JADX INFO: renamed from: g */
    public static final Handler f27400g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k2.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f27401a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f27402b;

        public a(d dVar, Object obj) {
            this.f27401a = dVar;
            this.f27402b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27401a.f27407a = this.f27402b;
        }
    }

    /* JADX INFO: renamed from: k2.d$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Application f27403a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ d f27404b;

        public b(Application application, d dVar) {
            this.f27403a = application;
            this.f27404b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27403a.unregisterActivityLifecycleCallbacks(this.f27404b);
        }
    }

    /* JADX INFO: renamed from: k2.d$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f27405a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f27406b;

        public c(Object obj, Object obj2) {
            this.f27405a = obj;
            this.f27406b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = C6949d.f27397d;
                if (method != null) {
                    method.invoke(this.f27405a, this.f27406b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    C6949d.f27398e.invoke(this.f27405a, this.f27406b, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th2) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th2);
            }
        }
    }

    /* JADX INFO: renamed from: k2.d$d */
    public static final class d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a */
        public Object f27407a;

        /* JADX INFO: renamed from: b */
        public Activity f27408b;

        /* JADX INFO: renamed from: c */
        public final int f27409c;

        /* JADX INFO: renamed from: d */
        public boolean f27410d = false;

        /* JADX INFO: renamed from: e */
        public boolean f27411e = false;

        /* JADX INFO: renamed from: f */
        public boolean f27412f = false;

        public d(Activity activity) {
            this.f27408b = activity;
            this.f27409c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f27408b == activity) {
                this.f27408b = null;
                this.f27411e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f27411e || this.f27412f || this.f27410d || !C6949d.m29131h(this.f27407a, this.f27409c, activity)) {
                return;
            }
            this.f27412f = true;
            this.f27407a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f27408b == activity) {
                this.f27410d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> clsM29124a = m29124a();
        f27394a = clsM29124a;
        f27395b = m29125b();
        f27396c = m29129f();
        f27397d = m29127d(clsM29124a);
        f27398e = m29126c(clsM29124a);
        f27399f = m29128e(clsM29124a);
    }

    /* JADX INFO: renamed from: a */
    public static Class<?> m29124a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Field m29125b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Method m29126c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Method m29127d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Method m29128e(Class<?> cls) {
        if (m29130g() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static Field m29129f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m29130g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m29131h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f27396c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f27400g.postAtFrontOfQueue(new c(f27395b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th2) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m29132i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (m29130g() && f27399f == null) {
            return false;
        }
        if (f27398e == null && f27397d == null) {
            return false;
        }
        try {
            Object obj2 = f27396c.get(activity);
            if (obj2 == null || (obj = f27395b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            f27400g.post(new a(dVar, obj2));
            try {
                if (m29130g()) {
                    Method method = f27399f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f27400g.post(new b(application, dVar));
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
