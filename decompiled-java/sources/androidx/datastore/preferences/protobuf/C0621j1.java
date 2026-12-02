package androidx.datastore.preferences.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j1 */
/* JADX INFO: loaded from: classes.dex */
public class C0621j1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a */
    public List<C0621j1<K, V>.d> f2606a;

    /* JADX INFO: renamed from: b */
    public Map<K, V> f2607b;

    /* JADX INFO: renamed from: c */
    public boolean f2608c;

    /* JADX INFO: renamed from: d */
    public volatile C0621j1<K, V>.f f2609d;

    /* JADX INFO: renamed from: e */
    public Map<K, V> f2610e;

    /* JADX INFO: renamed from: f */
    public volatile C0621j1<K, V>.c f2611f;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j1$a */
    public class a<FieldDescriptorType> extends C0621j1<FieldDescriptorType, Object> {
        public a() {
            super(null);
        }

        @Override // androidx.datastore.preferences.protobuf.C0621j1
        /* JADX INFO: renamed from: p */
        public void mo3005p() {
            if (!m3004o()) {
                for (int i10 = 0; i10 < m3000k(); i10++) {
                    Map.Entry<FieldDescriptorType, Object> entryM2999j = m2999j(i10);
                    if (((C0649t.b) entryM2999j.getKey()).mo3330f()) {
                        entryM2999j.setValue(Collections.unmodifiableList((List) entryM2999j.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m3002m()) {
                    if (((C0649t.b) entry.getKey()).mo3330f()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo3005p();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m3006s((Comparable) obj, obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j1$c */
    public class c extends C0621j1<K, V>.f {
        public c() {
            super(C0621j1.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.C0621j1.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(C0621j1.this, null);
        }

        public /* synthetic */ c(C0621j1 c0621j1, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j1$d */
    public class d implements Map.Entry<K, V>, Comparable<C0621j1<K, V>.d> {

        /* JADX INFO: renamed from: a */
        public final K f2616a;

        /* JADX INFO: renamed from: b */
        public V f2617b;

        public d(C0621j1 c0621j1, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0621j1<K, V>.d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        /* JADX INFO: renamed from: b */
        public final boolean m3011b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f2616a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return m3011b(this.f2616a, entry.getKey()) && m3011b(this.f2617b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f2617b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f2616a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v8 = this.f2617b;
            return iHashCode ^ (v8 != null ? v8.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v8) {
            C0621j1.this.m2996g();
            V v10 = this.f2617b;
            this.f2617b = v8;
            return v10;
        }

        public String toString() {
            return this.f2616a + "=" + this.f2617b;
        }

        public d(K k10, V v8) {
            this.f2616a = k10;
            this.f2617b = v8;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j1$f */
    public class f extends AbstractSet<Map.Entry<K, V>> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            C0621j1.this.m3006s(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C0621j1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C0621j1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e(C0621j1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C0621j1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C0621j1.this.size();
        }

        public /* synthetic */ f(C0621j1 c0621j1, a aVar) {
            this();
        }
    }

    public /* synthetic */ C0621j1(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: r */
    public static <FieldDescriptorType extends C0649t.b<FieldDescriptorType>> C0621j1<FieldDescriptorType, Object> m2994r() {
        return new a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m2996g();
        if (!this.f2606a.isEmpty()) {
            this.f2606a.clear();
        }
        if (this.f2607b.isEmpty()) {
            return;
        }
        this.f2607b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m2995f(comparable) >= 0 || this.f2607b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f2609d == null) {
            this.f2609d = new f(this, null);
        }
        return this.f2609d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0621j1)) {
            return super.equals(obj);
        }
        C0621j1 c0621j1 = (C0621j1) obj;
        int size = size();
        if (size != c0621j1.size()) {
            return false;
        }
        int iM3000k = m3000k();
        if (iM3000k != c0621j1.m3000k()) {
            return entrySet().equals(c0621j1.entrySet());
        }
        for (int i10 = 0; i10 < iM3000k; i10++) {
            if (!m2999j(i10).equals(c0621j1.m2999j(i10))) {
                return false;
            }
        }
        if (iM3000k != size) {
            return this.f2607b.equals(c0621j1.f2607b);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final int m2995f(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f2606a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f2606a.get(i12).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = k10.compareTo(this.f2606a.get(i13).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f2606a.get(i12).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: renamed from: g */
    public final void m2996g() {
        if (this.f2608c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM2995f = m2995f(comparable);
        return iM2995f >= 0 ? this.f2606a.get(iM2995f).getValue() : this.f2607b.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public Set<Map.Entry<K, V>> m2997h() {
        if (this.f2611f == null) {
            this.f2611f = new c(this, null);
        }
        return this.f2611f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM3000k = m3000k();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iM3000k; i10++) {
            iHashCode += this.f2606a.get(i10).hashCode();
        }
        return m3001l() > 0 ? iHashCode + this.f2607b.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m2998i() {
        m2996g();
        if (!this.f2606a.isEmpty() || (this.f2606a instanceof ArrayList)) {
            return;
        }
        this.f2606a = new ArrayList(16);
    }

    /* JADX INFO: renamed from: j */
    public Map.Entry<K, V> m2999j(int i10) {
        return this.f2606a.get(i10);
    }

    /* JADX INFO: renamed from: k */
    public int m3000k() {
        return this.f2606a.size();
    }

    /* JADX INFO: renamed from: l */
    public int m3001l() {
        return this.f2607b.size();
    }

    /* JADX INFO: renamed from: m */
    public Iterable<Map.Entry<K, V>> m3002m() {
        return this.f2607b.isEmpty() ? Collections.EMPTY_SET : this.f2607b.entrySet();
    }

    /* JADX INFO: renamed from: n */
    public final SortedMap<K, V> m3003n() {
        m2996g();
        if (this.f2607b.isEmpty() && !(this.f2607b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f2607b = treeMap;
            this.f2610e = treeMap.descendingMap();
        }
        return (SortedMap) this.f2607b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m3004o() {
        return this.f2608c;
    }

    /* JADX INFO: renamed from: p */
    public void mo3005p() {
        if (this.f2608c) {
            return;
        }
        this.f2607b = this.f2607b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f2607b);
        this.f2610e = this.f2610e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f2610e);
        this.f2608c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m2996g();
        Comparable comparable = (Comparable) obj;
        int iM2995f = m2995f(comparable);
        if (iM2995f >= 0) {
            return m3007t(iM2995f);
        }
        if (this.f2607b.isEmpty()) {
            return null;
        }
        return this.f2607b.remove(comparable);
    }

    /* JADX INFO: renamed from: s */
    public V m3006s(K k10, V v8) {
        m2996g();
        int iM2995f = m2995f(k10);
        if (iM2995f >= 0) {
            return this.f2606a.get(iM2995f).setValue(v8);
        }
        m2998i();
        int i10 = -(iM2995f + 1);
        if (i10 >= 16) {
            return m3003n().put(k10, v8);
        }
        if (this.f2606a.size() == 16) {
            C0621j1<K, V>.d dVarRemove = this.f2606a.remove(15);
            m3003n().put(dVarRemove.getKey(), dVarRemove.getValue());
        }
        this.f2606a.add(i10, new d(k10, v8));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f2606a.size() + this.f2607b.size();
    }

    /* JADX INFO: renamed from: t */
    public final V m3007t(int i10) {
        m2996g();
        V value = this.f2606a.remove(i10).getValue();
        if (!this.f2607b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m3003n().entrySet().iterator();
            this.f2606a.add(new d(this, it.next()));
            it.remove();
        }
        return value;
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j1$b */
    public class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f2612a;

        /* JADX INFO: renamed from: b */
        public Iterator<Map.Entry<K, V>> f2613b;

        public b() {
            this.f2612a = C0621j1.this.f2606a.size();
        }

        /* JADX INFO: renamed from: b */
        public final Iterator<Map.Entry<K, V>> m3008b() {
            if (this.f2613b == null) {
                this.f2613b = C0621j1.this.f2610e.entrySet().iterator();
            }
            return this.f2613b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (m3008b().hasNext()) {
                return m3008b().next();
            }
            List list = C0621j1.this.f2606a;
            int i10 = this.f2612a - 1;
            this.f2612a = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f2612a;
            return (i10 > 0 && i10 <= C0621j1.this.f2606a.size()) || m3008b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ b(C0621j1 c0621j1, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j1$e */
    public class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f2619a;

        /* JADX INFO: renamed from: b */
        public boolean f2620b;

        /* JADX INFO: renamed from: c */
        public Iterator<Map.Entry<K, V>> f2621c;

        public e() {
            this.f2619a = -1;
        }

        /* JADX INFO: renamed from: b */
        public final Iterator<Map.Entry<K, V>> m3013b() {
            if (this.f2621c == null) {
                this.f2621c = C0621j1.this.f2607b.entrySet().iterator();
            }
            return this.f2621c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f2620b = true;
            int i10 = this.f2619a + 1;
            this.f2619a = i10;
            return i10 < C0621j1.this.f2606a.size() ? (Map.Entry) C0621j1.this.f2606a.get(this.f2619a) : m3013b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2619a + 1 < C0621j1.this.f2606a.size() || (!C0621j1.this.f2607b.isEmpty() && m3013b().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f2620b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f2620b = false;
            C0621j1.this.m2996g();
            if (this.f2619a >= C0621j1.this.f2606a.size()) {
                m3013b().remove();
                return;
            }
            C0621j1 c0621j1 = C0621j1.this;
            int i10 = this.f2619a;
            this.f2619a = i10 - 1;
            c0621j1.m3007t(i10);
        }

        public /* synthetic */ e(C0621j1 c0621j1, a aVar) {
            this();
        }
    }

    public C0621j1() {
        this.f2606a = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f2607b = map;
        this.f2610e = map;
    }
}
