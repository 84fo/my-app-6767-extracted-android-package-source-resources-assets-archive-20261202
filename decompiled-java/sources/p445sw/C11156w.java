package p445sw;

import eu.InterfaceC4681b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mv.C8389b0;
import mv.C8391c0;
import mv.C8397f0;
import mv.C8422y;
import mv.C8423z;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12360b;
import p516vw.InterfaceC12361c;
import p516vw.InterfaceC12362d;
import p516vw.InterfaceC12363e;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12365g;
import p516vw.InterfaceC12366h;
import p516vw.InterfaceC12367i;
import p516vw.InterfaceC12368j;
import p516vw.InterfaceC12369k;
import p516vw.InterfaceC12370l;
import p516vw.InterfaceC12371m;
import p516vw.InterfaceC12372n;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12374p;
import p516vw.InterfaceC12375q;
import p516vw.InterfaceC12376r;
import p516vw.InterfaceC12377s;
import p516vw.InterfaceC12378t;
import p516vw.InterfaceC12379u;
import p516vw.InterfaceC12380v;
import p516vw.InterfaceC12382x;
import p516vw.InterfaceC12383y;

/* JADX INFO: renamed from: sw.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C11156w {

    /* JADX INFO: renamed from: a */
    public final Class<?> f41355a;

    /* JADX INFO: renamed from: b */
    public final Method f41356b;

    /* JADX INFO: renamed from: c */
    public final C8423z f41357c;

    /* JADX INFO: renamed from: d */
    public final String f41358d;

    /* JADX INFO: renamed from: e */
    public final String f41359e;

    /* JADX INFO: renamed from: f */
    public final C8422y f41360f;

    /* JADX INFO: renamed from: g */
    public final C8389b0 f41361g;

    /* JADX INFO: renamed from: h */
    public final boolean f41362h;

    /* JADX INFO: renamed from: i */
    public final boolean f41363i;

    /* JADX INFO: renamed from: j */
    public final boolean f41364j;

    /* JADX INFO: renamed from: k */
    public final AbstractC11152s<?>[] f41365k;

    /* JADX INFO: renamed from: l */
    public final boolean f41366l;

    /* JADX INFO: renamed from: sw.w$a */
    public static final class a {

        /* JADX INFO: renamed from: y */
        public static final Pattern f41367y = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: z */
        public static final Pattern f41368z = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a */
        public final C11158y f41369a;

        /* JADX INFO: renamed from: b */
        public final Class<?> f41370b;

        /* JADX INFO: renamed from: c */
        public final Method f41371c;

        /* JADX INFO: renamed from: d */
        public final Annotation[] f41372d;

        /* JADX INFO: renamed from: e */
        public final Annotation[][] f41373e;

        /* JADX INFO: renamed from: f */
        public final Type[] f41374f;

        /* JADX INFO: renamed from: g */
        public boolean f41375g;

        /* JADX INFO: renamed from: h */
        public boolean f41376h;

        /* JADX INFO: renamed from: i */
        public boolean f41377i;

        /* JADX INFO: renamed from: j */
        public boolean f41378j;

        /* JADX INFO: renamed from: k */
        public boolean f41379k;

        /* JADX INFO: renamed from: l */
        public boolean f41380l;

        /* JADX INFO: renamed from: m */
        public boolean f41381m;

        /* JADX INFO: renamed from: n */
        public boolean f41382n;

        /* JADX INFO: renamed from: o */
        public String f41383o;

        /* JADX INFO: renamed from: p */
        public boolean f41384p;

        /* JADX INFO: renamed from: q */
        public boolean f41385q;

        /* JADX INFO: renamed from: r */
        public boolean f41386r;

        /* JADX INFO: renamed from: s */
        public String f41387s;

        /* JADX INFO: renamed from: t */
        public C8422y f41388t;

        /* JADX INFO: renamed from: u */
        public C8389b0 f41389u;

        /* JADX INFO: renamed from: v */
        public Set<String> f41390v;

        /* JADX INFO: renamed from: w */
        public AbstractC11152s<?>[] f41391w;

        /* JADX INFO: renamed from: x */
        public boolean f41392x;

        public a(C11158y c11158y, Class<?> cls, Method method) {
            this.f41369a = c11158y;
            this.f41370b = cls;
            this.f41371c = method;
            this.f41372d = method.getAnnotations();
            this.f41374f = method.getGenericParameterTypes();
            this.f41373e = method.getParameterAnnotations();
        }

        /* JADX INFO: renamed from: a */
        public static Class<?> m43909a(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            return Short.TYPE == cls ? Short.class : cls;
        }

        /* JADX INFO: renamed from: h */
        public static Set<String> m43910h(String str) {
            Matcher matcher = f41367y.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* JADX INFO: renamed from: b */
        public C11156w m43911b() {
            for (Annotation annotation : this.f41372d) {
                m43914e(annotation);
            }
            if (this.f41383o == null) {
                throw C11136c0.m43837n(this.f41371c, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f41384p) {
                if (this.f41386r) {
                    throw C11136c0.m43837n(this.f41371c, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f41385q) {
                    throw C11136c0.m43837n(this.f41371c, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f41373e.length;
            this.f41391w = new AbstractC11152s[length];
            int i10 = length - 1;
            int i11 = 0;
            while (i11 < length) {
                this.f41391w[i11] = m43915f(i11, this.f41374f[i11], this.f41373e[i11], i11 == i10);
                i11++;
            }
            if (this.f41387s == null && !this.f41382n) {
                throw C11136c0.m43837n(this.f41371c, "Missing either @%s URL or @Url parameter.", this.f41383o);
            }
            boolean z10 = this.f41385q;
            if (!z10 && !this.f41386r && !this.f41384p && this.f41377i) {
                throw C11136c0.m43837n(this.f41371c, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z10 && !this.f41375g) {
                throw C11136c0.m43837n(this.f41371c, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f41386r || this.f41376h) {
                return new C11156w(this);
            }
            throw C11136c0.m43837n(this.f41371c, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        /* JADX INFO: renamed from: c */
        public final C8422y m43912c(String[] strArr, boolean z10) {
            C8422y.a aVar = new C8422y.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw C11136c0.m43837n(this.f41371c, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f41389u = C8389b0.m34183e(strTrim);
                    } catch (IllegalArgumentException e10) {
                        throw C11136c0.m43838o(this.f41371c, e10, "Malformed content type: %s", strTrim);
                    }
                } else if (z10) {
                    aVar.m34583e(strSubstring, strTrim);
                } else {
                    aVar.m34579a(strSubstring, strTrim);
                }
            }
            return aVar.m34584f();
        }

        /* JADX INFO: renamed from: d */
        public final void m43913d(String str, String str2, boolean z10) {
            String str3 = this.f41383o;
            if (str3 != null) {
                throw C11136c0.m43837n(this.f41371c, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f41383o = str;
            this.f41384p = z10;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f41367y.matcher(strSubstring).find()) {
                    throw C11136c0.m43837n(this.f41371c, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f41387s = str2;
            this.f41390v = m43910h(str2);
        }

        /* JADX INFO: renamed from: e */
        public final void m43914e(Annotation annotation) {
            if (annotation instanceof InterfaceC12360b) {
                m43913d("DELETE", ((InterfaceC12360b) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC12364f) {
                m43913d("GET", ((InterfaceC12364f) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC12365g) {
                m43913d("HEAD", ((InterfaceC12365g) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC12372n) {
                m43913d("PATCH", ((InterfaceC12372n) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC12373o) {
                m43913d("POST", ((InterfaceC12373o) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC12374p) {
                m43913d("PUT", ((InterfaceC12374p) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC12371m) {
                m43913d("OPTIONS", ((InterfaceC12371m) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC12366h) {
                InterfaceC12366h interfaceC12366h = (InterfaceC12366h) annotation;
                m43913d(interfaceC12366h.method(), interfaceC12366h.path(), interfaceC12366h.hasBody());
                return;
            }
            if (annotation instanceof InterfaceC12369k) {
                InterfaceC12369k interfaceC12369k = (InterfaceC12369k) annotation;
                String[] strArrValue = interfaceC12369k.value();
                if (strArrValue.length == 0) {
                    throw C11136c0.m43837n(this.f41371c, "@Headers annotation is empty.", new Object[0]);
                }
                this.f41388t = m43912c(strArrValue, interfaceC12369k.allowUnsafeNonAsciiValues());
                return;
            }
            if (annotation instanceof InterfaceC12370l) {
                if (this.f41385q) {
                    throw C11136c0.m43837n(this.f41371c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f41386r = true;
            } else if (annotation instanceof InterfaceC12363e) {
                if (this.f41386r) {
                    throw C11136c0.m43837n(this.f41371c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f41385q = true;
            }
        }

        /* JADX INFO: renamed from: f */
        public final AbstractC11152s<?> m43915f(int i10, Type type, Annotation[] annotationArr, boolean z10) {
            AbstractC11152s<?> abstractC11152s;
            if (annotationArr != null) {
                abstractC11152s = null;
                for (Annotation annotation : annotationArr) {
                    AbstractC11152s<?> abstractC11152sM43916g = m43916g(i10, type, annotationArr, annotation);
                    if (abstractC11152sM43916g != null) {
                        if (abstractC11152s != null) {
                            throw C11136c0.m43839p(this.f41371c, i10, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        abstractC11152s = abstractC11152sM43916g;
                    }
                }
            } else {
                abstractC11152s = null;
            }
            if (abstractC11152s != null) {
                return abstractC11152s;
            }
            if (z10) {
                try {
                    if (C11136c0.m43831h(type) == InterfaceC4681b.class) {
                        this.f41392x = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw C11136c0.m43839p(this.f41371c, i10, "No Retrofit annotation found.", new Object[0]);
        }

        /* JADX INFO: renamed from: g */
        public final AbstractC11152s<?> m43916g(int i10, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof InterfaceC12383y) {
                m43918j(i10, type);
                if (this.f41382n) {
                    throw C11136c0.m43839p(this.f41371c, i10, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f41378j) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f41379k) {
                    throw C11136c0.m43839p(this.f41371c, i10, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f41380l) {
                    throw C11136c0.m43839p(this.f41371c, i10, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f41381m) {
                    throw C11136c0.m43839p(this.f41371c, i10, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f41387s != null) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@Url cannot be used with @%s URL", this.f41383o);
                }
                this.f41382n = true;
                if (type == C8423z.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new AbstractC11152s.p(this.f41371c, i10);
                }
                throw C11136c0.m43839p(this.f41371c, i10, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof InterfaceC12377s) {
                m43918j(i10, type);
                if (this.f41379k) {
                    throw C11136c0.m43839p(this.f41371c, i10, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f41380l) {
                    throw C11136c0.m43839p(this.f41371c, i10, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f41381m) {
                    throw C11136c0.m43839p(this.f41371c, i10, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f41382n) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f41387s == null) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@Path can only be used with relative url on @%s", this.f41383o);
                }
                this.f41378j = true;
                InterfaceC12377s interfaceC12377s = (InterfaceC12377s) annotation;
                String strValue = interfaceC12377s.value();
                m43917i(i10, strValue);
                return new AbstractC11152s.k(this.f41371c, i10, strValue, this.f41369a.m43938j(type, annotationArr), interfaceC12377s.encoded());
            }
            if (annotation instanceof InterfaceC12378t) {
                m43918j(i10, type);
                InterfaceC12378t interfaceC12378t = (InterfaceC12378t) annotation;
                String strValue2 = interfaceC12378t.value();
                boolean zEncoded = interfaceC12378t.encoded();
                Class<?> clsM43831h = C11136c0.m43831h(type);
                this.f41379k = true;
                if (!Iterable.class.isAssignableFrom(clsM43831h)) {
                    if (!clsM43831h.isArray()) {
                        return new AbstractC11152s.l(strValue2, this.f41369a.m43938j(type, annotationArr), zEncoded);
                    }
                    return new AbstractC11152s.l(strValue2, this.f41369a.m43938j(m43909a(clsM43831h.getComponentType()), annotationArr), zEncoded).m43882b();
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC11152s.l(strValue2, this.f41369a.m43938j(C11136c0.m43830g(0, (ParameterizedType) type), annotationArr), zEncoded).m43883c();
                }
                throw C11136c0.m43839p(this.f41371c, i10, clsM43831h.getSimpleName() + " must include generic type (e.g., " + clsM43831h.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC12380v) {
                m43918j(i10, type);
                boolean zEncoded2 = ((InterfaceC12380v) annotation).encoded();
                Class<?> clsM43831h2 = C11136c0.m43831h(type);
                this.f41380l = true;
                if (!Iterable.class.isAssignableFrom(clsM43831h2)) {
                    if (!clsM43831h2.isArray()) {
                        return new AbstractC11152s.n(this.f41369a.m43938j(type, annotationArr), zEncoded2);
                    }
                    return new AbstractC11152s.n(this.f41369a.m43938j(m43909a(clsM43831h2.getComponentType()), annotationArr), zEncoded2).m43882b();
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC11152s.n(this.f41369a.m43938j(C11136c0.m43830g(0, (ParameterizedType) type), annotationArr), zEncoded2).m43883c();
                }
                throw C11136c0.m43839p(this.f41371c, i10, clsM43831h2.getSimpleName() + " must include generic type (e.g., " + clsM43831h2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC12379u) {
                m43918j(i10, type);
                Class<?> clsM43831h3 = C11136c0.m43831h(type);
                this.f41381m = true;
                if (!Map.class.isAssignableFrom(clsM43831h3)) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeM43832i = C11136c0.m43832i(type, clsM43831h3, Map.class);
                if (!(typeM43832i instanceof ParameterizedType)) {
                    throw C11136c0.m43839p(this.f41371c, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeM43832i;
                Type typeM43830g = C11136c0.m43830g(0, parameterizedType);
                if (String.class == typeM43830g) {
                    return new AbstractC11152s.m(this.f41371c, i10, this.f41369a.m43938j(C11136c0.m43830g(1, parameterizedType), annotationArr), ((InterfaceC12379u) annotation).encoded());
                }
                throw C11136c0.m43839p(this.f41371c, i10, "@QueryMap keys must be of type String: " + typeM43830g, new Object[0]);
            }
            if (annotation instanceof InterfaceC12367i) {
                m43918j(i10, type);
                InterfaceC12367i interfaceC12367i = (InterfaceC12367i) annotation;
                String strValue3 = interfaceC12367i.value();
                Class<?> clsM43831h4 = C11136c0.m43831h(type);
                if (!Iterable.class.isAssignableFrom(clsM43831h4)) {
                    if (!clsM43831h4.isArray()) {
                        return new AbstractC11152s.f(strValue3, this.f41369a.m43938j(type, annotationArr), interfaceC12367i.allowUnsafeNonAsciiValues());
                    }
                    return new AbstractC11152s.f(strValue3, this.f41369a.m43938j(m43909a(clsM43831h4.getComponentType()), annotationArr), interfaceC12367i.allowUnsafeNonAsciiValues()).m43882b();
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC11152s.f(strValue3, this.f41369a.m43938j(C11136c0.m43830g(0, (ParameterizedType) type), annotationArr), interfaceC12367i.allowUnsafeNonAsciiValues()).m43883c();
                }
                throw C11136c0.m43839p(this.f41371c, i10, clsM43831h4.getSimpleName() + " must include generic type (e.g., " + clsM43831h4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC12368j) {
                if (type == C8422y.class) {
                    return new AbstractC11152s.h(this.f41371c, i10);
                }
                m43918j(i10, type);
                Class<?> clsM43831h5 = C11136c0.m43831h(type);
                if (!Map.class.isAssignableFrom(clsM43831h5)) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                }
                Type typeM43832i2 = C11136c0.m43832i(type, clsM43831h5, Map.class);
                if (!(typeM43832i2 instanceof ParameterizedType)) {
                    throw C11136c0.m43839p(this.f41371c, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeM43832i2;
                Type typeM43830g2 = C11136c0.m43830g(0, parameterizedType2);
                if (String.class == typeM43830g2) {
                    return new AbstractC11152s.g(this.f41371c, i10, this.f41369a.m43938j(C11136c0.m43830g(1, parameterizedType2), annotationArr), ((InterfaceC12368j) annotation).allowUnsafeNonAsciiValues());
                }
                throw C11136c0.m43839p(this.f41371c, i10, "@HeaderMap keys must be of type String: " + typeM43830g2, new Object[0]);
            }
            if (annotation instanceof InterfaceC12361c) {
                m43918j(i10, type);
                if (!this.f41385q) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                InterfaceC12361c interfaceC12361c = (InterfaceC12361c) annotation;
                String strValue4 = interfaceC12361c.value();
                boolean zEncoded3 = interfaceC12361c.encoded();
                this.f41375g = true;
                Class<?> clsM43831h6 = C11136c0.m43831h(type);
                if (!Iterable.class.isAssignableFrom(clsM43831h6)) {
                    if (!clsM43831h6.isArray()) {
                        return new AbstractC11152s.d(strValue4, this.f41369a.m43938j(type, annotationArr), zEncoded3);
                    }
                    return new AbstractC11152s.d(strValue4, this.f41369a.m43938j(m43909a(clsM43831h6.getComponentType()), annotationArr), zEncoded3).m43882b();
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC11152s.d(strValue4, this.f41369a.m43938j(C11136c0.m43830g(0, (ParameterizedType) type), annotationArr), zEncoded3).m43883c();
                }
                throw C11136c0.m43839p(this.f41371c, i10, clsM43831h6.getSimpleName() + " must include generic type (e.g., " + clsM43831h6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC12362d) {
                m43918j(i10, type);
                if (!this.f41385q) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsM43831h7 = C11136c0.m43831h(type);
                if (!Map.class.isAssignableFrom(clsM43831h7)) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeM43832i3 = C11136c0.m43832i(type, clsM43831h7, Map.class);
                if (!(typeM43832i3 instanceof ParameterizedType)) {
                    throw C11136c0.m43839p(this.f41371c, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeM43832i3;
                Type typeM43830g3 = C11136c0.m43830g(0, parameterizedType3);
                if (String.class == typeM43830g3) {
                    InterfaceC11141h interfaceC11141hM43938j = this.f41369a.m43938j(C11136c0.m43830g(1, parameterizedType3), annotationArr);
                    this.f41375g = true;
                    return new AbstractC11152s.e(this.f41371c, i10, interfaceC11141hM43938j, ((InterfaceC12362d) annotation).encoded());
                }
                throw C11136c0.m43839p(this.f41371c, i10, "@FieldMap keys must be of type String: " + typeM43830g3, new Object[0]);
            }
            if (!(annotation instanceof InterfaceC12375q)) {
                if (annotation instanceof InterfaceC12376r) {
                    m43918j(i10, type);
                    if (!this.f41386r) {
                        throw C11136c0.m43839p(this.f41371c, i10, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                    }
                    this.f41376h = true;
                    Class<?> clsM43831h8 = C11136c0.m43831h(type);
                    if (!Map.class.isAssignableFrom(clsM43831h8)) {
                        throw C11136c0.m43839p(this.f41371c, i10, "@PartMap parameter type must be Map.", new Object[0]);
                    }
                    Type typeM43832i4 = C11136c0.m43832i(type, clsM43831h8, Map.class);
                    if (!(typeM43832i4 instanceof ParameterizedType)) {
                        throw C11136c0.m43839p(this.f41371c, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    ParameterizedType parameterizedType4 = (ParameterizedType) typeM43832i4;
                    Type typeM43830g4 = C11136c0.m43830g(0, parameterizedType4);
                    if (String.class == typeM43830g4) {
                        Type typeM43830g5 = C11136c0.m43830g(1, parameterizedType4);
                        if (C8391c0.c.class.isAssignableFrom(C11136c0.m43831h(typeM43830g5))) {
                            throw C11136c0.m43839p(this.f41371c, i10, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                        }
                        return new AbstractC11152s.j(this.f41371c, i10, this.f41369a.m43936h(typeM43830g5, annotationArr, this.f41372d), ((InterfaceC12376r) annotation).encoding());
                    }
                    throw C11136c0.m43839p(this.f41371c, i10, "@PartMap keys must be of type String: " + typeM43830g4, new Object[0]);
                }
                if (annotation instanceof InterfaceC12359a) {
                    m43918j(i10, type);
                    if (this.f41385q || this.f41386r) {
                        throw C11136c0.m43839p(this.f41371c, i10, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                    }
                    if (this.f41377i) {
                        throw C11136c0.m43839p(this.f41371c, i10, "Multiple @Body method annotations found.", new Object[0]);
                    }
                    try {
                        InterfaceC11141h interfaceC11141hM43936h = this.f41369a.m43936h(type, annotationArr, this.f41372d);
                        this.f41377i = true;
                        return new AbstractC11152s.c(this.f41371c, i10, interfaceC11141hM43936h);
                    } catch (RuntimeException e10) {
                        throw C11136c0.m43840q(this.f41371c, e10, i10, "Unable to create @Body converter for %s", type);
                    }
                }
                if (!(annotation instanceof InterfaceC12382x)) {
                    return null;
                }
                m43918j(i10, type);
                Class<?> clsM43909a = m43909a(C11136c0.m43831h(type));
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    AbstractC11152s<?> abstractC11152s = this.f41391w[i11];
                    if ((abstractC11152s instanceof AbstractC11152s.q) && ((AbstractC11152s.q) abstractC11152s).f41336a.equals(clsM43909a)) {
                        throw C11136c0.m43839p(this.f41371c, i10, "@Tag type " + clsM43909a.getName() + " is duplicate of " + C11153t.f41338b.mo43891a(this.f41371c, i11) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new AbstractC11152s.q(clsM43909a);
            }
            m43918j(i10, type);
            if (!this.f41386r) {
                throw C11136c0.m43839p(this.f41371c, i10, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            InterfaceC12375q interfaceC12375q = (InterfaceC12375q) annotation;
            this.f41376h = true;
            String strValue5 = interfaceC12375q.value();
            Class<?> clsM43831h9 = C11136c0.m43831h(type);
            if (strValue5.isEmpty()) {
                if (!Iterable.class.isAssignableFrom(clsM43831h9)) {
                    if (clsM43831h9.isArray()) {
                        if (C8391c0.c.class.isAssignableFrom(clsM43831h9.getComponentType())) {
                            return AbstractC11152s.o.f41333a.m43882b();
                        }
                        throw C11136c0.m43839p(this.f41371c, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (C8391c0.c.class.isAssignableFrom(clsM43831h9)) {
                        return AbstractC11152s.o.f41333a;
                    }
                    throw C11136c0.m43839p(this.f41371c, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                if (type instanceof ParameterizedType) {
                    if (C8391c0.c.class.isAssignableFrom(C11136c0.m43831h(C11136c0.m43830g(0, (ParameterizedType) type)))) {
                        return AbstractC11152s.o.f41333a.m43883c();
                    }
                    throw C11136c0.m43839p(this.f41371c, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                throw C11136c0.m43839p(this.f41371c, i10, clsM43831h9.getSimpleName() + " must include generic type (e.g., " + clsM43831h9.getSimpleName() + "<String>)", new Object[0]);
            }
            C8422y c8422yM34571f = C8422y.m34571f("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", interfaceC12375q.encoding());
            if (!Iterable.class.isAssignableFrom(clsM43831h9)) {
                if (!clsM43831h9.isArray()) {
                    if (C8391c0.c.class.isAssignableFrom(clsM43831h9)) {
                        throw C11136c0.m43839p(this.f41371c, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC11152s.i(this.f41371c, i10, c8422yM34571f, this.f41369a.m43936h(type, annotationArr, this.f41372d));
                }
                Class<?> clsM43909a2 = m43909a(clsM43831h9.getComponentType());
                if (C8391c0.c.class.isAssignableFrom(clsM43909a2)) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new AbstractC11152s.i(this.f41371c, i10, c8422yM34571f, this.f41369a.m43936h(clsM43909a2, annotationArr, this.f41372d)).m43882b();
            }
            if (type instanceof ParameterizedType) {
                Type typeM43830g6 = C11136c0.m43830g(0, (ParameterizedType) type);
                if (C8391c0.c.class.isAssignableFrom(C11136c0.m43831h(typeM43830g6))) {
                    throw C11136c0.m43839p(this.f41371c, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new AbstractC11152s.i(this.f41371c, i10, c8422yM34571f, this.f41369a.m43936h(typeM43830g6, annotationArr, this.f41372d)).m43883c();
            }
            throw C11136c0.m43839p(this.f41371c, i10, clsM43831h9.getSimpleName() + " must include generic type (e.g., " + clsM43831h9.getSimpleName() + "<String>)", new Object[0]);
        }

        /* JADX INFO: renamed from: i */
        public final void m43917i(int i10, String str) {
            if (!f41368z.matcher(str).matches()) {
                throw C11136c0.m43839p(this.f41371c, i10, "@Path parameter name must match %s. Found: %s", f41367y.pattern(), str);
            }
            if (!this.f41390v.contains(str)) {
                throw C11136c0.m43839p(this.f41371c, i10, "URL \"%s\" does not contain \"{%s}\".", this.f41387s, str);
            }
        }

        /* JADX INFO: renamed from: j */
        public final void m43918j(int i10, Type type) {
            if (C11136c0.m43833j(type)) {
                throw C11136c0.m43839p(this.f41371c, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public C11156w(a aVar) {
        this.f41355a = aVar.f41370b;
        this.f41356b = aVar.f41371c;
        this.f41357c = aVar.f41369a.f41398c;
        this.f41358d = aVar.f41383o;
        this.f41359e = aVar.f41387s;
        this.f41360f = aVar.f41388t;
        this.f41361g = aVar.f41389u;
        this.f41362h = aVar.f41384p;
        this.f41363i = aVar.f41385q;
        this.f41364j = aVar.f41386r;
        this.f41365k = aVar.f41391w;
        this.f41366l = aVar.f41392x;
    }

    /* JADX INFO: renamed from: b */
    public static C11156w m43907b(C11158y c11158y, Class<?> cls, Method method) {
        return new a(c11158y, cls, method).m43911b();
    }

    /* JADX INFO: renamed from: a */
    public C8397f0 m43908a(Object obj, Object[] objArr) {
        AbstractC11152s<?>[] abstractC11152sArr = this.f41365k;
        int length = objArr.length;
        if (length != abstractC11152sArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + abstractC11152sArr.length + ")");
        }
        C11155v c11155v = new C11155v(this.f41358d, this.f41357c, this.f41359e, this.f41360f, this.f41361g, this.f41362h, this.f41363i, this.f41364j);
        if (this.f41366l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            abstractC11152sArr[i10].mo43881a(c11155v, objArr[i10]);
        }
        return c11155v.m43904k().m34400r(C11148o.class, new C11148o(this.f41355a, obj, this.f41356b, arrayList)).m34384b();
    }
}
