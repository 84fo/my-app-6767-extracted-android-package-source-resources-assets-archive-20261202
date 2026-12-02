package ke;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import je.C6866n;

/* JADX INFO: renamed from: ke.t */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7148t<E> extends AbstractC7144r<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final AbstractC7161z0<Object> f27954b = new b(C7141p0.f27922e, 0);

    /* JADX INFO: renamed from: ke.t$a */
    public static final class a<E> extends AbstractC7144r.a<E> {
        public a() {
            this(4);
        }

        @Override // ke.AbstractC7144r.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> mo29831a(E e10) {
            super.m29826d(e10);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a<E> m29865i(E... eArr) {
            super.m29827e(eArr);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a<E> m29866j(Iterator<? extends E> it) {
            super.m29832b(it);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public AbstractC7148t<E> m29867k() {
            this.f27942c = true;
            return AbstractC7148t.m29851i(this.f27940a, this.f27941b);
        }

        public a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: renamed from: ke.t$b */
    public static class b<E> extends AbstractC7110a<E> {

        /* JADX INFO: renamed from: c */
        public final AbstractC7148t<E> f27955c;

        public b(AbstractC7148t<E> abstractC7148t, int i10) {
            super(abstractC7148t.size(), i10);
            this.f27955c = abstractC7148t;
        }

        @Override // ke.AbstractC7110a
        /* JADX INFO: renamed from: a */
        public E mo29634a(int i10) {
            return this.f27955c.get(i10);
        }
    }

    /* JADX INFO: renamed from: ke.t$c */
    public static class c<E> extends AbstractC7148t<E> {

        /* JADX INFO: renamed from: c */
        public final transient AbstractC7148t<E> f27956c;

        public c(AbstractC7148t<E> abstractC7148t) {
            this.f27956c = abstractC7148t;
        }

        @Override // ke.AbstractC7148t
        /* JADX INFO: renamed from: F */
        public AbstractC7148t<E> mo29859F() {
            return this.f27956c;
        }

        @Override // ke.AbstractC7148t, java.util.List
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public AbstractC7148t<E> subList(int i10, int i11) {
            C6866n.m28871q(i10, i11, size());
            return this.f27956c.subList(m29869K(i11), m29869K(i10)).mo29859F();
        }

        /* JADX INFO: renamed from: J */
        public final int m29868J(int i10) {
            return (size() - 1) - i10;
        }

        /* JADX INFO: renamed from: K */
        public final int m29869K(int i10) {
            return size() - i10;
        }

        @Override // ke.AbstractC7148t, ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f27956c.contains(obj);
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: f */
        public boolean mo29796f() {
            return this.f27956c.mo29796f();
        }

        @Override // java.util.List
        public E get(int i10) {
            C6866n.m28864j(i10, size());
            return this.f27956c.get(m29868J(i10));
        }

        @Override // ke.AbstractC7148t, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.f27956c.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return m29868J(iLastIndexOf);
            }
            return -1;
        }

        @Override // ke.AbstractC7148t, ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // ke.AbstractC7148t, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.f27956c.indexOf(obj);
            if (iIndexOf >= 0) {
                return m29868J(iIndexOf);
            }
            return -1;
        }

        @Override // ke.AbstractC7148t, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f27956c.size();
        }

        @Override // ke.AbstractC7148t, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    /* JADX INFO: renamed from: ke.t$d */
    public class d extends AbstractC7148t<E> {

        /* JADX INFO: renamed from: c */
        public final transient int f27957c;

        /* JADX INFO: renamed from: d */
        public final transient int f27958d;

        public d(int i10, int i11) {
            this.f27957c = i10;
            this.f27958d = i11;
        }

        @Override // ke.AbstractC7148t, java.util.List
        /* JADX INFO: renamed from: H */
        public AbstractC7148t<E> subList(int i10, int i11) {
            C6866n.m28871q(i10, i11, this.f27958d);
            AbstractC7148t abstractC7148t = AbstractC7148t.this;
            int i12 = this.f27957c;
            return abstractC7148t.subList(i10 + i12, i11 + i12);
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: c */
        public Object[] mo29793c() {
            return AbstractC7148t.this.mo29793c();
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: d */
        public int mo29794d() {
            return AbstractC7148t.this.mo29795e() + this.f27957c + this.f27958d;
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: e */
        public int mo29795e() {
            return AbstractC7148t.this.mo29795e() + this.f27957c;
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: f */
        public boolean mo29796f() {
            return true;
        }

        @Override // java.util.List
        public E get(int i10) {
            C6866n.m28864j(i10, this.f27958d);
            return AbstractC7148t.this.get(i10 + this.f27957c);
        }

        @Override // ke.AbstractC7148t, ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // ke.AbstractC7148t, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f27958d;
        }

        @Override // ke.AbstractC7148t, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    /* JADX INFO: renamed from: A */
    public static <E> AbstractC7148t<E> m29844A(E e10) {
        return m29853l(e10);
    }

    /* JADX INFO: renamed from: B */
    public static <E> AbstractC7148t<E> m29845B(E e10, E e11) {
        return m29853l(e10, e11);
    }

    /* JADX INFO: renamed from: C */
    public static <E> AbstractC7148t<E> m29846C(E e10, E e11, E e12) {
        return m29853l(e10, e11, e12);
    }

    /* JADX INFO: renamed from: D */
    public static <E> AbstractC7148t<E> m29847D(E e10, E e11, E e12, E e13, E e14, E e15, E e16) {
        return m29853l(e10, e11, e12, e13, e14, e15, e16);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: E */
    public static <E> AbstractC7148t<E> m29848E(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19, E e20, E e21, E... eArr) {
        C6866n.m28859e(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        objArr[6] = e16;
        objArr[7] = e17;
        objArr[8] = e18;
        objArr[9] = e19;
        objArr[10] = e20;
        objArr[11] = e21;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return m29853l(objArr);
    }

    /* JADX INFO: renamed from: G */
    public static <E> AbstractC7148t<E> m29849G(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C6866n.m28866l(comparator);
        Object[] objArrM29636b = C7111a0.m29636b(iterable);
        C7133l0.m29771b(objArrM29636b);
        Arrays.sort(objArrM29636b, comparator);
        return m29850h(objArrM29636b);
    }

    /* JADX INFO: renamed from: h */
    public static <E> AbstractC7148t<E> m29850h(Object[] objArr) {
        return m29851i(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: i */
    public static <E> AbstractC7148t<E> m29851i(Object[] objArr, int i10) {
        return i10 == 0 ? m29858x() : new C7141p0(objArr, i10);
    }

    /* JADX INFO: renamed from: j */
    public static <E> a<E> m29852j() {
        return new a<>();
    }

    /* JADX INFO: renamed from: l */
    public static <E> AbstractC7148t<E> m29853l(Object... objArr) {
        return m29850h(C7133l0.m29771b(objArr));
    }

    /* JADX INFO: renamed from: m */
    public static <E> AbstractC7148t<E> m29854m(Iterable<? extends E> iterable) {
        C6866n.m28866l(iterable);
        return iterable instanceof Collection ? m29855n((Collection) iterable) : m29856q(iterable.iterator());
    }

    /* JADX INFO: renamed from: n */
    public static <E> AbstractC7148t<E> m29855n(Collection<? extends E> collection) {
        if (!(collection instanceof AbstractC7144r)) {
            return m29853l(collection.toArray());
        }
        AbstractC7148t<E> abstractC7148tMo29825a = ((AbstractC7144r) collection).mo29825a();
        return abstractC7148tMo29825a.mo29796f() ? m29850h(abstractC7148tMo29825a.toArray()) : abstractC7148tMo29825a;
    }

    /* JADX INFO: renamed from: q */
    public static <E> AbstractC7148t<E> m29856q(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return m29858x();
        }
        E next = it.next();
        return !it.hasNext() ? m29844A(next) : new a().mo29831a(next).m29866j(it).m29867k();
    }

    /* JADX INFO: renamed from: t */
    public static <E> AbstractC7148t<E> m29857t(E[] eArr) {
        return eArr.length == 0 ? m29858x() : m29853l((Object[]) eArr.clone());
    }

    /* JADX INFO: renamed from: x */
    public static <E> AbstractC7148t<E> m29858x() {
        return (AbstractC7148t<E>) C7141p0.f27922e;
    }

    /* JADX INFO: renamed from: F */
    public AbstractC7148t<E> mo29859F() {
        return size() <= 1 ? this : new c(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: H */
    public AbstractC7148t<E> subList(int i10, int i11) {
        C6866n.m28871q(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? m29858x() : m29861I(i10, i11);
    }

    /* JADX INFO: renamed from: I */
    public AbstractC7148t<E> m29861I(int i10, int i11) {
        return new d(i10, i11 - i10);
    }

    @Override // ke.AbstractC7144r
    @Deprecated
    /* JADX INFO: renamed from: a */
    public final AbstractC7148t<E> mo29825a() {
        return this;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // ke.AbstractC7144r
    /* JADX INFO: renamed from: b */
    public int mo29792b(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return C7117d0.m29651a(this, obj);
    }

    @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: g */
    public AbstractC7159y0<E> iterator() {
        return listIterator();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C7117d0.m29652b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C7117d0.m29654d(this, obj);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public AbstractC7161z0<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC7161z0<E> listIterator(int i10) {
        C6866n.m28869o(i10, size());
        return isEmpty() ? (AbstractC7161z0<E>) f27954b : new b(this, i10);
    }
}
