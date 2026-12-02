package p445sw;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import mv.AbstractC8403i0;
import p115ew.C4722e;
import p638kotlin.Unit;

/* JADX INFO: renamed from: sw.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11136c0 {

    /* JADX INFO: renamed from: a */
    public static final Type[] f41216a = new Type[0];

    /* JADX INFO: renamed from: b */
    public static boolean f41217b = true;

    /* JADX INFO: renamed from: sw.c0$a */
    public static final class a implements GenericArrayType {

        /* JADX INFO: renamed from: a */
        public final Type f41218a;

        public a(Type type) {
            this.f41218a = type;
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C11136c0.m43827d(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f41218a;
        }

        public int hashCode() {
            return this.f41218a.hashCode();
        }

        public String toString() {
            return C11136c0.m43844u(this.f41218a) + "[]";
        }
    }

    /* JADX INFO: renamed from: sw.c0$b */
    public static final class b implements ParameterizedType {

        /* JADX INFO: renamed from: a */
        public final Type f41219a;

        /* JADX INFO: renamed from: b */
        public final Type f41220b;

        /* JADX INFO: renamed from: c */
        public final Type[] f41221c;

        public b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                C11136c0.m43825b(type3);
            }
            this.f41219a = type;
            this.f41220b = type2;
            this.f41221c = (Type[]) typeArr.clone();
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C11136c0.m43827d(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f41221c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f41219a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f41220b;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.f41221c) ^ this.f41220b.hashCode();
            Type type = this.f41219a;
            return iHashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.f41221c;
            if (typeArr.length == 0) {
                return C11136c0.m43844u(this.f41220b);
            }
            StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
            sb2.append(C11136c0.m43844u(this.f41220b));
            sb2.append("<");
            sb2.append(C11136c0.m43844u(this.f41221c[0]));
            for (int i10 = 1; i10 < this.f41221c.length; i10++) {
                sb2.append(", ");
                sb2.append(C11136c0.m43844u(this.f41221c[i10]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: sw.c0$c */
    public static final class c implements WildcardType {

        /* JADX INFO: renamed from: a */
        public final Type f41222a;

        /* JADX INFO: renamed from: b */
        public final Type f41223b;

        public c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr.length != 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr2.length != 1) {
                typeArr[0].getClass();
                C11136c0.m43825b(typeArr[0]);
                this.f41223b = null;
                this.f41222a = typeArr[0];
                return;
            }
            typeArr2[0].getClass();
            C11136c0.m43825b(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                throw new IllegalArgumentException();
            }
            this.f41223b = typeArr2[0];
            this.f41222a = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C11136c0.m43827d(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f41223b;
            return type != null ? new Type[]{type} : C11136c0.f41216a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f41222a};
        }

        public int hashCode() {
            Type type = this.f41223b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f41222a.hashCode() + 31);
        }

        public String toString() {
            if (this.f41223b != null) {
                return "? super " + C11136c0.m43844u(this.f41223b);
            }
            if (this.f41222a == Object.class) {
                return "?";
            }
            return "? extends " + C11136c0.m43844u(this.f41222a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC8403i0 m43824a(AbstractC8403i0 abstractC8403i0) {
        C4722e c4722e = new C4722e();
        abstractC8403i0.getF31988f().mo22385a0(c4722e);
        return AbstractC8403i0.m34479g(abstractC8403i0.getF31986d(), abstractC8403i0.getF31987e(), c4722e);
    }

    /* JADX INFO: renamed from: b */
    public static void m43825b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static Class<?> m43826c(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m43827d(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m43827d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: e */
    public static Type m43828e(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m43828e(cls.getGenericInterfaces()[i10], interfaces[i10], cls2);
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
                    return m43828e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: f */
    public static Type m43829f(int i10, ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[i10];
        return type instanceof WildcardType ? ((WildcardType) type).getLowerBounds()[0] : type;
    }

    /* JADX INFO: renamed from: g */
    public static Type m43830g(int i10, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i10 >= 0 && i10 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i10];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        throw new IllegalArgumentException("Index " + i10 + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    /* JADX INFO: renamed from: h */
    public static Class<?> m43831h(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(m43831h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m43831h(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    /* JADX INFO: renamed from: i */
    public static Type m43832i(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return m43841r(type, cls, m43828e(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: j */
    public static boolean m43833j(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m43833j(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return m43833j(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: k */
    public static int m43834k(Object[] objArr, Object obj) {
        for (int i10 = 0; i10 < objArr.length; i10++) {
            if (obj.equals(objArr[i10])) {
                return i10;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m43835l(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m43836m(Type type) {
        return f41217b && type == Unit.class;
    }

    /* JADX INFO: renamed from: n */
    public static RuntimeException m43837n(Method method, String str, Object... objArr) {
        return m43838o(method, null, str, objArr);
    }

    /* JADX INFO: renamed from: o */
    public static RuntimeException m43838o(Method method, Throwable th2, String str, Object... objArr) {
        return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), th2);
    }

    /* JADX INFO: renamed from: p */
    public static RuntimeException m43839p(Method method, int i10, String str, Object... objArr) {
        return m43837n(method, str + " (" + C11153t.f41338b.mo43891a(method, i10) + ")", objArr);
    }

    /* JADX INFO: renamed from: q */
    public static RuntimeException m43840q(Method method, Throwable th2, int i10, String str, Object... objArr) {
        return m43838o(method, th2, str + " (" + C11153t.f41338b.mo43891a(method, i10) + ")", objArr);
    }

    /* JADX INFO: renamed from: r */
    public static Type m43841r(Type type, Class<?> cls, Type type2) {
        Type type3 = type2;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type typeM43842s = m43842s(type, cls, typeVariable);
            if (typeM43842s == typeVariable) {
                return typeM43842s;
            }
            type3 = typeM43842s;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeM43841r = m43841r(type, cls, componentType);
                return componentType == typeM43841r ? cls2 : new a(typeM43841r);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM43841r2 = m43841r(type, cls, genericComponentType);
            return genericComponentType == typeM43841r2 ? genericArrayType : new a(typeM43841r2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM43841r3 = m43841r(type, cls, ownerType);
            boolean z10 = typeM43841r3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i10 = 0; i10 < length; i10++) {
                Type typeM43841r4 = m43841r(type, cls, actualTypeArguments[i10]);
                if (typeM43841r4 != actualTypeArguments[i10]) {
                    if (!z10) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z10 = true;
                    }
                    actualTypeArguments[i10] = typeM43841r4;
                }
            }
            return z10 ? new b(typeM43841r3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z11 = type3 instanceof WildcardType;
        Type type4 = type3;
        if (z11) {
            WildcardType wildcardType = (WildcardType) type3;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM43841r5 = m43841r(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (typeM43841r5 != lowerBounds[0]) {
                    return new c(new Type[]{Object.class}, new Type[]{typeM43841r5});
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM43841r6 = m43841r(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeM43841r6 != upperBounds[0]) {
                        return new c(new Type[]{typeM43841r6}, f41216a);
                    }
                }
            }
        }
        return type4;
    }

    /* JADX INFO: renamed from: s */
    public static Type m43842s(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsM43826c = m43826c(typeVariable);
        if (clsM43826c != null) {
            Type typeM43828e = m43828e(type, cls, clsM43826c);
            if (typeM43828e instanceof ParameterizedType) {
                return ((ParameterizedType) typeM43828e).getActualTypeArguments()[m43834k(clsM43826c.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* JADX INFO: renamed from: t */
    public static void m43843t(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    /* JADX INFO: renamed from: u */
    public static String m43844u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
