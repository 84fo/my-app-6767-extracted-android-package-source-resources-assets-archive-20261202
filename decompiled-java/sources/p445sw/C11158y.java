package p445sw;

import com.github.luben.zstd.BuildConfig;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import mv.C8393d0;
import mv.C8423z;
import mv.InterfaceC8394e;

/* JADX INFO: renamed from: sw.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C11158y {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<Method, Object> f41396a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public final InterfaceC8394e.a f41397b;

    /* JADX INFO: renamed from: c */
    public final C8423z f41398c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC11141h.a> f41399d;

    /* JADX INFO: renamed from: e */
    public final int f41400e;

    /* JADX INFO: renamed from: f */
    public final List<InterfaceC11138e.a> f41401f;

    /* JADX INFO: renamed from: g */
    public final int f41402g;

    /* JADX INFO: renamed from: h */
    public final Executor f41403h;

    /* JADX INFO: renamed from: i */
    public final boolean f41404i;

    /* JADX INFO: renamed from: sw.y$a */
    public class a implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        public final Object[] f41405a = new Object[0];

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Class f41406b;

        public a(Class cls) {
            this.f41406b = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f41405a;
            }
            C11154u c11154u = C11153t.f41338b;
            return c11154u.mo43893c(method) ? c11154u.mo43892b(method, this.f41406b, obj, objArr) : C11158y.this.m43931c(this.f41406b, method).mo43862a(obj, objArr);
        }
    }

    public C11158y(InterfaceC8394e.a aVar, C8423z c8423z, List<InterfaceC11141h.a> list, int i10, List<InterfaceC11138e.a> list2, int i11, Executor executor, boolean z10) {
        this.f41397b = aVar;
        this.f41398c = c8423z;
        this.f41399d = list;
        this.f41400e = i10;
        this.f41401f = list2;
        this.f41402g = i11;
        this.f41403h = executor;
        this.f41404i = z10;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC11138e<?, ?> m43929a(Type type, Annotation[] annotationArr) {
        return m43933e(null, type, annotationArr);
    }

    /* JADX INFO: renamed from: b */
    public <T> T m43930b(Class<T> cls) {
        m43939k(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    /* JADX INFO: renamed from: c */
    public AbstractC11159z<?> m43931c(Class<?> cls, Method method) {
        while (true) {
            Object objPutIfAbsent = this.f41396a.get(method);
            if (objPutIfAbsent instanceof AbstractC11159z) {
                return (AbstractC11159z) objPutIfAbsent;
            }
            if (objPutIfAbsent == null) {
                Object obj = new Object();
                synchronized (obj) {
                    try {
                        objPutIfAbsent = this.f41396a.putIfAbsent(method, obj);
                        if (objPutIfAbsent == null) {
                            try {
                                AbstractC11159z<?> abstractC11159zM43947b = AbstractC11159z.m43947b(this, cls, method);
                                this.f41396a.put(method, abstractC11159zM43947b);
                                return abstractC11159zM43947b;
                            } catch (Throwable th2) {
                                this.f41396a.remove(method);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            synchronized (objPutIfAbsent) {
                try {
                    Object obj2 = this.f41396a.get(method);
                    if (obj2 != null) {
                        return (AbstractC11159z) obj2;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public b m43932d() {
        return new b(this);
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC11138e<?, ?> m43933e(InterfaceC11138e.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f41401f.indexOf(aVar) + 1;
        int size = this.f41401f.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC11138e<?, ?> interfaceC11138eMo21268a = this.f41401f.get(i10).mo21268a(type, annotationArr, this);
            if (interfaceC11138eMo21268a != null) {
                return interfaceC11138eMo21268a;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f41401f.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f41401f.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f41401f.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: f */
    public <T> InterfaceC11141h<T, AbstractC8399g0> m43934f(InterfaceC11141h.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f41399d.indexOf(aVar) + 1;
        int size = this.f41399d.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC11141h<T, AbstractC8399g0> interfaceC11141h = (InterfaceC11141h<T, AbstractC8399g0>) this.f41399d.get(i10).mo43812c(type, annotationArr, annotationArr2, this);
            if (interfaceC11141h != null) {
                return interfaceC11141h;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f41399d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f41399d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f41399d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: g */
    public <T> InterfaceC11141h<AbstractC8403i0, T> m43935g(InterfaceC11141h.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f41399d.indexOf(aVar) + 1;
        int size = this.f41399d.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC11141h<AbstractC8403i0, T> interfaceC11141h = (InterfaceC11141h<AbstractC8403i0, T>) this.f41399d.get(i10).mo43813d(type, annotationArr, this);
            if (interfaceC11141h != null) {
                return interfaceC11141h;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f41399d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f41399d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f41399d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: h */
    public <T> InterfaceC11141h<T, AbstractC8399g0> m43936h(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m43934f(null, type, annotationArr, annotationArr2);
    }

    /* JADX INFO: renamed from: i */
    public <T> InterfaceC11141h<AbstractC8403i0, T> m43937i(Type type, Annotation[] annotationArr) {
        return m43935g(null, type, annotationArr);
    }

    /* JADX INFO: renamed from: j */
    public <T> InterfaceC11141h<T, String> m43938j(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f41399d.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC11141h<T, String> interfaceC11141h = (InterfaceC11141h<T, String>) this.f41399d.get(i10).m43851e(type, annotationArr, this);
            if (interfaceC11141h != null) {
                return interfaceC11141h;
            }
        }
        return C11133b.d.f41212a;
    }

    /* JADX INFO: renamed from: k */
    public final void m43939k(Class<?> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<?> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls2.getName());
                if (cls2 != cls) {
                    sb2.append(" which is an interface of ");
                    sb2.append(cls.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.f41404i) {
            C11154u c11154u = C11153t.f41338b;
            for (Method method : cls.getDeclaredMethods()) {
                if (!c11154u.mo43893c(method) && !Modifier.isStatic(method.getModifiers()) && !method.isSynthetic()) {
                    m43931c(cls, method);
                }
            }
        }
    }

    /* JADX INFO: renamed from: sw.y$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public InterfaceC8394e.a f41408a;

        /* JADX INFO: renamed from: b */
        public C8423z f41409b;

        /* JADX INFO: renamed from: c */
        public final List<InterfaceC11141h.a> f41410c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public final List<InterfaceC11138e.a> f41411d = new ArrayList();

        /* JADX INFO: renamed from: e */
        public Executor f41412e;

        /* JADX INFO: renamed from: f */
        public boolean f41413f;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public b m43940a(InterfaceC11138e.a aVar) {
            List<InterfaceC11138e.a> list = this.f41411d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m43941b(InterfaceC11141h.a aVar) {
            List<InterfaceC11141h.a> list = this.f41410c;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m43942c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return m43943d(C8423z.m34590g(str));
        }

        /* JADX INFO: renamed from: d */
        public b m43943d(C8423z c8423z) {
            Objects.requireNonNull(c8423z, "baseUrl == null");
            List<String> listM34601l = c8423z.m34601l();
            if (BuildConfig.FLAVOR.equals(listM34601l.get(listM34601l.size() - 1))) {
                this.f41409b = c8423z;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + c8423z);
        }

        /* JADX INFO: renamed from: e */
        public C11158y m43944e() {
            if (this.f41409b == null) {
                throw new IllegalStateException("Base URL required.");
            }
            InterfaceC8394e.a c8393d0 = this.f41408a;
            if (c8393d0 == null) {
                c8393d0 = new C8393d0();
            }
            InterfaceC8394e.a aVar = c8393d0;
            Executor executor = this.f41412e;
            if (executor == null) {
                executor = C11153t.f41337a;
            }
            Executor executor2 = executor;
            C11135c c11135c = C11153t.f41339c;
            ArrayList arrayList = new ArrayList(this.f41411d);
            List<? extends InterfaceC11138e.a> listMo43822a = c11135c.mo43822a(executor2);
            arrayList.addAll(listMo43822a);
            List<? extends InterfaceC11141h.a> listMo43823b = c11135c.mo43823b();
            int size = listMo43823b.size();
            ArrayList arrayList2 = new ArrayList(this.f41410c.size() + 1 + size);
            arrayList2.add(new C11133b());
            arrayList2.addAll(this.f41410c);
            arrayList2.addAll(listMo43823b);
            return new C11158y(aVar, this.f41409b, Collections.unmodifiableList(arrayList2), size, Collections.unmodifiableList(arrayList), listMo43822a.size(), executor2, this.f41413f);
        }

        /* JADX INFO: renamed from: f */
        public b m43945f(InterfaceC8394e.a aVar) {
            Objects.requireNonNull(aVar, "factory == null");
            this.f41408a = aVar;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m43946g(C8393d0 c8393d0) {
            Objects.requireNonNull(c8393d0, "client == null");
            return m43945f(c8393d0);
        }

        public b(C11158y c11158y) {
            this.f41408a = c11158y.f41397b;
            this.f41409b = c11158y.f41398c;
            int size = c11158y.f41399d.size() - c11158y.f41400e;
            for (int i10 = 1; i10 < size; i10++) {
                this.f41410c.add(c11158y.f41399d.get(i10));
            }
            int size2 = c11158y.f41401f.size() - c11158y.f41402g;
            for (int i11 = 0; i11 < size2; i11++) {
                this.f41411d.add(c11158y.f41401f.get(i11));
            }
            this.f41412e = c11158y.f41403h;
            this.f41413f = c11158y.f41404i;
        }
    }
}
