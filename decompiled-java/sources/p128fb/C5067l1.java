package p128fb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: renamed from: fb.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5067l1 extends AbstractC5031f1 implements NavigableMap {

    /* JADX INFO: renamed from: f */
    public static final Comparator f20283f;

    /* JADX INFO: renamed from: g */
    public static final C5067l1 f20284g;

    /* JADX INFO: renamed from: c */
    public final transient C5127v1 f20285c;

    /* JADX INFO: renamed from: d */
    public final transient AbstractC5025e1 f20286d;

    /* JADX INFO: renamed from: e */
    public final transient C5067l1 f20287e;

    static {
        C5097q1 c5097q1 = C5097q1.f20368a;
        f20283f = c5097q1;
        C5127v1 c5127v1M23983B = AbstractC5073m1.m23983B(c5097q1);
        AbstractC5020d2 abstractC5020d2 = AbstractC5025e1.f20245b;
        f20284g = new C5067l1(c5127v1M23983B, C5115t1.f20410e, null);
    }

    public C5067l1(C5127v1 c5127v1, AbstractC5025e1 abstractC5025e1, C5067l1 c5067l1) {
        this.f20285c = c5127v1;
        this.f20286d = abstractC5025e1;
        this.f20287e = c5067l1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static C5067l1 m23972e(Map map) {
        final Comparator comparator = f20283f;
        Comparator comparator2 = map.comparator();
        int i10 = 1;
        boolean zEquals = comparator2 == null ? true : comparator.equals(comparator2);
        Collection collectionEntrySet = map.entrySet();
        Map.Entry[] entryArr = AbstractC5031f1.f20250b;
        if (!(collectionEntrySet instanceof Collection)) {
            Iterator it = collectionEntrySet.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            collectionEntrySet = arrayList;
        }
        Map.Entry[] entryArr2 = (Map.Entry[]) collectionEntrySet.toArray(entryArr);
        int length = entryArr2.length;
        if (length == 0) {
            return m23973f(comparator);
        }
        if (length == 1) {
            Map.Entry entry = entryArr2[0];
            Objects.requireNonNull(entry);
            Map.Entry entry2 = entry;
            return new C5067l1(new C5127v1(AbstractC5025e1.m23892j(entry2.getKey()), comparator), AbstractC5025e1.m23892j(entry2.getValue()), null);
        }
        Object[] objArr = new Object[length];
        Object[] objArr2 = new Object[length];
        if (zEquals) {
            for (int i11 = 0; i11 < length; i11++) {
                Map.Entry entry3 = entryArr2[i11];
                Objects.requireNonNull(entry3);
                Map.Entry entry4 = entry3;
                Object key = entry4.getKey();
                Object value = entry4.getValue();
                C5132w0.m24032a(key, value);
                objArr[i11] = key;
                objArr2[i11] = value;
            }
        } else {
            Arrays.sort(entryArr2, 0, length, new Comparator() { // from class: fb.i1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Map.Entry entry5 = (Map.Entry) obj;
                    Map.Entry entry6 = (Map.Entry) obj2;
                    Objects.requireNonNull(entry5);
                    Objects.requireNonNull(entry6);
                    return comparator.compare(entry5.getKey(), entry6.getKey());
                }
            });
            Map.Entry entry5 = entryArr2[0];
            Objects.requireNonNull(entry5);
            Map.Entry entry6 = entry5;
            Object key2 = entry6.getKey();
            objArr[0] = key2;
            Object value2 = entry6.getValue();
            objArr2[0] = value2;
            C5132w0.m24032a(objArr[0], value2);
            while (i10 < length) {
                Map.Entry entry7 = entryArr2[i10 - 1];
                Objects.requireNonNull(entry7);
                Map.Entry entry8 = entry7;
                Map.Entry entry9 = entryArr2[i10];
                Objects.requireNonNull(entry9);
                Map.Entry entry10 = entry9;
                Object key3 = entry10.getKey();
                Object value3 = entry10.getValue();
                C5132w0.m24032a(key3, value3);
                objArr[i10] = key3;
                objArr2[i10] = value3;
                if (comparator.compare(key2, key3) == 0) {
                    throw new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(entry8) + " and " + String.valueOf(entry10));
                }
                i10++;
                key2 = key3;
            }
        }
        return new C5067l1(new C5127v1(AbstractC5025e1.m23890h(objArr, length), comparator), AbstractC5025e1.m23890h(objArr2, length), null);
    }

    /* JADX INFO: renamed from: f */
    public static C5067l1 m23973f(Comparator comparator) {
        if (C5097q1.f20368a.equals(comparator)) {
            return f20284g;
        }
        C5127v1 c5127v1M23983B = AbstractC5073m1.m23983B(comparator);
        AbstractC5020d2 abstractC5020d2 = AbstractC5025e1.f20245b;
        return new C5067l1(c5127v1M23983B, C5115t1.f20410e, null);
    }

    @Override // p128fb.AbstractC5031f1
    /* JADX INFO: renamed from: a */
    public final AbstractC5149z0 mo23909a() {
        return this.f20286d;
    }

    @Override // p128fb.AbstractC5031f1
    /* JADX INFO: renamed from: b */
    public final AbstractC5043h1 mo23910b() {
        return isEmpty() ? C5121u1.f20417i : new C5061k1(this);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return C5085o1.m24003a(ceilingEntry(obj));
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f20285c.f20297c;
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet descendingKeySet() {
        return this.f20285c.descendingSet();
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        C5067l1 c5067l1 = this.f20287e;
        if (c5067l1 != null) {
            return c5067l1;
        }
        if (!isEmpty()) {
            return new C5067l1((C5127v1) this.f20285c.descendingSet(), this.f20286d.mo23879f(), this);
        }
        Comparator comparator = this.f20285c.f20297c;
        return m23973f((comparator instanceof AbstractC5109s1 ? (AbstractC5109s1) comparator : new C5138x0(comparator)).mo24011a());
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return m23911c();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) m23911c().mo23930i().get(0);
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f20285c.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return C5085o1.m24003a(floorEntry(obj));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final C5067l1 headMap(Object obj, boolean z10) {
        obj.getClass();
        return m23978k(0, this.f20285c.m24029D(obj, z10));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    @Override // p128fb.AbstractC5031f1, java.util.Map
    public final Object get(Object obj) {
        int iBinarySearch;
        C5127v1 c5127v1 = this.f20285c;
        if (obj == null) {
            iBinarySearch = -1;
        } else {
            try {
                iBinarySearch = Collections.binarySearch(c5127v1.f20432e, obj, c5127v1.f20297c);
                if (iBinarySearch < 0) {
                    iBinarySearch = -1;
                }
            } catch (ClassCastException unused) {
            }
        }
        if (iBinarySearch == -1) {
            return null;
        }
        return this.f20286d.get(iBinarySearch);
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final C5067l1 subMap(Object obj, boolean z10, Object obj2, boolean z11) {
        obj.getClass();
        obj2.getClass();
        if (this.f20285c.f20297c.compare(obj, obj2) <= 0) {
            return headMap(obj2, z11).tailMap(obj, z10);
        }
        throw new IllegalArgumentException(C5090p0.m24006a("expected fromKey <= toKey but %s > %s", obj, obj2));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return C5085o1.m24003a(higherEntry(obj));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final C5067l1 tailMap(Object obj, boolean z10) {
        obj.getClass();
        return m23978k(this.f20285c.m24030E(obj, z10), this.f20286d.size());
    }

    /* JADX INFO: renamed from: k */
    public final C5067l1 m23978k(int i10, int i11) {
        if (i10 == 0) {
            if (i11 == this.f20286d.size()) {
                return this;
            }
            i10 = 0;
        }
        if (i10 == i11) {
            return m23973f(this.f20285c.f20297c);
        }
        return new C5067l1(this.f20285c.m24031F(i10, i11), this.f20286d.subList(i10, i11), null);
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Set keySet() {
        return this.f20285c;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) m23911c().mo23930i().get(this.f20286d.size() - 1);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f20285c.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return C5085o1.m24003a(lowerEntry(obj));
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet navigableKeySet() {
        return this.f20285c;
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f20286d.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Collection values() {
        return this.f20286d;
    }
}
