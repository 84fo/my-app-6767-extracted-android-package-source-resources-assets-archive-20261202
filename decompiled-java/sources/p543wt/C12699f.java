package p543wt;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: wt.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C12699f<K, V> {

    /* JADX INFO: renamed from: a */
    public final Map<K, V> f46249a;

    public C12699f(int i10) {
        this.f46249a = C12695b.m48397c(i10);
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> C12699f<K, V> m48404b(int i10) {
        return new C12699f<>(i10);
    }

    /* JADX INFO: renamed from: a */
    public Map<K, V> m48405a() {
        return this.f46249a.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f46249a);
    }

    /* JADX INFO: renamed from: c */
    public C12699f<K, V> m48406c(K k10, V v8) {
        this.f46249a.put(k10, v8);
        return this;
    }
}
