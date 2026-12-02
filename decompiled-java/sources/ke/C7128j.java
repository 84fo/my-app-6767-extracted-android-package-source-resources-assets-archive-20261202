package ke;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import je.C6862j;
import je.C6866n;
import p334oe.C9637a;

/* JADX INFO: renamed from: ke.j */
/* JADX INFO: loaded from: classes2.dex */
public class C7128j<E> extends AbstractSet<E> implements Serializable {

    /* JADX INFO: renamed from: a */
    public transient Object f27904a;

    /* JADX INFO: renamed from: b */
    public transient int[] f27905b;

    /* JADX INFO: renamed from: c */
    public transient Object[] f27906c;

    /* JADX INFO: renamed from: d */
    public transient int f27907d;

    /* JADX INFO: renamed from: e */
    public transient int f27908e;

    /* JADX INFO: renamed from: ke.j$a */
    public class a implements Iterator<E> {

        /* JADX INFO: renamed from: a */
        public int f27909a;

        /* JADX INFO: renamed from: b */
        public int f27910b;

        /* JADX INFO: renamed from: c */
        public int f27911c = -1;

        public a() {
            this.f27909a = C7128j.this.f27907d;
            this.f27910b = C7128j.this.m29747l();
        }

        /* JADX INFO: renamed from: b */
        public final void m29755b() {
            if (C7128j.this.f27907d != this.f27909a) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: d */
        public void m29756d() {
            this.f27909a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27910b >= 0;
        }

        @Override // java.util.Iterator
        public E next() {
            m29755b();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f27910b;
            this.f27911c = i10;
            E e10 = (E) C7128j.this.m29745i(i10);
            this.f27910b = C7128j.this.m29748m(this.f27910b);
            return e10;
        }

        @Override // java.util.Iterator
        public void remove() {
            m29755b();
            C7122g.m29669c(this.f27911c >= 0);
            m29756d();
            C7128j c7128j = C7128j.this;
            c7128j.remove(c7128j.m29745i(this.f27911c));
            this.f27910b = C7128j.this.m29740c(this.f27910b, this.f27911c);
            this.f27911c = -1;
        }
    }

    public C7128j() {
        m29751t(3);
    }

    /* JADX INFO: renamed from: f */
    public static <E> C7128j<E> m29730f() {
        return new C7128j<>();
    }

