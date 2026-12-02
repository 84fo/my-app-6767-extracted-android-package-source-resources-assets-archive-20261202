package p445sw;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: sw.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C11148o {

    /* JADX INFO: renamed from: a */
    public final Class<?> f41257a;

    /* JADX INFO: renamed from: b */
    public final Object f41258b;

    /* JADX INFO: renamed from: c */
    public final Method f41259c;

    /* JADX INFO: renamed from: d */
    public final List<?> f41260d;

    public C11148o(Class<?> cls, Object obj, Method method, List<?> list) {
        this.f41257a = cls;
        this.f41258b = obj;
        this.f41259c = method;
        this.f41260d = Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: a */
    public Method m43864a() {
        return this.f41259c;
    }

    /* JADX INFO: renamed from: b */
    public Class<?> m43865b() {
        return this.f41257a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f41257a.getName(), this.f41259c.getName(), this.f41260d);
    }
}
