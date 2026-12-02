package ke;

import java.util.Collection;

/* JADX INFO: renamed from: ke.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7111a0 {
    /* JADX INFO: renamed from: a */
    public static <E> Collection<E> m29635a(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : C7117d0.m29657g(iterable.iterator());
    }

    /* JADX INFO: renamed from: b */
    public static Object[] m29636b(Iterable<?> iterable) {
        return m29635a(iterable).toArray();
    }

    /* JADX INFO: renamed from: c */
    public static String m29637c(Iterable<?> iterable) {
        return C7113b0.m29647f(iterable.iterator());
    }
}
