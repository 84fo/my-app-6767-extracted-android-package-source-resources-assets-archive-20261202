package p128fb;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: renamed from: fb.m1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5073m1 extends AbstractC5043h1 implements NavigableSet, InterfaceC5002a2 {

    /* JADX INFO: renamed from: c */
    public final transient Comparator f20297c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC5073m1 f20298d;

    public AbstractC5073m1(Comparator comparator) {
        this.f20297c = comparator;
    }

    /* JADX INFO: renamed from: B */
    public static C5127v1 m23983B(Comparator comparator) {
        if (C5097q1.f20368a.equals(comparator)) {
            return C5127v1.f20431f;
        }
        AbstractC5020d2 abstractC5020d2 = AbstractC5025e1.f20245b;
        return new C5127v1(C5115t1.f20410e, comparator);
    }

    /* JADX INFO: renamed from: A */
    public abstract AbstractC5073m1 mo23984A(Object obj, boolean z10);

    @Deprecated
    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet, p128fb.InterfaceC5002a2
    public final Comparator comparator() {
        return this.f20297c;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet headSet(Object obj) {
        obj.getClass();
        return mo23987v(obj, false);
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: q */
    public abstract AbstractC5073m1 mo23985q();

    @Deprecated
    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final AbstractC5073m1 descendingSet() {
        AbstractC5073m1 abstractC5073m1 = this.f20298d;
        if (abstractC5073m1 != null) {
            return abstractC5073m1;
        }
        AbstractC5073m1 abstractC5073m1Mo23985q = mo23985q();
        this.f20298d = abstractC5073m1Mo23985q;
        abstractC5073m1Mo23985q.f20298d = this;
        return abstractC5073m1Mo23985q;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet tailSet(Object obj) {
        obj.getClass();
        return mo23984A(obj, true);
    }

    /* JADX INFO: renamed from: v */
    public abstract AbstractC5073m1 mo23987v(Object obj, boolean z10);

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final AbstractC5073m1 subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        obj.getClass();
        obj2.getClass();
        C5078n0.m23998c(this.f20297c.compare(obj, obj2) <= 0);
        return mo23989x(obj, z10, obj2, z11);
    }

    /* JADX INFO: renamed from: x */
    public abstract AbstractC5073m1 mo23989x(Object obj, boolean z10, Object obj2, boolean z11);

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet headSet(Object obj, boolean z10) {
        obj.getClass();
        return mo23987v(obj, z10);
    }

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet tailSet(Object obj, boolean z10) {
        obj.getClass();
        return mo23984A(obj, z10);
    }
}
