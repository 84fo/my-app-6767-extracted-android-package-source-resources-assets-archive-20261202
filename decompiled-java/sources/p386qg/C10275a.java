package p386qg;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import ng.C8697i0;
import p272lg.C7555m;

/* JADX INFO: renamed from: qg.a */
/* JADX INFO: loaded from: classes2.dex */
public class C10275a {

    /* JADX INFO: renamed from: a */
    public static final b f38848a;

    /* JADX INFO: renamed from: qg.a$b */
    public static abstract class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract Method mo41173a(Class<?> cls, Field field);

        /* JADX INFO: renamed from: b */
        public abstract <T> Constructor<T> mo41174b(Class<T> cls);

        /* JADX INFO: renamed from: c */
        public abstract String[] mo41175c(Class<?> cls);

        /* JADX INFO: renamed from: d */
        public abstract boolean mo41176d(Class<?> cls);
    }

    /* JADX INFO: renamed from: qg.a$c */
    public static class c extends b {
        public c() {
            super();
        }

        @Override // p386qg.C10275a.b
        /* JADX INFO: renamed from: a */
        public Method mo41173a(Class<?> cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // p386qg.C10275a.b
        /* JADX INFO: renamed from: b */
        public <T> Constructor<T> mo41174b(Class<T> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // p386qg.C10275a.b
        /* JADX INFO: renamed from: c */
        public String[] mo41175c(Class<?> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // p386qg.C10275a.b
        /* JADX INFO: renamed from: d */
        public boolean mo41176d(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: qg.a$d */
    public static class d extends b {

        /* JADX INFO: renamed from: a */
        public final Method f38849a;

        /* JADX INFO: renamed from: b */
        public final Method f38850b;

        /* JADX INFO: renamed from: c */
        public final Method f38851c;

        /* JADX INFO: renamed from: d */
        public final Method f38852d;

        @Override // p386qg.C10275a.b
        /* JADX INFO: renamed from: a */
        public Method mo41173a(Class<?> cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e10) {
                throw C10275a.m41160d(e10);
            }
        }

        @Override // p386qg.C10275a.b
        /* JADX INFO: renamed from: b */
        public <T> Constructor<T> mo41174b(Class<T> cls) {
            try {
                Object[] objArr = (Object[]) this.f38850b.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i10 = 0; i10 < objArr.length; i10++) {
                    clsArr[i10] = (Class) this.f38852d.invoke(objArr[i10], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e10) {
                throw C10275a.m41160d(e10);
            }
        }

        @Override // p386qg.C10275a.b
        /* JADX INFO: renamed from: c */
        public String[] mo41175c(Class<?> cls) {
            try {
                Object[] objArr = (Object[]) this.f38850b.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i10 = 0; i10 < objArr.length; i10++) {
                    strArr[i10] = (String) this.f38851c.invoke(objArr[i10], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e10) {
                throw C10275a.m41160d(e10);
            }
        }

        @Override // p386qg.C10275a.b
        /* JADX INFO: renamed from: d */
        public boolean mo41176d(Class<?> cls) {
            try {
                return ((Boolean) this.f38849a.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e10) {
                throw C10275a.m41160d(e10);
            }
        }

        public d() throws ClassNotFoundException {
            super();
            this.f38849a = Class.class.getMethod("isRecord", null);
            this.f38850b = Class.class.getMethod("getRecordComponents", null);
            Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
            this.f38851c = cls.getMethod("getName", null);
            this.f38852d = cls.getMethod("getType", null);
        }
    }

    static {
        b cVar;
        try {
            cVar = new d();
        } catch (ReflectiveOperationException unused) {
            cVar = new c();
        }
        f38848a = cVar;
    }

    /* JADX INFO: renamed from: b */
    public static void m41158b(AccessibleObject accessibleObject, StringBuilder sb2) {
        sb2.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i10 = 0; i10 < parameterTypes.length; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(parameterTypes[i10].getSimpleName());
        }
        sb2.append(')');
    }

    /* JADX INFO: renamed from: c */
    public static String m41159c(Constructor<?> constructor) {
        StringBuilder sb2 = new StringBuilder(constructor.getDeclaringClass().getName());
        m41158b(constructor, sb2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static RuntimeException m41160d(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.2). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    /* JADX INFO: renamed from: e */
    public static RuntimeException m41161e(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.2). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    /* JADX INFO: renamed from: f */
    public static String m41162f(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    /* JADX INFO: renamed from: g */
    public static String m41163g(AccessibleObject accessibleObject, boolean z10) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + m41162f((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb2 = new StringBuilder(method.getName());
            m41158b(method, sb2);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb2.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + m41159c((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z10 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /* JADX INFO: renamed from: h */
    public static Method m41164h(Class<?> cls, Field field) {
        return f38848a.mo41173a(cls, field);
    }

    /* JADX INFO: renamed from: i */
    public static <T> Constructor<T> m41165i(Class<T> cls) {
        return f38848a.mo41174b(cls);
    }

    /* JADX INFO: renamed from: j */
    public static String m41166j(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return BuildConfig.FLAVOR;
        }
        String message = exc.getMessage();
        return "\nSee " + C8697i0.m35645a((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson");
    }

    /* JADX INFO: renamed from: k */
    public static String[] m41167k(Class<?> cls) {
        return f38848a.mo41175c(cls);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m41168l(Class<?> cls) {
        if (m41170n(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m41169m(Class<?> cls) {
        return f38848a.mo41176d(cls);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m41170n(Class<?> cls) {
        return Modifier.isStatic(cls.getModifiers());
    }

    /* JADX INFO: renamed from: o */
    public static void m41171o(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e10) {
            throw new C7555m("Failed making " + m41163g(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type." + m41166j(e10), e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m41172p(Constructor<?> constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e10) {
            return "Failed making constructor '" + m41159c(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e10.getMessage() + m41166j(e10);
        }
    }
}
