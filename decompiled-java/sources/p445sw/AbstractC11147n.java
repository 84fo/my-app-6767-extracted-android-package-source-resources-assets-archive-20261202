package p445sw;

import eu.InterfaceC4681b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import mv.AbstractC8403i0;
import mv.C8401h0;
import mv.InterfaceC8394e;

/* JADX INFO: renamed from: sw.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11147n<ResponseT, ReturnT> extends AbstractC11159z<ReturnT> {

    /* JADX INFO: renamed from: a */
    public final C11156w f41249a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8394e.a f41250b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC11141h<AbstractC8403i0, ResponseT> f41251c;

    /* JADX INFO: renamed from: sw.n$a */
    public static final class a<ResponseT, ReturnT> extends AbstractC11147n<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d */
        public final InterfaceC11138e<ResponseT, ReturnT> f41252d;

        public a(C11156w c11156w, InterfaceC8394e.a aVar, InterfaceC11141h<AbstractC8403i0, ResponseT> interfaceC11141h, InterfaceC11138e<ResponseT, ReturnT> interfaceC11138e) {
            super(c11156w, aVar, interfaceC11141h);
            this.f41252d = interfaceC11138e;
        }

        @Override // p445sw.AbstractC11147n
        /* JADX INFO: renamed from: c */
        public ReturnT mo43863c(InterfaceC11137d<ResponseT> interfaceC11137d, Object[] objArr) {
            return this.f41252d.mo21270b(interfaceC11137d);
        }
    }

    /* JADX INFO: renamed from: sw.n$b */
    public static final class b<ResponseT> extends AbstractC11147n<ResponseT, Object> {

        /* JADX INFO: renamed from: d */
        public final InterfaceC11138e<ResponseT, InterfaceC11137d<ResponseT>> f41253d;

        /* JADX INFO: renamed from: e */
        public final boolean f41254e;

        /* JADX INFO: renamed from: f */
        public final boolean f41255f;

        public b(C11156w c11156w, InterfaceC8394e.a aVar, InterfaceC11141h<AbstractC8403i0, ResponseT> interfaceC11141h, InterfaceC11138e<ResponseT, InterfaceC11137d<ResponseT>> interfaceC11138e, boolean z10, boolean z11) {
            super(c11156w, aVar, interfaceC11141h);
            this.f41253d = interfaceC11138e;
            this.f41254e = z10;
            this.f41255f = z11;
        }

        @Override // p445sw.AbstractC11147n
        /* JADX INFO: renamed from: c */
        public Object mo43863c(InterfaceC11137d<ResponseT> interfaceC11137d, Object[] objArr) {
            InterfaceC11137d<ResponseT> interfaceC11137dMo21270b = this.f41253d.mo21270b(interfaceC11137d);
            InterfaceC4681b interfaceC4681b = (InterfaceC4681b) objArr[objArr.length - 1];
            try {
                if (this.f41255f) {
                    return C11149p.m43869d(interfaceC11137dMo21270b, interfaceC4681b);
                }
                return this.f41254e ? C11149p.m43867b(interfaceC11137dMo21270b, interfaceC4681b) : C11149p.m43866a(interfaceC11137dMo21270b, interfaceC4681b);
            } catch (LinkageError e10) {
                throw e10;
            } catch (ThreadDeath e11) {
                throw e11;
            } catch (VirtualMachineError e12) {
                throw e12;
            } catch (Throwable th2) {
                return C11149p.m43870e(th2, interfaceC4681b);
            }
        }
    }

    /* JADX INFO: renamed from: sw.n$c */
    public static final class c<ResponseT> extends AbstractC11147n<ResponseT, Object> {

        /* JADX INFO: renamed from: d */
        public final InterfaceC11138e<ResponseT, InterfaceC11137d<ResponseT>> f41256d;

        public c(C11156w c11156w, InterfaceC8394e.a aVar, InterfaceC11141h<AbstractC8403i0, ResponseT> interfaceC11141h, InterfaceC11138e<ResponseT, InterfaceC11137d<ResponseT>> interfaceC11138e) {
            super(c11156w, aVar, interfaceC11141h);
            this.f41256d = interfaceC11138e;
        }

        @Override // p445sw.AbstractC11147n
        /* JADX INFO: renamed from: c */
        public Object mo43863c(InterfaceC11137d<ResponseT> interfaceC11137d, Object[] objArr) {
            InterfaceC11137d<ResponseT> interfaceC11137dMo21270b = this.f41256d.mo21270b(interfaceC11137d);
            InterfaceC4681b interfaceC4681b = (InterfaceC4681b) objArr[objArr.length - 1];
            try {
                return C11149p.m43868c(interfaceC11137dMo21270b, interfaceC4681b);
            } catch (Exception e10) {
                return C11149p.m43870e(e10, interfaceC4681b);
            }
        }
    }

    public AbstractC11147n(C11156w c11156w, InterfaceC8394e.a aVar, InterfaceC11141h<AbstractC8403i0, ResponseT> interfaceC11141h) {
        this.f41249a = c11156w;
        this.f41250b = aVar;
        this.f41251c = interfaceC11141h;
    }

    /* JADX INFO: renamed from: d */
    public static <ResponseT, ReturnT> InterfaceC11138e<ResponseT, ReturnT> m43859d(C11158y c11158y, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (InterfaceC11138e<ResponseT, ReturnT>) c11158y.m43929a(type, annotationArr);
        } catch (RuntimeException e10) {
            throw C11136c0.m43838o(method, e10, "Unable to create call adapter for %s", type);
        }
    }

    /* JADX INFO: renamed from: e */
    public static <ResponseT> InterfaceC11141h<AbstractC8403i0, ResponseT> m43860e(C11158y c11158y, Method method, Type type) {
        try {
            return c11158y.m43937i(type, method.getAnnotations());
        } catch (RuntimeException e10) {
            throw C11136c0.m43838o(method, e10, "Unable to create converter for %s", type);
        }
    }

    /* JADX INFO: renamed from: f */
    public static <ResponseT, ReturnT> AbstractC11147n<ResponseT, ReturnT> m43861f(C11158y c11158y, Method method, C11156w c11156w) {
        Type genericReturnType;
        boolean z10;
        boolean z11;
        boolean zM43836m;
        boolean z12 = c11156w.f41366l;
        Annotation[] annotations = method.getAnnotations();
        if (z12) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeM43829f = C11136c0.m43829f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (C11136c0.m43831h(typeM43829f) == C11157x.class && (typeM43829f instanceof ParameterizedType)) {
                typeM43829f = C11136c0.m43830g(0, (ParameterizedType) typeM43829f);
                zM43836m = false;
                z10 = true;
            } else {
                if (C11136c0.m43831h(typeM43829f) == InterfaceC11137d.class) {
                    throw C11136c0.m43837n(method, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", C11136c0.m43830g(0, (ParameterizedType) typeM43829f));
                }
                zM43836m = C11136c0.m43836m(typeM43829f);
                z10 = false;
            }
            genericReturnType = new C11136c0.b(null, InterfaceC11137d.class, typeM43829f);
            annotations = C11134b0.m43821a(annotations);
            z11 = zM43836m;
        } else {
            genericReturnType = method.getGenericReturnType();
            z10 = false;
            z11 = false;
        }
        InterfaceC11138e interfaceC11138eM43859d = m43859d(c11158y, method, genericReturnType, annotations);
        Type typeMo21269a = interfaceC11138eM43859d.mo21269a();
        if (typeMo21269a == C8401h0.class) {
            throw C11136c0.m43837n(method, "'" + C11136c0.m43831h(typeMo21269a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeMo21269a == C11157x.class) {
            throw C11136c0.m43837n(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (c11156w.f41358d.equals("HEAD") && !Void.class.equals(typeMo21269a) && !C11136c0.m43836m(typeMo21269a)) {
            throw C11136c0.m43837n(method, "HEAD method must use Void or Unit as response type.", new Object[0]);
        }
        InterfaceC11141h interfaceC11141hM43860e = m43860e(c11158y, method, typeMo21269a);
        InterfaceC8394e.a aVar = c11158y.f41397b;
        if (z12) {
            return z10 ? new c(c11156w, aVar, interfaceC11141hM43860e, interfaceC11138eM43859d) : new b(c11156w, aVar, interfaceC11141hM43860e, interfaceC11138eM43859d, false, z11);
        }
        return new a(c11156w, aVar, interfaceC11141hM43860e, interfaceC11138eM43859d);
    }

    @Override // p445sw.AbstractC11159z
    /* JADX INFO: renamed from: a */
    public final ReturnT mo43862a(Object obj, Object[] objArr) {
        return mo43863c(new C11150q(this.f41249a, obj, objArr, this.f41250b, this.f41251c), objArr);
    }

    /* JADX INFO: renamed from: c */
    public abstract ReturnT mo43863c(InterfaceC11137d<ResponseT> interfaceC11137d, Object[] objArr);
}
