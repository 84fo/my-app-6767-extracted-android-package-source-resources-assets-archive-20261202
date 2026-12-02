package hn;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Properties;
import p225jn.C6898c;

/* JADX INFO: renamed from: hn.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6227a0 {
    /* JADX INFO: renamed from: a */
    public static Type m26922a(Type type) {
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        if (type instanceof Class) {
            return ((Class) type).getComponentType();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static GenericArrayType m26923b(Type type) {
        return new C6898c.a(type);
    }

    /* JADX INFO: renamed from: c */
    public static Type m26924c(Type type, Class<?> cls) {
        Type typeM26929h = m26929h(type, cls, Collection.class);
        if (typeM26929h instanceof WildcardType) {
            typeM26929h = ((WildcardType) typeM26929h).getUpperBounds()[0];
        }
        return typeM26929h instanceof ParameterizedType ? ((ParameterizedType) typeM26929h).getActualTypeArguments()[0] : Object.class;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m26925d(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type2 instanceof GenericArrayType ? m26925d(((Class) type).getComponentType(), ((GenericArrayType) type2).getGenericComponentType()) : type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return m26925d(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType instanceof C6898c.b ? ((C6898c.b) parameterizedType).f27176c : parameterizedType.getActualTypeArguments(), parameterizedType2 instanceof C6898c.b ? ((C6898c.b) parameterizedType2).f27176c : parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof Class) {
                return m26925d(((Class) type2).getComponentType(), ((GenericArrayType) type).getGenericComponentType());
            }
            if (type2 instanceof GenericArrayType) {
                return m26925d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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
    public static String m26926e(String str) {
        return str.replace("$", "_") + "JsonAdapter";
    }

    /* JADX INFO: renamed from: f */
    public static Type m26927f(Type type) {
        Class<?> clsM26928g = m26928g(type);
        return C6898c.m28987q(type, clsM26928g, clsM26928g.getGenericSuperclass());
    }

    /* JADX INFO: renamed from: g */
    public static Class<?> m26928g(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(m26928g(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m26928g(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: h */
    public static Type m26929h(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C6898c.m28987q(type, cls, C6898c.m28975e(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: i */
    public static Type[] m26930i(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeM26929h = m26929h(type, cls, Map.class);
        return typeM26929h instanceof ParameterizedType ? ((ParameterizedType) typeM26929h).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* JADX INFO: renamed from: j */
    public static ParameterizedType m26931j(Type type, Type... typeArr) {
        if (typeArr.length != 0) {
            return new C6898c.b(null, type, typeArr);
        }
        throw new IllegalArgumentException("Missing type arguments for " + type);
    }

    /* JADX INFO: renamed from: k */
    public static WildcardType m26932k(Type type) {
        return new C6898c.c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, C6898c.f27169b);
    }

    /* JADX INFO: renamed from: l */
    public static WildcardType m26933l(Type type) {
        return new C6898c.c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }
}
