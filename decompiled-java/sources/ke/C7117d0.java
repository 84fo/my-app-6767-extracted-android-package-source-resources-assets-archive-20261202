package ke;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import je.C6862j;
import je.C6866n;

/* JADX INFO: renamed from: ke.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7117d0 {
    /* JADX INFO: renamed from: a */
    public static boolean m29651a(List<?> list, Object obj) {
        if (obj == C6866n.m28866l(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return C7113b0.m29643b(list.iterator(), list2.iterator());
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!C6862j.m28848a(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m29652b(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m29653c(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (C6862j.m28848a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static int m29653c(List<?> list, Object obj) {
        int size = list.size();
        int i10 = 0;
        if (obj == null) {
            while (i10 < size) {
                if (list.get(i10) == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        while (i10 < size) {
            if (obj.equals(list.get(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static int m29654d(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m29655e(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (C6862j.m28848a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static int m29655e(List<?> list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static <E> ArrayList<E> m29656f() {
        return new ArrayList<>();
    }

    /* JADX INFO: renamed from: g */
    public static <E> ArrayList<E> m29657g(Iterator<? extends E> it) {
        ArrayList<E> arrayListM29656f = m29656f();
        C7113b0.m29642a(arrayListM29656f, it);
        return arrayListM29656f;
    }

    /* JADX INFO: renamed from: h */
    public static <E> ArrayList<E> m29658h(int i10) {
        C7122g.m29668b(i10, "initialArraySize");
        return new ArrayList<>(i10);
    }
}
