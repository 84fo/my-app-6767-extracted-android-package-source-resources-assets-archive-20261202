package ke;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.NavigableSet;
import je.C6866n;
import p001a0.C0008c0;

/* JADX INFO: renamed from: ke.y */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7158y<E> extends AbstractC7160z<E> implements NavigableSet<E>, InterfaceC7153v0<E> {

    /* JADX INFO: renamed from: c */
    public final transient Comparator<? super E> f27991c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC7158y<E> f27992d;

    public AbstractC7158y(Comparator<? super E> comparator) {
        this.f27991c = comparator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public static <E> AbstractC7158y<E> m29917A(Comparator<? super E> comparator, int i10, E... eArr) {
        if (i10 == 0) {
            return m29920F(comparator);
        }
        C7133l0.m29772c(eArr, i10);
        Arrays.sort(eArr, 0, i10, comparator);
        int i11 = 1;
        for (int i12 = 1; i12 < i10; i12++) {
            C0008c0.a aVar = (Object) eArr[i12];
            if (comparator.compare(aVar, (Object) eArr[i11 - 1]) != 0) {
                eArr[i11] = aVar;
                i11++;
            }
        }
        Arrays.fill(eArr, i11, i10, (Object) null);
        if (i11 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i11);
        }
        return new C7147s0(AbstractC7148t.m29851i(eArr, i11), comparator);
    }

    /* JADX INFO: renamed from: B */
    public static <E> AbstractC7158y<E> m29918B(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C6866n.m28866l(comparator);
        if (C7155w0.m29907b(comparator, iterable) && (iterable instanceof AbstractC7158y)) {
            AbstractC7158y<E> abstractC7158y = (AbstractC7158y) iterable;
            if (!abstractC7158y.mo29796f()) {
                return abstractC7158y;
            }
        }
        Object[] objArrM29636b = C7111a0.m29636b(iterable);
        return m29917A(comparator, objArrM29636b.length, objArrM29636b);
    }

    /* JADX INFO: renamed from: C */
    public static <E> AbstractC7158y<E> m29919C(Comparator<? super E> comparator, Collection<? extends E> collection) {
        return m29918B(comparator, collection);
    }

    /* JADX INFO: renamed from: F */
    public static <E> C7147s0<E> m29920F(Comparator<? super E> comparator) {
        return AbstractC7135m0.m29778c().equals(comparator) ? (C7147s0<E>) C7147s0.f27952f : new C7147s0<>(AbstractC7148t.m29858x(), comparator);
    }

    /* JADX INFO: renamed from: R */
    public static int m29921R(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    /* JADX INFO: renamed from: D */
    public abstract AbstractC7158y<E> mo29834D();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public AbstractC7158y<E> descendingSet() {
        AbstractC7158y<E> abstractC7158y = this.f27992d;
        if (abstractC7158y != null) {
            return abstractC7158y;
        }
        AbstractC7158y<E> abstractC7158yMo29834D = mo29834D();
        this.f27992d = abstractC7158yMo29834D;
        abstractC7158yMo29834D.f27992d = this;
        return abstractC7158yMo29834D;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public AbstractC7158y<E> headSet(E e10) {
        return headSet(e10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public AbstractC7158y<E> headSet(E e10, boolean z10) {
        return mo29835I(C6866n.m28866l(e10), z10);
    }

    /* JADX INFO: renamed from: I */
    public abstract AbstractC7158y<E> mo29835I(E e10, boolean z10);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public AbstractC7158y<E> subSet(E e10, E e11) {
        return subSet(e10, true, e11, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public AbstractC7158y<E> subSet(E e10, boolean z10, E e11, boolean z11) {
        C6866n.m28866l(e10);
        C6866n.m28866l(e11);
        C6866n.m28858d(this.f27991c.compare(e10, e11) <= 0);
        return mo29836L(e10, z10, e11, z11);
    }

    /* JADX INFO: renamed from: L */
    public abstract AbstractC7158y<E> mo29836L(E e10, boolean z10, E e11, boolean z11);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public AbstractC7158y<E> tailSet(E e10) {
        return tailSet(e10, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public AbstractC7158y<E> tailSet(E e10, boolean z10) {
        return mo29837P(C6866n.m28866l(e10), z10);
    }

    /* JADX INFO: renamed from: P */
    public abstract AbstractC7158y<E> mo29837P(E e10, boolean z10);

    /* JADX INFO: renamed from: Q */
    public int m29929Q(Object obj, Object obj2) {
        return m29921R(this.f27991c, obj, obj2);
    }

    @Override // java.util.SortedSet, ke.InterfaceC7153v0
    public Comparator<? super E> comparator() {
        return this.f27991c;
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }
}
