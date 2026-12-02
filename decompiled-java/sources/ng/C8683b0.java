package ng;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: ng.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8683b0<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: i */
    public static final Comparator<Comparable> f33129i = new a();

    /* JADX INFO: renamed from: a */
    public final Comparator<? super K> f33130a;

    /* JADX INFO: renamed from: b */
    public final boolean f33131b;

    /* JADX INFO: renamed from: c */
    public e<K, V> f33132c;

    /* JADX INFO: renamed from: d */
    public int f33133d;

    /* JADX INFO: renamed from: e */
    public int f33134e;

    /* JADX INFO: renamed from: f */
    public final e<K, V> f33135f;

    /* JADX INFO: renamed from: g */
    public C8683b0<K, V>.b f33136g;

    /* JADX INFO: renamed from: h */
    public C8683b0<K, V>.c f33137h;

    /* JADX INFO: renamed from: ng.b0$a */
    public class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: renamed from: ng.b0$b */
    public class b extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: ng.b0$b$a */
        public class a extends C8683b0<K, V>.d<Map.Entry<K, V>> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return m35627b();
            }
        }

        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C8683b0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C8683b0.this.m35617c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarM35617c;
            if (!(obj instanceof Map.Entry) || (eVarM35617c = C8683b0.this.m35617c((Map.Entry) obj)) == null) {
                return false;
            }
            C8683b0.this.m35620f(eVarM35617c, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C8683b0.this.f33133d;
        }
    }

    /* JADX INFO: renamed from: ng.b0$c */
    public final class c extends AbstractSet<K> {

        /* JADX INFO: renamed from: ng.b0$c$a */
        public class a extends C8683b0<K, V>.d<K> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m35627b().f33151f;
            }
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C8683b0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C8683b0.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C8683b0.this.m35621g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C8683b0.this.f33133d;
        }
    }

    /* JADX INFO: renamed from: ng.b0$d */
    public abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public e<K, V> f33142a;

        /* JADX INFO: renamed from: b */
        public e<K, V> f33143b = null;

        /* JADX INFO: renamed from: c */
        public int f33144c;

        public d() {
            this.f33142a = C8683b0.this.f33135f.f33149d;
            this.f33144c = C8683b0.this.f33134e;
        }

        /* JADX INFO: renamed from: b */
        public final e<K, V> m35627b() {
            e<K, V> eVar = this.f33142a;
            C8683b0 c8683b0 = C8683b0.this;
            if (eVar == c8683b0.f33135f) {
                throw new NoSuchElementException();
            }
            if (c8683b0.f33134e != this.f33144c) {
                throw new ConcurrentModificationException();
            }
            this.f33142a = eVar.f33149d;
            this.f33143b = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f33142a != C8683b0.this.f33135f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f33143b;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            C8683b0.this.m35620f(eVar, true);
            this.f33143b = null;
            this.f33144c = C8683b0.this.f33134e;
        }
    }

    public C8683b0() {
        this(f33129i, true);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m35615a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: b */
    public e<K, V> m35616b(K k10, boolean z10) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f33130a;
        e<K, V> eVar2 = this.f33132c;
        if (eVar2 != null) {
            Comparable comparable = comparator == f33129i ? (Comparable) k10 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f33151f) : comparator.compare(k10, eVar2.f33151f);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f33147b : eVar2.f33148c;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        e<K, V> eVar4 = eVar2;
        if (!z10) {
            return null;
        }
        e<K, V> eVar5 = this.f33135f;
        if (eVar4 != null) {
            eVar = new e<>(this.f33131b, eVar4, k10, eVar5, eVar5.f33150e);
            if (iCompareTo < 0) {
                eVar4.f33147b = eVar;
            } else {
                eVar4.f33148c = eVar;
            }
            m35619e(eVar4, true);
        } else {
            if (comparator == f33129i && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(this.f33131b, eVar4, k10, eVar5, eVar5.f33150e);
            this.f33132c = eVar;
        }
        this.f33133d++;
        this.f33134e++;
        return eVar;
    }

    /* JADX INFO: renamed from: c */
    public e<K, V> m35617c(Map.Entry<?, ?> entry) {
        e<K, V> eVarM35618d = m35618d(entry.getKey());
        if (eVarM35618d == null || !m35615a(eVarM35618d.f33153h, entry.getValue())) {
            return null;
        }
        return eVarM35618d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f33132c = null;
        this.f33133d = 0;
        this.f33134e++;
        e<K, V> eVar = this.f33135f;
        eVar.f33150e = eVar;
        eVar.f33149d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m35618d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public e<K, V> m35618d(Object obj) {
        if (obj != 0) {
            try {
                return m35616b(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m35619e(e<K, V> eVar, boolean z10) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f33147b;
            e<K, V> eVar3 = eVar.f33148c;
            int i10 = eVar2 != null ? eVar2.f33154i : 0;
            int i11 = eVar3 != null ? eVar3.f33154i : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                e<K, V> eVar4 = eVar3.f33147b;
                e<K, V> eVar5 = eVar3.f33148c;
                int i13 = (eVar4 != null ? eVar4.f33154i : 0) - (eVar5 != null ? eVar5.f33154i : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    m35623i(eVar);
                } else {
                    m35624j(eVar3);
                    m35623i(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                e<K, V> eVar6 = eVar2.f33147b;
                e<K, V> eVar7 = eVar2.f33148c;
                int i14 = (eVar6 != null ? eVar6.f33154i : 0) - (eVar7 != null ? eVar7.f33154i : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    m35624j(eVar);
                } else {
                    m35623i(eVar2);
                    m35624j(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                eVar.f33154i = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                eVar.f33154i = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            eVar = eVar.f33146a;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C8683b0<K, V>.b bVar = this.f33136g;
        if (bVar != null) {
            return bVar;
        }
        C8683b0<K, V>.b bVar2 = new b();
        this.f33136g = bVar2;
        return bVar2;
    }

    /* JADX INFO: renamed from: f */
    public void m35620f(e<K, V> eVar, boolean z10) {
        int i10;
        if (z10) {
            e<K, V> eVar2 = eVar.f33150e;
            eVar2.f33149d = eVar.f33149d;
            eVar.f33149d.f33150e = eVar2;
        }
        e<K, V> eVar3 = eVar.f33147b;
        e<K, V> eVar4 = eVar.f33148c;
        e<K, V> eVar5 = eVar.f33146a;
        int i11 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                m35622h(eVar, eVar3);
                eVar.f33147b = null;
            } else if (eVar4 != null) {
                m35622h(eVar, eVar4);
                eVar.f33148c = null;
            } else {
                m35622h(eVar, null);
            }
            m35619e(eVar5, false);
            this.f33133d--;
            this.f33134e++;
            return;
        }
        e<K, V> eVarM35629b = eVar3.f33154i > eVar4.f33154i ? eVar3.m35629b() : eVar4.m35628a();
        m35620f(eVarM35629b, false);
        e<K, V> eVar6 = eVar.f33147b;
        if (eVar6 != null) {
            i10 = eVar6.f33154i;
            eVarM35629b.f33147b = eVar6;
            eVar6.f33146a = eVarM35629b;
            eVar.f33147b = null;
        } else {
            i10 = 0;
        }
        e<K, V> eVar7 = eVar.f33148c;
        if (eVar7 != null) {
            i11 = eVar7.f33154i;
            eVarM35629b.f33148c = eVar7;
            eVar7.f33146a = eVarM35629b;
            eVar.f33148c = null;
        }
        eVarM35629b.f33154i = Math.max(i10, i11) + 1;
        m35622h(eVar, eVarM35629b);
    }

    /* JADX INFO: renamed from: g */
    public e<K, V> m35621g(Object obj) {
        e<K, V> eVarM35618d = m35618d(obj);
        if (eVarM35618d != null) {
            m35620f(eVarM35618d, true);
        }
        return eVarM35618d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> eVarM35618d = m35618d(obj);
        if (eVarM35618d != null) {
            return eVarM35618d.f33153h;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m35622h(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f33146a;
        eVar.f33146a = null;
        if (eVar2 != null) {
            eVar2.f33146a = eVar3;
        }
        if (eVar3 == null) {
            this.f33132c = eVar2;
        } else if (eVar3.f33147b == eVar) {
            eVar3.f33147b = eVar2;
        } else {
            eVar3.f33148c = eVar2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m35623i(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f33147b;
        e<K, V> eVar3 = eVar.f33148c;
        e<K, V> eVar4 = eVar3.f33147b;
        e<K, V> eVar5 = eVar3.f33148c;
        eVar.f33148c = eVar4;
        if (eVar4 != null) {
            eVar4.f33146a = eVar;
        }
        m35622h(eVar, eVar3);
        eVar3.f33147b = eVar;
        eVar.f33146a = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f33154i : 0, eVar4 != null ? eVar4.f33154i : 0) + 1;
        eVar.f33154i = iMax;
        eVar3.f33154i = Math.max(iMax, eVar5 != null ? eVar5.f33154i : 0) + 1;
    }

    /* JADX INFO: renamed from: j */
    public final void m35624j(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f33147b;
        e<K, V> eVar3 = eVar.f33148c;
        e<K, V> eVar4 = eVar2.f33147b;
        e<K, V> eVar5 = eVar2.f33148c;
        eVar.f33147b = eVar5;
        if (eVar5 != null) {
            eVar5.f33146a = eVar;
        }
        m35622h(eVar, eVar2);
        eVar2.f33148c = eVar;
        eVar.f33146a = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f33154i : 0, eVar5 != null ? eVar5.f33154i : 0) + 1;
        eVar.f33154i = iMax;
        eVar2.f33154i = Math.max(iMax, eVar4 != null ? eVar4.f33154i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        C8683b0<K, V>.c cVar = this.f33137h;
        if (cVar != null) {
            return cVar;
        }
        C8683b0<K, V>.c cVar2 = new c();
        this.f33137h = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v8) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        if (v8 == null && !this.f33131b) {
            throw new NullPointerException("value == null");
        }
        e<K, V> eVarM35616b = m35616b(k10, true);
        V v10 = eVarM35616b.f33153h;
        eVarM35616b.f33153h = v8;
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarM35621g = m35621g(obj);
        if (eVarM35621g != null) {
            return eVarM35621g.f33153h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f33133d;
    }

    public C8683b0(boolean z10) {
        this(f33129i, z10);
    }

    public C8683b0(Comparator<? super K> comparator, boolean z10) {
        this.f33133d = 0;
        this.f33134e = 0;
        this.f33130a = comparator == null ? f33129i : comparator;
        this.f33131b = z10;
        this.f33135f = new e<>(z10);
    }

    /* JADX INFO: renamed from: ng.b0$e */
    public static final class e<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        public e<K, V> f33146a;

        /* JADX INFO: renamed from: b */
        public e<K, V> f33147b;

        /* JADX INFO: renamed from: c */
        public e<K, V> f33148c;

        /* JADX INFO: renamed from: d */
        public e<K, V> f33149d;

        /* JADX INFO: renamed from: e */
        public e<K, V> f33150e;

        /* JADX INFO: renamed from: f */
        public final K f33151f;

        /* JADX INFO: renamed from: g */
        public final boolean f33152g;

        /* JADX INFO: renamed from: h */
        public V f33153h;

        /* JADX INFO: renamed from: i */
        public int f33154i;

        public e(boolean z10) {
            this.f33151f = null;
            this.f33152g = z10;
            this.f33150e = this;
            this.f33149d = this;
        }

        /* JADX INFO: renamed from: a */
        public e<K, V> m35628a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f33147b; eVar2 != null; eVar2 = eVar2.f33147b) {
                eVar = eVar2;
            }
            return eVar;
        }

        /* JADX INFO: renamed from: b */
        public e<K, V> m35629b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f33148c; eVar2 != null; eVar2 = eVar2.f33148c) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k10 = this.f33151f;
                if (k10 != null ? k10.equals(entry.getKey()) : entry.getKey() == null) {
                    V v8 = this.f33153h;
                    if (v8 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v8.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f33151f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f33153h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f33151f;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v8 = this.f33153h;
            return iHashCode ^ (v8 != null ? v8.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v8) {
            if (v8 == null && !this.f33152g) {
                throw new NullPointerException("value == null");
            }
            V v10 = this.f33153h;
            this.f33153h = v8;
            return v10;
        }

        public String toString() {
            return this.f33151f + "=" + this.f33153h;
        }

        public e(boolean z10, e<K, V> eVar, K k10, e<K, V> eVar2, e<K, V> eVar3) {
            this.f33146a = eVar;
            this.f33151f = k10;
            this.f33152g = z10;
            this.f33154i = 1;
            this.f33149d = eVar2;
            this.f33150e = eVar3;
            eVar3.f33149d = this;
            eVar2.f33150e = this;
        }
    }
}
