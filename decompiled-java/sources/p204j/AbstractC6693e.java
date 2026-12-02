package p204j;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import p235k2.C6950e;
import p467u2.C11587j;
import p519w1.C12397b;

/* JADX INFO: renamed from: j.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6693e {

    /* JADX INFO: renamed from: a */
    public static c f25692a = new c(new d());

    /* JADX INFO: renamed from: b */
    public static int f25693b = -100;

    /* JADX INFO: renamed from: c */
    public static C11587j f25694c = null;

    /* JADX INFO: renamed from: d */
    public static C11587j f25695d = null;

    /* JADX INFO: renamed from: e */
    public static Boolean f25696e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f25697f = false;

    /* JADX INFO: renamed from: g */
    public static final C12397b<WeakReference<AbstractC6693e>> f25698g = new C12397b<>();

    /* JADX INFO: renamed from: h */
    public static final Object f25699h = new Object();

    /* JADX INFO: renamed from: i */
    public static final Object f25700i = new Object();

    /* JADX INFO: renamed from: j.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static LocaleList m28352a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: renamed from: j.e$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static LocaleList m28353a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        /* JADX INFO: renamed from: b */
        public static void m28354b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: j.e$c */
    public static class c implements Executor {

        /* JADX INFO: renamed from: a */
        public final Object f25701a = new Object();

        /* JADX INFO: renamed from: b */
        public final Queue<Runnable> f25702b = new ArrayDeque();

        /* JADX INFO: renamed from: c */
        public final Executor f25703c;

        /* JADX INFO: renamed from: d */
        public Runnable f25704d;

        public c(Executor executor) {
            this.f25703c = executor;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m28355b(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.m28356c();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m28356c() {
            synchronized (this.f25701a) {
                try {
                    Runnable runnablePoll = this.f25702b.poll();
                    this.f25704d = runnablePoll;
                    if (runnablePoll != null) {
                        this.f25703c.execute(runnablePoll);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f25701a) {
                try {
                    this.f25702b.add(new Runnable() { // from class: j.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC6693e.c.m28355b(this.f25705a, runnable);
                        }
                    });
                    if (this.f25704d == null) {
                        m28356c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j.e$d */
    public static class d implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m28314D(@NonNull AbstractC6693e abstractC6693e) {
        synchronized (f25699h) {
            m28315E(abstractC6693e);
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m28315E(@NonNull AbstractC6693e abstractC6693e) {
        synchronized (f25699h) {
            try {
                Iterator<WeakReference<AbstractC6693e>> it = f25698g.iterator();
                while (it.hasNext()) {
                    AbstractC6693e abstractC6693e2 = it.next().get();
                    if (abstractC6693e2 == abstractC6693e || abstractC6693e2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m28316M(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m28322k().m44994e()) {
                    String strM29134b = C6950e.m29134b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.m28354b(systemService, a.m28352a(strM29134b));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m28317N(final Context context) {
        if (m28326u(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f25697f) {
                    return;
                }
                f25692a.execute(new Runnable() { // from class: j.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC6693e.m28318c(context);
                    }
                });
                return;
            }
            synchronized (f25700i) {
                try {
                    C11587j c11587j = f25694c;
                    if (c11587j == null) {
                        if (f25695d == null) {
                            f25695d = C11587j.m44990b(C6950e.m29134b(context));
                        }
                        if (f25695d.m44994e()) {
                        } else {
                            f25694c = f25695d;
                        }
                    } else if (!c11587j.equals(f25695d)) {
                        C11587j c11587j2 = f25694c;
                        f25695d = c11587j2;
                        C6950e.m29133a(context, c11587j2.m44996g());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m28318c(Context context) {
        m28316M(context);
        f25697f = true;
    }

    /* JADX INFO: renamed from: d */
    public static void m28319d(@NonNull AbstractC6693e abstractC6693e) {
        synchronized (f25699h) {
            m28315E(abstractC6693e);
            f25698g.add(new WeakReference<>(abstractC6693e));
        }
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public static AbstractC6693e m28320h(@NonNull Activity activity, InterfaceC6691c interfaceC6691c) {
        return new LayoutInflaterFactory2C6695g(activity, interfaceC6691c);
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public static AbstractC6693e m28321i(@NonNull Dialog dialog, InterfaceC6691c interfaceC6691c) {
        return new LayoutInflaterFactory2C6695g(dialog, interfaceC6691c);
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public static C11587j m28322k() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objM28324o = m28324o();
            if (objM28324o != null) {
                return C11587j.m44992h(b.m28353a(objM28324o));
            }
        } else {
            C11587j c11587j = f25694c;
            if (c11587j != null) {
                return c11587j;
            }
        }
        return C11587j.m44991d();
    }

    /* JADX INFO: renamed from: m */
    public static int m28323m() {
        return f25693b;
    }

    /* JADX INFO: renamed from: o */
    public static Object m28324o() {
        Context contextMo28341l;
        Iterator<WeakReference<AbstractC6693e>> it = f25698g.iterator();
        while (it.hasNext()) {
            AbstractC6693e abstractC6693e = it.next().get();
            if (abstractC6693e != null && (contextMo28341l = abstractC6693e.mo28341l()) != null) {
                return contextMo28341l.getSystemService("locale");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static C11587j m28325q() {
        return f25694c;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m28326u(Context context) {
        if (f25696e == null) {
            try {
                Bundle bundle = ServiceC6703o.m28477a(context).metaData;
                if (bundle != null) {
                    f25696e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f25696e = Boolean.FALSE;
            }
        }
        return f25696e.booleanValue();
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo28327A(Bundle bundle);

    /* JADX INFO: renamed from: B */
    public abstract void mo28328B();

    /* JADX INFO: renamed from: C */
    public abstract void mo28329C();

    /* JADX INFO: renamed from: F */
    public abstract boolean mo28330F(int i10);

    /* JADX INFO: renamed from: G */
    public abstract void mo28331G(int i10);

    /* JADX INFO: renamed from: H */
    public abstract void mo28332H(View view);

    /* JADX INFO: renamed from: I */
    public abstract void mo28333I(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: J */
    public void mo28334J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    /* JADX INFO: renamed from: K */
    public void mo28335K(int i10) {
    }

    /* JADX INFO: renamed from: L */
    public abstract void mo28336L(CharSequence charSequence);

    /* JADX INFO: renamed from: e */
    public abstract void mo28337e(View view, ViewGroup.LayoutParams layoutParams);

    @Deprecated
    /* JADX INFO: renamed from: f */
    public void m28338f(Context context) {
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public Context mo28339g(@NonNull Context context) {
        m28338f(context);
        return context;
    }

    /* JADX INFO: renamed from: j */
    public abstract <T extends View> T mo28340j(int i10);

    /* JADX INFO: renamed from: l */
    public Context mo28341l() {
        return null;
    }

    /* JADX INFO: renamed from: n */
    public int mo28342n() {
        return -100;
    }

    /* JADX INFO: renamed from: p */
    public abstract MenuInflater mo28343p();

    /* JADX INFO: renamed from: r */
    public abstract AbstractC6689a mo28344r();

    /* JADX INFO: renamed from: s */
    public abstract void mo28345s();

    /* JADX INFO: renamed from: t */
    public abstract void mo28346t();

    /* JADX INFO: renamed from: v */
    public abstract void mo28347v(Configuration configuration);

    /* JADX INFO: renamed from: w */
    public abstract void mo28348w(Bundle bundle);

    /* JADX INFO: renamed from: x */
    public abstract void mo28349x();

    /* JADX INFO: renamed from: y */
    public abstract void mo28350y(Bundle bundle);

    /* JADX INFO: renamed from: z */
    public abstract void mo28351z();
}
