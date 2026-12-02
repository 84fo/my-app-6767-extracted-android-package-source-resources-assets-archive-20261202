package p335of;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: of.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9643c<T> {

    /* JADX INFO: renamed from: a */
    public final String f36263a;

    /* JADX INFO: renamed from: b */
    public final Set<C9648e0<? super T>> f36264b;

    /* JADX INFO: renamed from: c */
    public final Set<C9662r> f36265c;

    /* JADX INFO: renamed from: d */
    public final int f36266d;

    /* JADX INFO: renamed from: e */
    public final int f36267e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9651g<T> f36268f;

    /* JADX INFO: renamed from: g */
    public final Set<Class<?>> f36269g;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m38610a(Object obj, InterfaceC9645d interfaceC9645d) {
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m38611b(Object obj, InterfaceC9645d interfaceC9645d) {
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public static <T> b<T> m38612c(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: d */
    public static <T> b<T> m38613d(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    /* JADX INFO: renamed from: e */
    public static <T> b<T> m38614e(C9648e0<T> c9648e0) {
        return new b<>(c9648e0, new C9648e0[0]);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: f */
    public static <T> b<T> m38615f(C9648e0<T> c9648e0, C9648e0<? super T>... c9648e0Arr) {
        return new b<>(c9648e0, c9648e0Arr);
    }

    /* JADX INFO: renamed from: l */
    public static <T> C9643c<T> m38616l(final T t8, Class<T> cls) {
        return m38617m(cls).m38633f(new InterfaceC9651g() { // from class: of.a
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return C9643c.m38611b(t8, interfaceC9645d);
            }
        }).m38631d();
    }

    /* JADX INFO: renamed from: m */
    public static <T> b<T> m38617m(Class<T> cls) {
        return m38612c(cls).m38634g();
    }

    @SafeVarargs
    /* JADX INFO: renamed from: q */
    public static <T> C9643c<T> m38618q(final T t8, Class<T> cls, Class<? super T>... clsArr) {
        return m38613d(cls, clsArr).m38633f(new InterfaceC9651g() { // from class: of.b
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return C9643c.m38610a(t8, interfaceC9645d);
            }
        }).m38631d();
    }

    /* JADX INFO: renamed from: g */
    public Set<C9662r> m38619g() {
        return this.f36265c;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC9651g<T> m38620h() {
        return this.f36268f;
    }

    /* JADX INFO: renamed from: i */
    public String m38621i() {
        return this.f36263a;
    }

    /* JADX INFO: renamed from: j */
    public Set<C9648e0<? super T>> m38622j() {
        return this.f36264b;
    }

    /* JADX INFO: renamed from: k */
    public Set<Class<?>> m38623k() {
        return this.f36269g;
    }

    /* JADX INFO: renamed from: n */
    public boolean m38624n() {
        return this.f36266d == 1;
    }

    /* JADX INFO: renamed from: o */
    public boolean m38625o() {
        return this.f36266d == 2;
    }

    /* JADX INFO: renamed from: p */
    public boolean m38626p() {
        return this.f36267e == 0;
    }

    /* JADX INFO: renamed from: r */
    public C9643c<T> m38627r(InterfaceC9651g<T> interfaceC9651g) {
        return new C9643c<>(this.f36263a, this.f36264b, this.f36265c, this.f36266d, this.f36267e, interfaceC9651g, this.f36269g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f36264b.toArray()) + ">{" + this.f36266d + ", type=" + this.f36267e + ", deps=" + Arrays.toString(this.f36265c.toArray()) + "}";
    }

    /* JADX INFO: renamed from: of.c$b */
    public static class b<T> {

        /* JADX INFO: renamed from: a */
        public String f36270a;

        /* JADX INFO: renamed from: b */
        public final Set<C9648e0<? super T>> f36271b;

        /* JADX INFO: renamed from: c */
        public final Set<C9662r> f36272c;

        /* JADX INFO: renamed from: d */
        public int f36273d;

        /* JADX INFO: renamed from: e */
        public int f36274e;

        /* JADX INFO: renamed from: f */
        public InterfaceC9651g<T> f36275f;

        /* JADX INFO: renamed from: g */
        public final Set<Class<?>> f36276g;

        /* JADX INFO: renamed from: b */
        public b<T> m38629b(C9662r c9662r) {
            C9646d0.m38651c(c9662r, "Null dependency");
            m38637j(c9662r.m38701b());
            this.f36272c.add(c9662r);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b<T> m38630c() {
            return m38636i(1);
        }

        /* JADX INFO: renamed from: d */
        public C9643c<T> m38631d() {
            C9646d0.m38652d(this.f36275f != null, "Missing required property: factory.");
            return new C9643c<>(this.f36270a, new HashSet(this.f36271b), new HashSet(this.f36272c), this.f36273d, this.f36274e, this.f36275f, this.f36276g);
        }

        /* JADX INFO: renamed from: e */
        public b<T> m38632e() {
            return m38636i(2);
        }

        /* JADX INFO: renamed from: f */
        public b<T> m38633f(InterfaceC9651g<T> interfaceC9651g) {
            this.f36275f = (InterfaceC9651g) C9646d0.m38651c(interfaceC9651g, "Null factory");
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final b<T> m38634g() {
            this.f36274e = 1;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b<T> m38635h(@NonNull String str) {
            this.f36270a = str;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public final b<T> m38636i(int i10) {
            C9646d0.m38652d(this.f36273d == 0, "Instantiation type has already been set.");
            this.f36273d = i10;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public final void m38637j(C9648e0<?> c9648e0) {
            C9646d0.m38649a(!this.f36271b.contains(c9648e0), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        @SafeVarargs
        public b(Class<T> cls, Class<? super T>... clsArr) {
            this.f36270a = null;
            HashSet hashSet = new HashSet();
            this.f36271b = hashSet;
            this.f36272c = new HashSet();
            this.f36273d = 0;
            this.f36274e = 0;
            this.f36276g = new HashSet();
            C9646d0.m38651c(cls, "Null interface");
            hashSet.add(C9648e0.m38654b(cls));
            for (Class<? super T> cls2 : clsArr) {
                C9646d0.m38651c(cls2, "Null interface");
                this.f36271b.add(C9648e0.m38654b(cls2));
            }
        }

        @SafeVarargs
        public b(C9648e0<T> c9648e0, C9648e0<? super T>... c9648e0Arr) {
            this.f36270a = null;
            HashSet hashSet = new HashSet();
            this.f36271b = hashSet;
            this.f36272c = new HashSet();
            this.f36273d = 0;
            this.f36274e = 0;
            this.f36276g = new HashSet();
            C9646d0.m38651c(c9648e0, "Null interface");
            hashSet.add(c9648e0);
            for (C9648e0<? super T> c9648e1 : c9648e0Arr) {
                C9646d0.m38651c(c9648e1, "Null interface");
            }
            Collections.addAll(this.f36271b, c9648e0Arr);
        }
    }

    public C9643c(String str, Set<C9648e0<? super T>> set, Set<C9662r> set2, int i10, int i11, InterfaceC9651g<T> interfaceC9651g, Set<Class<?>> set3) {
        this.f36263a = str;
        this.f36264b = Collections.unmodifiableSet(set);
        this.f36265c = Collections.unmodifiableSet(set2);
        this.f36266d = i10;
        this.f36267e = i11;
        this.f36268f = interfaceC9651g;
        this.f36269g = Collections.unmodifiableSet(set3);
    }
}
