package ke;

import java.util.Comparator;
import je.C6866n;

/* JADX INFO: renamed from: ke.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C7134m {
    /* JADX INFO: renamed from: a */
    public static <T, S extends T> Comparator<Iterable<S>> m29775a(Comparator<T> comparator) {
        return new C7115c0((Comparator) C6866n.m28866l(comparator));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends Comparable<? super T>> T m29776b(T t8, T t10) {
        return t8.compareTo(t10) >= 0 ? t8 : t10;
    }
}
