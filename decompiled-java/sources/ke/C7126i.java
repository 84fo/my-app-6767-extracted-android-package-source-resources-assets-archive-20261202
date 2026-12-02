package ke;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import je.C6862j;
import je.C6866n;
import p334oe.C9637a;

/* JADX INFO: renamed from: ke.i */
/* JADX INFO: loaded from: classes2.dex */
public class C7126i<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: j */
    public static final Object f27881j = new Object();

    /* JADX INFO: renamed from: a */
    public transient Object f27882a;

    /* JADX INFO: renamed from: b */
    public transient int[] f27883b;

    /* JADX INFO: renamed from: c */
    public transient Object[] f27884c;

    /* JADX INFO: renamed from: d */
    public transient Object[] f27885d;

    /* JADX INFO: renamed from: e */
    public transient int f27886e;

    /* JADX INFO: renamed from: f */
    public transient int f27887f;

    /* JADX INFO: renamed from: g */
    public transient Set<K> f27888g;

    /* JADX INFO: renamed from: h */
    public transient Set<Map.Entry<K, V>> f27889h;

    /* JADX INFO: renamed from: i */
    public transient Collection<V> f27890i;

    /* JADX INFO: renamed from: ke.i$a */
    public class a extends C7126i<K, V>.e<K> {
        public a() {
            super(C7126i.this, null);
        }

        @Override // ke.C7126i.e
        /* JADX INFO: renamed from: d */
        public K mo29722d(int i10) {
            return (K) C7126i.this.m29694I(i10);
        }
    }

    /* JADX INFO: renamed from: ke.i$b */
    public class b extends C7126i<K, V>.e<Map.Entry<K, V>> {
        public b() {
            super(C7126i.this, null);
        }

        @Override // ke.C7126i.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> mo29722d(int i10) {
            return new g(i10);
        }
    }

    /* JADX INFO: renamed from: ke.i$c */
    public class c extends C7126i<K, V>.e<V> {
        public c() {
            super(C7126i.this, null);
        }

        @Override // ke.C7126i.e
        /* JADX INFO: renamed from: d */
        public V mo29722d(int i10) {
            return (V) C7126i.this.m29710Y(i10);
        }
    }

    /* JADX INFO: renamed from: ke.i$d */
    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C7126i.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapM29720y = C7126i.this.m29720y();
            if (mapM29720y != null) {
                return mapM29720y.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iM29691F = C7126i.this.m29691F(entry.getKey());
                if (iM29691F != -1 && C6862j.m28848a(C7126i.this.m29710Y(iM29691F), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C7126i.this.m29686A();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM29689D;
            int iM29763f;
            Map<K, V> mapM29720y = C7126i.this.m29720y();
            if (mapM29720y != null) {
                return mapM29720y.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C7126i.this.m29697L() || (iM29763f = C7130k.m29763f(entry.getKey(), entry.getValue(), (iM29689D = C7126i.this.m29689D()), C7126i.this.m29701P(), C7126i.this.m29699N(), C7126i.this.m29700O(), C7126i.this.m29702Q())) == -1) {
                return false;
            }
            C7126i.this.m29696K(iM29763f, iM29689D);
            C7126i.m29676e(C7126i.this);
            C7126i.this.m29690E();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C7126i.this.size();
        }
    }

    /* JADX INFO: renamed from: ke.i$f */
    public class f extends AbstractSet<K> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C7126i.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C7126i.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C7126i.this.m29695J();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapM29720y = C7126i.this.m29720y();
            if (mapM29720y != null) {
                return mapM29720y.keySet().remove(obj);
            }
            return C7126i.this.m29698M(obj) != C7126i.f27881j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C7126i.this.size();
        }
    }

    /* JADX INFO: renamed from: ke.i$g */
    public final class g extends AbstractC7114c<K, V> {

        /* JADX INFO: renamed from: a */
        public final K f27900a;

        /* JADX INFO: renamed from: b */
        public int f27901b;

        public g(int i10) {
            this.f27900a = (K) C7126i.this.m29694I(i10);
            this.f27901b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m29726a() {
            int i10 = this.f27901b;
            if (i10 == -1 || i10 >= C7126i.this.size() || !C6862j.m28848a(this.f27900a, C7126i.this.m29694I(this.f27901b))) {
                this.f27901b = C7126i.this.m29691F(this.f27900a);
            }
        }

        @Override // ke.AbstractC7114c, java.util.Map.Entry
        public K getKey() {
            return this.f27900a;
        }

        @Override // ke.AbstractC7114c, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapM29720y = C7126i.this.m29720y();
            if (mapM29720y != null) {
                return (V) C7131k0.m29768a(mapM29720y.get(this.f27900a));
            }
            m29726a();
            int i10 = this.f27901b;
            return i10 == -1 ? (V) C7131k0.m29769b() : (V) C7126i.this.m29710Y(i10);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v8) {
            Map<K, V> mapM29720y = C7126i.this.m29720y();
            if (mapM29720y != null) {
                return (V) C7131k0.m29768a(mapM29720y.put(this.f27900a, v8));
            }
            m29726a();
            int i10 = this.f27901b;
            if (i10 == -1) {
                C7126i.this.put(this.f27900a, v8);
                return (V) C7131k0.m29769b();
            }
            V v10 = (V) C7126i.this.m29710Y(i10);
            C7126i.this.m29709X(this.f27901b, v8);
            return v10;
        }
    }

    /* JADX INFO: renamed from: ke.i$h */
    public class h extends AbstractCollection<V> {
        public h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C7126i.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C7126i.this.m29711Z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C7126i.this.size();
        }
    }

    public C7126i() {
        m29692G(3);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m29676e(C7126i c7126i) {
        int i10 = c7126i.f27887f;
        c7126i.f27887f = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: s */
    public static <K, V> C7126i<K, V> m29685s() {
        return new C7126i<>();
    }

    /* JADX INFO: renamed from: A */
    public Iterator<Map.Entry<K, V>> m29686A() {
        Map<K, V> mapM29720y = m29720y();
        return mapM29720y != null ? mapM29720y.entrySet().iterator() : new b();
    }

    /* JADX INFO: renamed from: B */
    public int m29687B() {
        return isEmpty() ? -1 : 0;
    }

    /* JADX INFO: renamed from: C */
    public int m29688C(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f27887f) {
            return i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: D */
    public final int m29689D() {
        return (1 << (this.f27886e & 31)) - 1;
    }

    /* JADX INFO: renamed from: E */
    public void m29690E() {
        this.f27886e += 32;
    }

    /* JADX INFO: renamed from: F */
    public final int m29691F(Object obj) {
        if (m29697L()) {
            return -1;
        }
        int iM29791c = C7140p.m29791c(obj);
        int iM29689D = m29689D();
        int iM29765h = C7130k.m29765h(m29701P(), iM29791c & iM29689D);
        if (iM29765h == 0) {
            return -1;
        }
        int iM29759b = C7130k.m29759b(iM29791c, iM29689D);
        do {
            int i10 = iM29765h - 1;
            int iM29721z = m29721z(i10);
            if (C7130k.m29759b(iM29721z, iM29689D) == iM29759b && C6862j.m28848a(obj, m29694I(i10))) {
                return i10;
            }
            iM29765h = C7130k.m29760c(iM29721z, iM29689D);
        } while (iM29765h != 0);
        return -1;
    }

    /* JADX INFO: renamed from: G */
    public void m29692G(int i10) {
        C6866n.m28859e(i10 >= 0, "Expected size must be >= 0");
        this.f27886e = C9637a.m38608a(i10, 1, 1073741823);
    }

    /* JADX INFO: renamed from: H */
    public void m29693H(int i10, K k10, V v8, int i11, int i12) {
        m29706U(i10, C7130k.m29761d(i11, 0, i12));
        m29708W(i10, k10);
        m29709X(i10, v8);
    }

    /* JADX INFO: renamed from: I */
    public final K m29694I(int i10) {
        return (K) m29700O()[i10];
    }

    /* JADX INFO: renamed from: J */
    public Iterator<K> m29695J() {
        Map<K, V> mapM29720y = m29720y();
        return mapM29720y != null ? mapM29720y.keySet().iterator() : new a();
    }

    /* JADX INFO: renamed from: K */
    public void m29696K(int i10, int i11) {
        Object objM29701P = m29701P();
        int[] iArrM29699N = m29699N();
        Object[] objArrM29700O = m29700O();
        Object[] objArrM29702Q = m29702Q();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrM29700O[i10] = null;
            objArrM29702Q[i10] = null;
            iArrM29699N[i10] = 0;
            return;
        }
        Object obj = objArrM29700O[i12];
        objArrM29700O[i10] = obj;
        objArrM29702Q[i10] = objArrM29702Q[i12];
        objArrM29700O[i12] = null;
        objArrM29702Q[i12] = null;
        iArrM29699N[i10] = iArrM29699N[i12];
        iArrM29699N[i12] = 0;
        int iM29791c = C7140p.m29791c(obj) & i11;
        int iM29765h = C7130k.m29765h(objM29701P, iM29791c);
        if (iM29765h == size) {
            C7130k.m29766i(objM29701P, iM29791c, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iM29765h - 1;
            int i14 = iArrM29699N[i13];
            int iM29760c = C7130k.m29760c(i14, i11);
            if (iM29760c == size) {
                iArrM29699N[i13] = C7130k.m29761d(i14, i10 + 1, i11);
                return;
            }
            iM29765h = iM29760c;
        }
    }

    /* JADX INFO: renamed from: L */
    public boolean m29697L() {
        return this.f27882a == null;
    }

    /* JADX INFO: renamed from: M */
    public final Object m29698M(Object obj) {
        int iM29689D;
        int iM29763f;
        if (!m29697L() && (iM29763f = C7130k.m29763f(obj, null, (iM29689D = m29689D()), m29701P(), m29699N(), m29700O(), null)) != -1) {
            V vM29710Y = m29710Y(iM29763f);
            m29696K(iM29763f, iM29689D);
            this.f27887f--;
            m29690E();
            return vM29710Y;
        }
        return f27881j;
    }

    /* JADX INFO: renamed from: N */
    public final int[] m29699N() {
        int[] iArr = this.f27883b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: O */
    public final Object[] m29700O() {
        Object[] objArr = this.f27884c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: P */
    public final Object m29701P() {
        Object obj = this.f27882a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: renamed from: Q */
    public final Object[] m29702Q() {
        Object[] objArr = this.f27885d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: R */
    public void m29703R(int i10) {
        this.f27883b = Arrays.copyOf(m29699N(), i10);
        this.f27884c = Arrays.copyOf(m29700O(), i10);
        this.f27885d = Arrays.copyOf(m29702Q(), i10);
    }

    /* JADX INFO: renamed from: S */
    public final void m29704S(int i10) {
        int iMin;
        int length = m29699N().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        m29703R(iMin);
    }

    /* JADX INFO: renamed from: T */
    public final int m29705T(int i10, int i11, int i12, int i13) {
        Object objM29758a = C7130k.m29758a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            C7130k.m29766i(objM29758a, i12 & i14, i13 + 1);
        }
        Object objM29701P = m29701P();
        int[] iArrM29699N = m29699N();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iM29765h = C7130k.m29765h(objM29701P, i15);
            while (iM29765h != 0) {
                int i16 = iM29765h - 1;
                int i17 = iArrM29699N[i16];
                int iM29759b = C7130k.m29759b(i17, i10) | i15;
                int i18 = iM29759b & i14;
                int iM29765h2 = C7130k.m29765h(objM29758a, i18);
                C7130k.m29766i(objM29758a, i18, iM29765h);
                iArrM29699N[i16] = C7130k.m29761d(iM29759b, iM29765h2, i14);
                iM29765h = C7130k.m29760c(i17, i10);
            }
        }
        this.f27882a = objM29758a;
        m29707V(i14);
        return i14;
    }

    /* JADX INFO: renamed from: U */
    public final void m29706U(int i10, int i11) {
        m29699N()[i10] = i11;
    }

    /* JADX INFO: renamed from: V */
    public final void m29707V(int i10) {
        this.f27886e = C7130k.m29761d(this.f27886e, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    /* JADX INFO: renamed from: W */
    public final void m29708W(int i10, K k10) {
        m29700O()[i10] = k10;
    }

    /* JADX INFO: renamed from: X */
    public final void m29709X(int i10, V v8) {
        m29702Q()[i10] = v8;
    }

    /* JADX INFO: renamed from: Y */
    public final V m29710Y(int i10) {
        return (V) m29702Q()[i10];
    }

    /* JADX INFO: renamed from: Z */
    public Iterator<V> m29711Z() {
        Map<K, V> mapM29720y = m29720y();
        return mapM29720y != null ? mapM29720y.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m29697L()) {
            return;
        }
        m29690E();
        Map<K, V> mapM29720y = m29720y();
        if (mapM29720y != null) {
            this.f27886e = C9637a.m38608a(size(), 3, 1073741823);
            mapM29720y.clear();
            this.f27882a = null;
            this.f27887f = 0;
            return;
        }
        Arrays.fill(m29700O(), 0, this.f27887f, (Object) null);
        Arrays.fill(m29702Q(), 0, this.f27887f, (Object) null);
        C7130k.m29764g(m29701P());
        Arrays.fill(m29699N(), 0, this.f27887f, 0);
        this.f27887f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapM29720y = m29720y();
        if (mapM29720y != null) {
            return mapM29720y.containsKey(obj);
        }
        return m29691F(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapM29720y = m29720y();
        if (mapM29720y != null) {
            return mapM29720y.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f27887f; i10++) {
            if (C6862j.m28848a(obj, m29710Y(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f27889h;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setM29716t = m29716t();
        this.f27889h = setM29716t;
        return setM29716t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapM29720y = m29720y();
        if (mapM29720y != null) {
            return mapM29720y.get(obj);
        }
        int iM29691F = m29691F(obj);
        if (iM29691F == -1) {
            return null;
        }
        m29712n(iM29691F);
        return m29710Y(iM29691F);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f27888g;
        if (set != null) {
            return set;
        }
        Set<K> setM29718w = m29718w();
        this.f27888g = setM29718w;
        return setM29718w;
    }

    /* JADX INFO: renamed from: n */
    public void m29712n(int i10) {
    }

    /* JADX INFO: renamed from: o */
    public int m29713o(int i10, int i11) {
        return i10 - 1;
    }

    /* JADX INFO: renamed from: p */
    public int m29714p() {
        C6866n.m28873s(m29697L(), "Arrays already allocated");
        int i10 = this.f27886e;
        int iM29767j = C7130k.m29767j(i10);
        this.f27882a = C7130k.m29758a(iM29767j);
        m29707V(iM29767j - 1);
        this.f27883b = new int[i10];
        this.f27884c = new Object[i10];
        this.f27885d = new Object[i10];
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v8) {
        if (m29697L()) {
            m29714p();
        }
        Map<K, V> mapM29720y = m29720y();
        if (mapM29720y != null) {
            return mapM29720y.put(k10, v8);
        }
        int[] iArrM29699N = m29699N();
        Object[] objArrM29700O = m29700O();
        Object[] objArrM29702Q = m29702Q();
        int i10 = this.f27887f;
        int i11 = i10 + 1;
        int iM29791c = C7140p.m29791c(k10);
        int iM29689D = m29689D();
        int i12 = iM29791c & iM29689D;
        int iM29765h = C7130k.m29765h(m29701P(), i12);
        if (iM29765h != 0) {
            int iM29759b = C7130k.m29759b(iM29791c, iM29689D);
            int i13 = 0;
            while (true) {
                int i14 = iM29765h - 1;
                int i15 = iArrM29699N[i14];
                if (C7130k.m29759b(i15, iM29689D) == iM29759b && C6862j.m28848a(k10, objArrM29700O[i14])) {
                    V v10 = (V) objArrM29702Q[i14];
                    objArrM29702Q[i14] = v8;
                    m29712n(i14);
                    return v10;
                }
                int iM29760c = C7130k.m29760c(i15, iM29689D);
                i13++;
                if (iM29760c == 0) {
                    if (i13 < 9) {
                        if (i11 <= iM29689D) {
                            iArrM29699N[i14] = C7130k.m29761d(i15, i11, iM29689D);
                            break;
                        }
                        iM29689D = m29705T(iM29689D, C7130k.m29762e(iM29689D), iM29791c, i10);
                        break;
                    }
                    return m29715r().put(k10, v8);
                }
                k10 = k10;
                v8 = v8;
                iM29765h = iM29760c;
            }
        } else if (i11 > iM29689D) {
            iM29689D = m29705T(iM29689D, C7130k.m29762e(iM29689D), iM29791c, i10);
        } else {
            C7130k.m29766i(m29701P(), i12, i11);
        }
        int i16 = iM29689D;
        m29704S(i11);
        m29693H(i10, k10, v8, iM29791c, i16);
        this.f27887f = i11;
        m29690E();
        return null;
    }

    /* JADX INFO: renamed from: r */
    public Map<K, V> m29715r() {
        Map<K, V> mapM29717u = m29717u(m29689D() + 1);
        int iM29687B = m29687B();
        while (iM29687B >= 0) {
            mapM29717u.put(m29694I(iM29687B), m29710Y(iM29687B));
            iM29687B = m29688C(iM29687B);
        }
        this.f27882a = mapM29717u;
        this.f27883b = null;
        this.f27884c = null;
        this.f27885d = null;
        m29690E();
        return mapM29717u;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapM29720y = m29720y();
        if (mapM29720y != null) {
            return mapM29720y.remove(obj);
        }
        V v8 = (V) m29698M(obj);
        if (v8 == f27881j) {
            return null;
        }
        return v8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapM29720y = m29720y();
        return mapM29720y != null ? mapM29720y.size() : this.f27887f;
    }

    /* JADX INFO: renamed from: t */
    public Set<Map.Entry<K, V>> m29716t() {
        return new d();
    }

    /* JADX INFO: renamed from: u */
    public Map<K, V> m29717u(int i10) {
        return new LinkedHashMap(i10, 1.0f);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f27890i;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionM29719x = m29719x();
        this.f27890i = collectionM29719x;
        return collectionM29719x;
    }

    /* JADX INFO: renamed from: w */
    public Set<K> m29718w() {
        return new f();
    }

    /* JADX INFO: renamed from: x */
    public Collection<V> m29719x() {
        return new h();
    }

    /* JADX INFO: renamed from: y */
    public Map<K, V> m29720y() {
        Object obj = this.f27882a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public final int m29721z(int i10) {
        return m29699N()[i10];
    }

    /* JADX INFO: renamed from: ke.i$e */
    public abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public int f27895a;

        /* JADX INFO: renamed from: b */
        public int f27896b;

        /* JADX INFO: renamed from: c */
        public int f27897c;

        public e() {
            this.f27895a = C7126i.this.f27886e;
            this.f27896b = C7126i.this.m29687B();
            this.f27897c = -1;
        }

        /* JADX INFO: renamed from: b */
        public final void m29724b() {
            if (C7126i.this.f27886e != this.f27895a) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: d */
        public abstract T mo29722d(int i10);

        /* JADX INFO: renamed from: e */
        public void m29725e() {
            this.f27895a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27896b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            m29724b();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f27896b;
            this.f27897c = i10;
            T tMo29722d = mo29722d(i10);
            this.f27896b = C7126i.this.m29688C(this.f27896b);
            return tMo29722d;
        }

        @Override // java.util.Iterator
        public void remove() {
            m29724b();
            C7122g.m29669c(this.f27897c >= 0);
            m29725e();
            C7126i c7126i = C7126i.this;
            c7126i.remove(c7126i.m29694I(this.f27897c));
            this.f27896b = C7126i.this.m29713o(this.f27896b, this.f27897c);
            this.f27897c = -1;
        }

        public /* synthetic */ e(C7126i c7126i, a aVar) {
            this();
        }
    }
}
