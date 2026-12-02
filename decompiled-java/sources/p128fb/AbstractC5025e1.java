package p128fb;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: fb.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5025e1 extends AbstractC5149z0 implements List, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final AbstractC5020d2 f20245b = new C5001a1(C5115t1.f20410e, 0);

    /* JADX INFO: renamed from: h */
    public static AbstractC5025e1 m23890h(Object[] objArr, int i10) {
        return i10 == 0 ? C5115t1.f20410e : new C5115t1(objArr, i10);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC5025e1 m23891i(Object[] objArr) {
        if (objArr.length == 0) {
            return C5115t1.f20410e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        C5103r1.m24017b(objArr2, length);
        return m23890h(objArr2, length);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC5025e1 m23892j(Object obj) {
        Object[] objArr = {obj};
        C5103r1.m24017b(objArr, 1);
        return m23890h(objArr, 1);
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: a */
    public int mo23893a(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i11] = get(i11);
        }
        return size;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p128fb.AbstractC5149z0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: d */
    public final AbstractC5014c2 mo23894d() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        if (list instanceof RandomAccess) {
            for (int i10 = 0; i10 < size; i10++) {
                if (!C5066l0.m23970a(get(i10), list.get(i10))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !C5066l0.m23970a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* JADX INFO: renamed from: f */
    public AbstractC5025e1 mo23879f() {
        return size() <= 1 ? this : new C5013c1(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC5025e1 subList(int i10, int i11) {
        C5078n0.m24000e(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? C5115t1.f20410e : new C5019d1(this, i10, i12);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode = (iHashCode * 31) + get(i10).hashCode();
        }
        return iHashCode;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final AbstractC5020d2 listIterator(int i10) {
        C5078n0.m23997b(i10, size(), "index");
        return isEmpty() ? f20245b : new C5001a1(this, i10);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }
}
