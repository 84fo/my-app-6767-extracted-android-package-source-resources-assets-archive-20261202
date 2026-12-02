package p445sw;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;

/* JADX INFO: renamed from: sw.h */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC11141h<F, T> {

    /* JADX INFO: renamed from: sw.h$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public static Type m43849a(int i10, ParameterizedType parameterizedType) {
            return C11136c0.m43830g(i10, parameterizedType);
        }

        /* JADX INFO: renamed from: b */
        public static Class<?> m43850b(Type type) {
            return C11136c0.m43831h(type);
        }

        /* JADX INFO: renamed from: c */
        public InterfaceC11141h<?, AbstractC8399g0> mo43812c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C11158y c11158y) {
            return null;
        }

        /* JADX INFO: renamed from: d */
        public InterfaceC11141h<AbstractC8403i0, ?> mo43813d(Type type, Annotation[] annotationArr, C11158y c11158y) {
            return null;
        }

        /* JADX INFO: renamed from: e */
        public InterfaceC11141h<?, String> m43851e(Type type, Annotation[] annotationArr, C11158y c11158y) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    T mo43814a(F f10);
}
