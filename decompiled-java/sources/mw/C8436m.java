package mw;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p318nw.InterfaceC9060a;
import p318nw.InterfaceC9061b;

/* JADX INFO: renamed from: mw.m */
/* JADX INFO: loaded from: classes2.dex */
public class C8436m {

    /* JADX INFO: renamed from: d */
    public static final Map<Class<?>, List<C8435l>> f32278d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public static final a[] f32279e = new a[4];

    /* JADX INFO: renamed from: a */
    public List<InterfaceC9061b> f32280a;

    /* JADX INFO: renamed from: b */
    public final boolean f32281b;

    /* JADX INFO: renamed from: c */
    public final boolean f32282c;

    /* JADX INFO: renamed from: mw.m$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final List<C8435l> f32283a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Map<Class, Object> f32284b = new HashMap();

        /* JADX INFO: renamed from: c */
        public final Map<String, Class> f32285c = new HashMap();

        /* JADX INFO: renamed from: d */
        public final StringBuilder f32286d = new StringBuilder(Barcode.FORMAT_ITF);

        /* JADX INFO: renamed from: e */
        public Class<?> f32287e;

        /* JADX INFO: renamed from: f */
        public Class<?> f32288f;

        /* JADX INFO: renamed from: g */
        public boolean f32289g;

        /* JADX INFO: renamed from: a */
        public boolean m34683a(Method method, Class<?> cls) {
            Object objPut = this.f32284b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!m34684b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f32284b.put(cls, this);
            }
            return m34684b(method, cls);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m34684b(Method method, Class<?> cls) {
            this.f32286d.setLength(0);
            this.f32286d.append(method.getName());
            StringBuilder sb2 = this.f32286d;
            sb2.append('>');
            sb2.append(cls.getName());
            String string = this.f32286d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class clsPut = this.f32285c.put(string, declaringClass);
            if (clsPut == null || clsPut.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f32285c.put(string, clsPut);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m34685c(Class<?> cls) {
            this.f32288f = cls;
            this.f32287e = cls;
            this.f32289g = false;
        }

        /* JADX INFO: renamed from: d */
        public void m34686d() {
            if (this.f32289g) {
                this.f32288f = null;
                return;
            }
            Class<? super Object> superclass = this.f32288f.getSuperclass();
            this.f32288f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.")) {
                this.f32288f = null;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m34687e() {
            this.f32283a.clear();
            this.f32284b.clear();
            this.f32285c.clear();
            this.f32286d.setLength(0);
            this.f32287e = null;
            this.f32288f = null;
            this.f32289g = false;
        }
    }

    public C8436m(List<InterfaceC9061b> list, boolean z10, boolean z11) {
        this.f32280a = list;
        this.f32281b = z10;
        this.f32282c = z11;
    }

    /* JADX INFO: renamed from: a */
    public List<C8435l> m34676a(Class<?> cls) {
        Map<Class<?>, List<C8435l>> map = f32278d;
        List<C8435l> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<C8435l> listM34678c = this.f32282c ? m34678c(cls) : m34677b(cls);
        if (!listM34678c.isEmpty()) {
            map.put(cls, listM34678c);
            return listM34678c;
        }
        throw new C8428e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    /* JADX INFO: renamed from: b */
    public final List<C8435l> m34677b(Class<?> cls) {
        a aVarM34682g = m34682g();
        aVarM34682g.m34685c(cls);
        while (aVarM34682g.f32288f != null) {
            m34681f(aVarM34682g);
            m34679d(aVarM34682g);
            aVarM34682g.m34686d();
        }
        return m34680e(aVarM34682g);
    }

    /* JADX INFO: renamed from: c */
    public final List<C8435l> m34678c(Class<?> cls) {
        a aVarM34682g = m34682g();
        aVarM34682g.m34685c(cls);
        while (aVarM34682g.f32288f != null) {
            m34679d(aVarM34682g);
            aVarM34682g.m34686d();
        }
        return m34680e(aVarM34682g);
    }

    /* JADX INFO: renamed from: d */
    public final void m34679d(a aVar) {
        Method[] methods;
        try {
            methods = aVar.f32288f.getDeclaredMethods();
        } catch (Throwable unused) {
            methods = aVar.f32288f.getMethods();
            aVar.f32289g = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    InterfaceC8433j interfaceC8433j = (InterfaceC8433j) method.getAnnotation(InterfaceC8433j.class);
                    if (interfaceC8433j != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.m34683a(method, cls)) {
                            aVar.f32283a.add(new C8435l(method, cls, interfaceC8433j.threadMode(), interfaceC8433j.priority(), interfaceC8433j.sticky()));
                        }
                    }
                } else if (this.f32281b && method.isAnnotationPresent(InterfaceC8433j.class)) {
                    throw new C8428e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f32281b && method.isAnnotationPresent(InterfaceC8433j.class)) {
                throw new C8428e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final List<C8435l> m34680e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f32283a);
        aVar.m34687e();
        synchronized (f32279e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f32279e;
                    if (aVarArr[i10] == null) {
                        aVarArr[i10] = aVar;
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC9060a m34681f(a aVar) {
        aVar.getClass();
        List<InterfaceC9061b> list = this.f32280a;
        if (list == null) {
            return null;
        }
        Iterator<InterfaceC9061b> it = list.iterator();
        while (it.hasNext()) {
            it.next().m37042a(aVar.f32288f);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final a m34682g() {
        synchronized (f32279e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f32279e;
                    a aVar = aVarArr[i10];
                    if (aVar != null) {
                        aVarArr[i10] = null;
                        return aVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return new a();
        }
    }
}