    /* JADX INFO: renamed from: A */
    public final Object[] m29731A() {
        Object[] objArr = this.f27906c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: B */
    public final int[] m29732B() {
        int[] iArr = this.f27905b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: C */
    public final Object m29733C() {
        Object obj = this.f27904a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: renamed from: D */
    public void m29734D(int i10) {
        this.f27905b = Arrays.copyOf(m29732B(), i10);
        this.f27906c = Arrays.copyOf(m29731A(), i10);
    }

    /* JADX INFO: renamed from: E */
    public final void m29735E(int i10) {
        int iMin;
        int length = m29732B().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        m29734D(iMin);
    }

    /* JADX INFO: renamed from: F */
    public final int m29736F(int i10, int i11, int i12, int i13) {
        Object objM29758a = C7130k.m29758a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            C7130k.m29766i(objM29758a, i12 & i14, i13 + 1);
        }
        Object objM29733C = m29733C();
        int[] iArrM29732B = m29732B();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iM29765h = C7130k.m29765h(objM29733C, i15);
            while (iM29765h != 0) {
                int i16 = iM29765h - 1;
                int i17 = iArrM29732B[i16];
                int iM29759b = C7130k.m29759b(i17, i10) | i15;
                int i18 = iM29759b & i14;
                int iM29765h2 = C7130k.m29765h(objM29758a, i18);
                C7130k.m29766i(objM29758a, i18, iM29765h);
                iArrM29732B[i16] = C7130k.m29761d(iM29759b, iM29765h2, i14);
                iM29765h = C7130k.m29760c(i17, i10);
            }
        }
        this.f27904a = objM29758a;
        m29739I(i14);
        return i14;
    }

    /* JADX INFO: renamed from: G */
    public final void m29737G(int i10, E e10) {
        m29731A()[i10] = e10;
    }

    /* JADX INFO: renamed from: H */
    public final void m29738H(int i10, int i11) {
        m29732B()[i10] = i11;
    }

    /* JADX INFO: renamed from: I */
    public final void m29739I(int i10) {
        this.f27907d = C7130k.m29761d(this.f27907d, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e10) {
        if (m29754x()) {
            m29741d();
        }
        Set<E> setM29744h = m29744h();
        if (setM29744h != null) {
            return setM29744h.add(e10);
        }
        int[] iArrM29732B = m29732B();
        Object[] objArrM29731A = m29731A();
        int i10 = this.f27908e;
        int i11 = i10 + 1;
        int iM29791c = C7140p.m29791c(e10);
        int iM29749n = m29749n();
        int i12 = iM29791c & iM29749n;
        int iM29765h = C7130k.m29765h(m29733C(), i12);
        if (iM29765h != 0) {
            int iM29759b = C7130k.m29759b(iM29791c, iM29749n);
            int i13 = 0;
            while (true) {
                int i14 = iM29765h - 1;
                int i15 = iArrM29732B[i14];
                if (C7130k.m29759b(i15, iM29749n) == iM29759b && C6862j.m28848a(e10, objArrM29731A[i14])) {
                    return false;
                }
                int iM29760c = C7130k.m29760c(i15, iM29749n);
                i13++;
                if (iM29760c != 0) {
                    iM29765h = iM29760c;
                } else {
                    if (i13 >= 9) {
                        return m29742e().add(e10);
                    }
                    if (i11 > iM29749n) {
                        iM29749n = m29736F(iM29749n, C7130k.m29762e(iM29749n), iM29791c, i10);
                    } else {
                        iArrM29732B[i14] = C7130k.m29761d(i15, i11, iM29749n);
                    }
                }
            }
        } else if (i11 > iM29749n) {
            iM29749n = m29736F(iM29749n, C7130k.m29762e(iM29749n), iM29791c, i10);
        } else {
            C7130k.m29766i(m29733C(), i12, i11);
        }
        m29735E(i11);
        m29752v(i10, e10, iM29791c, iM29749n);
        this.f27908e = i11;
        m29750q();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public int m29740c(int i10, int i11) {
        return i10 - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (m29754x()) {
            return;
        }
        m29750q();
        Set<E> setM29744h = m29744h();
        if (setM29744h != null) {
            this.f27907d = C9637a.m38608a(size(), 3, 1073741823);
            setM29744h.clear();
            this.f27904a = null;
            this.f27908e = 0;
            return;
        }
        Arrays.fill(m29731A(), 0, this.f27908e, (Object) null);
        C7130k.m29764g(m29733C());
        Arrays.fill(m29732B(), 0, this.f27908e, 0);
        this.f27908e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (m29754x()) {
            return false;
        }
        Set<E> setM29744h = m29744h();
        if (setM29744h != null) {
            return setM29744h.contains(obj);
        }
        int iM29791c = C7140p.m29791c(obj);
        int iM29749n = m29749n();
        int iM29765h = C7130k.m29765h(m29733C(), iM29791c & iM29749n);
        if (iM29765h == 0) {
            return false;
        }
        int iM29759b = C7130k.m29759b(iM29791c, iM29749n);
        do {
            int i10 = iM29765h - 1;
            int iM29746j = m29746j(i10);
            if (C7130k.m29759b(iM29746j, iM29749n) == iM29759b && C6862j.m28848a(obj, m29745i(i10))) {
                return true;
            }
            iM29765h = C7130k.m29760c(iM29746j, iM29749n);
        } while (iM29765h != 0);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public int m29741d() {
        C6866n.m28873s(m29754x(), "Arrays already allocated");
        int i10 = this.f27907d;
        int iM29767j = C7130k.m29767j(i10);
        this.f27904a = C7130k.m29758a(iM29767j);
        m29739I(iM29767j - 1);
        this.f27905b = new int[i10];
        this.f27906c = new Object[i10];
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public Set<E> m29742e() {
        Set<E> setM29743g = m29743g(m29749n() + 1);
        int iM29747l = m29747l();
        while (iM29747l >= 0) {
            setM29743g.add(m29745i(iM29747l));
            iM29747l = m29748m(iM29747l);
        }
        this.f27904a = setM29743g;
        this.f27905b = null;
        this.f27906c = null;
        m29750q();
        return setM29743g;
    }

    /* JADX INFO: renamed from: g */
    public final Set<E> m29743g(int i10) {
        return new LinkedHashSet(i10, 1.0f);
    }

    /* JADX INFO: renamed from: h */
    public Set<E> m29744h() {
        Object obj = this.f27904a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final E m29745i(int i10) {
        return (E) m29731A()[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setM29744h = m29744h();
        return setM29744h != null ? setM29744h.iterator() : new a();
    }

    /* JADX INFO: renamed from: j */
    public final int m29746j(int i10) {
        return m29732B()[i10];
    }

    /* JADX INFO: renamed from: l */
    public int m29747l() {
        return isEmpty() ? -1 : 0;
    }

    /* JADX INFO: renamed from: m */
    public int m29748m(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f27908e) {
            return i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public final int m29749n() {
        return (1 << (this.f27907d & 31)) - 1;
    }

    /* JADX INFO: renamed from: q */
    public void m29750q() {
        this.f27907d += 32;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (m29754x()) {
            return false;
        }
        Set<E> setM29744h = m29744h();
        if (setM29744h != null) {
            return setM29744h.remove(obj);
        }
        int iM29749n = m29749n();
        int iM29763f = C7130k.m29763f(obj, null, iM29749n, m29733C(), m29732B(), m29731A(), null);
        if (iM29763f == -1) {
            return false;
        }
        m29753w(iM29763f, iM29749n);
        this.f27908e--;
        m29750q();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setM29744h = m29744h();
        return setM29744h != null ? setM29744h.size() : this.f27908e;
    }

    /* JADX INFO: renamed from: t */
    public void m29751t(int i10) {
        C6866n.m28859e(i10 >= 0, "Expected size must be >= 0");
        this.f27907d = C9637a.m38608a(i10, 1, 1073741823);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (m29754x()) {
            return new Object[0];
        }
        Set<E> setM29744h = m29744h();
        return setM29744h != null ? setM29744h.toArray() : Arrays.copyOf(m29731A(), this.f27908e);
    }

    /* JADX INFO: renamed from: v */
    public void m29752v(int i10, E e10, int i11, int i12) {
        m29738H(i10, C7130k.m29761d(i11, 0, i12));
        m29737G(i10, e10);
    }

    /* JADX INFO: renamed from: w */
    public void m29753w(int i10, int i11) {
        Object objM29733C = m29733C();
        int[] iArrM29732B = m29732B();
        Object[] objArrM29731A = m29731A();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrM29731A[i10] = null;
            iArrM29732B[i10] = 0;
            return;
        }
        Object obj = objArrM29731A[i12];
        objArrM29731A[i10] = obj;
        objArrM29731A[i12] = null;
        iArrM29732B[i10] = iArrM29732B[i12];
        iArrM29732B[i12] = 0;
        int iM29791c = C7140p.m29791c(obj) & i11;
        int iM29765h = C7130k.m29765h(objM29733C, iM29791c);
        if (iM29765h == size) {
            C7130k.m29766i(objM29733C, iM29791c, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iM29765h - 1;
            int i14 = iArrM29732B[i13];
            int iM29760c = C7130k.m29760c(i14, i11);
            if (iM29760c == size) {
                iArrM29732B[i13] = C7130k.m29761d(i14, i10 + 1, i11);
                return;
            }
            iM29765h = iM29760c;
        }
    }

    /* JADX INFO: renamed from: x */
    public boolean m29754x() {
        return this.f27904a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (m29754x()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setM29744h = m29744h();
        if (setM29744h != null) {
            return (T[]) setM29744h.toArray(tArr);
        }
        return (T[]) C7133l0.m29774e(m29731A(), 0, this.f27908e, tArr);
    }
}
