package p101eb;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: renamed from: eb.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4166i extends AbstractC4161d implements List, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final AbstractC4170m f17192b = new C4163f(C4168k.f17193e, 0);

    /* JADX INFO: renamed from: g */
    public static AbstractC4166i m20555g() {
        return C4168k.f17193e;
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC4166i m20556h(Object obj) {
        Object[] objArr = {obj};
        C4167j.m20561a(objArr, 1);
        return m20559l(objArr, 1);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC4166i m20557i(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        C4167j.m20561a(objArr, 3);
        return m20559l(objArr, 3);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC4166i m20558j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6};
        C4167j.m20561a(objArr, 6);
        return m20559l(objArr, 6);
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC4166i m20559l(Object[] objArr, int i10) {
        return i10 == 0 ? C4168k.f17193e : new C4168k(objArr, i10);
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // p101eb.AbstractC4161d
    /* JADX INFO: renamed from: d */
    public int mo20548d(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i11] = get(i11);
        }
        return size;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC4166i mo20552e() {
        return size() <= 1 ? this : new C4164g(this);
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
                if (!Objects.equals(get(i10), list.get(i10))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !Objects.equals(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AbstractC4166i subList(int i10, int i11) {
        C4176s.m20573d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? C4168k.f17193e : new C4165h(this, i10, i12);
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
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final AbstractC4170m listIterator(int i10) {
        C4176s.m20572c(i10, size(), "index");
        return isEmpty() ? f17192b : new C4163f(this, i10);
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
