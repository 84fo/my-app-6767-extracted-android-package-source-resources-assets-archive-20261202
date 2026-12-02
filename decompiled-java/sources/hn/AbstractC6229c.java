package hn;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p225jn.C6898c;

/* JADX INFO: renamed from: hn.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6229c<T> {

    /* JADX INFO: renamed from: hn.c$a */
    public class a extends AbstractC6229c<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Constructor f23728a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Class f23729b;

        public a(Constructor constructor, Class cls) {
            this.f23728a = constructor;
            this.f23729b = cls;
        }

        @Override // hn.AbstractC6229c
        /* JADX INFO: renamed from: b */
        public T mo26935b() {
            return (T) this.f23728a.newInstance(null);
        }

        public String toString() {
            return this.f23729b.getName();
        }
    }

    /* JADX INFO: renamed from: hn.c$b */
    public class b extends AbstractC6229c<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Method f23730a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f23731b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Class f23732c;

        public b(Method method, Object obj, Class cls) {
            this.f23730a = method;
            this.f23731b = obj;
            this.f23732c = cls;
        }

        @Override // hn.AbstractC6229c
        /* JADX INFO: renamed from: b */
        public T mo26935b() {
            return (T) this.f23730a.invoke(this.f23731b, this.f23732c);
        }

        public String toString() {
            return this.f23732c.getName();
        }
    }

    /* JADX INFO: renamed from: hn.c$c */
    public class c extends AbstractC6229c<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Method f23733a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Class f23734b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f23735c;

        public c(Method method, Class cls, int i10) {
            this.f23733a = method;
            this.f23734b = cls;
            this.f23735c = i10;
        }

        @Override // hn.AbstractC6229c
        /* JADX INFO: renamed from: b */
        public T mo26935b() {
            return (T) this.f23733a.invoke(null, this.f23734b, Integer.valueOf(this.f23735c));
        }

        public String toString() {
            return this.f23734b.getName();
        }
    }

    /* JADX INFO: renamed from: hn.c$d */
    public class d extends AbstractC6229c<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Method f23736a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Class f23737b;

        public d(Method method, Class cls) {
            this.f23736a = method;
            this.f23737b = cls;
        }

        @Override // hn.AbstractC6229c
        /* JADX INFO: renamed from: b */
        public T mo26935b() {
            return (T) this.f23736a.invoke(null, this.f23737b, Object.class);
        }

        public String toString() {
            return this.f23737b.getName();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> AbstractC6229c<T> m26934a(Class<?> cls) {
        try {
            try {
                try {
                    try {
                        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                        return new a(declaredConstructor, cls);
                    } catch (Exception unused) {
                        throw new IllegalArgumentException("cannot construct instances of " + cls.getName());
                    }
                } catch (NoSuchMethodException unused2) {
                    Class<?> cls2 = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls2.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new b(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null), cls);
                }
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused3) {
                Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod2.setAccessible(true);
                return new c(declaredMethod2, cls, iIntValue);
            } catch (IllegalAccessException unused4) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused5) {
            throw new AssertionError();
        } catch (NoSuchMethodException unused6) {
            Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
            declaredMethod3.setAccessible(true);
            return new d(declaredMethod3, cls);
        } catch (InvocationTargetException e10) {
            throw C6898c.m28990t(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract T mo26935b();
}
