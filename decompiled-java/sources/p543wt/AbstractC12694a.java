package p543wt;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: wt.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC12694a<K, V, V2> implements InterfaceC12697d<Map<K, V2>> {

    /* JADX INFO: renamed from: a */
    public final Map<K, InterfaceC12702i<V>> f46242a;

    /* JADX INFO: renamed from: wt.a$a */
    public static abstract class a<K, V, V2> {

        /* JADX INFO: renamed from: a */
        public final LinkedHashMap<K, InterfaceC12702i<V>> f46243a;

        public a(int i10) {
            this.f46243a = C12695b.m48397c(i10);
        }

        /* JADX INFO: renamed from: a */
        public a<K, V, V2> m48394a(K k10, InterfaceC12702i<V> interfaceC12702i) {
            this.f46243a.put((K) C12701h.m48413c(k10, "key"), (InterfaceC12702i) C12701h.m48413c(interfaceC12702i, "provider"));
            return this;
        }
    }

    public AbstractC12694a(Map<K, InterfaceC12702i<V>> map) {
        this.f46242a = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public final Map<K, InterfaceC12702i<V>> m48393a() {
        return this.f46242a;
    }
}
