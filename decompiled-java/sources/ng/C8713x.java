package ng;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;

/* JADX INFO: renamed from: ng.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C8713x {

    /* JADX INFO: renamed from: a */
    public static final Type[] f33194a = new Type[0];

    /* JADX INFO: renamed from: ng.x$a */
    public static final class a implements GenericArrayType, Serializable {

        /* JADX INFO: renamed from: a */
        public final Type f33195a;

        public a(Type type) {
            Objects.requireNonNull(type);
            this.f33195a = C8713x.m35689b(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C8713x.m35693f(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f33195a;
        }

        public int hashCode() {
            return this.f33195a.hashCode();
        }

        public String toString() {
            return C8713x.m35708u(this.f33195a) + "[]";
        }
    }

    /* JADX INFO: renamed from: ng.x$b */
    public static final class b implements ParameterizedType, Serializable {

        /* JADX INFO: renamed from: a */
        public final Type f33196a;

        /* JADX INFO: renamed from: b */
        public final Type f33197b;

        /* JADX INFO: renamed from: c */
        public final Type[] f33198c;

        public b(Type type, Class<?> cls, Type... typeArr) {
            Objects.requireNonNull(cls);
            if (type == null && C8713x.m35702o(cls)) {
                throw new IllegalArgumentException("Must specify owner type for " + cls);
            }
            this.f33196a = type == null ? null : C8713x.m35689b(type);
            this.f33197b = C8713x.m35689b(cls);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f33198c = typeArr2;
            int length = typeArr2.length;
            for (int i10 = 0; i10 < length; i10++) {
                Objects.requireNonNull(this.f33198c[i10]);
                C8713x.m35690c(this.f33198c[i10]);
                Type[] typeArr3 = this.f33198c;
                typeArr3[i10] = C8713x.m35689b(typeArr3[i10]);
            }
        }

        /* JADX INFO: renamed from: a */
        public static int m35709a(Object obj) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C8713x.m35693f(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f33198c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f33196a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f33197b;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f33198c) ^ this.f33197b.hashCode()) ^ m35709a(this.f33196a);
        }

        public String toString() {
            int length = this.f33198c.length;
            if (length == 0) {
                return C8713x.m35708u(this.f33197b);
            }
            StringBuilder sb2 = new StringBuilder((length + 1) * 30);
            sb2.append(C8713x.m35708u(this.f33197b));
            sb2.append("<");
            sb2.append(C8713x.m35708u(this.f33198c[0]));
            for (int i10 = 1; i10 < length; i10++) {
                sb2.append(", ");
                sb2.append(C8713x.m35708u(this.f33198c[i10]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: ng.x$c */
    public static final class c implements WildcardType, Serializable {

        /* JADX INFO: renamed from: a */
        public final Type f33199a;

        /* JADX INFO: renamed from: b */
        public final Type f33200b;

        public c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException("At most one lower bound is supported");
            }
            if (typeArr.length != 1) {
                throw new IllegalArgumentException("Exactly one upper bound must be specified");
            }
            if (typeArr2.length != 1) {
                Objects.requireNonNull(typeArr[0]);
                C8713x.m35690c(typeArr[0]);
                this.f33200b = null;
                this.f33199a = C8713x.m35689b(typeArr[0]);
                return;
            }
            Objects.requireNonNull(typeArr2[0]);
            C8713x.m35690c(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                throw new IllegalArgumentException("When lower bound is specified, upper bound must be Object");
            }
            this.f33200b = C8713x.m35689b(typeArr2[0]);
            this.f33199a = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C8713x.m35693f(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f33200b;
            return type != null ? new Type[]{type} : C8713x.f33194a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f33199a};
        }

        public int hashCode() {
            Type type = this.f33200b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f33199a.hashCode() + 31);
        }

        public String toString() {
            if (this.f33200b != null) {
                return "? super " + C8713x.m35708u(this.f33200b);
            }
            if (this.f33199a == Object.class) {
                return "?";
            }
            return "? extends " + C8713x.m35708u(this.f33199a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static GenericArrayType m35688a(Type type) {
        return new a(type);
    }

    /* JADX INFO: renamed from: b */
    public static Type m35689b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new a(m35689b(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* JADX INFO: renamed from: c */
    public static void m35690c(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException("Primitive type is not allowed");
        }
    }

    /* JADX INFO: renamed from: d */
    public static Class<?> m35691d(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m35692e(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m35693f(Type type, Type type2) {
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
            return m35692e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m35693f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: g */
    public static Type m35694g(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* JADX INFO: renamed from: h */
    public static Type m35695h(Type type, Class<?> cls) {
        Type typeM35699l = m35699l(type, cls, Collection.class);
        return typeM35699l instanceof ParameterizedType ? ((ParameterizedType) typeM35699l).getActualTypeArguments()[0] : Object.class;
    }

    /* JADX INFO: renamed from: i */
    public static Type m35696i(Type type, Class<?> cls, Class<?> cls2) {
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
                    return m35696i(cls.getGenericInterfaces()[i10], interfaces[i10], cls2);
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
                    return m35696i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: j */
    public static Type[] m35697j(Type type, Class<?> cls) {
        if (Properties.class.isAssignableFrom(cls)) {
            return new Type[]{String.class, String.class};
        }
        Type typeM35699l = m35699l(type, cls, Map.class);
        return typeM35699l instanceof ParameterizedType ? ((ParameterizedType) typeM35699l).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* JADX INFO: renamed from: k */
    public static Class<?> m35698k(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(m35698k(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m35698k(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: l */
    public static Type m35699l(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        if (cls2.isAssignableFrom(cls)) {
            return m35703p(type, cls, m35696i(type, cls, cls2));
        }
        throw new IllegalArgumentException(cls + " is not the same as or a subtype of " + cls2);
    }

    /* JADX INFO: renamed from: m */
    public static int m35700m(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (obj.equals(objArr[i10])) {
                return i10;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: n */
    public static ParameterizedType m35701n(Type type, Class<?> cls, Type... typeArr) {
        return new b(type, cls, typeArr);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m35702o(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (!Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static Type m35703p(Type type, Class<?> cls, Type type2) {
        return m35704q(type, cls, type2, new HashMap());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8 A[EDGE_INSN: B:50:0x00c8->B:56:0x00de BREAK  A[LOOP:0: B:3:0x0001->B:62:?]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:65:0x009b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.Map, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type>] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX INFO: renamed from: q */
    public static Type m35704q(Type type, Class<?> cls, Type type2, Map<TypeVariable<?>, Type> map) {
        int i10;
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeM35704q;
        Type typeM35704q2;
        boolean zM35692e;
        int length;
        Type[] typeArr;
        boolean z10;
        Type typeM35701n;
        Type typeM35704q3;
        Type genericComponentType;
        Type typeM35704q4;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                type2 = m35706s(typeM35704q);
                                break;
                            }
                            typeM35704q2 = m35704q(type, cls, lowerBounds[0], map);
                            if (typeM35704q2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = m35707t(typeM35704q2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        Type typeM35704q5 = m35704q(type, cls, ownerType, map);
                        zM35692e = m35692e(typeM35704q5, ownerType);
                        Type[] actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        typeArr = actualTypeArguments;
                        z10 = false;
                        for (i10 = 0; i10 < length; i10++) {
                            typeM35704q3 = m35704q(type, cls, typeArr[i10], map);
                            if (m35692e(typeM35704q3, typeArr[i10])) {
                                if (!z10) {
                                    typeArr = (Type[]) typeArr.clone();
                                    z10 = true;
                                }
                                typeArr[i10] = typeM35704q3;
                            }
                        }
                        if (!zM35692e) {
                        }
                        typeM35701n = m35701n(typeM35704q5, (Class) type2.getRawType(), typeArr);
                        type2 = typeM35701n;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM35704q4 = m35704q(type, cls, genericComponentType, map);
                    if (m35692e(genericComponentType, typeM35704q4)) {
                        typeM35701n = m35688a(typeM35704q4);
                        type2 = typeM35701n;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (typeM35704q = m35704q(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    type2 = m35706s(typeM35704q);
                                    break;
                                }
                                break;
                                break;
                            }
                            typeM35704q2 = m35704q(type, cls, lowerBounds[0], map);
                            if (typeM35704q2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = m35707t(typeM35704q2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        Type typeM35704q6 = m35704q(type, cls, ownerType2, map);
                        zM35692e = m35692e(typeM35704q6, ownerType2);
                        Type[] actualTypeArguments2 = type2.getActualTypeArguments();
                        length = actualTypeArguments2.length;
                        typeArr = actualTypeArguments2;
                        z10 = false;
                        while (i10 < length) {
                            typeM35704q3 = m35704q(type, cls, typeArr[i10], map);
                            if (m35692e(typeM35704q3, typeArr[i10])) {
                                if (!z10) {
                                    typeArr = (Type[]) typeArr.clone();
                                    z10 = true;
                                }
                                typeArr[i10] = typeM35704q3;
                            }
                        }
                        if (!zM35692e && !z10) {
                            break;
                        }
                        typeM35701n = m35701n(typeM35704q6, (Class) type2.getRawType(), typeArr);
                        type2 = typeM35701n;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM35704q4 = m35704q(type, cls, genericComponentType, map);
                    if (m35692e(genericComponentType, typeM35704q4)) {
                        break;
                    }
                    typeM35701n = m35688a(typeM35704q4);
                    type2 = typeM35701n;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeM35704q7 = m35704q(type, cls, componentType, map);
                if (!m35692e(componentType, typeM35704q7)) {
                    typeM35701n = m35688a(typeM35704q7);
                    type2 = typeM35701n;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            type2 = m35705r(type, cls, typeVariable);
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    /* JADX INFO: renamed from: r */
    public static Type m35705r(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsM35691d = m35691d(typeVariable);
        if (clsM35691d != null) {
            Type typeM35696i = m35696i(type, cls, clsM35691d);
            if (typeM35696i instanceof ParameterizedType) {
                return ((ParameterizedType) typeM35696i).getActualTypeArguments()[m35700m(clsM35691d.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* JADX INFO: renamed from: s */
    public static WildcardType m35706s(Type type) {
        return new c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f33194a);
    }

    /* JADX INFO: renamed from: t */
    public static WildcardType m35707t(Type type) {
        return new c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* JADX INFO: renamed from: u */
    public static String m35708u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
