package ke;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import je.C6866n;

/* JADX INFO: renamed from: ke.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7147s0<E> extends AbstractC7158y<E> {

    /* JADX INFO: renamed from: f */
    public static final C7147s0<Comparable> f27952f = new C7147s0<>(AbstractC7148t.m29858x(), AbstractC7135m0.m29778c());

    /* JADX INFO: renamed from: e */
    public final transient AbstractC7148t<E> f27953e;

    public C7147s0(AbstractC7148t<E> abstractC7148t, Comparator<? super E> comparator) {
        super(comparator);
        this.f27953e = abstractC7148t;
    }

    @Override // ke.AbstractC7158y
    /* JADX INFO: renamed from: D */
    public AbstractC7158y<E> mo29834D() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f27991c);
        return isEmpty() ? AbstractC7158y.m29920F(comparatorReverseOrder) : new C7147s0(this.f27953e.mo29859F(), comparatorReverseOrder);
    }

    @Override // ke.AbstractC7158y
    /* JADX INFO: renamed from: I */
    public AbstractC7158y<E> mo29835I(E e10, boolean z10) {
        return m29839T(0, m29840U(e10, z10));
    }

    @Override // ke.AbstractC7158y
    /* JADX INFO: renamed from: L */
    public AbstractC7158y<E> mo29836L(E e10, boolean z10, E e11, boolean z11) {
        return mo29837P(e10, z10).mo29835I(e11, z11);
    }

    @Override // ke.AbstractC7158y
    /* JADX INFO: renamed from: P */
    public AbstractC7158y<E> mo29837P(E e10, boolean z10) {
        return m29839T(m29841V(e10, z10), size());
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public AbstractC7159y0<E> descendingIterator() {
        return this.f27953e.mo29859F().iterator();
    }

    /* JADX INFO: renamed from: T */
    public C7147s0<E> m29839T(int i10, int i11) {
        if (i10 == 0 && i11 == size()) {
            return this;
        }
        return i10 < i11 ? new C7147s0<>(this.f27953e.subList(i10, i11), this.f27991c) : AbstractC7158y.m29920F(this.f27991c);
    }

    /* JADX INFO: renamed from: U */
    public int m29840U(E e10, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f27953e, C6866n.m28866l(e10), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: V */
    public int m29841V(E e10, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f27953e, C6866n.m28866l(e10), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: W */
    public final int m29842W(Object obj) {
        return Collections.binarySearch(this.f27953e, obj, m29843X());
    }

    /* JADX INFO: renamed from: X */
    public Comparator<Object> m29843X() {
        return this.f27991c;
    }

    @Override // ke.AbstractC7154w, ke.AbstractC7144r
    /* JADX INFO: renamed from: a */
    public AbstractC7148t<E> mo29825a() {
        return this.f27953e;
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: b */
    public int mo29792b(Object[] objArr, int i10) {
        return this.f27953e.mo29792b(objArr, i10);
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: c */
    public Object[] mo29793c() {
        return this.f27953e.mo29793c();
    }

    @Override // java.util.NavigableSet
    public E ceiling(E e10) {
        int iM29841V = m29841V(e10, true);
        if (iM29841V == size()) {
            return null;
        }
        return this.f27953e.get(iM29841V);
    }

    @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (m29842W(obj) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof InterfaceC7127i0) {
            collection = ((InterfaceC7127i0) collection).m29727R1();
        }
        if (!C7155w0.m29907b(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        AbstractC7159y0<E> it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int iM29929Q = m29929Q(next2, next);
                if (iM29929Q < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iM29929Q == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iM29929Q > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: d */
    public int mo29794d() {
        return this.f27953e.mo29794d();
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: e */
    public int mo29795e() {
        return this.f27953e.mo29795e();
    }

    @Override // ke.AbstractC7154w, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!C7155w0.m29907b(this.f27991c, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            AbstractC7159y0<E> it2 = iterator();
            while (it2.hasNext()) {
                E next = it2.next();
                E next2 = it.next();
                if (next2 == null || m29929Q(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: f */
    public boolean mo29796f() {
        return this.f27953e.mo29796f();
    }

    @Override // java.util.SortedSet
    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f27953e.get(0);
    }

    @Override // java.util.NavigableSet
    public E floor(E e10) {
        int iM29840U = m29840U(e10, true) - 1;
        if (iM29840U == -1) {
            return null;
        }
        return this.f27953e.get(iM29840U);
    }

    @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: g */
    public AbstractC7159y0<E> iterator() {
        return this.f27953e.iterator();
    }

    @Override // java.util.NavigableSet
    public E higher(E e10) {
        int iM29841V = m29841V(e10, false);
        if (iM29841V == size()) {
            return null;
        }
        return this.f27953e.get(iM29841V);
    }

    @Override // java.util.SortedSet
    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f27953e.get(size() - 1);
    }

    @Override // java.util.NavigableSet
    public E lower(E e10) {
        int iM29840U = m29840U(e10, false) - 1;
        if (iM29840U == -1) {
            return null;
        }
        return this.f27953e.get(iM29840U);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f27953e.size();
    }
}
