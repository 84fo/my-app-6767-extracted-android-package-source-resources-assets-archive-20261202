package ke;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import je.C6866n;

/* JADX INFO: renamed from: ke.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7144r<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final Object[] f27939a = new Object[0];

    /* JADX INFO: renamed from: ke.r$a */
    public static abstract class a<E> extends b<E> {

        /* JADX INFO: renamed from: a */
        public Object[] f27940a;

        /* JADX INFO: renamed from: b */
        public int f27941b;

        /* JADX INFO: renamed from: c */
        public boolean f27942c;

        public a(int i10) {
            C7122g.m29668b(i10, "initialCapacity");
            this.f27940a = new Object[i10];
            this.f27941b = 0;
        }

        /* JADX INFO: renamed from: d */
        public a<E> m29826d(E e10) {
            C6866n.m28866l(e10);
            m29829g(this.f27941b + 1);
            Object[] objArr = this.f27940a;
            int i10 = this.f27941b;
            this.f27941b = i10 + 1;
            objArr[i10] = e10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b<E> m29827e(E... eArr) {
            m29828f(eArr, eArr.length);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final void m29828f(Object[] objArr, int i10) {
            C7133l0.m29772c(objArr, i10);
            m29829g(this.f27941b + i10);
            System.arraycopy(objArr, 0, this.f27940a, this.f27941b, i10);
            this.f27941b += i10;
        }

        /* JADX INFO: renamed from: g */
        public final void m29829g(int i10) {
            Object[] objArr = this.f27940a;
            if (objArr.length < i10) {
                this.f27940a = Arrays.copyOf(objArr, b.m29830c(objArr.length, i10));
                this.f27942c = false;
            } else if (this.f27942c) {
                this.f27940a = (Object[]) objArr.clone();
                this.f27942c = false;
            }
        }
    }

    /* JADX INFO: renamed from: ke.r$b */
    public static abstract class b<E> {
        /* JADX INFO: renamed from: c */
        public static int m29830c(int i10, int i11) {
            if (i11 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* JADX INFO: renamed from: a */
        public abstract b<E> mo29831a(E e10);

        /* JADX INFO: renamed from: b */
        public b<E> m29832b(Iterator<? extends E> it) {
            while (it.hasNext()) {
                mo29831a(it.next());
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractC7148t<E> mo29825a() {
        return isEmpty() ? AbstractC7148t.m29858x() : AbstractC7148t.m29850h(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public int mo29792b(Object[] objArr, int i10) {
        AbstractC7159y0<E> it = iterator();
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public Object[] mo29793c() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    /* JADX INFO: renamed from: d */
    public int mo29794d() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: e */
    public int mo29795e() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo29796f();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC7159y0<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f27939a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        C6866n.m28866l(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrMo29793c = mo29793c();
            if (objArrMo29793c != null) {
                return (T[]) C7137n0.m29782a(objArrMo29793c, mo29795e(), mo29794d(), tArr);
            }
            tArr = (T[]) C7133l0.m29773d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo29792b(tArr, 0);
        return tArr;
    }
}
