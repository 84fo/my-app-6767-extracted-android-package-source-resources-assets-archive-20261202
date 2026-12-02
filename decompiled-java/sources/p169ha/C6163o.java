package p169ha;

import android.app.Activity;
import android.app.Application;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p329o9.C9177s;
import p354p1.C9880t;
import p457tb.C11294l;

/* JADX INFO: renamed from: ha.o */
/* JADX INFO: loaded from: classes.dex */
public final class C6163o {

    /* JADX INFO: renamed from: g */
    public static final AtomicReference f23515g = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public final Application f23516a;

    /* JADX INFO: renamed from: e */
    public WeakReference f23520e;

    /* JADX INFO: renamed from: b */
    public final Application.ActivityLifecycleCallbacks f23517b = new C6162n(this, null);

    /* JADX INFO: renamed from: c */
    public final Object f23518c = new Object();

    /* JADX INFO: renamed from: d */
    public final Set f23519d = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: f */
    public boolean f23521f = false;

    public C6163o(Application application) {
        this.f23516a = application;
    }

    /* JADX INFO: renamed from: a */
    public static C6163o m26765a(Application application) {
        C9177s.m37507l(application);
        AtomicReference atomicReference = f23515g;
        C6163o c6163o = (C6163o) atomicReference.get();
        if (c6163o != null) {
            return c6163o;
        }
        C9880t.m39450a(atomicReference, null, new C6163o(application));
        return (C6163o) atomicReference.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m26766b() {
        synchronized (this.f23518c) {
            try {
                if (!this.f23521f) {
                    this.f23516a.registerActivityLifecycleCallbacks(this.f23517b);
                    this.f23521f = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m26767c(final InterfaceC6160l interfaceC6160l) {
        C9177s.m37507l(interfaceC6160l);
        synchronized (this.f23518c) {
            this.f23519d.add(interfaceC6160l);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m26769e(interfaceC6160l);
        } else {
            C11294l.f41652a.execute(new Runnable() { // from class: ha.m
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f23512a.m26769e(interfaceC6160l);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final Activity m26768d() {
        Activity activity;
        synchronized (this.f23518c) {
            WeakReference weakReference = this.f23520e;
            activity = weakReference == null ? null : (Activity) weakReference.get();
        }
        return activity;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m26770f(Activity activity) {
        C9177s.m37507l(activity);
        synchronized (this.f23518c) {
            try {
                if (m26768d() == activity) {
                    return;
                }
                this.f23520e = new WeakReference(activity);
                Iterator it = this.f23519d.iterator();
                while (it.hasNext()) {
                    ((InterfaceC6160l) it.next()).mo26755a(activity);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m26771g(Activity activity) {
        synchronized (this.f23518c) {
            try {
                WeakReference weakReference = this.f23520e;
                if (weakReference == null) {
                    return;
                }
                if (weakReference.get() == activity) {
                    this.f23520e = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void m26769e(InterfaceC6160l interfaceC6160l) {
        Activity activityM26768d = m26768d();
        if (activityM26768d == null) {
            return;
        }
        interfaceC6160l.mo26755a(activityM26768d);
    }
}
