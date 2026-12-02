package je;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: je.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C6873u {

    /* JADX INFO: renamed from: a */
    public static final Object f27109a;

    /* JADX INFO: renamed from: b */
    public static final Method f27110b;

    /* JADX INFO: renamed from: c */
    public static final Method f27111c;

    static {
        Object objM28900b = m28900b();
        f27109a = objM28900b;
        f27110b = objM28900b == null ? null : m28899a();
        f27111c = objM28900b != null ? m28902d(objM28900b) : null;
    }

    /* JADX INFO: renamed from: a */
    public static Method m28899a() {
        return m28901c("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    /* JADX INFO: renamed from: b */
    public static Object m28900b() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e10) {
            throw e10;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Method m28901c(String str, Class<?>... clsArr) {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e10) {
            throw e10;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Method m28902d(Object obj) {
        try {
            Method methodM28901c = m28901c("getStackTraceDepth", Throwable.class);
            if (methodM28901c == null) {
                return null;
            }
            methodM28901c.invoke(obj, new Throwable());
            return methodM28901c;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public static RuntimeException m28903e(Throwable th2) {
        m28908j(th2);
        throw new RuntimeException(th2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Deprecated
    /* JADX INFO: renamed from: f */
    public static <X extends Throwable> void m28904f(Throwable th2, Class<X> cls) throws X {
        if (th2 != null) {
            m28907i(th2, cls);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public static void m28905g(Throwable th2) {
        if (th2 != null) {
            m28908j(th2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    /* JADX INFO: renamed from: h */
    public static <X extends Throwable> void m28906h(Throwable th2, Class<X> cls) throws X {
        m28904f(th2, cls);
        m28905g(th2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    /* JADX INFO: renamed from: i */
    public static <X extends Throwable> void m28907i(Throwable th2, Class<X> cls) throws X {
        C6866n.m28866l(th2);
        if (cls.isInstance(th2)) {
            throw cls.cast(th2);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m28908j(Throwable th2) {
        C6866n.m28866l(th2);
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
        if (th2 instanceof Error) {
            throw ((Error) th2);
        }
    }
}
