package ke;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: ke.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7150u<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: d */
    public static final Map.Entry<?, ?>[] f27965d = new Map.Entry[0];

    /* JADX INFO: renamed from: a */
    public transient AbstractC7154w<Map.Entry<K, V>> f27966a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC7154w<K> f27967b;

    /* JADX INFO: renamed from: c */
    public transient AbstractC7144r<V> f27968c;

    /* JADX INFO: renamed from: ke.u$a */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a */
        public Comparator<? super V> f27969a;

        /* JADX INFO: renamed from: b */
        public Object[] f27970b;

        /* JADX INFO: renamed from: c */
        public int f27971c;

        /* JADX INFO: renamed from: d */
        public boolean f27972d;

        /* JADX INFO: renamed from: e */
        public C14124a f27973e;

        /* JADX INFO: renamed from: ke.u$a$a, reason: collision with other inner class name */
        public static final class C14124a {

            /* JADX INFO: renamed from: a */
            public final Object f27974a;

            /* JADX INFO: renamed from: b */
            public final Object f27975b;

            /* JADX INFO: renamed from: c */
            public final Object f27976c;

            public C14124a(Object obj, Object obj2, Object obj3) {
                this.f27974a = obj;
                this.f27975b = obj2;
                this.f27976c = obj3;
            }

            /* JADX INFO: renamed from: a */
            public IllegalArgumentException m29890a() {
                String strValueOf = String.valueOf(this.f27974a);
                String strValueOf2 = String.valueOf(this.f27975b);
                String strValueOf3 = String.valueOf(this.f27974a);
                String strValueOf4 = String.valueOf(this.f27976c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39 + strValueOf2.length() + strValueOf3.length() + strValueOf4.length());
                sb2.append("Multiple entries with same key: ");
                sb2.append(strValueOf);
                sb2.append("=");
                sb2.append(strValueOf2);
                sb2.append(" and ");
                sb2.append(strValueOf3);
                sb2.append("=");
                sb2.append(strValueOf4);
                return new IllegalArgumentException(sb2.toString());
            }
        }

        public a() {
            this(4);
        }

        /* JADX INFO: renamed from: j */
        public static <V> void m29886j(Object[] objArr, int i10, Comparator<? super V> comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, AbstractC7135m0.m29777a(comparator).m29781e(C7121f0.m29663e()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        /* JADX INFO: renamed from: a */
        public AbstractC7150u<K, V> mo29802a() {
            return mo29803c();
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC7150u<K, V> m29887b(boolean z10) {
            Object[] objArrM29889e;
            C14124a c14124a;
            C14124a c14124a2;
            if (z10 && (c14124a2 = this.f27973e) != null) {
                throw c14124a2.m29890a();
            }
            int length = this.f27971c;
            if (this.f27969a == null) {
                objArrM29889e = this.f27970b;
            } else {
                if (this.f27972d) {
                    this.f27970b = Arrays.copyOf(this.f27970b, length * 2);
                }
                objArrM29889e = this.f27970b;
                if (!z10) {
                    objArrM29889e = m29889e(objArrM29889e, this.f27971c);
                    if (objArrM29889e.length < this.f27970b.length) {
                        length = objArrM29889e.length >>> 1;
                    }
                }
                m29886j(objArrM29889e, length, this.f27969a);
            }
            this.f27972d = true;
            C7143q0 c7143q0M29815r = C7143q0.m29815r(length, objArrM29889e, this);
            if (!z10 || (c14124a = this.f27973e) == null) {
                return c7143q0M29815r;
            }
            throw c14124a.m29890a();
        }

        /* JADX INFO: renamed from: c */
        public AbstractC7150u<K, V> mo29803c() {
            return m29887b(true);
        }

        /* JADX INFO: renamed from: d */
        public final void m29888d(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f27970b;
            if (i11 > objArr.length) {
                this.f27970b = Arrays.copyOf(objArr, AbstractC7144r.b.m29830c(objArr.length, i11));
                this.f27972d = false;
            }
        }

        /* JADX INFO: renamed from: e */
        public final Object[] m29889e(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        /* JADX INFO: renamed from: f */
        public a<K, V> mo29804f(K k10, V v8) {
            m29888d(this.f27971c + 1);
            C7122g.m29667a(k10, v8);
            Object[] objArr = this.f27970b;
            int i10 = this.f27971c;
            objArr[i10 * 2] = k10;
            objArr[(i10 * 2) + 1] = v8;
            this.f27971c = i10 + 1;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a<K, V> mo29805g(Map.Entry<? extends K, ? extends V> entry) {
            return mo29804f(entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: h */
        public a<K, V> mo29806h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                m29888d(this.f27971c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                mo29805g(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a<K, V> mo29807i(Map<? extends K, ? extends V> map) {
            return mo29806h(map.entrySet());
        }

        public a(int i10) {
            this.f27970b = new Object[i10 * 2];
            this.f27971c = 0;
            this.f27972d = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> a<K, V> m29875a() {
        return new a<>();
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> a<K, V> m29876b(int i10) {
        C7122g.m29668b(i10, "expectedSize");
        return new a<>(i10);
    }

    /* JADX INFO: renamed from: c */
    public static <K, V> AbstractC7150u<K, V> m29877c(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.mo29806h(iterable);
        return aVar.mo29802a();
    }

    /* JADX INFO: renamed from: i */
    public static <K, V> AbstractC7150u<K, V> m29878i() {
        return (AbstractC7150u<K, V>) C7143q0.f27925h;
    }

    /* JADX INFO: renamed from: j */
    public static <K, V> AbstractC7150u<K, V> m29879j(K k10, V v8) {
        C7122g.m29667a(k10, v8);
        return C7143q0.m29814p(1, new Object[]{k10, v8});
    }

    /* JADX INFO: renamed from: k */
    public static <K, V> AbstractC7150u<K, V> m29880k(K k10, V v8, K k11, V v10, K k12, V v11) {
        C7122g.m29667a(k10, v8);
        C7122g.m29667a(k11, v10);
        C7122g.m29667a(k12, v11);
        return C7143q0.m29814p(3, new Object[]{k10, v8, k11, v10, k12, v11});
    }

    /* JADX INFO: renamed from: l */
    public static <K, V> AbstractC7150u<K, V> m29881l(K k10, V v8, K k11, V v10, K k12, V v11, K k13, V v12) {
        C7122g.m29667a(k10, v8);
        C7122g.m29667a(k11, v10);
        C7122g.m29667a(k12, v11);
        C7122g.m29667a(k13, v12);
        return C7143q0.m29814p(4, new Object[]{k10, v8, k11, v10, k12, v11, k13, v12});
    }

    /* JADX INFO: renamed from: m */
    public static <K, V> AbstractC7150u<K, V> m29882m(K k10, V v8, K k11, V v10, K k12, V v11, K k13, V v12, K k14, V v13) {
        C7122g.m29667a(k10, v8);
        C7122g.m29667a(k11, v10);
        C7122g.m29667a(k12, v11);
        C7122g.m29667a(k13, v12);
        C7122g.m29667a(k14, v13);
        return C7143q0.m29814p(5, new Object[]{k10, v8, k11, v10, k12, v11, k13, v12, k14, v13});
    }

    @SafeVarargs
    /* JADX INFO: renamed from: n */
    public static <K, V> AbstractC7150u<K, V> m29883n(Map.Entry<? extends K, ? extends V>... entryArr) {
        return m29877c(Arrays.asList(entryArr));
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC7154w<Map.Entry<K, V>> mo29786d();

    /* JADX INFO: renamed from: e */
    public abstract AbstractC7154w<K> mo29787e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return C7121f0.m29659a(this, obj);
    }

    /* JADX INFO: renamed from: f */
    public abstract AbstractC7144r<V> mo29798f();

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC7154w<Map.Entry<K, V>> entrySet() {
        AbstractC7154w<Map.Entry<K, V>> abstractC7154w = this.f27966a;
        if (abstractC7154w != null) {
            return abstractC7154w;
        }
        AbstractC7154w<Map.Entry<K, V>> abstractC7154wMo29786d = mo29786d();
        this.f27966a = abstractC7154wMo29786d;
        return abstractC7154wMo29786d;
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v8) {
        V v10 = get(obj);
        return v10 != null ? v10 : v8;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC7154w<K> keySet() {
        AbstractC7154w<K> abstractC7154w = this.f27967b;
        if (abstractC7154w != null) {
            return abstractC7154w;
        }
        AbstractC7154w<K> abstractC7154wMo29787e = mo29787e();
        this.f27967b = abstractC7154wMo29787e;
        return abstractC7154wMo29787e;
    }

    @Override // java.util.Map
    public int hashCode() {
        return C7149t0.m29871b(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC7144r<V> values() {
        AbstractC7144r<V> abstractC7144r = this.f27968c;
        if (abstractC7144r != null) {
            return abstractC7144r;
        }
        AbstractC7144r<V> abstractC7144rMo29798f = mo29798f();
        this.f27968c = abstractC7144rMo29798f;
        return abstractC7144rMo29798f;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return C7121f0.m29662d(this);
    }
}
