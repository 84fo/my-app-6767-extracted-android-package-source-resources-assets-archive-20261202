package p128fb;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: fb.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5127v1 extends AbstractC5073m1 {

    /* JADX INFO: renamed from: f */
    public static final C5127v1 f20431f;

    /* JADX INFO: renamed from: e */
    public final transient AbstractC5025e1 f20432e;

    static {
        AbstractC5020d2 abstractC5020d2 = AbstractC5025e1.f20245b;
        f20431f = new C5127v1(C5115t1.f20410e, C5097q1.f20368a);
    }

    public C5127v1(AbstractC5025e1 abstractC5025e1, Comparator comparator) {
        super(comparator);
        this.f20432e = abstractC5025e1;
    }

    @Override // p128fb.AbstractC5073m1
    /* JADX INFO: renamed from: A */
    public final AbstractC5073m1 mo23984A(Object obj, boolean z10) {
        return m24031F(m24030E(obj, z10), this.f20432e.size());
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final AbstractC5014c2 descendingIterator() {
        return this.f20432e.mo23879f().listIterator(0);
    }

    /* JADX INFO: renamed from: D */
    public final int m24029D(Object obj, boolean z10) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f20432e, obj, this.f20297c);
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: E */
    public final int m24030E(Object obj, boolean z10) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f20432e, obj, this.f20297c);
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: F */
    public final C5127v1 m24031F(int i10, int i11) {
        if (i10 == 0) {
            if (i11 == this.f20432e.size()) {
                return this;
            }
            i10 = 0;
        }
        if (i10 >= i11) {
            return AbstractC5073m1.m23983B(this.f20297c);
        }
        AbstractC5025e1 abstractC5025e1 = this.f20432e;
        return new C5127v1(abstractC5025e1.subList(i10, i11), this.f20297c);
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: a */
    public final int mo23893a(Object[] objArr, int i10) {
        return this.f20432e.mo23893a(objArr, 0);
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: b */
    public final int mo23883b() {
        return this.f20432e.mo23883b();
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: c */
    public final int mo23884c() {
        return this.f20432e.mo23884c();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        AbstractC5025e1 abstractC5025e1 = this.f20432e;
        int iM24030E = m24030E(obj, true);
        if (iM24030E == abstractC5025e1.size()) {
            return null;
        }
        return this.f20432e.get(iM24030E);
    }

    @Override // p128fb.AbstractC5149z0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f20432e, obj, this.f20297c) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof InterfaceC5091p1) {
            collection = ((InterfaceC5091p1) collection).zza();
        }
        if (!C5008b2.m23874a(this.f20297c, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        AbstractC5020d2 abstractC5020d2ListIterator = this.f20432e.listIterator(0);
        Iterator it = collection.iterator();
        if (!abstractC5020d2ListIterator.hasNext()) {
            return false;
        }
        Object next = it.next();
        E next2 = abstractC5020d2ListIterator.next();
        while (true) {
            try {
                int iCompare = this.f20297c.compare(next2, next);
                if (iCompare < 0) {
                    if (!abstractC5020d2ListIterator.hasNext()) {
                        return false;
                    }
                    next2 = abstractC5020d2ListIterator.next();
                } else {
                    if (iCompare != 0) {
                        return false;
                    }
                    if (!it.hasNext()) {
                        return true;
                    }
                    next = it.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // p128fb.AbstractC5043h1, p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: d */
    public final AbstractC5014c2 mo23894d() {
        return this.f20432e.listIterator(0);
    }

    @Override // p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: e */
    public final Object[] mo23885e() {
        return this.f20432e.mo23885e();
    }

    @Override // p128fb.AbstractC5043h1, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f20432e.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!C5008b2.m23874a(this.f20297c, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            AbstractC5020d2 abstractC5020d2ListIterator = this.f20432e.listIterator(0);
            while (abstractC5020d2ListIterator.hasNext()) {
                E next = abstractC5020d2ListIterator.next();
                Object next2 = it.next();
                if (next2 == null || this.f20297c.compare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // p128fb.AbstractC5073m1, java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f20432e.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iM24029D = m24029D(obj, true) - 1;
        if (iM24029D == -1) {
            return null;
        }
        return this.f20432e.get(iM24029D);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        AbstractC5025e1 abstractC5025e1 = this.f20432e;
        int iM24030E = m24030E(obj, false);
        if (iM24030E == abstractC5025e1.size()) {
            return null;
        }
        return this.f20432e.get(iM24030E);
    }

    @Override // p128fb.AbstractC5043h1
    /* JADX INFO: renamed from: i */
    public final AbstractC5025e1 mo23930i() {
        return this.f20432e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.f20432e.listIterator(0);
    }

    @Override // p128fb.AbstractC5073m1, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        AbstractC5025e1 abstractC5025e1 = this.f20432e;
        return abstractC5025e1.get(abstractC5025e1.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iM24029D = m24029D(obj, false) - 1;
        if (iM24029D == -1) {
            return null;
        }
        return this.f20432e.get(iM24029D);
    }

    @Override // p128fb.AbstractC5073m1
    /* JADX INFO: renamed from: q */
    public final AbstractC5073m1 mo23985q() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f20297c);
        return isEmpty() ? AbstractC5073m1.m23983B(comparatorReverseOrder) : new C5127v1(this.f20432e.mo23879f(), comparatorReverseOrder);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20432e.size();
    }

    @Override // p128fb.AbstractC5073m1
    /* JADX INFO: renamed from: v */
    public final AbstractC5073m1 mo23987v(Object obj, boolean z10) {
        return m24031F(0, m24029D(obj, z10));
    }

    @Override // p128fb.AbstractC5073m1
    /* JADX INFO: renamed from: x */
    public final AbstractC5073m1 mo23989x(Object obj, boolean z10, Object obj2, boolean z11) {
        return mo23984A(obj, z10).mo23987v(obj2, z11);
    }
}
