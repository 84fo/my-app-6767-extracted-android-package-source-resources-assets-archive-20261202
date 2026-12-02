package com.google.crypto.tink.shaded.protobuf;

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

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j1 */
/* JADX INFO: loaded from: classes2.dex */
public class C2793j1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a */
    public List<C2793j1<K, V>.d> f10972a;

    /* JADX INFO: renamed from: b */
    public Map<K, V> f10973b;

    /* JADX INFO: renamed from: c */
    public boolean f10974c;

    /* JADX INFO: renamed from: d */
    public volatile C2793j1<K, V>.f f10975d;

    /* JADX INFO: renamed from: e */
    public Map<K, V> f10976e;

    /* JADX INFO: renamed from: f */
    public volatile C2793j1<K, V>.c f10977f;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j1$a */
    public class a<FieldDescriptorType> extends C2793j1<FieldDescriptorType, Object> {
        public a() {
            super(null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2793j1
        /* JADX INFO: renamed from: p */
        public void mo14101p() {
            if (!m14100o()) {
                for (int i10 = 0; i10 < m14096k(); i10++) {
                    Map.Entry<FieldDescriptorType, Object> entryM14095j = m14095j(i10);
                    if (((C2824u.b) entryM14095j.getKey()).mo14565f()) {
                        entryM14095j.setValue(Collections.unmodifiableList((List) entryM14095j.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m14098m()) {
                    if (((C2824u.b) entry.getKey()).mo14565f()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo14101p();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m14102s((Comparable) obj, obj2);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j1$c */
    public class c extends C2793j1<K, V>.f {
        public c() {
            super(C2793j1.this, null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2793j1.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(C2793j1.this, null);
        }

        public /* synthetic */ c(C2793j1 c2793j1, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j1$d */
    public class d implements Map.Entry<K, V>, Comparable<C2793j1<K, V>.d> {

        /* JADX INFO: renamed from: a */
        public final K f10982a;

        /* JADX INFO: renamed from: b */
        public V f10983b;

        public d(C2793j1 c2793j1, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C2793j1<K, V>.d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        /* JADX INFO: renamed from: b */
        public final boolean m14107b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f10982a;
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
            return m14107b(this.f10982a, entry.getKey()) && m14107b(this.f10983b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f10983b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f10982a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v8 = this.f10983b;
            return iHashCode ^ (v8 != null ? v8.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v8) {
            C2793j1.this.m14092g();
            V v10 = this.f10983b;
            this.f10983b = v8;
            return v10;
        }

        public String toString() {
            return this.f10982a + "=" + this.f10983b;
        }

        public d(K k10, V v8) {
            this.f10982a = k10;
            this.f10983b = v8;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j1$f */
    public class f extends AbstractSet<Map.Entry<K, V>> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            C2793j1.this.m14102s(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2793j1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C2793j1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e(C2793j1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C2793j1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2793j1.this.size();
        }

        public /* synthetic */ f(C2793j1 c2793j1, a aVar) {
            this();
        }
    }

    public /* synthetic */ C2793j1(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: r */
    public static <FieldDescriptorType extends C2824u.b<FieldDescriptorType>> C2793j1<FieldDescriptorType, Object> m14090r() {
        return new a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m14092g();
        if (!this.f10972a.isEmpty()) {
            this.f10972a.clear();
        }
        if (this.f10973b.isEmpty()) {
            return;
        }
        this.f10973b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m14091f(comparable) >= 0 || this.f10973b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f10975d == null) {
            this.f10975d = new f(this, null);
        }
        return this.f10975d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2793j1)) {
            return super.equals(obj);
        }
        C2793j1 c2793j1 = (C2793j1) obj;
        int size = size();
        if (size != c2793j1.size()) {
            return false;
        }
        int iM14096k = m14096k();
        if (iM14096k != c2793j1.m14096k()) {
            return entrySet().equals(c2793j1.entrySet());
        }
        for (int i10 = 0; i10 < iM14096k; i10++) {
            if (!m14095j(i10).equals(c2793j1.m14095j(i10))) {
                return false;
            }
        }
        if (iM14096k != size) {
            return this.f10973b.equals(c2793j1.f10973b);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final int m14091f(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f10972a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f10972a.get(i12).getKey());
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
            int iCompareTo2 = k10.compareTo(this.f10972a.get(i13).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f10972a.get(i12).getKey());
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
    public final void m14092g() {
        if (this.f10974c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM14091f = m14091f(comparable);
        return iM14091f >= 0 ? this.f10972a.get(iM14091f).getValue() : this.f10973b.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public Set<Map.Entry<K, V>> m14093h() {
        if (this.f10977f == null) {
            this.f10977f = new c(this, null);
        }
        return this.f10977f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM14096k = m14096k();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iM14096k; i10++) {
            iHashCode += this.f10972a.get(i10).hashCode();
        }
        return m14097l() > 0 ? iHashCode + this.f10973b.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m14094i() {
        m14092g();
        if (!this.f10972a.isEmpty() || (this.f10972a instanceof ArrayList)) {
            return;
        }
        this.f10972a = new ArrayList(16);
    }

    /* JADX INFO: renamed from: j */
    public Map.Entry<K, V> m14095j(int i10) {
        return this.f10972a.get(i10);
    }

    /* JADX INFO: renamed from: k */
    public int m14096k() {
        return this.f10972a.size();
    }

    /* JADX INFO: renamed from: l */
    public int m14097l() {
        return this.f10973b.size();
    }

    /* JADX INFO: renamed from: m */
    public Iterable<Map.Entry<K, V>> m14098m() {
        return this.f10973b.isEmpty() ? Collections.EMPTY_SET : this.f10973b.entrySet();
    }

    /* JADX INFO: renamed from: n */
    public final SortedMap<K, V> m14099n() {
        m14092g();
        if (this.f10973b.isEmpty() && !(this.f10973b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f10973b = treeMap;
            this.f10976e = treeMap.descendingMap();
        }
        return (SortedMap) this.f10973b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m14100o() {
        return this.f10974c;
    }

    /* JADX INFO: renamed from: p */
    public void mo14101p() {
        if (this.f10974c) {
            return;
        }
        this.f10973b = this.f10973b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f10973b);
        this.f10976e = this.f10976e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f10976e);
        this.f10974c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m14092g();
        Comparable comparable = (Comparable) obj;
        int iM14091f = m14091f(comparable);
        if (iM14091f >= 0) {
            return m14103t(iM14091f);
        }
        if (this.f10973b.isEmpty()) {
            return null;
        }
        return this.f10973b.remove(comparable);
    }

    /* JADX INFO: renamed from: s */
    public V m14102s(K k10, V v8) {
        m14092g();
        int iM14091f = m14091f(k10);
        if (iM14091f >= 0) {
            return this.f10972a.get(iM14091f).setValue(v8);
        }
        m14094i();
        int i10 = -(iM14091f + 1);
        if (i10 >= 16) {
            return m14099n().put(k10, v8);
        }
        if (this.f10972a.size() == 16) {
            C2793j1<K, V>.d dVarRemove = this.f10972a.remove(15);
            m14099n().put(dVarRemove.getKey(), dVarRemove.getValue());
        }
        this.f10972a.add(i10, new d(k10, v8));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f10972a.size() + this.f10973b.size();
    }

    /* JADX INFO: renamed from: t */
    public final V m14103t(int i10) {
        m14092g();
        V value = this.f10972a.remove(i10).getValue();
        if (!this.f10973b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m14099n().entrySet().iterator();
            this.f10972a.add(new d(this, it.next()));
            it.remove();
        }
        return value;
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j1$b */
    public class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f10978a;

        /* JADX INFO: renamed from: b */
        public Iterator<Map.Entry<K, V>> f10979b;

        public b() {
            this.f10978a = C2793j1.this.f10972a.size();
        }

        /* JADX INFO: renamed from: b */
        public final Iterator<Map.Entry<K, V>> m14104b() {
            if (this.f10979b == null) {
                this.f10979b = C2793j1.this.f10976e.entrySet().iterator();
            }
            return this.f10979b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (m14104b().hasNext()) {
                return m14104b().next();
            }
            List list = C2793j1.this.f10972a;
            int i10 = this.f10978a - 1;
            this.f10978a = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f10978a;
            return (i10 > 0 && i10 <= C2793j1.this.f10972a.size()) || m14104b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ b(C2793j1 c2793j1, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j1$e */
    public class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f10985a;

        /* JADX INFO: renamed from: b */
        public boolean f10986b;

        /* JADX INFO: renamed from: c */
        public Iterator<Map.Entry<K, V>> f10987c;

        public e() {
            this.f10985a = -1;
        }

        /* JADX INFO: renamed from: b */
        public final Iterator<Map.Entry<K, V>> m14109b() {
            if (this.f10987c == null) {
                this.f10987c = C2793j1.this.f10973b.entrySet().iterator();
            }
            return this.f10987c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f10986b = true;
            int i10 = this.f10985a + 1;
            this.f10985a = i10;
            return i10 < C2793j1.this.f10972a.size() ? (Map.Entry) C2793j1.this.f10972a.get(this.f10985a) : m14109b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10985a + 1 < C2793j1.this.f10972a.size() || (!C2793j1.this.f10973b.isEmpty() && m14109b().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f10986b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f10986b = false;
            C2793j1.this.m14092g();
            if (this.f10985a >= C2793j1.this.f10972a.size()) {
                m14109b().remove();
                return;
            }
            C2793j1 c2793j1 = C2793j1.this;
            int i10 = this.f10985a;
            this.f10985a = i10 - 1;
            c2793j1.m14103t(i10);
        }

        public /* synthetic */ e(C2793j1 c2793j1, a aVar) {
            this();
        }
    }

    public C2793j1() {
        this.f10972a = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f10973b = map;
        this.f10976e = map;
    }
}
