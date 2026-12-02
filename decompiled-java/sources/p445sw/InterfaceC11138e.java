package p445sw;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: sw.e */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC11138e<R, T> {

    /* JADX INFO: renamed from: sw.e$a */
    public static abstract class a {
        /* JADX INFO: renamed from: b */
        public static Type m43845b(int i10, ParameterizedType parameterizedType) {
            return C11136c0.m43830g(i10, parameterizedType);
        }

        /* JADX INFO: renamed from: c */
        public static Class<?> m43846c(Type type) {
            return C11136c0.m43831h(type);
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC11138e<?, ?> mo21268a(Type type, Annotation[] annotationArr, C11158y c11158y);
    }

    /* JADX INFO: renamed from: a */
    Type mo21269a();

    /* JADX INFO: renamed from: b */
    T mo21270b(InterfaceC11137d<R> interfaceC11137d);
}
