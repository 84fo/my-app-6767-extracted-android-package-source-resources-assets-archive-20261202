package ke;

import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: ke.v */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7152v<K, V> extends AbstractC7118e<K, V> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final transient AbstractC7150u<K, ? extends AbstractC7144r<V>> f27978a;

    /* JADX INFO: renamed from: b */
    public final transient int f27979b;

    /* JADX INFO: renamed from: ke.v$a */
    public class a extends AbstractC7159y0<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public final Iterator<? extends Map.Entry<K, ? extends AbstractC7144r<V>>> f27980a;

        /* JADX INFO: renamed from: b */
        public K f27981b = null;

        /* JADX INFO: renamed from: c */
        public Iterator<V> f27982c = C7113b0.m29644c();

        public a() {
            this.f27980a = AbstractC7152v.this.f27978a.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!this.f27982c.hasNext()) {
                Map.Entry<K, ? extends AbstractC7144r<V>> next = this.f27980a.next();
                this.f27981b = next.getKey();
                this.f27982c = next.getValue().iterator();
            }
            K k10 = this.f27981b;
            Objects.requireNonNull(k10);
            return C7121f0.m29660b(k10, this.f27982c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27982c.hasNext() || this.f27980a.hasNext();
        }
    }

    /* JADX INFO: renamed from: ke.v$b */
    public static class b<K, V> {

        /* JADX INFO: renamed from: a */
        public final Map<K, Collection<V>> f27984a = C7137n0.m29785d();

        /* JADX INFO: renamed from: b */
        public Comparator<? super K> f27985b;

        /* JADX INFO: renamed from: c */
        public Comparator<? super V> f27986c;

        /* JADX INFO: renamed from: a */
        public Collection<V> mo29895a() {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public b<K, V> m29896b(K k10, Iterable<? extends V> iterable) {
            if (k10 == null) {
                String strValueOf = String.valueOf(C7111a0.m29637c(iterable));
                throw new NullPointerException(strValueOf.length() != 0 ? "null key in entry: null=".concat(strValueOf) : new String("null key in entry: null="));
            }
            Collection<V> collection = this.f27984a.get(k10);
            if (collection != null) {
                for (V v8 : iterable) {
                    C7122g.m29667a(k10, v8);
                    collection.add(v8);
                }
            } else {
                Iterator<? extends V> it = iterable.iterator();
                if (it.hasNext()) {
                    Collection<V> collectionMo29895a = mo29895a();
                    while (it.hasNext()) {
                        V next = it.next();
                        C7122g.m29667a(k10, next);
                        collectionMo29895a.add(next);
                    }
                    this.f27984a.put(k10, collectionMo29895a);
                    return this;
                }
            }
            return this;
        }
    }

    public AbstractC7152v(AbstractC7150u<K, ? extends AbstractC7144r<V>> abstractC7150u, int i10) {
        this.f27978a = abstractC7150u;
        this.f27979b = i10;
    }

    @Override // ke.AbstractC7116d
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo29650b(Object obj, Object obj2) {
        return super.mo29650b(obj, obj2);
    }

    @Override // ke.AbstractC7116d, ke.InterfaceC7123g0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC7150u<K, Collection<V>> mo29649a() {
        return this.f27978a;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC7159y0<Map.Entry<K, V>> m29892d() {
        return new a();
    }

    /* JADX INFO: renamed from: e */
    public int m29893e() {
        return this.f27979b;
    }

    @Override // ke.AbstractC7116d
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // ke.AbstractC7116d
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // ke.AbstractC7116d
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
