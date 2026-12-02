package p121f4;

import androidx.annotation.NonNull;
import p519w1.C12405j;

/* JADX INFO: renamed from: f4.z */
/* JADX INFO: loaded from: classes.dex */
public class C4937z {

    /* JADX INFO: renamed from: a */
    public static final C12405j<ClassLoader, C12405j<String, Class<?>>> f20100a = new C12405j<>();

    /* JADX INFO: renamed from: b */
    public static boolean m23690b(@NonNull ClassLoader classLoader, @NonNull String str) {
        try {
            return ComponentCallbacksC4919q.class.isAssignableFrom(m23691c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static Class<?> m23691c(@NonNull ClassLoader classLoader, @NonNull String str) throws ClassNotFoundException {
        C12405j<ClassLoader, C12405j<String, Class<?>>> c12405j = f20100a;
        C12405j<String, Class<?>> c12405j2 = c12405j.get(classLoader);
        if (c12405j2 == null) {
            c12405j2 = new C12405j<>();
            c12405j.put(classLoader, c12405j2);
        }
        Class<?> cls = c12405j2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c12405j2.put(str, cls2);
        return cls2;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static Class<? extends ComponentCallbacksC4919q> m23692d(@NonNull ClassLoader classLoader, @NonNull String str) {
        try {
            return m23691c(classLoader, str);
        } catch (ClassCastException e10) {
            throw new ComponentCallbacksC4919q.k("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e10);
        } catch (ClassNotFoundException e11) {
            throw new ComponentCallbacksC4919q.k("Unable to instantiate fragment " + str + ": make sure class name exists", e11);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public ComponentCallbacksC4919q mo23376a(@NonNull ClassLoader classLoader, @NonNull String str) {
        throw null;
    }
}
