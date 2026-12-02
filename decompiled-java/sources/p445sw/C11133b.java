package p445sw;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import p516vw.InterfaceC12381w;
import p638kotlin.Unit;

/* JADX INFO: renamed from: sw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C11133b extends InterfaceC11141h.a {

    /* JADX INFO: renamed from: sw.b$a */
    public static final class a implements InterfaceC11141h<AbstractC8403i0, AbstractC8403i0> {

        /* JADX INFO: renamed from: a */
        public static final a f41209a = new a();

        @Override // p445sw.InterfaceC11141h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC8403i0 mo43814a(AbstractC8403i0 abstractC8403i0) {
            try {
                return C11136c0.m43824a(abstractC8403i0);
            } finally {
                abstractC8403i0.close();
            }
        }
    }

    /* JADX INFO: renamed from: sw.b$b */
    public static final class b implements InterfaceC11141h<AbstractC8399g0, AbstractC8399g0> {

        /* JADX INFO: renamed from: a */
        public static final b f41210a = new b();

        @Override // p445sw.InterfaceC11141h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC8399g0 mo43814a(AbstractC8399g0 abstractC8399g0) {
            return abstractC8399g0;
        }
    }

    /* JADX INFO: renamed from: sw.b$c */
    public static final class c implements InterfaceC11141h<AbstractC8403i0, AbstractC8403i0> {

        /* JADX INFO: renamed from: a */
        public static final c f41211a = new c();

        @Override // p445sw.InterfaceC11141h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC8403i0 mo43814a(AbstractC8403i0 abstractC8403i0) {
            return abstractC8403i0;
        }
    }

    /* JADX INFO: renamed from: sw.b$d */
    public static final class d implements InterfaceC11141h<Object, String> {

        /* JADX INFO: renamed from: a */
        public static final d f41212a = new d();

        @Override // p445sw.InterfaceC11141h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo43814a(Object obj) {
            return obj.toString();
        }
    }

    /* JADX INFO: renamed from: sw.b$e */
    public static final class e implements InterfaceC11141h<AbstractC8403i0, Unit> {

        /* JADX INFO: renamed from: a */
        public static final e f41213a = new e();

        @Override // p445sw.InterfaceC11141h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Unit mo43814a(AbstractC8403i0 abstractC8403i0) {
            abstractC8403i0.close();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: sw.b$f */
    public static final class f implements InterfaceC11141h<AbstractC8403i0, Void> {

        /* JADX INFO: renamed from: a */
        public static final f f41214a = new f();

        @Override // p445sw.InterfaceC11141h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void mo43814a(AbstractC8403i0 abstractC8403i0) {
            abstractC8403i0.close();
            return null;
        }
    }

    @Override // p445sw.InterfaceC11141h.a
    /* JADX INFO: renamed from: c */
    public InterfaceC11141h<?, AbstractC8399g0> mo43812c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C11158y c11158y) {
        if (AbstractC8399g0.class.isAssignableFrom(C11136c0.m43831h(type))) {
            return b.f41210a;
        }
        return null;
    }

    @Override // p445sw.InterfaceC11141h.a
    /* JADX INFO: renamed from: d */
    public InterfaceC11141h<AbstractC8403i0, ?> mo43813d(Type type, Annotation[] annotationArr, C11158y c11158y) {
        if (type == AbstractC8403i0.class) {
            return C11136c0.m43835l(annotationArr, InterfaceC12381w.class) ? c.f41211a : a.f41209a;
        }
        if (type == Void.class) {
            return f.f41214a;
        }
        if (C11136c0.m43836m(type)) {
            return e.f41213a;
        }
        return null;
    }
}
