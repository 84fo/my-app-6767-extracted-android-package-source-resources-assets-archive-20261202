package sg;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Objects;
import ng.C8697i0;
import ng.C8713x;

/* JADX INFO: renamed from: sg.a */
/* JADX INFO: loaded from: classes2.dex */
public class C10991a<T> {

    /* JADX INFO: renamed from: a */
    public final Class<? super T> f40648a;

    /* JADX INFO: renamed from: b */
    public final Type f40649b;

    /* JADX INFO: renamed from: c */
    public final int f40650c;

    public C10991a() {
        Type typeM43304e = m43304e();
        this.f40649b = typeM43304e;
        this.f40648a = (Class<? super T>) C8713x.m35698k(typeM43304e);
        this.f40650c = typeM43304e.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public static <T> C10991a<T> m43298a(Class<T> cls) {
        return new C10991a<>(cls);
    }

    /* JADX INFO: renamed from: b */
    public static C10991a<?> m43299b(Type type) {
        return new C10991a<>(type);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m43300f() {
        return !Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true");
    }

    /* JADX INFO: renamed from: g */
    public static void m43301g(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + typeVariable.getName() + " declared by " + typeVariable.getGenericDeclaration() + "\nSee " + C8697i0.m35645a("typetoken-type-variable"));
        }
        if (type instanceof GenericArrayType) {
            m43301g(((GenericArrayType) type).getGenericComponentType());
            return;
        }
        int i10 = 0;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                m43301g(ownerType);
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            while (i10 < length) {
                m43301g(actualTypeArguments[i10]);
                i10++;
            }
            return;
        }
        if (!(type instanceof WildcardType)) {
            if (type == null) {
                throw new IllegalArgumentException("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
            }
            return;
        }
        WildcardType wildcardType = (WildcardType) type;
        for (Type type2 : wildcardType.getLowerBounds()) {
            m43301g(type2);
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        int length2 = upperBounds.length;
        while (i10 < length2) {
            m43301g(upperBounds[i10]);
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Class<? super T> m43302c() {
        return this.f40648a;
    }

    /* JADX INFO: renamed from: d */
    public final Type m43303d() {
        return this.f40649b;
    }

    /* JADX INFO: renamed from: e */
    public final Type m43304e() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == C10991a.class) {
                Type typeM35689b = C8713x.m35689b(parameterizedType.getActualTypeArguments()[0]);
                if (m43300f()) {
                    m43301g(typeM35689b);
                }
                return typeM35689b;
            }
        } else if (genericSuperclass == C10991a.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee " + C8697i0.m35645a("type-token-raw"));
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C10991a) && C8713x.m35693f(this.f40649b, ((C10991a) obj).f40649b);
    }

    public final int hashCode() {
        return this.f40650c;
    }

    public final String toString() {
        return C8713x.m35708u(this.f40649b);
    }

    public C10991a(Type type) {
        Objects.requireNonNull(type);
        Type typeM35689b = C8713x.m35689b(type);
        this.f40649b = typeM35689b;
        this.f40648a = (Class<? super T>) C8713x.m35698k(typeM35689b);
        this.f40650c = typeM35689b.hashCode();
    }
}
