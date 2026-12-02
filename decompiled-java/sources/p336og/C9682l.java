package p336og;

import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mg.InterfaceC8060b;
import mg.InterfaceC8061c;
import ng.C8691f0;
import ng.C8693g0;
import ng.C8697i0;
import ng.C8711v;
import ng.C8712w;
import ng.C8713x;
import ng.InterfaceC8687d0;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.C7555m;
import p272lg.C7558p;
import p272lg.C7563u;
import p272lg.InterfaceC7544b0;
import p272lg.InterfaceC7546d;
import p272lg.InterfaceC7565w;
import p386qg.C10275a;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C9682l implements InterfaceC7544b0 {

    /* JADX INFO: renamed from: a */
    public final C8711v f36385a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7546d f36386b;

    /* JADX INFO: renamed from: c */
    public final C8712w f36387c;

    /* JADX INFO: renamed from: d */
    public final C9675e f36388d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC7565w> f36389e;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: og.l$a */
    public class a<T> extends AbstractC7542a0<T> {
        public a() {
        }

        @Override // p272lg.AbstractC7542a0
        public T read(C11375a c11375a) throws IOException {
            c11375a.mo38753n0();
            return null;
        }

        public String toString() {
            return "AnonymousOrNonStaticLocalClassAdapter";
        }

        @Override // p272lg.AbstractC7542a0
        public void write(C11377c c11377c, T t8) throws IOException {
            c11377c.mo38775s();
        }
    }

    /* JADX INFO: renamed from: og.l$b */
    public class b extends d {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f36391d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Method f36392e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC7542a0 f36393f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AbstractC7542a0 f36394g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f36395h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f36396i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Field field, boolean z10, Method method, AbstractC7542a0 abstractC7542a0, AbstractC7542a0 abstractC7542a1, boolean z11, boolean z12) {
            super(str, field);
            this.f36391d = z10;
            this.f36392e = method;
            this.f36393f = abstractC7542a0;
            this.f36394g = abstractC7542a1;
            this.f36395h = z11;
            this.f36396i = z12;
        }

        @Override // p336og.C9682l.d
        /* JADX INFO: renamed from: a */
        public void mo38795a(C11375a c11375a, int i10, Object[] objArr) {
            Object obj = this.f36394g.read(c11375a);
            if (obj != null || !this.f36395h) {
                objArr[i10] = obj;
                return;
            }
            throw new C7558p("null is not allowed as value for record component '" + this.f36401c + "' of primitive type; at path " + c11375a.mo38756x());
        }

        @Override // p336og.C9682l.d
        /* JADX INFO: renamed from: b */
        public void mo38796b(C11375a c11375a, Object obj) throws IllegalAccessException {
            Object obj2 = this.f36394g.read(c11375a);
            if (obj2 == null && this.f36395h) {
                return;
            }
            if (this.f36391d) {
                C9682l.m38789b(obj, this.f36400b);
            } else if (this.f36396i) {
                throw new C7555m("Cannot set value of 'static final' " + C10275a.m41163g(this.f36400b, false));
            }
            this.f36400b.set(obj, obj2);
        }

        @Override // p336og.C9682l.d
        /* JADX INFO: renamed from: c */
        public void mo38797c(C11377c c11377c, Object obj) throws IllegalAccessException {
            Object objInvoke;
            if (this.f36391d) {
                Method method = this.f36392e;
                if (method == null) {
                    C9682l.m38789b(obj, this.f36400b);
                } else {
                    C9682l.m38789b(obj, method);
                }
            }
            Method method2 = this.f36392e;
            if (method2 != null) {
                try {
                    objInvoke = method2.invoke(obj, null);
                } catch (InvocationTargetException e10) {
                    throw new C7555m("Accessor " + C10275a.m41163g(this.f36392e, false) + " threw exception", e10.getCause());
                }
            } else {
                objInvoke = this.f36400b.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            c11377c.mo38774p(this.f36399a);
            this.f36393f.write(c11377c, objInvoke);
        }
    }

    /* JADX INFO: renamed from: og.l$c */
    public static abstract class c<T, A> extends AbstractC7542a0<T> {

        /* JADX INFO: renamed from: a */
        public final f f36398a;

        public c(f fVar) {
            this.f36398a = fVar;
        }

        /* JADX INFO: renamed from: a */
        public abstract A mo38798a();

        /* JADX INFO: renamed from: b */
        public abstract T mo38799b(A a10);

        /* JADX INFO: renamed from: c */
        public abstract void mo38800c(A a10, C11375a c11375a, d dVar);

        @Override // p272lg.AbstractC7542a0
        public T read(C11375a c11375a) throws IOException {
            if (c11375a.mo38746Q() == EnumC11376b.NULL) {
                c11375a.mo38744K();
                return null;
            }
            A aMo38798a = mo38798a();
            Map<String, d> map = this.f36398a.f36404a;
            try {
                c11375a.mo38748c();
                while (c11375a.mo38754p()) {
                    d dVar = map.get(c11375a.mo38739E());
                    if (dVar == null) {
                        c11375a.mo38753n0();
                    } else {
                        mo38800c(aMo38798a, c11375a, dVar);
                    }
                }
                c11375a.mo38750h();
                return mo38799b(aMo38798a);
            } catch (IllegalAccessException e10) {
                throw C10275a.m41161e(e10);
            } catch (IllegalStateException e11) {
                throw new C7563u(e11);
            }
        }

        @Override // p272lg.AbstractC7542a0
        public void write(C11377c c11377c, T t8) throws IOException {
            if (t8 == null) {
                c11377c.mo38775s();
                return;
            }
            c11377c.mo38769e();
            try {
                Iterator<d> it = this.f36398a.f36405b.iterator();
                while (it.hasNext()) {
                    it.next().mo38797c(c11377c, t8);
                }
                c11377c.mo38773h();
            } catch (IllegalAccessException e10) {
                throw C10275a.m41161e(e10);
            }
        }
    }

    /* JADX INFO: renamed from: og.l$d */
    public static abstract class d {

        /* JADX INFO: renamed from: a */
        public final String f36399a;

        /* JADX INFO: renamed from: b */
        public final Field f36400b;

        /* JADX INFO: renamed from: c */
        public final String f36401c;

        public d(String str, Field field) {
            this.f36399a = str;
            this.f36400b = field;
            this.f36401c = field.getName();
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo38795a(C11375a c11375a, int i10, Object[] objArr);

        /* JADX INFO: renamed from: b */
        public abstract void mo38796b(C11375a c11375a, Object obj);

        /* JADX INFO: renamed from: c */
        public abstract void mo38797c(C11377c c11377c, Object obj);
    }

    /* JADX INFO: renamed from: og.l$e */
    public static final class e<T> extends c<T, T> {

        /* JADX INFO: renamed from: b */
        public final InterfaceC8687d0<T> f36402b;

        public e(InterfaceC8687d0<T> interfaceC8687d0, f fVar) {
            super(fVar);
            this.f36402b = interfaceC8687d0;
        }

        @Override // p336og.C9682l.c
        /* JADX INFO: renamed from: a */
        public T mo38798a() {
            return this.f36402b.mo35613a();
        }

        @Override // p336og.C9682l.c
        /* JADX INFO: renamed from: b */
        public T mo38799b(T t8) {
            return t8;
        }

        @Override // p336og.C9682l.c
        /* JADX INFO: renamed from: c */
        public void mo38800c(T t8, C11375a c11375a, d dVar) {
            dVar.mo38796b(c11375a, t8);
        }
    }

    /* JADX INFO: renamed from: og.l$f */
    public static class f {

        /* JADX INFO: renamed from: c */
        public static final f f36403c = new f(Collections.EMPTY_MAP, Collections.EMPTY_LIST);

        /* JADX INFO: renamed from: a */
        public final Map<String, d> f36404a;

        /* JADX INFO: renamed from: b */
        public final List<d> f36405b;

        public f(Map<String, d> map, List<d> list) {
            this.f36404a = map;
            this.f36405b = list;
        }
    }

    /* JADX INFO: renamed from: og.l$g */
    public static final class g<T> extends c<T, Object[]> {

        /* JADX INFO: renamed from: e */
        public static final Map<Class<?>, Object> f36406e = m38801f();

        /* JADX INFO: renamed from: b */
        public final Constructor<T> f36407b;

        /* JADX INFO: renamed from: c */
        public final Object[] f36408c;

        /* JADX INFO: renamed from: d */
        public final Map<String, Integer> f36409d;

        public g(Class<T> cls, f fVar, boolean z10) {
            super(fVar);
            this.f36409d = new HashMap();
            Constructor<T> constructorM41165i = C10275a.m41165i(cls);
            this.f36407b = constructorM41165i;
            if (z10) {
                C9682l.m38789b(null, constructorM41165i);
            } else {
                C10275a.m41171o(constructorM41165i);
            }
            String[] strArrM41167k = C10275a.m41167k(cls);
            for (int i10 = 0; i10 < strArrM41167k.length; i10++) {
                this.f36409d.put(strArrM41167k[i10], Integer.valueOf(i10));
            }
            Class<?>[] parameterTypes = this.f36407b.getParameterTypes();
            this.f36408c = new Object[parameterTypes.length];
            for (int i11 = 0; i11 < parameterTypes.length; i11++) {
                this.f36408c[i11] = f36406e.get(parameterTypes[i11]);
            }
        }

        /* JADX INFO: renamed from: f */
        public static Map<Class<?>, Object> m38801f() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        @Override // p336og.C9682l.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object[] mo38798a() {
            return (Object[]) this.f36408c.clone();
        }

        @Override // p336og.C9682l.c
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public T mo38799b(Object[] objArr) {
            try {
                return this.f36407b.newInstance(objArr);
            } catch (IllegalAccessException e10) {
                throw C10275a.m41161e(e10);
            } catch (IllegalArgumentException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + C10275a.m41159c(this.f36407b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + C10275a.m41159c(this.f36407b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + C10275a.m41159c(this.f36407b) + "' with args " + Arrays.toString(objArr), e13.getCause());
            }
        }

        @Override // p336og.C9682l.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo38800c(Object[] objArr, C11375a c11375a, d dVar) {
            Integer num = this.f36409d.get(dVar.f36401c);
            if (num != null) {
                dVar.mo38795a(c11375a, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + C10275a.m41159c(this.f36407b) + "' for field with name '" + dVar.f36401c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public C9682l(C8711v c8711v, InterfaceC7546d interfaceC7546d, C8712w c8712w, C9675e c9675e, List<InterfaceC7565w> list) {
        this.f36385a = c8711v;
        this.f36386b = interfaceC7546d;
        this.f36387c = c8712w;
        this.f36388d = c9675e;
        this.f36389e = list;
    }

    /* JADX INFO: renamed from: b */
    public static <M extends AccessibleObject & Member> void m38789b(Object obj, M m10) {
        if (Modifier.isStatic(m10.getModifiers())) {
            obj = null;
        }
        if (C8693g0.m35638a(m10, obj)) {
            return;
        }
        throw new C7555m(C10275a.m41163g(m10, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    /* JADX INFO: renamed from: d */
    public static IllegalArgumentException m38790d(Class<?> cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + C10275a.m41162f(field) + " and " + C10275a.m41162f(field2) + "\nSee " + C8697i0.m35645a("duplicate-fields"));
    }

    /* JADX INFO: renamed from: c */
    public final d m38791c(C7548f c7548f, Field field, Method method, String str, C10991a<?> c10991a, boolean z10, boolean z11) {
        AbstractC7542a0<?> c9685o;
        boolean zM35636a = C8691f0.m35636a(c10991a.m43302c());
        int modifiers = field.getModifiers();
        boolean z12 = false;
        if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
            z12 = true;
        }
        InterfaceC8060b interfaceC8060b = (InterfaceC8060b) field.getAnnotation(InterfaceC8060b.class);
        AbstractC7542a0<?> abstractC7542a0M38729c = interfaceC8060b != null ? this.f36388d.m38729c(this.f36385a, c7548f, c10991a, interfaceC8060b, false) : null;
        boolean z13 = abstractC7542a0M38729c != null;
        if (abstractC7542a0M38729c == null) {
            abstractC7542a0M38729c = c7548f.m31298m(c10991a);
        }
        AbstractC7542a0<?> abstractC7542a0 = abstractC7542a0M38729c;
        if (z10) {
            c9685o = z13 ? abstractC7542a0 : new C9685o<>(c7548f, abstractC7542a0, c10991a.m43303d());
        } else {
            c9685o = abstractC7542a0;
        }
        return new b(str, field, z11, method, c9685o, abstractC7542a0, zM35636a, z12);
    }

    @Override // p272lg.InterfaceC7544b0
    public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
        Class<? super T> clsM43302c = c10991a.m43302c();
        if (!Object.class.isAssignableFrom(clsM43302c)) {
            return null;
        }
        if (C10275a.m41168l(clsM43302c)) {
            return new a();
        }
        InterfaceC7565w.a aVarM35639b = C8693g0.m35639b(this.f36389e, clsM43302c);
        if (aVarM35639b != InterfaceC7565w.a.BLOCK_ALL) {
            boolean z10 = aVarM35639b == InterfaceC7565w.a.BLOCK_INACCESSIBLE;
            return C10275a.m41169m(clsM43302c) ? new g(clsM43302c, m38792e(c7548f, c10991a, clsM43302c, z10, true), z10) : new e(this.f36385a.m35679w(c10991a, true), m38792e(c7548f, c10991a, clsM43302c, z10, false));
        }
        throw new C7555m("ReflectionAccessFilter does not permit using reflection for " + clsM43302c + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* JADX INFO: renamed from: e */
    public final f m38792e(C7548f c7548f, C10991a<?> c10991a, Class<?> cls, boolean z10, boolean z11) {
        boolean z12;
        C10991a<?> c10991a2;
        boolean z13;
        int i10;
        int i11;
        d dVar;
        if (cls.isInterface()) {
            return f.f36403c;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C10991a<?> c10991aM43299b = c10991a;
        boolean z14 = z10;
        Class<?> clsM43302c = cls;
        while (clsM43302c != Object.class) {
            Field[] declaredFields = clsM43302c.getDeclaredFields();
            boolean z15 = true;
            boolean z16 = false;
            if (clsM43302c != cls && declaredFields.length > 0) {
                InterfaceC7565w.a aVarM35639b = C8693g0.m35639b(this.f36389e, clsM43302c);
                if (aVarM35639b == InterfaceC7565w.a.BLOCK_ALL) {
                    throw new C7555m("ReflectionAccessFilter does not permit using reflection for " + clsM43302c + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z14 = aVarM35639b == InterfaceC7565w.a.BLOCK_INACCESSIBLE;
            }
            boolean z17 = z14;
            int length = declaredFields.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = i12;
                Field field = declaredFields[i13];
                boolean zM38794g = this.m38794g(field, z15);
                boolean zM38794g2 = this.m38794g(field, z16);
                if (zM38794g || zM38794g2) {
                    Method methodM41164h = null;
                    if (!z11) {
                        z12 = zM38794g2;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        z12 = z16;
                    } else {
                        methodM41164h = C10275a.m41164h(clsM43302c, field);
                        if (!z17) {
                            C10275a.m41171o(methodM41164h);
                        }
                        if (methodM41164h.getAnnotation(InterfaceC8061c.class) != null && field.getAnnotation(InterfaceC8061c.class) == null) {
                            throw new C7555m("@SerializedName on " + C10275a.m41163g(methodM41164h, z16) + " is not supported");
                        }
                        z12 = zM38794g2;
                    }
                    if (!z17 && methodM41164h == null) {
                        C10275a.m41171o(field);
                    }
                    Type typeM35703p = C8713x.m35703p(c10991aM43299b.m43303d(), clsM43302c, field.getGenericType());
                    List<String> listM38793f = this.m38793f(field);
                    c10991a2 = c10991aM43299b;
                    z13 = false;
                    String str = listM38793f.get(0);
                    i10 = i13;
                    i11 = length;
                    d dVarM38791c = this.m38791c(c7548f, field, methodM41164h, str, C10991a.m43299b(typeM35703p), zM38794g, z17);
                    if (z12) {
                        for (String str2 : listM38793f) {
                            d dVar2 = (d) linkedHashMap.put(str2, dVarM38791c);
                            if (dVar2 != null) {
                                throw m38790d(cls, str2, dVar2.f36400b, field);
                            }
                        }
                    }
                    if (zM38794g && (dVar = (d) linkedHashMap2.put(str, dVarM38791c)) != null) {
                        throw m38790d(cls, str, dVar.f36400b, field);
                    }
                } else {
                    i11 = length;
                    i10 = i13;
                    c10991a2 = c10991aM43299b;
                    z13 = z16;
                }
                i12 = i10 + 1;
                this = this;
                z16 = z13;
                c10991aM43299b = c10991a2;
                length = i11;
                z15 = true;
            }
            c10991aM43299b = C10991a.m43299b(C8713x.m35703p(c10991aM43299b.m43303d(), clsM43302c, clsM43302c.getGenericSuperclass()));
            clsM43302c = c10991aM43299b.m43302c();
            z14 = z17;
        }
        return new f(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    /* JADX INFO: renamed from: f */
    public final List<String> m38793f(Field field) {
        String strMo31280b;
        List<String> listM31281a;
        InterfaceC8061c interfaceC8061c = (InterfaceC8061c) field.getAnnotation(InterfaceC8061c.class);
        if (interfaceC8061c == null) {
            strMo31280b = this.f36386b.mo31280b(field);
            listM31281a = this.f36386b.m31281a(field);
        } else {
            String strValue = interfaceC8061c.value();
            List<String> listAsList = Arrays.asList(interfaceC8061c.alternate());
            strMo31280b = strValue;
            listM31281a = listAsList;
        }
        if (listM31281a.isEmpty()) {
            return Collections.singletonList(strMo31280b);
        }
        ArrayList arrayList = new ArrayList(listM31281a.size() + 1);
        arrayList.add(strMo31280b);
        arrayList.addAll(listM31281a);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m38794g(Field field, boolean z10) {
        return !this.f36387c.m35683c(field, z10);
    }
}
