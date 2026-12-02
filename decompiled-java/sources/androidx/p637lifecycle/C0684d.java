package androidx.p637lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.d */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C0684d {

    /* JADX INFO: renamed from: c */
    public static C0684d f2973c = new C0684d();

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, a> f2974a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, Boolean> f2975b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.d$a */
    @Deprecated
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Map<AbstractC0702l.a, List<b>> f2976a = new HashMap();

        /* JADX INFO: renamed from: b */
        public final Map<b, AbstractC0702l.a> f2977b;

        public a(Map<b, AbstractC0702l.a> map) {
            this.f2977b = map;
            for (Map.Entry<b, AbstractC0702l.a> entry : map.entrySet()) {
                AbstractC0702l.a value = entry.getValue();
                List<b> arrayList = this.f2976a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f2976a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m3638b(List<b> list, InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m3640a(interfaceC0716s, aVar, obj);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m3639a(InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar, Object obj) {
            m3638b(this.f2976a.get(aVar), interfaceC0716s, aVar, obj);
            m3638b(this.f2976a.get(AbstractC0702l.a.ON_ANY), interfaceC0716s, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.d$b */
    @Deprecated
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f2978a;

        /* JADX INFO: renamed from: b */
        public final Method f2979b;

        public b(int i10, Method method) {
            this.f2978a = i10;
            this.f2979b = method;
            method.setAccessible(true);
        }

        /* JADX INFO: renamed from: a */
        public void m3640a(InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar, Object obj) {
            try {
                int i10 = this.f2978a;
                if (i10 == 0) {
                    this.f2979b.invoke(obj, null);
                } else if (i10 == 1) {
                    this.f2979b.invoke(obj, interfaceC0716s);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f2979b.invoke(obj, interfaceC0716s, aVar);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2978a == bVar.f2978a && this.f2979b.getName().equals(bVar.f2979b.getName());
        }

        public int hashCode() {
            return (this.f2978a * 31) + this.f2979b.getName().hashCode();
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m3633a(Class<?> cls, Method[] methodArr) {
        int i10;
        a aVarM3635c;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarM3635c = m3635c(superclass)) != null) {
            map.putAll(aVarM3635c.f2977b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, AbstractC0702l.a> entry : m3635c(cls2).f2977b.entrySet()) {
                m3637e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m3634b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            InterfaceC0691f0 interfaceC0691f0 = (InterfaceC0691f0) method.getAnnotation(InterfaceC0691f0.class);
            if (interfaceC0691f0 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!InterfaceC0716s.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                AbstractC0702l.a aVarValue = interfaceC0691f0.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC0702l.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC0702l.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m3637e(map, new b(i10, method), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f2974a.put(cls, aVar);
        this.f2975b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public final Method[] m3634b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public a m3635c(Class<?> cls) {
        a aVar = this.f2974a.get(cls);
        return aVar != null ? aVar : m3633a(cls, null);
    }

    /* JADX INFO: renamed from: d */
    public boolean m3636d(Class<?> cls) {
        Boolean bool = this.f2975b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrM3634b = m3634b(cls);
        for (Method method : methodArrM3634b) {
            if (((InterfaceC0691f0) method.getAnnotation(InterfaceC0691f0.class)) != null) {
                m3633a(cls, methodArrM3634b);
                return true;
            }
        }
        this.f2975b.put(cls, Boolean.FALSE);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m3637e(Map<b, AbstractC0702l.a> map, b bVar, AbstractC0702l.a aVar, Class<?> cls) {
        AbstractC0702l.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f2979b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }
}
