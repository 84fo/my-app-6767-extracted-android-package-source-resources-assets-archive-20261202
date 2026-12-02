package p543wt;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: wt.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C12700g<K, V> extends AbstractC12694a<K, V, V> {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC12702i<Map<Object, Object>> f46250b = C12698e.m48403a(Collections.EMPTY_MAP);

    /* JADX INFO: renamed from: wt.g$b */
    public static final class b<K, V> extends AbstractC12694a.a<K, V, V> {
        /* JADX INFO: renamed from: b */
        public C12700g<K, V> m48409b() {
            return new C12700g<>(this.f46243a);
        }

        /* JADX INFO: renamed from: c */
        public b<K, V> m48410c(K k10, InterfaceC12702i<V> interfaceC12702i) {
            super.m48394a(k10, interfaceC12702i);
            return this;
        }

        public b(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> b<K, V> m48407b(int i10) {
        return new b<>(i10);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Map<K, V> get() {
        LinkedHashMap linkedHashMapM48397c = C12695b.m48397c(m48393a().size());
        for (Map.Entry<K, InterfaceC12702i<V>> entry : m48393a().entrySet()) {
            linkedHashMapM48397c.put(entry.getKey(), entry.getValue().get());
        }
        return Collections.unmodifiableMap(linkedHashMapM48397c);
    }

    public C12700g(Map<K, InterfaceC12702i<V>> map) {
        super(map);
    }
}
