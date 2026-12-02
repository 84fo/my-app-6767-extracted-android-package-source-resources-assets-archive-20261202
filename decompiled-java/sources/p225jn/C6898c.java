package p225jn;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.C6227a0;
import hn.C6236j;
import hn.C6249w;
import hn.InterfaceC6233g;
import hn.InterfaceC6235i;
import hn.InterfaceC6238l;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: jn.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6898c {

    /* JADX INFO: renamed from: a */
    public static final Set<Annotation> f27168a = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: b */
    public static final Type[] f27169b = new Type[0];

    /* JADX INFO: renamed from: c */
    public static final Class<?> f27170c;

    /* JADX INFO: renamed from: d */
    public static final Class<? extends Annotation> f27171d;

    /* JADX INFO: renamed from: e */
    public static final Map<Class<?>, Class<?>> f27172e;

    /* JADX INFO: renamed from: jn.c$a */
    public static final class a implements GenericArrayType {

        /* JADX INFO: renamed from: a */
        public final Type f27173a;

        public a(Type type) {
            this.f27173a = C6898c.m28971a(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C6227a0.m26925d(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f27173a;
        }

        public int hashCode() {
            return this.f27173a.hashCode();
        }

        public String toString() {
            return C6898c.m28992v(this.f27173a) + "[]";
        }
    }

    /* JADX INFO: renamed from: jn.c$b */
    public static final class b implements ParameterizedType {

        /* JADX INFO: renamed from: a */
        public final Type f27174a;

        /* JADX INFO: renamed from: b */
        public final Type f27175b;

        /* JADX INFO: renamed from: c */
        public final Type[] f27176c;

        public b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class<?> enclosingClass = ((Class) type2).getEnclosingClass();
                if (type != null) {
                    if (enclosingClass == null || C6227a0.m26928g(type) != enclosingClass) {
                        throw new IllegalArgumentException("unexpected owner type for " + type2 + ": " + type);
                    }
                } else if (enclosingClass != null) {
                    throw new IllegalArgumentException("unexpected owner type for " + type2 + ": null");
                }
            }
            this.f27174a = type == null ? null : C6898c.m28971a(type);
            this.f27175b = C6898c.m28971a(type2);
            this.f27176c = (Type[]) typeArr.clone();
            int i10 = 0;
            while (true) {
                Type[] typeArr2 = this.f27176c;
                if (i10 >= typeArr2.length) {
                    return;
                }
                typeArr2[i10].getClass();
                C6898c.m28972b(this.f27176c[i10]);
                Type[] typeArr3 = this.f27176c;
                typeArr3[i10] = C6898c.m28971a(typeArr3[i10]);
                i10++;
            }
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C6227a0.m26925d(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f27176c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f27174a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f27175b;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f27176c) ^ this.f27175b.hashCode()) ^ C6898c.m28977g(this.f27174a);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((this.f27176c.length + 1) * 30);
            sb2.append(C6898c.m28992v(this.f27175b));
            if (this.f27176c.length == 0) {
                return sb2.toString();
            }
            sb2.append("<");
            sb2.append(C6898c.m28992v(this.f27176c[0]));
            for (int i10 = 1; i10 < this.f27176c.length; i10++) {
                sb2.append(", ");
                sb2.append(C6898c.m28992v(this.f27176c[i10]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: jn.c$c */
    public static final class c implements WildcardType {

        /* JADX INFO: renamed from: a */
        public final Type f27177a;

        /* JADX INFO: renamed from: b */
        public final Type f27178b;

        public c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr.length != 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr2.length != 1) {
                typeArr[0].getClass();
                C6898c.m28972b(typeArr[0]);
                this.f27178b = null;
                this.f27177a = C6898c.m28971a(typeArr[0]);
                return;
            }
            typeArr2[0].getClass();
            C6898c.m28972b(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                throw new IllegalArgumentException();
            }
            this.f27178b = C6898c.m28971a(typeArr2[0]);
            this.f27177a = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C6227a0.m26925d(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f27178b;
            return type != null ? new Type[]{type} : C6898c.f27169b;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f27177a};
        }

        public int hashCode() {
            Type type = this.f27178b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f27177a.hashCode() + 31);
        }

        public String toString() {
            if (this.f27178b != null) {
                return "? super " + C6898c.m28992v(this.f27178b);
            }
            if (this.f27177a == Object.class) {
                return "?";
            }
            return "? extends " + C6898c.m28992v(this.f27177a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Class<? extends Annotation> cls;
        try {
            cls = Class.forName(getKotlinMetadataClassName());
        } catch (ClassNotFoundException unused) {
            cls = 0;
        }
        f27171d = cls;
        f27170c = DefaultConstructorMarker.class;
        LinkedHashMap linkedHashMap = new LinkedHashMap(16);
        linkedHashMap.put(Boolean.TYPE, Boolean.class);
        linkedHashMap.put(Byte.TYPE, Byte.class);
        linkedHashMap.put(Character.TYPE, Character.class);
        linkedHashMap.put(Double.TYPE, Double.class);
        linkedHashMap.put(Float.TYPE, Float.class);
        linkedHashMap.put(Integer.TYPE, Integer.class);
        linkedHashMap.put(Long.TYPE, Long.class);
        linkedHashMap.put(Short.TYPE, Short.class);
        linkedHashMap.put(Void.TYPE, Void.class);
        f27172e = Collections.unmodifiableMap(linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public static Type m28971a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new a(m28971a(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            if (type instanceof b) {
                return type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return type instanceof a ? type : new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType) || (type instanceof c)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* JADX INFO: renamed from: b */
    public static void m28972b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException("Unexpected primitive " + type + ". Use the boxed type.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static Class<?> m28973c(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC6234h<?> m28974d(C6249w c6249w, Type type, Class<?> cls) throws NoSuchMethodException {
        Constructor<?> declaredConstructor;
        Object[] objArr;
        InterfaceC6235i interfaceC6235i = (InterfaceC6235i) cls.getAnnotation(InterfaceC6235i.class);
        Class<?> cls2 = null;
        if (interfaceC6235i == null || !interfaceC6235i.generateAdapter()) {
            return null;
        }
        try {
            try {
                Class<?> cls3 = Class.forName(C6227a0.m26926e(cls.getName()), true, cls.getClassLoader());
                try {
                    if (type instanceof ParameterizedType) {
                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                        try {
                            declaredConstructor = cls3.getDeclaredConstructor(C6249w.class, Type[].class);
                            objArr = new Object[]{c6249w, actualTypeArguments};
                        } catch (NoSuchMethodException unused) {
                            declaredConstructor = cls3.getDeclaredConstructor(Type[].class);
                            objArr = new Object[]{actualTypeArguments};
                        }
                    } else {
                        try {
                            objArr = new Object[]{c6249w};
                            declaredConstructor = cls3.getDeclaredConstructor(C6249w.class);
                        } catch (NoSuchMethodException unused2) {
                            declaredConstructor = cls3.getDeclaredConstructor(null);
                            objArr = new Object[0];
                        }
                    }
                    declaredConstructor.setAccessible(true);
                    return ((AbstractC6234h) declaredConstructor.newInstance(objArr)).nullSafe();
                } catch (NoSuchMethodException e10) {
                    e = e10;
                    cls2 = cls3;
                    if ((type instanceof ParameterizedType) || cls2.getTypeParameters().length == 0) {
                        throw new RuntimeException("Failed to find the generated JsonAdapter constructor for " + type, e);
                    }
                    throw new RuntimeException("Failed to find the generated JsonAdapter constructor for '" + type + "'. Suspiciously, the type was not parameterized but the target class '" + cls2.getCanonicalName() + "' is generic. Consider using Types#newParameterizedType() to define these missing type variables.", e);
                }
            } catch (NoSuchMethodException e11) {
                e = e11;
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type, e12);
        } catch (IllegalAccessException e13) {
            throw new RuntimeException("Failed to access the generated JsonAdapter for " + type, e13);
        } catch (InstantiationException e14) {
            throw new RuntimeException("Failed to instantiate the generated JsonAdapter for " + type, e14);
        } catch (InvocationTargetException e15) {
            throw m28990t(e15);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Type m28975e(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i10 = 0; i10 < length; i10++) {
                Class<?> cls3 = interfaces[i10];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i10];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m28975e(cls.getGenericInterfaces()[i10], interfaces[i10], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m28975e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m28976f(Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().getSimpleName().equals("Nullable")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static int m28977g(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    private static String getKotlinMetadataClassName() {
        return "kotlin.Metadata";
    }

    /* JADX INFO: renamed from: h */
    public static int m28978h(Object[] objArr, Object obj) {
        for (int i10 = 0; i10 < objArr.length; i10++) {
            if (obj.equals(objArr[i10])) {
                return i10;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m28979i(Class<?> cls) {
        Class<? extends Annotation> cls2 = f27171d;
        return cls2 != null && cls.isAnnotationPresent(cls2);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m28980j(Class<?> cls) {
        String name = cls.getName();
        return name.startsWith("android.") || name.startsWith("androidx.") || name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("kotlin.") || name.startsWith("kotlinx.") || name.startsWith("scala.");
    }

    /* JADX INFO: renamed from: k */
    public static Set<? extends Annotation> m28981k(AnnotatedElement annotatedElement) {
        return m28982l(annotatedElement.getAnnotations());
    }

    /* JADX INFO: renamed from: l */
    public static Set<? extends Annotation> m28982l(Annotation[] annotationArr) {
        LinkedHashSet linkedHashSet = null;
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().isAnnotationPresent(InterfaceC6238l.class)) {
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.add(annotation);
            }
        }
        return linkedHashSet != null ? Collections.unmodifiableSet(linkedHashSet) : f27168a;
    }

    /* JADX INFO: renamed from: m */
    public static String m28983m(String str, InterfaceC6233g interfaceC6233g) {
        if (interfaceC6233g != null) {
            String strName = interfaceC6233g.name();
            if (!"\u0000".equals(strName)) {
                return strName;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: n */
    public static String m28984n(String str, AnnotatedElement annotatedElement) {
        return m28983m(str, (InterfaceC6233g) annotatedElement.getAnnotation(InterfaceC6233g.class));
    }

    /* JADX INFO: renamed from: o */
    public static C6236j m28985o(String str, String str2, AbstractC6239m abstractC6239m) {
        String strM26974x = abstractC6239m.m26974x();
        return new C6236j(str2.equals(str) ? String.format("Required value '%s' missing at %s", str, strM26974x) : String.format("Required value '%s' (JSON name '%s') missing at %s", str, str2, strM26974x));
    }

    /* JADX INFO: renamed from: p */
    public static Type m28986p(Type type) {
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        if (wildcardType.getLowerBounds().length != 0) {
            return type;
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (upperBounds.length == 1) {
            return upperBounds[0];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: q */
    public static Type m28987q(Type type, Class<?> cls, Type type2) {
        return m28988r(type, cls, type2, new LinkedHashSet());
    }

    /* JADX INFO: renamed from: r */
    public static Type m28988r(Type type, Class<?> cls, Type type2, Collection<TypeVariable<?>> collection) {
        while (type2 instanceof TypeVariable) {
            TypeVariable<?> typeVariable = (TypeVariable) type2;
            if (collection.contains(typeVariable)) {
                return type2;
            }
            collection.add(typeVariable);
            type2 = m28989s(type, cls, typeVariable);
            if (type2 == typeVariable) {
                return type2;
            }
        }
        if (type2 instanceof Class) {
            Class cls2 = (Class) type2;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeM28988r = m28988r(type, cls, componentType, collection);
                return componentType == typeM28988r ? cls2 : C6227a0.m26923b(typeM28988r);
            }
        }
        if (type2 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type2;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM28988r2 = m28988r(type, cls, genericComponentType, collection);
            return genericComponentType == typeM28988r2 ? genericArrayType : C6227a0.m26923b(typeM28988r2);
        }
        if (type2 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM28988r3 = m28988r(type, cls, ownerType, collection);
            boolean z10 = typeM28988r3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i10 = 0; i10 < length; i10++) {
                Type typeM28988r4 = m28988r(type, cls, actualTypeArguments[i10], collection);
                if (typeM28988r4 != actualTypeArguments[i10]) {
                    if (!z10) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z10 = true;
                    }
                    actualTypeArguments[i10] = typeM28988r4;
                }
            }
            return z10 ? new b(typeM28988r3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z11 = type2 instanceof WildcardType;
        Type type3 = type2;
        if (z11) {
            WildcardType wildcardType = (WildcardType) type2;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM28988r5 = m28988r(type, cls, lowerBounds[0], collection);
                type3 = wildcardType;
                if (typeM28988r5 != lowerBounds[0]) {
                    return C6227a0.m26933l(typeM28988r5);
                }
            } else {
                type3 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM28988r6 = m28988r(type, cls, upperBounds[0], collection);
                    type3 = wildcardType;
                    if (typeM28988r6 != upperBounds[0]) {
                        return C6227a0.m26932k(typeM28988r6);
                    }
                }
            }
        }
        return type3;
    }

    /* JADX INFO: renamed from: s */
    public static Type m28989s(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsM28973c = m28973c(typeVariable);
        if (clsM28973c != null) {
            Type typeM28975e = m28975e(type, cls, clsM28973c);
            if (typeM28975e instanceof ParameterizedType) {
                return ((ParameterizedType) typeM28975e).getActualTypeArguments()[m28978h(clsM28973c.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* JADX INFO: renamed from: t */
    public static RuntimeException m28990t(InvocationTargetException invocationTargetException) {
        Throwable targetException = invocationTargetException.getTargetException();
        if (targetException instanceof RuntimeException) {
            throw ((RuntimeException) targetException);
        }
        if (targetException instanceof Error) {
            throw ((Error) targetException);
        }
        throw new RuntimeException(targetException);
    }

    /* JADX INFO: renamed from: u */
    public static String m28991u(Type type, Set<? extends Annotation> set) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(type);
        if (set.isEmpty()) {
            str = " (with no annotations)";
        } else {
            str = " annotated " + set;
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: v */
    public static String m28992v(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX INFO: renamed from: w */
    public static boolean m28993w(Type type, Type type2) {
        return C6227a0.m26925d(type, type2);
    }

    /* JADX INFO: renamed from: x */
    public static C6236j m28994x(String str, String str2, AbstractC6239m abstractC6239m) {
        String strM26974x = abstractC6239m.m26974x();
        return new C6236j(str2.equals(str) ? String.format("Non-null value '%s' was null at %s", str, strM26974x) : String.format("Non-null value '%s' (JSON name '%s') was null at %s", str, str2, strM26974x));
    }
}
