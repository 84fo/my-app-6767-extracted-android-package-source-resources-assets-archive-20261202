package p445sw;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: sw.z */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11159z<T> {
    /* JADX INFO: renamed from: b */
    public static <T> AbstractC11159z<T> m43947b(C11158y c11158y, Class<?> cls, Method method) {
        C11156w c11156wM43907b = C11156w.m43907b(c11158y, cls, method);
        Type genericReturnType = method.getGenericReturnType();
        if (C11136c0.m43833j(genericReturnType)) {
            throw C11136c0.m43837n(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType != Void.TYPE) {
            return AbstractC11147n.m43861f(c11158y, method, c11156wM43907b);
        }
        throw C11136c0.m43837n(method, "Service methods cannot return void.", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo43862a(Object obj, Object[] objArr);
}
