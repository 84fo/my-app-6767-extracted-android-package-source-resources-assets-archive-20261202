package p445sw;

import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import mv.AbstractC8399g0;
import mv.C8391c0;
import mv.C8422y;

/* JADX INFO: renamed from: sw.s */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11152s<T> {

    /* JADX INFO: renamed from: sw.s$a */
    public class a extends AbstractC11152s<Iterable<T>> {
        public a() {
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo43881a(C11155v c11155v, Iterable<T> iterable) {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                AbstractC11152s.this.mo43881a(c11155v, it.next());
            }
        }
    }

    /* JADX INFO: renamed from: sw.s$b */
    public class b extends AbstractC11152s<Object> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i10 = 0; i10 < length; i10++) {
                AbstractC11152s.this.mo43881a(c11155v, Array.get(obj, i10));
            }
        }
    }

    /* JADX INFO: renamed from: sw.s$c */
    public static final class c<T> extends AbstractC11152s<T> {

        /* JADX INFO: renamed from: a */
        public final Method f41292a;

        /* JADX INFO: renamed from: b */
        public final int f41293b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC11141h<T, AbstractC8399g0> f41294c;

        public c(Method method, int i10, InterfaceC11141h<T, AbstractC8399g0> interfaceC11141h) {
            this.f41292a = method;
            this.f41293b = i10;
            this.f41294c = interfaceC11141h;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, T t8) {
            if (t8 == null) {
                throw C11136c0.m43839p(this.f41292a, this.f41293b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                c11155v.m43905l(this.f41294c.mo43814a(t8));
            } catch (IOException e10) {
                throw C11136c0.m43840q(this.f41292a, e10, this.f41293b, "Unable to convert " + t8 + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: sw.s$d */
    public static final class d<T> extends AbstractC11152s<T> {

        /* JADX INFO: renamed from: a */
        public final String f41295a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC11141h<T, String> f41296b;

        /* JADX INFO: renamed from: c */
        public final boolean f41297c;

        public d(String str, InterfaceC11141h<T, String> interfaceC11141h, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f41295a = str;
            this.f41296b = interfaceC11141h;
            this.f41297c = z10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, T t8) {
            String strMo43814a;
            if (t8 == null || (strMo43814a = this.f41296b.mo43814a(t8)) == null) {
                return;
            }
            c11155v.m43896a(this.f41295a, strMo43814a, this.f41297c);
        }
    }

    /* JADX INFO: renamed from: sw.s$e */
    public static final class e<T> extends AbstractC11152s<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f41298a;

        /* JADX INFO: renamed from: b */
        public final int f41299b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC11141h<T, String> f41300c;

        /* JADX INFO: renamed from: d */
        public final boolean f41301d;

        public e(Method method, int i10, InterfaceC11141h<T, String> interfaceC11141h, boolean z10) {
            this.f41298a = method;
            this.f41299b = i10;
            this.f41300c = interfaceC11141h;
            this.f41301d = z10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo43881a(C11155v c11155v, Map<String, T> map) {
            if (map == null) {
                throw C11136c0.m43839p(this.f41298a, this.f41299b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C11136c0.m43839p(this.f41298a, this.f41299b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C11136c0.m43839p(this.f41298a, this.f41299b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strMo43814a = this.f41300c.mo43814a(value);
                if (strMo43814a == null) {
                    throw C11136c0.m43839p(this.f41298a, this.f41299b, "Field map value '" + value + "' converted to null by " + this.f41300c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                c11155v.m43896a(key, strMo43814a, this.f41301d);
            }
        }
    }

    /* JADX INFO: renamed from: sw.s$f */
    public static final class f<T> extends AbstractC11152s<T> {

        /* JADX INFO: renamed from: a */
        public final String f41302a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC11141h<T, String> f41303b;

        /* JADX INFO: renamed from: c */
        public final boolean f41304c;

        public f(String str, InterfaceC11141h<T, String> interfaceC11141h, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f41302a = str;
            this.f41303b = interfaceC11141h;
            this.f41304c = z10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, T t8) {
            String strMo43814a;
            if (t8 == null || (strMo43814a = this.f41303b.mo43814a(t8)) == null) {
                return;
            }
            c11155v.m43897b(this.f41302a, strMo43814a, this.f41304c);
        }
    }

    /* JADX INFO: renamed from: sw.s$g */
    public static final class g<T> extends AbstractC11152s<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f41305a;

        /* JADX INFO: renamed from: b */
        public final int f41306b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC11141h<T, String> f41307c;

        /* JADX INFO: renamed from: d */
        public final boolean f41308d;

        public g(Method method, int i10, InterfaceC11141h<T, String> interfaceC11141h, boolean z10) {
            this.f41305a = method;
            this.f41306b = i10;
            this.f41307c = interfaceC11141h;
            this.f41308d = z10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo43881a(C11155v c11155v, Map<String, T> map) {
            if (map == null) {
                throw C11136c0.m43839p(this.f41305a, this.f41306b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C11136c0.m43839p(this.f41305a, this.f41306b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C11136c0.m43839p(this.f41305a, this.f41306b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                c11155v.m43897b(key, this.f41307c.mo43814a(value), this.f41308d);
            }
        }
    }

    /* JADX INFO: renamed from: sw.s$h */
    public static final class h extends AbstractC11152s<C8422y> {

        /* JADX INFO: renamed from: a */
        public final Method f41309a;

        /* JADX INFO: renamed from: b */
        public final int f41310b;

        public h(Method method, int i10) {
            this.f41309a = method;
            this.f41310b = i10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo43881a(C11155v c11155v, C8422y c8422y) {
            if (c8422y == null) {
                throw C11136c0.m43839p(this.f41309a, this.f41310b, "Headers parameter must not be null.", new Object[0]);
            }
            c11155v.m43898c(c8422y);
        }
    }

    /* JADX INFO: renamed from: sw.s$i */
    public static final class i<T> extends AbstractC11152s<T> {

        /* JADX INFO: renamed from: a */
        public final Method f41311a;

        /* JADX INFO: renamed from: b */
        public final int f41312b;

        /* JADX INFO: renamed from: c */
        public final C8422y f41313c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC11141h<T, AbstractC8399g0> f41314d;

        public i(Method method, int i10, C8422y c8422y, InterfaceC11141h<T, AbstractC8399g0> interfaceC11141h) {
            this.f41311a = method;
            this.f41312b = i10;
            this.f41313c = c8422y;
            this.f41314d = interfaceC11141h;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, T t8) {
            if (t8 == null) {
                return;
            }
            try {
                c11155v.m43899d(this.f41313c, this.f41314d.mo43814a(t8));
            } catch (IOException e10) {
                throw C11136c0.m43839p(this.f41311a, this.f41312b, "Unable to convert " + t8 + " to RequestBody", e10);
            }
        }
    }

    /* JADX INFO: renamed from: sw.s$j */
    public static final class j<T> extends AbstractC11152s<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f41315a;

        /* JADX INFO: renamed from: b */
        public final int f41316b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC11141h<T, AbstractC8399g0> f41317c;

        /* JADX INFO: renamed from: d */
        public final String f41318d;

        public j(Method method, int i10, InterfaceC11141h<T, AbstractC8399g0> interfaceC11141h, String str) {
            this.f41315a = method;
            this.f41316b = i10;
            this.f41317c = interfaceC11141h;
            this.f41318d = str;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo43881a(C11155v c11155v, Map<String, T> map) {
            if (map == null) {
                throw C11136c0.m43839p(this.f41315a, this.f41316b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C11136c0.m43839p(this.f41315a, this.f41316b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C11136c0.m43839p(this.f41315a, this.f41316b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                c11155v.m43899d(C8422y.m34571f("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f41318d), this.f41317c.mo43814a(value));
            }
        }
    }

    /* JADX INFO: renamed from: sw.s$k */
    public static final class k<T> extends AbstractC11152s<T> {

        /* JADX INFO: renamed from: a */
        public final Method f41319a;

        /* JADX INFO: renamed from: b */
        public final int f41320b;

        /* JADX INFO: renamed from: c */
        public final String f41321c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC11141h<T, String> f41322d;

        /* JADX INFO: renamed from: e */
        public final boolean f41323e;

        public k(Method method, int i10, String str, InterfaceC11141h<T, String> interfaceC11141h, boolean z10) {
            this.f41319a = method;
            this.f41320b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f41321c = str;
            this.f41322d = interfaceC11141h;
            this.f41323e = z10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, T t8) throws EOFException {
            if (t8 != null) {
                c11155v.m43901f(this.f41321c, this.f41322d.mo43814a(t8), this.f41323e);
                return;
            }
            throw C11136c0.m43839p(this.f41319a, this.f41320b, "Path parameter \"" + this.f41321c + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: sw.s$l */
    public static final class l<T> extends AbstractC11152s<T> {

        /* JADX INFO: renamed from: a */
        public final String f41324a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC11141h<T, String> f41325b;

        /* JADX INFO: renamed from: c */
        public final boolean f41326c;

        public l(String str, InterfaceC11141h<T, String> interfaceC11141h, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f41324a = str;
            this.f41325b = interfaceC11141h;
            this.f41326c = z10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, T t8) {
            String strMo43814a;
            if (t8 == null || (strMo43814a = this.f41325b.mo43814a(t8)) == null) {
                return;
            }
            c11155v.m43902g(this.f41324a, strMo43814a, this.f41326c);
        }
    }

    /* JADX INFO: renamed from: sw.s$m */
    public static final class m<T> extends AbstractC11152s<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f41327a;

        /* JADX INFO: renamed from: b */
        public final int f41328b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC11141h<T, String> f41329c;

        /* JADX INFO: renamed from: d */
        public final boolean f41330d;

        public m(Method method, int i10, InterfaceC11141h<T, String> interfaceC11141h, boolean z10) {
            this.f41327a = method;
            this.f41328b = i10;
            this.f41329c = interfaceC11141h;
            this.f41330d = z10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo43881a(C11155v c11155v, Map<String, T> map) {
            if (map == null) {
                throw C11136c0.m43839p(this.f41327a, this.f41328b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C11136c0.m43839p(this.f41327a, this.f41328b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C11136c0.m43839p(this.f41327a, this.f41328b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strMo43814a = this.f41329c.mo43814a(value);
                if (strMo43814a == null) {
                    throw C11136c0.m43839p(this.f41327a, this.f41328b, "Query map value '" + value + "' converted to null by " + this.f41329c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                c11155v.m43902g(key, strMo43814a, this.f41330d);
            }
        }
    }

    /* JADX INFO: renamed from: sw.s$n */
    public static final class n<T> extends AbstractC11152s<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC11141h<T, String> f41331a;

        /* JADX INFO: renamed from: b */
        public final boolean f41332b;

        public n(InterfaceC11141h<T, String> interfaceC11141h, boolean z10) {
            this.f41331a = interfaceC11141h;
            this.f41332b = z10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, T t8) {
            if (t8 == null) {
                return;
            }
            c11155v.m43902g(this.f41331a.mo43814a(t8), null, this.f41332b);
        }
    }

    /* JADX INFO: renamed from: sw.s$o */
    public static final class o extends AbstractC11152s<C8391c0.c> {

        /* JADX INFO: renamed from: a */
        public static final o f41333a = new o();

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo43881a(C11155v c11155v, C8391c0.c cVar) {
            if (cVar != null) {
                c11155v.m43900e(cVar);
            }
        }
    }

    /* JADX INFO: renamed from: sw.s$p */
    public static final class p extends AbstractC11152s<Object> {

        /* JADX INFO: renamed from: a */
        public final Method f41334a;

        /* JADX INFO: renamed from: b */
        public final int f41335b;

        public p(Method method, int i10) {
            this.f41334a = method;
            this.f41335b = i10;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, Object obj) {
            if (obj == null) {
                throw C11136c0.m43839p(this.f41334a, this.f41335b, "@Url parameter is null.", new Object[0]);
            }
            c11155v.m43906m(obj);
        }
    }

    /* JADX INFO: renamed from: sw.s$q */
    public static final class q<T> extends AbstractC11152s<T> {

        /* JADX INFO: renamed from: a */
        public final Class<T> f41336a;

        public q(Class<T> cls) {
            this.f41336a = cls;
        }

        @Override // p445sw.AbstractC11152s
        /* JADX INFO: renamed from: a */
        public void mo43881a(C11155v c11155v, T t8) {
            c11155v.m43903h(this.f41336a, t8);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo43881a(C11155v c11155v, T t8);

    /* JADX INFO: renamed from: b */
    public final AbstractC11152s<Object> m43882b() {
        return new b();
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC11152s<Iterable<T>> m43883c() {
        return new a();
    }
}
