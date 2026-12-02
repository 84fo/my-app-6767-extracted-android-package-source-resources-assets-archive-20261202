package hn;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p225jn.C6898c;

/* JADX INFO: renamed from: hn.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6230d<T> extends AbstractC6234h<T> {

    /* JADX INFO: renamed from: d */
    public static final AbstractC6234h.e f23738d = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC6229c<T> f23739a;

    /* JADX INFO: renamed from: b */
    public final b<?>[] f23740b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6239m.b f23741c;

    /* JADX INFO: renamed from: hn.d$a */
    public class a implements AbstractC6234h.e {
        /* JADX INFO: renamed from: a */
        public final void m26936a(C6249w c6249w, Type type, Map<String, b<?>> map) {
            InterfaceC6233g interfaceC6233g;
            Class<?> clsM26928g = C6227a0.m26928g(type);
            boolean zM28980j = C6898c.m28980j(clsM26928g);
            for (Field field : clsM26928g.getDeclaredFields()) {
                if (m26937b(zM28980j, field.getModifiers()) && ((interfaceC6233g = (InterfaceC6233g) field.getAnnotation(InterfaceC6233g.class)) == null || !interfaceC6233g.ignore())) {
                    Type typeM28987q = C6898c.m28987q(type, clsM26928g, field.getGenericType());
                    Set<? extends Annotation> setM28981k = C6898c.m28981k(field);
                    String name = field.getName();
                    AbstractC6234h<T> abstractC6234hM27074f = c6249w.m27074f(typeM28987q, setM28981k, name);
                    field.setAccessible(true);
                    String strM28983m = C6898c.m28983m(name, interfaceC6233g);
                    b<?> bVar = new b<>(strM28983m, field, abstractC6234hM27074f);
                    b<?> bVarPut = map.put(strM28983m, bVar);
                    if (bVarPut != null) {
                        throw new IllegalArgumentException("Conflicting fields:\n    " + bVarPut.f23743b + "\n    " + bVar.f23743b);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m26937b(boolean z10, int i10) {
            if (Modifier.isStatic(i10) || Modifier.isTransient(i10)) {
                return false;
            }
            return Modifier.isPublic(i10) || Modifier.isProtected(i10) || !z10;
        }

        /* JADX INFO: renamed from: c */
        public final void m26938c(Type type, Class<?> cls) {
            Class<?> clsM26928g = C6227a0.m26928g(type);
            if (cls.isAssignableFrom(clsM26928g)) {
                throw new IllegalArgumentException("No JsonAdapter for " + type + ", you should probably use " + cls.getSimpleName() + " instead of " + clsM26928g.getSimpleName() + " (Moshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
            }
        }

        @Override // hn.AbstractC6234h.e
        public AbstractC6234h<?> create(Type type, Set<? extends Annotation> set, C6249w c6249w) {
            if (!(type instanceof Class) && !(type instanceof ParameterizedType)) {
                return null;
            }
            Class<?> clsM26928g = C6227a0.m26928g(type);
            if (clsM26928g.isInterface() || clsM26928g.isEnum() || !set.isEmpty()) {
                return null;
            }
            if (C6898c.m28980j(clsM26928g)) {
                m26938c(type, List.class);
                m26938c(type, Set.class);
                m26938c(type, Map.class);
                m26938c(type, Collection.class);
                String str = "Platform " + clsM26928g;
                if (type instanceof ParameterizedType) {
                    str = str + " in " + type;
                }
                throw new IllegalArgumentException(str + " requires explicit JsonAdapter to be registered");
            }
            if (clsM26928g.isAnonymousClass()) {
                throw new IllegalArgumentException("Cannot serialize anonymous class " + clsM26928g.getName());
            }
            if (clsM26928g.isLocalClass()) {
                throw new IllegalArgumentException("Cannot serialize local class " + clsM26928g.getName());
            }
            if (clsM26928g.getEnclosingClass() != null && !Modifier.isStatic(clsM26928g.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize non-static nested class " + clsM26928g.getName());
            }
            if (Modifier.isAbstract(clsM26928g.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize abstract class " + clsM26928g.getName());
            }
            if (C6898c.m28979i(clsM26928g)) {
                throw new IllegalArgumentException("Cannot serialize Kotlin type " + clsM26928g.getName() + ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use KotlinJsonAdapterFactory from the moshi-kotlin artifact or use code gen from the moshi-kotlin-codegen artifact.");
            }
            AbstractC6229c abstractC6229cM26934a = AbstractC6229c.m26934a(clsM26928g);
            TreeMap treeMap = new TreeMap();
            while (type != Object.class) {
                m26936a(c6249w, type, treeMap);
                type = C6227a0.m26927f(type);
            }
            return new C6230d(abstractC6229cM26934a, treeMap).nullSafe();
        }
    }

    /* JADX INFO: renamed from: hn.d$b */
    public static class b<T> {

        /* JADX INFO: renamed from: a */
        public final String f23742a;

        /* JADX INFO: renamed from: b */
        public final Field f23743b;

        /* JADX INFO: renamed from: c */
        public final AbstractC6234h<T> f23744c;

        public b(String str, Field field, AbstractC6234h<T> abstractC6234h) {
            this.f23742a = str;
            this.f23743b = field;
            this.f23744c = abstractC6234h;
        }

        /* JADX INFO: renamed from: a */
        public void m26939a(AbstractC6239m abstractC6239m, Object obj) throws IllegalAccessException {
            this.f23743b.set(obj, this.f23744c.fromJson(abstractC6239m));
        }

        /* JADX INFO: renamed from: b */
        public void m26940b(AbstractC6246t abstractC6246t, Object obj) throws IllegalAccessException {
            this.f23744c.toJson(abstractC6246t, (T) this.f23743b.get(obj));
        }
    }

    public C6230d(AbstractC6229c<T> abstractC6229c, Map<String, b<?>> map) {
        this.f23739a = abstractC6229c;
        this.f23740b = (b[]) map.values().toArray(new b[map.size()]);
        this.f23741c = AbstractC6239m.b.m26977a((String[]) map.keySet().toArray(new String[map.size()]));
    }

    @Override // hn.AbstractC6234h
    public T fromJson(AbstractC6239m abstractC6239m) {
        try {
            T tMo26935b = this.f23739a.mo26935b();
            try {
                abstractC6239m.mo26959b();
                while (abstractC6239m.mo26963f()) {
                    int iMo26950I = abstractC6239m.mo26950I(this.f23741c);
                    if (iMo26950I == -1) {
                        abstractC6239m.mo26954O();
                        abstractC6239m.mo26955Q();
                    } else {
                        this.f23740b[iMo26950I].m26939a(abstractC6239m, tMo26935b);
                    }
                }
                abstractC6239m.mo26961d();
                return tMo26935b;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        } catch (InstantiationException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw C6898c.m28990t(e11);
        }
    }

    @Override // hn.AbstractC6234h
    public void toJson(AbstractC6246t abstractC6246t, T t8) {
        try {
            abstractC6246t.mo27005c();
            for (b<?> bVar : this.f23740b) {
                abstractC6246t.mo27014o(bVar.f23742a);
                bVar.m26940b(abstractC6246t, t8);
            }
            abstractC6246t.mo27011g();
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        }
    }

    public String toString() {
        return "JsonAdapter(" + this.f23739a + ")";
    }
}
