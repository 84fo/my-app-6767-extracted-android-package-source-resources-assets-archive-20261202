package p128fb;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: renamed from: fb.b2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5008b2 {
    /* JADX INFO: renamed from: a */
    public static boolean m23874a(Comparator comparator, Iterable iterable) {
        Comparator comparator2;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            comparator2 = ((SortedSet) iterable).comparator();
            if (comparator2 == null) {
                comparator2 = C5097q1.f20368a;
            }
        } else {
            if (!(iterable instanceof InterfaceC5002a2)) {
                return false;
            }
            comparator2 = ((InterfaceC5002a2) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
