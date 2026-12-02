package ke;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import je.C6866n;

/* JADX INFO: renamed from: ke.t0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7149t0 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: ke.t0$a */
    public class a<E> extends b<E> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Set f27960a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Set f27961b;

        /* JADX INFO: renamed from: ke.t0$a$a, reason: collision with other inner class name */
        public class C14123a extends AbstractC7112b<E> {

            /* JADX INFO: renamed from: c */
            public final Iterator<? extends E> f27962c;

            /* JADX INFO: renamed from: d */
            public final Iterator<? extends E> f27963d;

            public C14123a() {
                this.f27962c = a.this.f27960a.iterator();
                this.f27963d = a.this.f27961b.iterator();
            }

            @Override // ke.AbstractC7112b
            /* JADX INFO: renamed from: b */
            public E mo29638b() {
                if (this.f27962c.hasNext()) {
                    return this.f27962c.next();
                }
                while (this.f27963d.hasNext()) {
                    E next = this.f27963d.next();
                    if (!a.this.f27960a.contains(next)) {
                        return next;
                    }
                }
                return m29639d();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set set, Set set2) {
            super(null);
            this.f27960a = set;
            this.f27961b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC7159y0<E> iterator() {
            return new C14123a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f27960a.contains(obj) || this.f27961b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f27960a.isEmpty() && this.f27961b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f27960a.size();
            Iterator<E> it = this.f27961b.iterator();
            while (it.hasNext()) {
                if (!this.f27960a.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    /* JADX INFO: renamed from: ke.t0$b */
    public static abstract class b<E> extends AbstractSet<E> {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract AbstractC7159y0<E> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29870a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m29871b(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static <E> Set<E> m29872c() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    /* JADX INFO: renamed from: d */
    public static <E> b<E> m29873d(Set<? extends E> set, Set<? extends E> set2) {
        C6866n.m28867m(set, "set1");
        C6866n.m28867m(set2, "set2");
        return new a(set, set2);
    }
}
