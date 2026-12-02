package p519w1;

import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p548x1.C12768a;

/* JADX INFO: renamed from: w1.a */
/* JADX INFO: loaded from: classes.dex */
public class C12396a<K, V> extends C12405j<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: d */
    public C12396a<K, V>.a f45585d;

    /* JADX INFO: renamed from: e */
    public C12396a<K, V>.c f45586e;

    /* JADX INFO: renamed from: f */
    public C12396a<K, V>.e f45587f;

    /* JADX INFO: renamed from: w1.a$a */
    public final class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @NonNull
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C12396a.this.getSize();
        }
    }

    /* JADX INFO: renamed from: w1.a$b */
    public final class b extends AbstractC12401f<K> {
        public b() {
            super(C12396a.this.getSize());
        }

        @Override // p519w1.AbstractC12401f
        /* JADX INFO: renamed from: a */
        public K mo47860a(int i10) {
            return C12396a.this.m47904f(i10);
        }

        @Override // p519w1.AbstractC12401f
        /* JADX INFO: renamed from: b */
        public void mo47861b(int i10) {
            C12396a.this.m47906h(i10);
        }
    }

    /* JADX INFO: renamed from: w1.a$d */
    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        public int f45591a;

        /* JADX INFO: renamed from: b */
        public int f45592b = -1;

        /* JADX INFO: renamed from: c */
        public boolean f45593c;

        public d() {
            this.f45591a = C12396a.this.getSize() - 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f45592b++;
            this.f45593c = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f45593c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C12768a.m48561c(entry.getKey(), C12396a.this.m47904f(this.f45592b)) && C12768a.m48561c(entry.getValue(), C12396a.this.m47908j(this.f45592b));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f45593c) {
                return C12396a.this.m47904f(this.f45592b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f45593c) {
                return C12396a.this.m47908j(this.f45592b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45592b < this.f45591a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f45593c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            K kM47904f = C12396a.this.m47904f(this.f45592b);
            V vM47908j = C12396a.this.m47908j(this.f45592b);
            return (kM47904f == null ? 0 : kM47904f.hashCode()) ^ (vM47908j != null ? vM47908j.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f45593c) {
                throw new IllegalStateException();
            }
            C12396a.this.m47906h(this.f45592b);
            this.f45592b--;
            this.f45591a--;
            this.f45593c = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v8) {
            if (this.f45593c) {
                return C12396a.this.m47907i(this.f45592b, v8);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: renamed from: w1.a$f */
    public final class f extends AbstractC12401f<V> {
        public f() {
            super(C12396a.this.getSize());
        }

        @Override // p519w1.AbstractC12401f
        /* JADX INFO: renamed from: a */
        public V mo47860a(int i10) {
            return C12396a.this.m47908j(i10);
        }

        @Override // p519w1.AbstractC12401f
        /* JADX INFO: renamed from: b */
        public void mo47861b(int i10) {
            C12396a.this.m47906h(i10);
        }
    }

    public C12396a() {
    }

    /* JADX INFO: renamed from: l */
    public static <T> boolean m47856l(Set<T> set, Object obj) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p519w1.C12405j, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p519w1.C12405j, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    @NonNull
    public Set<Map.Entry<K, V>> entrySet() {
        C12396a<K, V>.a aVar = this.f45585d;
        if (aVar != null) {
            return aVar;
        }
        C12396a<K, V>.a aVar2 = new a();
        this.f45585d = aVar2;
        return aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p519w1.C12405j, java.util.Map
    public V get(Object obj) {
        return (V) super.get(obj);
    }

    /* JADX INFO: renamed from: k */
    public boolean m47857k(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    @NonNull
    public Set<K> keySet() {
        C12396a<K, V>.c cVar = this.f45586e;
        if (cVar != null) {
            return cVar;
        }
        C12396a<K, V>.c cVar2 = new c();
        this.f45586e = cVar2;
        return cVar2;
    }

    /* JADX INFO: renamed from: m */
    public boolean m47858m(@NonNull Collection<?> collection) {
        int size = getSize();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != getSize();
    }

    /* JADX INFO: renamed from: n */
    public boolean m47859n(@NonNull Collection<?> collection) {
        int size = getSize();
        for (int size2 = getSize() - 1; size2 >= 0; size2--) {
            if (!collection.contains(m47904f(size2))) {
                m47906h(size2);
            }
        }
        return size != getSize();
    }

    @Override // java.util.Map
    public void putAll(@NonNull Map<? extends K, ? extends V> map) {
        m47900b(getSize() + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p519w1.C12405j, java.util.Map
    public V remove(Object obj) {
        return (V) super.remove(obj);
    }

    @Override // java.util.Map
    @NonNull
    public Collection<V> values() {
        C12396a<K, V>.e eVar = this.f45587f;
        if (eVar != null) {
            return eVar;
        }
        C12396a<K, V>.e eVar2 = new e();
        this.f45587f = eVar2;
        return eVar2;
    }

    public C12396a(int i10) {
        super(i10);
    }

    /* JADX INFO: renamed from: w1.a$c */
    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(@NonNull Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C12396a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C12396a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(@NonNull Collection<?> collection) {
            return C12396a.this.m47857k(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C12396a.m47856l(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = C12396a.this.getSize() - 1; size >= 0; size--) {
                K kM47904f = C12396a.this.m47904f(size);
                iHashCode += kM47904f == null ? 0 : kM47904f.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C12396a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        @NonNull
        public Iterator<K> iterator() {
            return new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iM47902d = C12396a.this.m47902d(obj);
            if (iM47902d < 0) {
                return false;
            }
            C12396a.this.m47906h(iM47902d);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(@NonNull Collection<?> collection) {
            return C12396a.this.m47858m(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(@NonNull Collection<?> collection) {
            return C12396a.this.m47859n(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C12396a.this.getSize();
        }

        @Override // java.util.Set, java.util.Collection
        @NonNull
        public Object[] toArray() {
            int size = C12396a.this.getSize();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C12396a.this.m47904f(i10);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        @NonNull
        public <T> T[] toArray(@NonNull T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i10 = 0; i10 < size; i10++) {
                tArr[i10] = C12396a.this.m47904f(i10);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    /* JADX INFO: renamed from: w1.a$e */
    public final class e implements Collection<V> {
        public e() {
        }

        @Override // java.util.Collection
        public boolean add(V v8) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(@NonNull Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C12396a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C12396a.this.m47899a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C12396a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        @NonNull
        public Iterator<V> iterator() {
            return new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iM47899a = C12396a.this.m47899a(obj);
            if (iM47899a < 0) {
                return false;
            }
            C12396a.this.m47906h(iM47899a);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(@NonNull Collection<?> collection) {
            int size = C12396a.this.getSize();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (collection.contains(C12396a.this.m47908j(i10))) {
                    C12396a.this.m47906h(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public boolean retainAll(@NonNull Collection<?> collection) {
            int size = C12396a.this.getSize();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (!collection.contains(C12396a.this.m47908j(i10))) {
                    C12396a.this.m47906h(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public int size() {
            return C12396a.this.getSize();
        }

        @Override // java.util.Collection
        @NonNull
        public Object[] toArray() {
            int size = C12396a.this.getSize();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C12396a.this.m47908j(i10);
            }
            return objArr;
        }

        @Override // java.util.Collection
        @NonNull
        public <T> T[] toArray(@NonNull T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i10 = 0; i10 < size; i10++) {
                tArr[i10] = C12396a.this.m47908j(i10);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    public C12396a(C12405j c12405j) {
        super(c12405j);
    }
}
