package ke;

import java.util.Comparator;
import java.util.Map;
import je.InterfaceC6858f;

/* JADX INFO: renamed from: ke.m0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7135m0<T> implements Comparator<T> {
    /* JADX INFO: renamed from: a */
    public static <T> AbstractC7135m0<T> m29777a(Comparator<T> comparator) {
        return comparator instanceof AbstractC7135m0 ? (AbstractC7135m0) comparator : new C7132l(comparator);
    }

    /* JADX INFO: renamed from: c */
    public static <C extends Comparable> AbstractC7135m0<C> m29778c() {
        return C7129j0.f27913a;
    }

    /* JADX INFO: renamed from: b */
    public <E extends T> AbstractC7148t<E> m29779b(Iterable<E> iterable) {
        return AbstractC7148t.m29849G(this, iterable);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t8, T t10);

    /* JADX INFO: renamed from: d */
    public <T2 extends T> AbstractC7135m0<Map.Entry<T2, ?>> m29780d() {
        return (AbstractC7135m0<Map.Entry<T2, ?>>) m29781e(C7121f0.m29661c());
    }

    /* JADX INFO: renamed from: e */
    public <F> AbstractC7135m0<F> m29781e(InterfaceC6858f<F, ? extends T> interfaceC6858f) {
        return new C7120f(interfaceC6858f, this);
    }
}
