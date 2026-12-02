package p432s;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: s.b */
/* JADX INFO: loaded from: classes.dex */
public class C10852b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a */
    public c<K, V> f40202a;

    /* JADX INFO: renamed from: b */
    public c<K, V> f40203b;

    /* JADX INFO: renamed from: c */
    public final WeakHashMap<f<K, V>, Boolean> f40204c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d */
    public int f40205d = 0;

    /* JADX INFO: renamed from: s.b$a */
    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p432s.C10852b.e
        /* JADX INFO: renamed from: b */
        public c<K, V> mo42762b(c<K, V> cVar) {
            return cVar.f40209d;
        }

        @Override // p432s.C10852b.e
        /* JADX INFO: renamed from: d */
        public c<K, V> mo42763d(c<K, V> cVar) {
            return cVar.f40208c;
        }
    }

    /* JADX INFO: renamed from: s.b$b */
    public static class b<K, V> extends e<K, V> {
        public b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p432s.C10852b.e
        /* JADX INFO: renamed from: b */
        public c<K, V> mo42762b(c<K, V> cVar) {
            return cVar.f40208c;
        }

        @Override // p432s.C10852b.e
        /* JADX INFO: renamed from: d */
        public c<K, V> mo42763d(c<K, V> cVar) {
            return cVar.f40209d;
        }
    }

    /* JADX INFO: renamed from: s.b$c */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final K f40206a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final V f40207b;

        /* JADX INFO: renamed from: c */
        public c<K, V> f40208c;

        /* JADX INFO: renamed from: d */
        public c<K, V> f40209d;

        public c(@NonNull K k10, @NonNull V v8) {
            this.f40206a = k10;
            this.f40207b = v8;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f40206a.equals(cVar.f40206a) && this.f40207b.equals(cVar.f40207b);
        }

        @Override // java.util.Map.Entry
        @NonNull
        public K getKey() {
            return this.f40206a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public V getValue() {
            return this.f40207b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f40206a.hashCode() ^ this.f40207b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v8) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f40206a + "=" + this.f40207b;
        }
    }

    /* JADX INFO: renamed from: s.b$d */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public c<K, V> f40210a;

        /* JADX INFO: renamed from: b */
        public boolean f40211b = true;

        public d() {
        }

        @Override // p432s.C10852b.f
        /* JADX INFO: renamed from: a */
        public void mo42764a(@NonNull c<K, V> cVar) {
            c<K, V> cVar2 = this.f40210a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f40209d;
                this.f40210a = cVar3;
                this.f40211b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f40211b) {
                this.f40211b = false;
                this.f40210a = C10852b.this.f40202a;
            } else {
                c<K, V> cVar = this.f40210a;
                this.f40210a = cVar != null ? cVar.f40208c : null;
            }
            return this.f40210a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f40211b) {
                return C10852b.this.f40202a != null;
            }
            c<K, V> cVar = this.f40210a;
            return (cVar == null || cVar.f40208c == null) ? false : true;
        }
    }

    /* JADX INFO: renamed from: s.b$e */
    public static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public c<K, V> f40213a;

        /* JADX INFO: renamed from: b */
        public c<K, V> f40214b;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f40213a = cVar2;
            this.f40214b = cVar;
        }

        @Override // p432s.C10852b.f
        /* JADX INFO: renamed from: a */
        public void mo42764a(@NonNull c<K, V> cVar) {
            if (this.f40213a == cVar && cVar == this.f40214b) {
                this.f40214b = null;
                this.f40213a = null;
            }
            c<K, V> cVar2 = this.f40213a;
            if (cVar2 == cVar) {
                this.f40213a = mo42762b(cVar2);
            }
            if (this.f40214b == cVar) {
                this.f40214b = m42767f();
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract c<K, V> mo42762b(c<K, V> cVar);

        /* JADX INFO: renamed from: d */
        public abstract c<K, V> mo42763d(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f40214b;
            this.f40214b = m42767f();
            return cVar;
        }

        /* JADX INFO: renamed from: f */
        public final c<K, V> m42767f() {
            c<K, V> cVar = this.f40214b;
            c<K, V> cVar2 = this.f40213a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return mo42763d(cVar);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f40214b != null;
        }
    }

    /* JADX INFO: renamed from: s.b$f */
    public static abstract class f<K, V> {
        /* JADX INFO: renamed from: a */
        public abstract void mo42764a(@NonNull c<K, V> cVar);
    }

    /* JADX INFO: renamed from: a */
    public Map.Entry<K, V> m42758a() {
        return this.f40202a;
    }

    /* JADX INFO: renamed from: b */
    public c<K, V> mo42754b(K k10) {
        c<K, V> cVar = this.f40202a;
        while (cVar != null && !cVar.f40206a.equals(k10)) {
            cVar = cVar.f40208c;
        }
        return cVar;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C10852b<K, V>.d m42759c() {
        C10852b<K, V>.d dVar = new d();
        this.f40204c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    /* JADX INFO: renamed from: d */
    public Map.Entry<K, V> m42760d() {
        return this.f40203b;
    }

    @NonNull
    public Iterator<Map.Entry<K, V>> descendingIterator() {
        b bVar = new b(this.f40203b, this.f40202a);
        this.f40204c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    /* JADX INFO: renamed from: e */
    public c<K, V> m42761e(@NonNull K k10, @NonNull V v8) {
        c<K, V> cVar = new c<>(k10, v8);
        this.f40205d++;
        c<K, V> cVar2 = this.f40203b;
        if (cVar2 == null) {
            this.f40202a = cVar;
            this.f40203b = cVar;
            return cVar;
        }
        cVar2.f40208c = cVar;
        cVar.f40209d = cVar2;
        this.f40203b = cVar;
        return cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10852b)) {
            return false;
        }
        C10852b c10852b = (C10852b) obj;
        if (size() != c10852b.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c10852b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public V mo42755f(@NonNull K k10, @NonNull V v8) {
        c<K, V> cVarMo42754b = mo42754b(k10);
        if (cVarMo42754b != null) {
            return cVarMo42754b.f40207b;
        }
        m42761e(k10, v8);
        return null;
    }

    /* JADX INFO: renamed from: g */
    public V mo42756g(@NonNull K k10) {
        c<K, V> cVarMo42754b = mo42754b(k10);
        if (cVarMo42754b == null) {
            return null;
        }
        this.f40205d--;
        if (!this.f40204c.isEmpty()) {
            Iterator<f<K, V>> it = this.f40204c.keySet().iterator();
            while (it.hasNext()) {
                it.next().mo42764a(cVarMo42754b);
            }
        }
        c<K, V> cVar = cVarMo42754b.f40209d;
        if (cVar != null) {
            cVar.f40208c = cVarMo42754b.f40208c;
        } else {
            this.f40202a = cVarMo42754b.f40208c;
        }
        c<K, V> cVar2 = cVarMo42754b.f40208c;
        if (cVar2 != null) {
            cVar2.f40209d = cVar;
        } else {
            this.f40203b = cVar;
        }
        cVarMo42754b.f40208c = null;
        cVarMo42754b.f40209d = null;
        return cVarMo42754b.f40207b;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f40202a, this.f40203b);
        this.f40204c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f40205d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
