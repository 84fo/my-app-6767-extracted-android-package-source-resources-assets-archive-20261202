package hn;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: hn.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C6247u<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: i */
    public static final Comparator<Comparable> f23824i = new a();

    /* JADX INFO: renamed from: a */
    public final Comparator<? super K> f23825a;

    /* JADX INFO: renamed from: b */
    public g<K, V>[] f23826b;

    /* JADX INFO: renamed from: c */
    public final g<K, V> f23827c;

    /* JADX INFO: renamed from: d */
    public int f23828d;

    /* JADX INFO: renamed from: e */
    public int f23829e;

    /* JADX INFO: renamed from: f */
    public int f23830f;

    /* JADX INFO: renamed from: g */
    public C6247u<K, V>.d f23831g;

    /* JADX INFO: renamed from: h */
    public C6247u<K, V>.e f23832h;

    /* JADX INFO: renamed from: hn.u$a */
    public class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: renamed from: hn.u$b */
    public static final class b<K, V> {

        /* JADX INFO: renamed from: a */
        public g<K, V> f23833a;

        /* JADX INFO: renamed from: b */
        public int f23834b;

        /* JADX INFO: renamed from: c */
        public int f23835c;

        /* JADX INFO: renamed from: d */
        public int f23836d;

        /* JADX INFO: renamed from: a */
        public void m27057a(g<K, V> gVar) {
            gVar.f23848c = null;
            gVar.f23846a = null;
            gVar.f23847b = null;
            gVar.f23854i = 1;
            int i10 = this.f23834b;
            if (i10 > 0) {
                int i11 = this.f23836d;
                if ((i11 & 1) == 0) {
                    this.f23836d = i11 + 1;
                    this.f23834b = i10 - 1;
                    this.f23835c++;
                }
            }
            gVar.f23846a = this.f23833a;
            this.f23833a = gVar;
            int i12 = this.f23836d;
            int i13 = i12 + 1;
            this.f23836d = i13;
            int i14 = this.f23834b;
            if (i14 > 0 && (i13 & 1) == 0) {
                this.f23836d = i12 + 2;
                this.f23834b = i14 - 1;
                this.f23835c++;
            }
            int i15 = 4;
            while (true) {
                int i16 = i15 - 1;
                if ((this.f23836d & i16) != i16) {
                    return;
                }
                int i17 = this.f23835c;
                if (i17 == 0) {
                    g<K, V> gVar2 = this.f23833a;
                    g<K, V> gVar3 = gVar2.f23846a;
                    g<K, V> gVar4 = gVar3.f23846a;
                    gVar3.f23846a = gVar4.f23846a;
                    this.f23833a = gVar3;
                    gVar3.f23847b = gVar4;
                    gVar3.f23848c = gVar2;
                    gVar3.f23854i = gVar2.f23854i + 1;
                    gVar4.f23846a = gVar3;
                    gVar2.f23846a = gVar3;
                } else if (i17 == 1) {
                    g<K, V> gVar5 = this.f23833a;
                    g<K, V> gVar6 = gVar5.f23846a;
                    this.f23833a = gVar6;
                    gVar6.f23848c = gVar5;
                    gVar6.f23854i = gVar5.f23854i + 1;
                    gVar5.f23846a = gVar6;
                    this.f23835c = 0;
                } else if (i17 == 2) {
                    this.f23835c = 0;
                }
                i15 *= 2;
            }
        }

        /* JADX INFO: renamed from: b */
        public void m27058b(int i10) {
            this.f23834b = ((Integer.highestOneBit(i10) * 2) - 1) - i10;
            this.f23836d = 0;
            this.f23835c = 0;
            this.f23833a = null;
        }

        /* JADX INFO: renamed from: c */
        public g<K, V> m27059c() {
            g<K, V> gVar = this.f23833a;
            if (gVar.f23846a == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: hn.u$c */
    public static class c<K, V> {

        /* JADX INFO: renamed from: a */
        public g<K, V> f23837a;

        /* JADX INFO: renamed from: a */
        public g<K, V> m27060a() {
            g<K, V> gVar = this.f23837a;
            if (gVar == null) {
                return null;
            }
            g<K, V> gVar2 = gVar.f23846a;
            gVar.f23846a = null;
            g<K, V> gVar3 = gVar.f23848c;
            while (true) {
                g<K, V> gVar4 = gVar2;
                gVar2 = gVar3;
                if (gVar2 == null) {
                    this.f23837a = gVar4;
                    return gVar;
                }
                gVar2.f23846a = gVar4;
                gVar3 = gVar2.f23847b;
            }
        }

        /* JADX INFO: renamed from: b */
        public void m27061b(g<K, V> gVar) {
            g<K, V> gVar2 = null;
            while (gVar != null) {
                gVar.f23846a = gVar2;
                gVar2 = gVar;
                gVar = gVar.f23847b;
            }
            this.f23837a = gVar2;
        }
    }

    /* JADX INFO: renamed from: hn.u$d */
    public final class d extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: hn.u$d$a */
        public class a extends C6247u<K, V>.f<Map.Entry<K, V>> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return m27063b();
            }
        }

        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C6247u.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C6247u.this.m27048e((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            g<K, V> gVarM27048e;
            if (!(obj instanceof Map.Entry) || (gVarM27048e = C6247u.this.m27048e((Map.Entry) obj)) == null) {
                return false;
            }
            C6247u.this.m27051h(gVarM27048e, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C6247u.this.f23828d;
        }
    }

    /* JADX INFO: renamed from: hn.u$e */
    public final class e extends AbstractSet<K> {

        /* JADX INFO: renamed from: hn.u$e$a */
        public class a extends C6247u<K, V>.f<K> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m27063b().f23851f;
            }
        }

        public e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C6247u.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C6247u.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C6247u.this.m27052i(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C6247u.this.f23828d;
        }
    }

    /* JADX INFO: renamed from: hn.u$f */
    public abstract class f<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public g<K, V> f23842a;

        /* JADX INFO: renamed from: b */
        public g<K, V> f23843b = null;

        /* JADX INFO: renamed from: c */
        public int f23844c;

        public f() {
            this.f23842a = C6247u.this.f23827c.f23849d;
            this.f23844c = C6247u.this.f23829e;
        }

        /* JADX INFO: renamed from: b */
        public final g<K, V> m27063b() {
            g<K, V> gVar = this.f23842a;
            C6247u c6247u = C6247u.this;
            if (gVar == c6247u.f23827c) {
                throw new NoSuchElementException();
            }
            if (c6247u.f23829e != this.f23844c) {
                throw new ConcurrentModificationException();
            }
            this.f23842a = gVar.f23849d;
            this.f23843b = gVar;
            return gVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f23842a != C6247u.this.f23827c;
        }

        @Override // java.util.Iterator
        public final void remove() {
            g<K, V> gVar = this.f23843b;
            if (gVar == null) {
                throw new IllegalStateException();
            }
            C6247u.this.m27051h(gVar, true);
            this.f23843b = null;
            this.f23844c = C6247u.this.f23829e;
        }
    }

    public C6247u() {
        this(null);
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> g<K, V>[] m27043b(g<K, V>[] gVarArr) {
        int length = gVarArr.length;
        g<K, V>[] gVarArr2 = new g[length * 2];
        c cVar = new c();
        b bVar = new b();
        b bVar2 = new b();
        for (int i10 = 0; i10 < length; i10++) {
            g<K, V> gVar = gVarArr[i10];
            if (gVar != null) {
                cVar.m27061b(gVar);
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    g<K, V> gVarM27060a = cVar.m27060a();
                    if (gVarM27060a == null) {
                        break;
                    }
                    if ((gVarM27060a.f23852g & length) == 0) {
                        i11++;
                    } else {
                        i12++;
                    }
                }
                bVar.m27058b(i11);
                bVar2.m27058b(i12);
                cVar.m27061b(gVar);
                while (true) {
                    g<K, V> gVarM27060a2 = cVar.m27060a();
                    if (gVarM27060a2 == null) {
                        break;
                    }
                    if ((gVarM27060a2.f23852g & length) == 0) {
                        bVar.m27057a(gVarM27060a2);
                    } else {
                        bVar2.m27057a(gVarM27060a2);
                    }
                }
                gVarArr2[i10] = i11 > 0 ? bVar.m27059c() : null;
                gVarArr2[i10 + length] = i12 > 0 ? bVar2.m27059c() : null;
            }
        }
        return gVarArr2;
    }

    /* JADX INFO: renamed from: m */
    public static int m27044m(int i10) {
        int i11 = i10 ^ ((i10 >>> 20) ^ (i10 >>> 12));
        return (i11 >>> 4) ^ ((i11 >>> 7) ^ i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m27045a() {
        g<K, V>[] gVarArrM27043b = m27043b(this.f23826b);
        this.f23826b = gVarArrM27043b;
        this.f23830f = (gVarArrM27043b.length / 2) + (gVarArrM27043b.length / 4);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m27046c(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f23826b, (Object) null);
        this.f23828d = 0;
        this.f23829e++;
        g<K, V> gVar = this.f23827c;
        g<K, V> gVar2 = gVar.f23849d;
        while (gVar2 != gVar) {
            g<K, V> gVar3 = gVar2.f23849d;
            gVar2.f23850e = null;
            gVar2.f23849d = null;
            gVar2 = gVar3;
        }
        gVar.f23850e = gVar;
        gVar.f23849d = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m27049f(obj) != null;
    }

    /* JADX INFO: renamed from: d */
    public g<K, V> m27047d(K k10, boolean z10) {
        int iCompareTo;
        g<K, V> gVar;
        Comparator<? super K> comparator = this.f23825a;
        g<K, V>[] gVarArr = this.f23826b;
        int iM27044m = m27044m(k10.hashCode());
        int length = (gVarArr.length - 1) & iM27044m;
        g<K, V> gVar2 = gVarArr[length];
        if (gVar2 != null) {
            Comparable comparable = comparator == f23824i ? (Comparable) k10 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(gVar2.f23851f) : comparator.compare(k10, gVar2.f23851f);
                if (iCompareTo == 0) {
                    return gVar2;
                }
                g<K, V> gVar3 = iCompareTo < 0 ? gVar2.f23847b : gVar2.f23848c;
                if (gVar3 == null) {
                    break;
                }
                gVar2 = gVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i10 = iCompareTo;
        if (!z10) {
            return null;
        }
        g<K, V> gVar4 = this.f23827c;
        if (gVar2 != null) {
            g<K, V> gVar5 = gVar2;
            gVar = new g<>(gVar5, k10, iM27044m, gVar4, gVar4.f23850e);
            if (i10 < 0) {
                gVar5.f23847b = gVar;
            } else {
                gVar5.f23848c = gVar;
            }
            m27050g(gVar5, true);
        } else {
            if (comparator == f23824i && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
            }
            gVar = new g<>(gVar2, k10, iM27044m, gVar4, gVar4.f23850e);
            gVarArr[length] = gVar;
        }
        int i11 = this.f23828d;
        this.f23828d = i11 + 1;
        if (i11 > this.f23830f) {
            m27045a();
        }
        this.f23829e++;
        return gVar;
    }

    /* JADX INFO: renamed from: e */
    public g<K, V> m27048e(Map.Entry<?, ?> entry) {
        g<K, V> gVarM27049f = m27049f(entry.getKey());
        if (gVarM27049f == null || !m27046c(gVarM27049f.f23853h, entry.getValue())) {
            return null;
        }
        return gVarM27049f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C6247u<K, V>.d dVar = this.f23831g;
        if (dVar != null) {
            return dVar;
        }
        C6247u<K, V>.d dVar2 = new d();
        this.f23831g = dVar2;
        return dVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public g<K, V> m27049f(Object obj) {
        if (obj != 0) {
            try {
                return m27047d(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m27050g(g<K, V> gVar, boolean z10) {
        while (gVar != null) {
            g<K, V> gVar2 = gVar.f23847b;
            g<K, V> gVar3 = gVar.f23848c;
            int i10 = gVar2 != null ? gVar2.f23854i : 0;
            int i11 = gVar3 != null ? gVar3.f23854i : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                g<K, V> gVar4 = gVar3.f23847b;
                g<K, V> gVar5 = gVar3.f23848c;
                int i13 = (gVar4 != null ? gVar4.f23854i : 0) - (gVar5 != null ? gVar5.f23854i : 0);
                if (i13 != -1 && (i13 != 0 || z10)) {
                    m27055l(gVar3);
                }
                m27054k(gVar);
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                g<K, V> gVar6 = gVar2.f23847b;
                g<K, V> gVar7 = gVar2.f23848c;
                int i14 = (gVar6 != null ? gVar6.f23854i : 0) - (gVar7 != null ? gVar7.f23854i : 0);
                if (i14 != 1 && (i14 != 0 || z10)) {
                    m27054k(gVar2);
                }
                m27055l(gVar);
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                gVar.f23854i = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                gVar.f23854i = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            gVar = gVar.f23846a;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g<K, V> gVarM27049f = m27049f(obj);
        if (gVarM27049f != null) {
            return gVarM27049f.f23853h;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public void m27051h(g<K, V> gVar, boolean z10) {
        int i10;
        if (z10) {
            g<K, V> gVar2 = gVar.f23850e;
            gVar2.f23849d = gVar.f23849d;
            gVar.f23849d.f23850e = gVar2;
            gVar.f23850e = null;
            gVar.f23849d = null;
        }
        g<K, V> gVar3 = gVar.f23847b;
        g<K, V> gVar4 = gVar.f23848c;
        g<K, V> gVar5 = gVar.f23846a;
        int i11 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                m27053j(gVar, gVar3);
                gVar.f23847b = null;
            } else if (gVar4 != null) {
                m27053j(gVar, gVar4);
                gVar.f23848c = null;
            } else {
                m27053j(gVar, null);
            }
            m27050g(gVar5, false);
            this.f23828d--;
            this.f23829e++;
            return;
        }
        g<K, V> gVarM27065b = gVar3.f23854i > gVar4.f23854i ? gVar3.m27065b() : gVar4.m27064a();
        m27051h(gVarM27065b, false);
        g<K, V> gVar6 = gVar.f23847b;
        if (gVar6 != null) {
            i10 = gVar6.f23854i;
            gVarM27065b.f23847b = gVar6;
            gVar6.f23846a = gVarM27065b;
            gVar.f23847b = null;
        } else {
            i10 = 0;
        }
        g<K, V> gVar7 = gVar.f23848c;
        if (gVar7 != null) {
            i11 = gVar7.f23854i;
            gVarM27065b.f23848c = gVar7;
            gVar7.f23846a = gVarM27065b;
            gVar.f23848c = null;
        }
        gVarM27065b.f23854i = Math.max(i10, i11) + 1;
        m27053j(gVar, gVarM27065b);
    }

    /* JADX INFO: renamed from: i */
    public g<K, V> m27052i(Object obj) {
        g<K, V> gVarM27049f = m27049f(obj);
        if (gVarM27049f != null) {
            m27051h(gVarM27049f, true);
        }
        return gVarM27049f;
    }

    /* JADX INFO: renamed from: j */
    public final void m27053j(g<K, V> gVar, g<K, V> gVar2) {
        g<K, V> gVar3 = gVar.f23846a;
        gVar.f23846a = null;
        if (gVar2 != null) {
            gVar2.f23846a = gVar3;
        }
        if (gVar3 == null) {
            int i10 = gVar.f23852g;
            g<K, V>[] gVarArr = this.f23826b;
            gVarArr[i10 & (gVarArr.length - 1)] = gVar2;
        } else if (gVar3.f23847b == gVar) {
            gVar3.f23847b = gVar2;
        } else {
            gVar3.f23848c = gVar2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m27054k(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f23847b;
        g<K, V> gVar3 = gVar.f23848c;
        g<K, V> gVar4 = gVar3.f23847b;
        g<K, V> gVar5 = gVar3.f23848c;
        gVar.f23848c = gVar4;
        if (gVar4 != null) {
            gVar4.f23846a = gVar;
        }
        m27053j(gVar, gVar3);
        gVar3.f23847b = gVar;
        gVar.f23846a = gVar3;
        int iMax = Math.max(gVar2 != null ? gVar2.f23854i : 0, gVar4 != null ? gVar4.f23854i : 0) + 1;
        gVar.f23854i = iMax;
        gVar3.f23854i = Math.max(iMax, gVar5 != null ? gVar5.f23854i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        C6247u<K, V>.e eVar = this.f23832h;
        if (eVar != null) {
            return eVar;
        }
        C6247u<K, V>.e eVar2 = new e();
        this.f23832h = eVar2;
        return eVar2;
    }

    /* JADX INFO: renamed from: l */
    public final void m27055l(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f23847b;
        g<K, V> gVar3 = gVar.f23848c;
        g<K, V> gVar4 = gVar2.f23847b;
        g<K, V> gVar5 = gVar2.f23848c;
        gVar.f23847b = gVar5;
        if (gVar5 != null) {
            gVar5.f23846a = gVar;
        }
        m27053j(gVar, gVar2);
        gVar2.f23848c = gVar;
        gVar.f23846a = gVar2;
        int iMax = Math.max(gVar3 != null ? gVar3.f23854i : 0, gVar5 != null ? gVar5.f23854i : 0) + 1;
        gVar.f23854i = iMax;
        gVar2.f23854i = Math.max(iMax, gVar4 != null ? gVar4.f23854i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v8) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        g<K, V> gVarM27047d = m27047d(k10, true);
        V v10 = gVarM27047d.f23853h;
        gVarM27047d.f23853h = v8;
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g<K, V> gVarM27052i = m27052i(obj);
        if (gVarM27052i != null) {
            return gVarM27052i.f23853h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f23828d;
    }

    public C6247u(Comparator<? super K> comparator) {
        this.f23828d = 0;
        this.f23829e = 0;
        this.f23825a = comparator == null ? f23824i : comparator;
        this.f23827c = new g<>();
        g<K, V>[] gVarArr = new g[16];
        this.f23826b = gVarArr;
        this.f23830f = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    /* JADX INFO: renamed from: hn.u$g */
    public static final class g<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        public g<K, V> f23846a;

        /* JADX INFO: renamed from: b */
        public g<K, V> f23847b;

        /* JADX INFO: renamed from: c */
        public g<K, V> f23848c;

        /* JADX INFO: renamed from: d */
        public g<K, V> f23849d;

        /* JADX INFO: renamed from: e */
        public g<K, V> f23850e;

        /* JADX INFO: renamed from: f */
        public final K f23851f;

        /* JADX INFO: renamed from: g */
        public final int f23852g;

        /* JADX INFO: renamed from: h */
        public V f23853h;

        /* JADX INFO: renamed from: i */
        public int f23854i;

        public g() {
            this.f23851f = null;
            this.f23852g = -1;
            this.f23850e = this;
            this.f23849d = this;
        }

        /* JADX INFO: renamed from: a */
        public g<K, V> m27064a() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f23847b; gVar2 != null; gVar2 = gVar2.f23847b) {
                gVar = gVar2;
            }
            return gVar;
        }

        /* JADX INFO: renamed from: b */
        public g<K, V> m27065b() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f23848c; gVar2 != null; gVar2 = gVar2.f23848c) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k10 = this.f23851f;
                if (k10 != null ? k10.equals(entry.getKey()) : entry.getKey() == null) {
                    V v8 = this.f23853h;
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
            return this.f23851f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f23853h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f23851f;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v8 = this.f23853h;
            return iHashCode ^ (v8 != null ? v8.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v8) {
            V v10 = this.f23853h;
            this.f23853h = v8;
            return v10;
        }

        public String toString() {
            return this.f23851f + "=" + this.f23853h;
        }

        public g(g<K, V> gVar, K k10, int i10, g<K, V> gVar2, g<K, V> gVar3) {
            this.f23846a = gVar;
            this.f23851f = k10;
            this.f23852g = i10;
            this.f23854i = 1;
            this.f23849d = gVar2;
            this.f23850e = gVar3;
            gVar3.f23849d = this;
            gVar2.f23850e = this;
        }
    }
}
