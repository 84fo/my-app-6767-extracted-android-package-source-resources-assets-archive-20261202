package ng;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ng.j0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8699j0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC8699j0 f33164a = m35648c();

    /* JADX INFO: renamed from: ng.j0$a */
    public class a extends AbstractC8699j0 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Method f33165b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Object f33166c;

        public a(Method method, Object obj) {
            this.f33165b = method;
            this.f33166c = obj;
        }

        @Override // ng.AbstractC8699j0
        /* JADX INFO: renamed from: d */
        public <T> T mo35649d(Class<T> cls) {
            AbstractC8699j0.m35647b(cls);
            return (T) this.f33165b.invoke(this.f33166c, cls);
        }
    }

    /* JADX INFO: renamed from: ng.j0$b */
    public class b extends AbstractC8699j0 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Method f33167b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f33168c;

        public b(Method method, int i10) {
            this.f33167b = method;
            this.f33168c = i10;
        }

        @Override // ng.AbstractC8699j0
        /* JADX INFO: renamed from: d */
        public <T> T mo35649d(Class<T> cls) {
            AbstractC8699j0.m35647b(cls);
            return (T) this.f33167b.invoke(null, cls, Integer.valueOf(this.f33168c));
        }
    }

    /* JADX INFO: renamed from: ng.j0$c */
    public class c extends AbstractC8699j0 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Method f33169b;

        public c(Method method) {
            this.f33169b = method;
        }

        @Override // ng.AbstractC8699j0
        /* JADX INFO: renamed from: d */
        public <T> T mo35649d(Class<T> cls) {
            AbstractC8699j0.m35647b(cls);
            return (T) this.f33169b.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: renamed from: ng.j0$d */
    public class d extends AbstractC8699j0 {
        @Override // ng.AbstractC8699j0
        /* JADX INFO: renamed from: d */
        public <T> T mo35649d(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m35647b(Class<?> cls) {
        String strM35674v = C8711v.m35674v(cls);
        if (strM35674v == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strM35674v);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC8699j0 m35648c() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    return new d();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod.setAccessible(true);
                return new c(declaredMethod);
            }
        } catch (Exception unused3) {
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod2.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
            Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod3.setAccessible(true);
            return new b(declaredMethod3, iIntValue);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract <T> T mo35649d(Class<T> cls);
}
