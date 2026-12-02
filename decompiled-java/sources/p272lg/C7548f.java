package p272lg;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import ng.C8681a0;
import ng.C8691f0;
import ng.C8695h0;
import ng.C8711v;
import ng.C8712w;
import p336og.AbstractC9683m;
import p336og.C9671a;
import p336og.C9672b;
import p336og.C9673c;
import p336og.C9675e;
import p336og.C9678h;
import p336og.C9679i;
import p336og.C9680j;
import p336og.C9681k;
import p336og.C9682l;
import p336og.C9686p;
import p419rg.C10720d;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.C11378d;
import tg.EnumC11376b;

/* JADX INFO: renamed from: lg.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C7548f {

    /* JADX INFO: renamed from: A */
    public static final C7547e f28803A = C7547e.f28798d;

    /* JADX INFO: renamed from: B */
    public static final String f28804B = null;

    /* JADX INFO: renamed from: C */
    public static final InterfaceC7546d f28805C = EnumC7545c.f28790a;

    /* JADX INFO: renamed from: D */
    public static final InterfaceC7568z f28806D = EnumC7567y.f28875a;

    /* JADX INFO: renamed from: E */
    public static final InterfaceC7568z f28807E = EnumC7567y.f28876b;

    /* JADX INFO: renamed from: z */
    public static final EnumC7566x f28808z = null;

    /* JADX INFO: renamed from: a */
    public final ThreadLocal<Map<C10991a<?>, AbstractC7542a0<?>>> f28809a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap<C10991a<?>, AbstractC7542a0<?>> f28810b;

    /* JADX INFO: renamed from: c */
    public final C8711v f28811c;

    /* JADX INFO: renamed from: d */
    public final C9675e f28812d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC7544b0> f28813e;

    /* JADX INFO: renamed from: f */
    public final C8712w f28814f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC7546d f28815g;

    /* JADX INFO: renamed from: h */
    public final Map<Type, InterfaceC7550h<?>> f28816h;

    /* JADX INFO: renamed from: i */
    public final boolean f28817i;

    /* JADX INFO: renamed from: j */
    public final boolean f28818j;

    /* JADX INFO: renamed from: k */
    public final boolean f28819k;

    /* JADX INFO: renamed from: l */
    public final boolean f28820l;

    /* JADX INFO: renamed from: m */
    public final C7547e f28821m;

    /* JADX INFO: renamed from: n */
    public final EnumC7566x f28822n;

    /* JADX INFO: renamed from: o */
    public final boolean f28823o;

    /* JADX INFO: renamed from: p */
    public final boolean f28824p;

    /* JADX INFO: renamed from: q */
    public final String f28825q;

    /* JADX INFO: renamed from: r */
    public final int f28826r;

    /* JADX INFO: renamed from: s */
    public final int f28827s;

    /* JADX INFO: renamed from: t */
    public final EnumC7564v f28828t;

    /* JADX INFO: renamed from: u */
    public final List<InterfaceC7544b0> f28829u;

    /* JADX INFO: renamed from: v */
    public final List<InterfaceC7544b0> f28830v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC7568z f28831w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC7568z f28832x;

    /* JADX INFO: renamed from: y */
    public final List<InterfaceC7565w> f28833y;

    /* JADX INFO: renamed from: lg.f$a */
    public class a extends AbstractC7542a0<Number> {
        public a() {
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double read(C11375a c11375a) throws IOException {
            if (c11375a.mo38746Q() != EnumC11376b.NULL) {
                return Double.valueOf(c11375a.mo38758y());
            }
            c11375a.mo38744K();
            return null;
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C11377c c11377c, Number number) throws IOException {
            if (number == null) {
                c11377c.mo38775s();
                return;
            }
            double dDoubleValue = number.doubleValue();
            C7548f.m31288d(dDoubleValue);
            c11377c.mo38761N(dDoubleValue);
        }
    }

    /* JADX INFO: renamed from: lg.f$b */
    public class b extends AbstractC7542a0<Number> {
        public b() {
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float read(C11375a c11375a) throws IOException {
            if (c11375a.mo38746Q() != EnumC11376b.NULL) {
                return Float.valueOf((float) c11375a.mo38758y());
            }
            c11375a.mo38744K();
            return null;
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C11377c c11377c, Number number) throws IOException {
            if (number == null) {
                c11377c.mo38775s();
                return;
            }
            float fFloatValue = number.floatValue();
            C7548f.m31288d(fFloatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            c11377c.mo38764T(number);
        }
    }

    /* JADX INFO: renamed from: lg.f$c */
    public class c extends AbstractC7542a0<Number> {
        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(C11375a c11375a) throws IOException {
            if (c11375a.mo38746Q() != EnumC11376b.NULL) {
                return Long.valueOf(c11375a.mo38737A());
            }
            c11375a.mo38744K();
            return null;
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C11377c c11377c, Number number) throws IOException {
            if (number == null) {
                c11377c.mo38775s();
            } else {
                c11377c.mo38765Y(number.toString());
            }
        }
    }

    /* JADX INFO: renamed from: lg.f$d */
    public class d extends AbstractC7542a0<AtomicLong> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC7542a0 f28836a;

        public d(AbstractC7542a0 abstractC7542a0) {
            this.f28836a = abstractC7542a0;
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicLong read(C11375a c11375a) {
            return new AtomicLong(((Number) this.f28836a.read(c11375a)).longValue());
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C11377c c11377c, AtomicLong atomicLong) {
            this.f28836a.write(c11377c, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: renamed from: lg.f$e */
    public class e extends AbstractC7542a0<AtomicLongArray> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC7542a0 f28837a;

        public e(AbstractC7542a0 abstractC7542a0) {
            this.f28837a = abstractC7542a0;
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray read(C11375a c11375a) throws IOException {
            ArrayList arrayList = new ArrayList();
            c11375a.mo38747b();
            while (c11375a.mo38754p()) {
                arrayList.add(Long.valueOf(((Number) this.f28837a.read(c11375a)).longValue()));
            }
            c11375a.mo38749g();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
            }
            return atomicLongArray;
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C11377c c11377c, AtomicLongArray atomicLongArray) throws IOException {
            c11377c.mo38767d();
            int length = atomicLongArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f28837a.write(c11377c, Long.valueOf(atomicLongArray.get(i10)));
            }
            c11377c.mo38772g();
        }
    }

    /* JADX INFO: renamed from: lg.f$f */
    public static class f<T> extends AbstractC9683m<T> {

        /* JADX INFO: renamed from: a */
        public AbstractC7542a0<T> f28838a = null;

        /* JADX INFO: renamed from: b */
        private AbstractC7542a0<T> m31321b() {
            AbstractC7542a0<T> abstractC7542a0 = this.f28838a;
            if (abstractC7542a0 != null) {
                return abstractC7542a0;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // p336og.AbstractC9683m
        /* JADX INFO: renamed from: a */
        public AbstractC7542a0<T> mo31322a() {
            return m31321b();
        }

        /* JADX INFO: renamed from: c */
        public void m31323c(AbstractC7542a0<T> abstractC7542a0) {
            if (this.f28838a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f28838a = abstractC7542a0;
        }

        @Override // p272lg.AbstractC7542a0
        public T read(C11375a c11375a) {
            return m31321b().read(c11375a);
        }

        @Override // p272lg.AbstractC7542a0
        public void write(C11377c c11377c, T t8) {
            m31321b().write(c11377c, t8);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7548f() {
        C8712w c8712w = C8712w.f33181g;
        InterfaceC7546d interfaceC7546d = f28805C;
        Map map = Collections.EMPTY_MAP;
        C7547e c7547e = f28803A;
        EnumC7566x enumC7566x = f28808z;
        EnumC7564v enumC7564v = EnumC7564v.f28863a;
        String str = f28804B;
        List list = Collections.EMPTY_LIST;
        this(c8712w, interfaceC7546d, map, false, false, false, true, c7547e, enumC7566x, false, true, enumC7564v, str, 2, 2, list, list, list, f28806D, f28807E, list);
    }

    /* JADX INFO: renamed from: a */
    public static void m31285a(Object obj, C11375a c11375a) {
        if (obj != null) {
            try {
                if (c11375a.mo38746Q() == EnumC11376b.END_DOCUMENT) {
                } else {
                    throw new C7563u("JSON document was not fully consumed.");
                }
            } catch (C11378d e10) {
                throw new C7563u(e10);
            } catch (IOException e11) {
                throw new C7555m(e11);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC7542a0<AtomicLong> m31286b(AbstractC7542a0<Number> abstractC7542a0) {
        return new d(abstractC7542a0).nullSafe();
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC7542a0<AtomicLongArray> m31287c(AbstractC7542a0<Number> abstractC7542a0) {
        return new e(abstractC7542a0).nullSafe();
    }

    /* JADX INFO: renamed from: d */
    public static void m31288d(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC7542a0<Number> m31289o(EnumC7564v enumC7564v) {
        return enumC7564v == EnumC7564v.f28863a ? C9686p.f36470t : new c();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC7542a0<Number> m31290e(boolean z10) {
        return z10 ? C9686p.f36472v : new a();
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC7542a0<Number> m31291f(boolean z10) {
        return z10 ? C9686p.f36471u : new b();
    }

    /* JADX INFO: renamed from: g */
    public <T> T m31292g(Reader reader, C10991a<T> c10991a) {
        C11375a c11375aM31300p = m31300p(reader);
        T t8 = (T) m31296k(c11375aM31300p, c10991a);
        m31285a(t8, c11375aM31300p);
        return t8;
    }

    /* JADX INFO: renamed from: h */
    public <T> T m31293h(String str, Class<T> cls) {
        return (T) m31295j(str, C10991a.m43298a(cls));
    }

    /* JADX INFO: renamed from: i */
    public <T> T m31294i(String str, Type type) {
        return (T) m31295j(str, C10991a.m43299b(type));
    }

    /* JADX INFO: renamed from: j */
    public <T> T m31295j(String str, C10991a<T> c10991a) {
        if (str == null) {
            return null;
        }
        return (T) m31292g(new StringReader(str), c10991a);
    }

    /* JADX INFO: renamed from: k */
    public <T> T m31296k(C11375a c11375a, C10991a<T> c10991a) {
        boolean z10;
        EnumC7566x enumC7566xM44470o = c11375a.m44470o();
        EnumC7566x enumC7566x = this.f28822n;
        if (enumC7566x != null) {
            c11375a.m44463e0(enumC7566x);
        } else if (c11375a.m44470o() == EnumC7566x.LEGACY_STRICT) {
            c11375a.m44463e0(EnumC7566x.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        c11375a.mo38746Q();
                        z10 = false;
                        try {
                            AbstractC7542a0<T> abstractC7542a0M31298m = m31298m(c10991a);
                            T t8 = abstractC7542a0M31298m.read(c11375a);
                            Class clsM35637b = C8691f0.m35637b(c10991a.m43302c());
                            if (t8 != null && !clsM35637b.isInstance(t8)) {
                                throw new ClassCastException("Type adapter '" + abstractC7542a0M31298m + "' returned wrong type; requested " + c10991a.m43302c() + " but got instance of " + t8.getClass() + "\nVerify that the adapter was registered for the correct type.");
                            }
                            c11375a.m44463e0(enumC7566xM44470o);
                            return t8;
                        } catch (EOFException e10) {
                            e = e10;
                            if (!z10) {
                                throw new C7563u(e);
                            }
                            c11375a.m44463e0(enumC7566xM44470o);
                            return null;
                        }
                    } catch (EOFException e11) {
                        e = e11;
                        z10 = true;
                    }
                } catch (IOException e12) {
                    throw new C7563u(e12);
                }
            } catch (AssertionError e13) {
                throw new AssertionError("AssertionError (GSON 2.13.2): " + e13.getMessage(), e13);
            } catch (IllegalStateException e14) {
                throw new C7563u(e14);
            }
        } catch (Throwable th2) {
            c11375a.m44463e0(enumC7566xM44470o);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public <T> AbstractC7542a0<T> m31297l(Class<T> cls) {
        return m31298m(C10991a.m43298a(cls));
    }

    /* JADX INFO: renamed from: m */
    public <T> AbstractC7542a0<T> m31298m(C10991a<T> c10991a) {
        boolean z10;
        Objects.requireNonNull(c10991a, "type must not be null");
        AbstractC7542a0<T> abstractC7542a0 = (AbstractC7542a0) this.f28810b.get(c10991a);
        if (abstractC7542a0 != null) {
            return abstractC7542a0;
        }
        Map<? extends C10991a<?>, ? extends AbstractC7542a0<?>> map = this.f28809a.get();
        if (map == null) {
            map = new HashMap<>();
            this.f28809a.set((Map<C10991a<?>, AbstractC7542a0<?>>) map);
            z10 = true;
        } else {
            AbstractC7542a0<T> abstractC7542a1 = (AbstractC7542a0) map.get(c10991a);
            if (abstractC7542a1 != null) {
                return abstractC7542a1;
            }
            z10 = false;
        }
        try {
            f fVar = new f();
            map.put(c10991a, fVar);
            Iterator<InterfaceC7544b0> it = this.f28813e.iterator();
            AbstractC7542a0<T> abstractC7542a0Create = null;
            while (it.hasNext()) {
                abstractC7542a0Create = it.next().create(this, c10991a);
                if (abstractC7542a0Create != null) {
                    fVar.m31323c(abstractC7542a0Create);
                    map.put(c10991a, abstractC7542a0Create);
                    break;
                }
            }
            if (z10) {
                this.f28809a.remove();
            }
            if (abstractC7542a0Create != null) {
                if (z10) {
                    this.f28810b.putAll(map);
                }
                return abstractC7542a0Create;
            }
            throw new IllegalArgumentException("GSON (2.13.2) cannot handle " + c10991a);
        } catch (Throwable th2) {
            if (z10) {
                this.f28809a.remove();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: n */
    public <T> AbstractC7542a0<T> m31299n(InterfaceC7544b0 interfaceC7544b0, C10991a<T> c10991a) {
        Objects.requireNonNull(interfaceC7544b0, "skipPast must not be null");
        Objects.requireNonNull(c10991a, "type must not be null");
        if (this.f28812d.m38730d(c10991a, interfaceC7544b0)) {
            interfaceC7544b0 = this.f28812d;
        }
        boolean z10 = false;
        for (InterfaceC7544b0 interfaceC7544b1 : this.f28813e) {
            if (z10) {
                AbstractC7542a0<T> abstractC7542a0Create = interfaceC7544b1.create(this, c10991a);
                if (abstractC7542a0Create != null) {
                    return abstractC7542a0Create;
                }
            } else if (interfaceC7544b1 == interfaceC7544b0) {
                z10 = true;
            }
        }
        if (!z10) {
            return m31298m(c10991a);
        }
        throw new IllegalArgumentException("GSON cannot serialize or deserialize " + c10991a);
    }

    /* JADX INFO: renamed from: p */
    public C11375a m31300p(Reader reader) {
        C11375a c11375a = new C11375a(reader);
        EnumC7566x enumC7566x = this.f28822n;
        if (enumC7566x == null) {
            enumC7566x = EnumC7566x.LEGACY_STRICT;
        }
        c11375a.m44463e0(enumC7566x);
        return c11375a;
    }

    /* JADX INFO: renamed from: q */
    public C11377c m31301q(Writer writer) throws IOException {
        if (this.f28819k) {
            writer.write(")]}'\n");
        }
        C11377c c11377c = new C11377c(writer);
        c11377c.m44478A(this.f28821m);
        c11377c.m44479E(this.f28820l);
        EnumC7566x enumC7566x = this.f28822n;
        if (enumC7566x == null) {
            enumC7566x = EnumC7566x.LEGACY_STRICT;
        }
        c11377c.m44481K(enumC7566x);
        c11377c.m44480I(this.f28817i);
        return c11377c;
    }

    /* JADX INFO: renamed from: r */
    public String m31302r(Object obj) {
        return obj == null ? m31304t(C7556n.f28860a) : m31303s(obj, obj.getClass());
    }

    /* JADX INFO: renamed from: s */
    public String m31303s(Object obj, Type type) {
        StringBuilder sb2 = new StringBuilder();
        m31305u(obj, type, sb2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: t */
    public String m31304t(AbstractC7554l abstractC7554l) {
        StringBuilder sb2 = new StringBuilder();
        m31307w(abstractC7554l, sb2);
        return sb2.toString();
    }

    public String toString() {
        return "{serializeNulls:" + this.f28817i + ",factories:" + this.f28813e + ",instanceCreators:" + this.f28811c + "}";
    }

    /* JADX INFO: renamed from: u */
    public void m31305u(Object obj, Type type, Appendable appendable) {
        try {
            m31306v(obj, type, m31301q(C8695h0.m35643c(appendable)));
        } catch (IOException e10) {
            throw new C7555m(e10);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m31306v(Object obj, Type type, C11377c c11377c) {
        AbstractC7542a0 abstractC7542a0M31298m = m31298m(C10991a.m43299b(type));
        EnumC7566x enumC7566xM44488m = c11377c.m44488m();
        EnumC7566x enumC7566x = this.f28822n;
        if (enumC7566x != null) {
            c11377c.m44481K(enumC7566x);
        } else if (c11377c.m44488m() == EnumC7566x.LEGACY_STRICT) {
            c11377c.m44481K(EnumC7566x.LENIENT);
        }
        boolean zM44489n = c11377c.m44489n();
        boolean zM44487k = c11377c.m44487k();
        c11377c.m44479E(this.f28820l);
        c11377c.m44480I(this.f28817i);
        try {
            try {
                try {
                    abstractC7542a0M31298m.write(c11377c, obj);
                    c11377c.m44481K(enumC7566xM44488m);
                    c11377c.m44479E(zM44489n);
                    c11377c.m44480I(zM44487k);
                } catch (AssertionError e10) {
                    throw new AssertionError("AssertionError (GSON 2.13.2): " + e10.getMessage(), e10);
                }
            } catch (IOException e11) {
                throw new C7555m(e11);
            }
        } catch (Throwable th2) {
            c11377c.m44481K(enumC7566xM44488m);
            c11377c.m44479E(zM44489n);
            c11377c.m44480I(zM44487k);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: w */
    public void m31307w(AbstractC7554l abstractC7554l, Appendable appendable) {
        try {
            m31308x(abstractC7554l, m31301q(C8695h0.m35643c(appendable)));
        } catch (IOException e10) {
            throw new C7555m(e10);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m31308x(AbstractC7554l abstractC7554l, C11377c c11377c) {
        EnumC7566x enumC7566xM44488m = c11377c.m44488m();
        boolean zM44489n = c11377c.m44489n();
        boolean zM44487k = c11377c.m44487k();
        c11377c.m44479E(this.f28820l);
        c11377c.m44480I(this.f28817i);
        EnumC7566x enumC7566x = this.f28822n;
        if (enumC7566x != null) {
            c11377c.m44481K(enumC7566x);
        } else if (c11377c.m44488m() == EnumC7566x.LEGACY_STRICT) {
            c11377c.m44481K(EnumC7566x.LENIENT);
        }
        try {
            try {
                C8695h0.m35642b(abstractC7554l, c11377c);
                c11377c.m44481K(enumC7566xM44488m);
                c11377c.m44479E(zM44489n);
                c11377c.m44480I(zM44487k);
            } catch (IOException e10) {
                throw new C7555m(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.13.2): " + e11.getMessage(), e11);
            }
        } catch (Throwable th2) {
            c11377c.m44481K(enumC7566xM44488m);
            c11377c.m44479E(zM44489n);
            c11377c.m44480I(zM44487k);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: y */
    public AbstractC7554l m31309y(Object obj) {
        return obj == null ? C7556n.f28860a : m31310z(obj, obj.getClass());
    }

    /* JADX INFO: renamed from: z */
    public AbstractC7554l m31310z(Object obj, Type type) {
        C9678h c9678h = new C9678h();
        m31306v(obj, type, c9678h);
        return c9678h.m38768d0();
    }

    public C7548f(C8712w c8712w, InterfaceC7546d interfaceC7546d, Map<Type, InterfaceC7550h<?>> map, boolean z10, boolean z11, boolean z12, boolean z13, C7547e c7547e, EnumC7566x enumC7566x, boolean z14, boolean z15, EnumC7564v enumC7564v, String str, int i10, int i11, List<InterfaceC7544b0> list, List<InterfaceC7544b0> list2, List<InterfaceC7544b0> list3, InterfaceC7568z interfaceC7568z, InterfaceC7568z interfaceC7568z2, List<InterfaceC7565w> list4) {
        this.f28809a = new ThreadLocal<>();
        this.f28810b = new ConcurrentHashMap();
        this.f28814f = c8712w;
        this.f28815g = interfaceC7546d;
        this.f28816h = map;
        C8711v c8711v = new C8711v(map, z15, list4);
        this.f28811c = c8711v;
        this.f28817i = z10;
        this.f28818j = z11;
        this.f28819k = z12;
        this.f28820l = z13;
        this.f28821m = c7547e;
        this.f28822n = enumC7566x;
        this.f28823o = z14;
        this.f28824p = z15;
        this.f28828t = enumC7564v;
        this.f28825q = str;
        this.f28826r = i10;
        this.f28827s = i11;
        this.f28829u = list;
        this.f28830v = list2;
        this.f28831w = interfaceC7568z;
        this.f28832x = interfaceC7568z2;
        this.f28833y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C9686p.f36449W);
        arrayList.add(C9681k.m38784a(interfaceC7568z));
        arrayList.add(c8712w);
        arrayList.addAll(list3);
        arrayList.add(C9686p.f36429C);
        arrayList.add(C9686p.f36463m);
        arrayList.add(C9686p.f36457g);
        arrayList.add(C9686p.f36459i);
        arrayList.add(C9686p.f36461k);
        AbstractC7542a0<Number> abstractC7542a0M31289o = m31289o(enumC7564v);
        arrayList.add(C9686p.m38809a(Long.TYPE, Long.class, abstractC7542a0M31289o));
        arrayList.add(C9686p.m38809a(Double.TYPE, Double.class, m31290e(z14)));
        arrayList.add(C9686p.m38809a(Float.TYPE, Float.class, m31291f(z14)));
        arrayList.add(C9680j.m38780a(interfaceC7568z2));
        arrayList.add(C9686p.f36465o);
        arrayList.add(C9686p.f36467q);
        arrayList.add(C9686p.m38810b(AtomicLong.class, m31286b(abstractC7542a0M31289o)));
        arrayList.add(C9686p.m38810b(AtomicLongArray.class, m31287c(abstractC7542a0M31289o)));
        arrayList.add(C9686p.f36469s);
        arrayList.add(C9686p.f36474x);
        arrayList.add(C9686p.f36431E);
        arrayList.add(C9686p.f36433G);
        arrayList.add(C9686p.m38810b(BigDecimal.class, C9686p.f36476z));
        arrayList.add(C9686p.m38810b(BigInteger.class, C9686p.f36427A));
        arrayList.add(C9686p.m38810b(C8681a0.class, C9686p.f36428B));
        arrayList.add(C9686p.f36435I);
        arrayList.add(C9686p.f36437K);
        arrayList.add(C9686p.f36441O);
        arrayList.add(C9686p.f36443Q);
        arrayList.add(C9686p.f36447U);
        arrayList.add(C9686p.f36439M);
        arrayList.add(C9686p.f36454d);
        arrayList.add(C9673c.f36343c);
        arrayList.add(C9686p.f36445S);
        if (C10720d.f39741a) {
            arrayList.add(C10720d.f39745e);
            arrayList.add(C10720d.f39744d);
            arrayList.add(C10720d.f39746f);
        }
        arrayList.add(C9671a.f36337c);
        arrayList.add(C9686p.f36452b);
        arrayList.add(new C9672b(c8711v));
        arrayList.add(new C9679i(c8711v, z11));
        C9675e c9675e = new C9675e(c8711v);
        this.f28812d = c9675e;
        arrayList.add(c9675e);
        arrayList.add(C9686p.f36450X);
        arrayList.add(new C9682l(c8711v, interfaceC7546d, c8712w, c9675e, list4));
        this.f28813e = Collections.unmodifiableList(arrayList);
    }
}
