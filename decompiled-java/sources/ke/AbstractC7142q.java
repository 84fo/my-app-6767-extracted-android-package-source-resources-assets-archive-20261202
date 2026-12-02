package ke;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: ke.q */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7142q<K, V> extends AbstractC7150u<K, V> implements Map {

    /* JADX INFO: renamed from: ke.q$a */
    public static final class a<K, V> extends AbstractC7150u.a<K, V> {
        @Override // ke.AbstractC7150u.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public AbstractC7142q<K, V> mo29802a() {
            return mo29803c();
        }

        @Override // ke.AbstractC7150u.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public AbstractC7142q<K, V> mo29803c() {
            int i10 = this.f27971c;
            if (i10 == 0) {
                return AbstractC7142q.m29797s();
            }
            if (this.f27969a != null) {
                if (this.f27972d) {
                    this.f27970b = Arrays.copyOf(this.f27970b, i10 * 2);
                }
                AbstractC7150u.a.m29886j(this.f27970b, this.f27971c, this.f27969a);
            }
            this.f27972d = true;
            return new C7139o0(this.f27970b, this.f27971c);
        }

        @Override // ke.AbstractC7150u.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public a<K, V> mo29804f(K k10, V v8) {
            super.mo29804f(k10, v8);
            return this;
        }

        @Override // ke.AbstractC7150u.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public a<K, V> mo29805g(Map.Entry<? extends K, ? extends V> entry) {
            super.mo29805g(entry);
            return this;
        }

        @Override // ke.AbstractC7150u.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a<K, V> mo29806h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            super.mo29806h(iterable);
            return this;
        }

        @Override // ke.AbstractC7150u.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a<K, V> mo29807i(Map<? extends K, ? extends V> map) {
            super.mo29807i(map);
            return this;
        }
    }

    /* JADX INFO: renamed from: s */
    public static <K, V> AbstractC7142q<K, V> m29797s() {
        return C7139o0.f27916j;
    }

    @Override // ke.AbstractC7150u
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final AbstractC7154w<V> mo29798f() {
        throw new AssertionError("should never be called");
    }

    /* JADX INFO: renamed from: r */
    public abstract AbstractC7142q<V, K> mo29788r();

    @Override // ke.AbstractC7150u, java.util.Map
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public AbstractC7154w<V> values() {
        return mo29788r().keySet();
    }
}
