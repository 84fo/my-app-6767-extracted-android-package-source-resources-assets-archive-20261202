package ke;

import java.util.Comparator;
import java.util.SortedSet;
import je.C6866n;

/* JADX INFO: renamed from: ke.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7155w0 {
    /* JADX INFO: renamed from: a */
    public static <E> Comparator<? super E> m29906a(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? AbstractC7135m0.m29778c() : comparator;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m29907b(Comparator<?> comparator, Iterable<?> iterable) {
        Comparator comparator2;
        C6866n.m28866l(comparator);
        C6866n.m28866l(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = m29906a((SortedSet) iterable);
        } else {
            if (!(iterable instanceof InterfaceC7153v0)) {
                return false;
            }
            comparator2 = ((InterfaceC7153v0) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
