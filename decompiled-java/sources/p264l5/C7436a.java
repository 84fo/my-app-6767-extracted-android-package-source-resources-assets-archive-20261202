package p264l5;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.startup.InitializationProvider;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p325o5.C9090a;

/* JADX INFO: renamed from: l5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7436a {

    /* JADX INFO: renamed from: d */
    public static volatile C7436a f28560d;

    /* JADX INFO: renamed from: e */
    public static final Object f28561e = new Object();

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Context f28564c;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Set<Class<? extends InterfaceC7437b<?>>> f28563b = new HashSet();

    /* JADX INFO: renamed from: a */
    @NonNull
    public final Map<Class<?>, Object> f28562a = new HashMap();

    public C7436a(@NonNull Context context) {
        this.f28564c = context.getApplicationContext();
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static C7436a m31021e(@NonNull Context context) {
        if (f28560d == null) {
            synchronized (f28561e) {
                try {
                    if (f28560d == null) {
                        f28560d = new C7436a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f28560d;
    }

    /* JADX INFO: renamed from: a */
    public void m31022a(Bundle bundle) {
        String string = this.f28564c.getString(C7438c.f28565a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (InterfaceC7437b.class.isAssignableFrom(cls)) {
                            this.f28563b.add((Class<? extends InterfaceC7437b<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends InterfaceC7437b<?>>> it = this.f28563b.iterator();
                while (it.hasNext()) {
                    m31025d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new C7439d(e10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m31023b(@NonNull Class<? extends InitializationProvider> cls) {
        try {
            try {
                C9090a.m37189c("Startup");
                m31022a(this.f28564c.getPackageManager().getProviderInfo(new ComponentName(this.f28564c, cls), Barcode.FORMAT_ITF).metaData);
                C9090a.m37192f();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new C7439d(e10);
            }
        } catch (Throwable th2) {
            C9090a.m37192f();
            throw th2;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public <T> T m31024c(@NonNull Class<? extends InterfaceC7437b<?>> cls) {
        T t8;
        synchronized (f28561e) {
            try {
                t8 = (T) this.f28562a.get(cls);
                if (t8 == null) {
                    t8 = (T) m31025d(cls, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t8;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final <T> T m31025d(@NonNull Class<? extends InterfaceC7437b<?>> cls, @NonNull Set<Class<?>> set) {
        T t8;
        if (C9090a.m37194h()) {
            try {
                C9090a.m37189c(cls.getSimpleName());
            } catch (Throwable th2) {
                C9090a.m37192f();
                throw th2;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f28562a.containsKey(cls)) {
            t8 = (T) this.f28562a.get(cls);
        } else {
            set.add(cls);
            try {
                InterfaceC7437b<?> interfaceC7437bNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                List<Class<? extends InterfaceC7437b<?>>> listMo3485a = interfaceC7437bNewInstance.mo3485a();
                if (!listMo3485a.isEmpty()) {
                    for (Class<? extends InterfaceC7437b<?>> cls2 : listMo3485a) {
                        if (!this.f28562a.containsKey(cls2)) {
                            m31025d(cls2, set);
                        }
                    }
                }
                t8 = (T) interfaceC7437bNewInstance.create(this.f28564c);
                set.remove(cls);
                this.f28562a.put(cls, t8);
            } catch (Throwable th3) {
                throw new C7439d(th3);
            }
        }
        C9090a.m37192f();
        return t8;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public <T> T m31026f(@NonNull Class<? extends InterfaceC7437b<T>> cls) {
        return (T) m31024c(cls);
    }

    /* JADX INFO: renamed from: g */
    public boolean m31027g(@NonNull Class<? extends InterfaceC7437b<?>> cls) {
        return this.f28563b.contains(cls);
    }
}
