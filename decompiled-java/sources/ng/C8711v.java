package ng;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import p272lg.C7555m;
import p272lg.InterfaceC7550h;
import p272lg.InterfaceC7565w;
import p386qg.C10275a;
import sg.C10991a;

/* JADX INFO: renamed from: ng.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C8711v {

    /* JADX INFO: renamed from: a */
    public final Map<Type, InterfaceC7550h<?>> f33178a;

    /* JADX INFO: renamed from: b */
    public final boolean f33179b;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC7565w> f33180c;

    public C8711v(Map<Type, InterfaceC7550h<?>> map, boolean z10, List<InterfaceC7565w> list) {
        this.f33178a = map;
        this.f33179b = z10;
        this.f33180c = list;
    }

    /* JADX INFO: renamed from: A */
    public static <T> InterfaceC8687d0<T> m35650A(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return (InterfaceC8687d0<T>) m35676y(cls);
        }
        if (Map.class.isAssignableFrom(cls)) {
            return (InterfaceC8687d0<T>) m35651B(type, cls);
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static InterfaceC8687d0<? extends Map<? extends Object, Object>> m35651B(Type type, Class<?> cls) {
        if (cls.isAssignableFrom(C8683b0.class) && m35675x(type)) {
            return new InterfaceC8687d0() { // from class: ng.e
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35668p();
                }
            };
        }
        if (cls.isAssignableFrom(LinkedHashMap.class)) {
            return new InterfaceC8687d0() { // from class: ng.f
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35655c();
                }
            };
        }
        if (cls.isAssignableFrom(TreeMap.class)) {
            return new InterfaceC8687d0() { // from class: ng.g
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35662j();
                }
            };
        }
        if (cls.isAssignableFrom(ConcurrentHashMap.class)) {
            return new InterfaceC8687d0() { // from class: ng.h
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35653a();
                }
            };
        }
        if (cls.isAssignableFrom(ConcurrentSkipListMap.class)) {
            return new InterfaceC8687d0() { // from class: ng.i
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35660h();
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static <T> InterfaceC8687d0<T> m35652C(final Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new InterfaceC8687d0() { // from class: ng.c
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35665m(type);
                }
            };
        }
        if (cls == EnumMap.class) {
            return new InterfaceC8687d0() { // from class: ng.d
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35658f(type);
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Map m35653a() {
        return new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Collection m35654b() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Map m35655c() {
        return new LinkedHashMap();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m35656d(String str) {
        throw new C7555m(str);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m35657e(Class cls) {
        try {
            return AbstractC8699j0.f33164a.mo35649d(cls);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m35658f(Type type) {
        if (!(type instanceof ParameterizedType)) {
            throw new C7555m("Invalid EnumMap type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        throw new C7555m("Invalid EnumMap type: " + type.toString());
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Map m35660h() {
        return new ConcurrentSkipListMap();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Map m35662j() {
        return new TreeMap();
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m35663k(String str) {
        throw new C7555m(str);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Collection m35664l() {
        return new LinkedHashSet();
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m35665m(Type type) {
        if (!(type instanceof ParameterizedType)) {
            throw new C7555m("Invalid EnumSet type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        throw new C7555m("Invalid EnumSet type: " + type.toString());
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Object m35666n(String str) {
        throw new C7555m(str);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Object m35667o(String str) {
        throw new C7555m(str);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Map m35668p() {
        return new C8683b0();
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Object m35669q(String str) {
        throw new C7555m(str);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ Collection m35670r() {
        return new TreeSet();
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ Object m35671s(Constructor constructor) {
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e10) {
            throw C10275a.m41161e(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Failed to invoke constructor '" + C10275a.m41159c(constructor) + "' with no args", e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Failed to invoke constructor '" + C10275a.m41159c(constructor) + "' with no args", e12.getCause());
        }
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ Collection m35672t() {
        return new ArrayDeque();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ Object m35673u(String str) {
        throw new C7555m(str);
    }

    /* JADX INFO: renamed from: v */
    public static String m35674v(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + C8697i0.m35645a("r8-abstract-class");
    }

    /* JADX INFO: renamed from: x */
    public static boolean m35675x(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return true;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        return actualTypeArguments.length != 0 && C8713x.m35698k(actualTypeArguments[0]) == String.class;
    }

    /* JADX INFO: renamed from: y */
    public static InterfaceC8687d0<? extends Collection<? extends Object>> m35676y(Class<?> cls) {
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new InterfaceC8687d0() { // from class: ng.q
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35654b();
                }
            };
        }
        if (cls.isAssignableFrom(LinkedHashSet.class)) {
            return new InterfaceC8687d0() { // from class: ng.r
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35664l();
                }
            };
        }
        if (cls.isAssignableFrom(TreeSet.class)) {
            return new InterfaceC8687d0() { // from class: ng.s
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35670r();
                }
            };
        }
        if (cls.isAssignableFrom(ArrayDeque.class)) {
            return new InterfaceC8687d0() { // from class: ng.t
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35672t();
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static <T> InterfaceC8687d0<T> m35677z(Class<? super T> cls, InterfaceC7565w.a aVar) {
        final String strM41172p;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            InterfaceC7565w.a aVar2 = InterfaceC7565w.a.ALLOW;
            if (aVar == aVar2 || (C8693g0.m35638a(declaredConstructor, null) && (aVar != InterfaceC7565w.a.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (aVar != aVar2 || (strM41172p = C10275a.m41172p(declaredConstructor)) == null) ? new InterfaceC8687d0() { // from class: ng.m
                    @Override // ng.InterfaceC8687d0
                    /* JADX INFO: renamed from: a */
                    public final Object mo35613a() {
                        return C8711v.m35671s(declaredConstructor);
                    }
                } : new InterfaceC8687d0() { // from class: ng.k
                    @Override // ng.InterfaceC8687d0
                    /* JADX INFO: renamed from: a */
                    public final Object mo35613a() {
                        return C8711v.m35663k(strM41172p);
                    }
                };
            }
            final String str = "Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.";
            return new InterfaceC8687d0() { // from class: ng.j
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35666n(str);
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    public final <T> InterfaceC8687d0<T> m35678D(final Class<? super T> cls) {
        if (this.f33179b) {
            return new InterfaceC8687d0() { // from class: ng.u
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35657e(cls);
                }
            };
        }
        final String str = "Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (cls.getDeclaredConstructors().length == 0) {
            str = str + " Or adjust your R8 configuration to keep the no-args constructor of the class.";
        }
        return new InterfaceC8687d0() { // from class: ng.b
            @Override // ng.InterfaceC8687d0
            /* JADX INFO: renamed from: a */
            public final Object mo35613a() {
                return C8711v.m35667o(str);
            }
        };
    }

    public String toString() {
        return this.f33178a.toString();
    }

    /* JADX INFO: renamed from: w */
    public <T> InterfaceC8687d0<T> m35679w(C10991a<T> c10991a, boolean z10) {
        final Type typeM43303d = c10991a.m43303d();
        Class<? super T> clsM43302c = c10991a.m43302c();
        final InterfaceC7550h<?> interfaceC7550h = this.f33178a.get(typeM43303d);
        if (interfaceC7550h != null) {
            return new InterfaceC8687d0() { // from class: ng.a
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return interfaceC7550h.m31332a(typeM43303d);
                }
            };
        }
        final InterfaceC7550h<?> interfaceC7550h2 = this.f33178a.get(clsM43302c);
        if (interfaceC7550h2 != null) {
            return new InterfaceC8687d0() { // from class: ng.l
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return interfaceC7550h2.m31332a(typeM43303d);
                }
            };
        }
        InterfaceC8687d0<T> interfaceC8687d0M35652C = m35652C(typeM43303d, clsM43302c);
        if (interfaceC8687d0M35652C != null) {
            return interfaceC8687d0M35652C;
        }
        InterfaceC7565w.a aVarM35639b = C8693g0.m35639b(this.f33180c, clsM43302c);
        InterfaceC8687d0<T> interfaceC8687d0M35677z = m35677z(clsM43302c, aVarM35639b);
        if (interfaceC8687d0M35677z != null) {
            return interfaceC8687d0M35677z;
        }
        InterfaceC8687d0<T> interfaceC8687d0M35650A = m35650A(typeM43303d, clsM43302c);
        if (interfaceC8687d0M35650A != null) {
            return interfaceC8687d0M35650A;
        }
        final String strM35674v = m35674v(clsM43302c);
        if (strM35674v != null) {
            return new InterfaceC8687d0() { // from class: ng.n
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35669q(strM35674v);
                }
            };
        }
        if (!z10) {
            final String str = "Unable to create instance of " + clsM43302c + "; Register an InstanceCreator or a TypeAdapter for this type.";
            return new InterfaceC8687d0() { // from class: ng.o
                @Override // ng.InterfaceC8687d0
                /* JADX INFO: renamed from: a */
                public final Object mo35613a() {
                    return C8711v.m35656d(str);
                }
            };
        }
        if (aVarM35639b == InterfaceC7565w.a.ALLOW) {
            return m35678D(clsM43302c);
        }
        final String str2 = "Unable to create instance of " + clsM43302c + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.";
        return new InterfaceC8687d0() { // from class: ng.p
            @Override // ng.InterfaceC8687d0
            /* JADX INFO: renamed from: a */
            public final Object mo35613a() {
                return C8711v.m35673u(str2);
            }
        };
    }
}
