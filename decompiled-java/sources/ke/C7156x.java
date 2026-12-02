package ke;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: renamed from: ke.x */
/* JADX INFO: loaded from: classes2.dex */
public class C7156x<K, V> extends AbstractC7152v<K, V> implements InterfaceC7123g0 {

    /* JADX INFO: renamed from: c */
    public final transient AbstractC7154w<V> f27988c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC7154w<Map.Entry<K, V>> f27989d;

    /* JADX INFO: renamed from: ke.x$a */
    public static final class a<K, V> extends AbstractC7152v.b<K, V> {
        @Override // ke.AbstractC7152v.b
        /* JADX INFO: renamed from: a */
        public Collection<V> mo29895a() {
            return C7137n0.m29784c();
        }

        /* JADX INFO: renamed from: c */
        public C7156x<K, V> m29914c() {
            Collection collectionEntrySet = this.f27984a.entrySet();
            Comparator<? super K> comparator = this.f27985b;
            if (comparator != null) {
                collectionEntrySet = AbstractC7135m0.m29777a(comparator).m29780d().m29779b(collectionEntrySet);
            }
            return C7156x.m29910i(collectionEntrySet, this.f27986c);
        }

        /* JADX INFO: renamed from: d */
        public a<K, V> m29915d(K k10, Iterable<? extends V> iterable) {
            super.m29896b(k10, iterable);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a<K, V> m29916e(K k10, V... vArr) {
            return m29915d(k10, Arrays.asList(vArr));
        }
    }

    /* JADX INFO: renamed from: ke.x$b */
    public static final class b<K, V> extends AbstractC7154w<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c */
        public final transient C7156x<K, V> f27990c;

        public b(C7156x<K, V> c7156x) {
            this.f27990c = c7156x;
        }

        @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f27990c.mo29650b(entry.getKey(), entry.getValue());
        }

        @Override // ke.AbstractC7144r
        /* JADX INFO: renamed from: f */
        public boolean mo29796f() {
            return false;
        }

        @Override // ke.AbstractC7144r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: g */
        public AbstractC7159y0<Map.Entry<K, V>> iterator() {
            return this.f27990c.m29892d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f27990c.m29893e();
        }
    }

    public C7156x(AbstractC7150u<K, AbstractC7154w<V>> abstractC7150u, int i10, Comparator<? super V> comparator) {
        super(abstractC7150u, i10);
        this.f27988c = m29909g(comparator);
    }

    /* JADX INFO: renamed from: f */
    public static <K, V> a<K, V> m29908f() {
        return new a<>();
    }

    /* JADX INFO: renamed from: g */
    public static <V> AbstractC7154w<V> m29909g(Comparator<? super V> comparator) {
        return comparator == null ? AbstractC7154w.m29901q() : AbstractC7158y.m29920F(comparator);
    }

    /* JADX INFO: renamed from: i */
    public static <K, V> C7156x<K, V> m29910i(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return m29911j();
        }
        AbstractC7150u.a aVar = new AbstractC7150u.a(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            AbstractC7154w abstractC7154wM29912k = m29912k(comparator, entry.getValue());
            if (!abstractC7154wM29912k.isEmpty()) {
                aVar.mo29804f(key, abstractC7154wM29912k);
                size += abstractC7154wM29912k.size();
            }
        }
        return new C7156x<>(aVar.mo29803c(), size, comparator);
    }

    /* JADX INFO: renamed from: j */
    public static <K, V> C7156x<K, V> m29911j() {
        return C7136n.f27915e;
    }

    /* JADX INFO: renamed from: k */
    public static <V> AbstractC7154w<V> m29912k(Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? AbstractC7154w.m29899j(collection) : AbstractC7158y.m29919C(comparator, collection);
    }

    /* JADX INFO: renamed from: h */
    public AbstractC7154w<Map.Entry<K, V>> m29913h() {
        AbstractC7154w<Map.Entry<K, V>> abstractC7154w = this.f27989d;
        if (abstractC7154w != null) {
            return abstractC7154w;
        }
        b bVar = new b(this);
        this.f27989d = bVar;
        return bVar;
    }
}
