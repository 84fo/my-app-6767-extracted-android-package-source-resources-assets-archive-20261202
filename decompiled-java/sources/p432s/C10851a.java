package p432s;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: s.a */
/* JADX INFO: loaded from: classes.dex */
public class C10851a<K, V> extends C10852b<K, V> {

    /* JADX INFO: renamed from: e */
    public final HashMap<K, C10852b.c<K, V>> f40201e = new HashMap<>();

    @Override // p432s.C10852b
    /* JADX INFO: renamed from: b */
    public C10852b.c<K, V> mo42754b(K k10) {
        return this.f40201e.get(k10);
    }

    public boolean contains(K k10) {
        return this.f40201e.containsKey(k10);
    }

    @Override // p432s.C10852b
    /* JADX INFO: renamed from: f */
    public V mo42755f(@NonNull K k10, @NonNull V v8) {
        C10852b.c<K, V> cVarMo42754b = mo42754b(k10);
        if (cVarMo42754b != null) {
            return cVarMo42754b.f40207b;
        }
        this.f40201e.put(k10, m42761e(k10, v8));
        return null;
    }

    @Override // p432s.C10852b
    /* JADX INFO: renamed from: g */
    public V mo42756g(@NonNull K k10) {
        V v8 = (V) super.mo42756g(k10);
        this.f40201e.remove(k10);
        return v8;
    }

    /* JADX INFO: renamed from: h */
    public Map.Entry<K, V> m42757h(K k10) {
        if (contains(k10)) {
            return this.f40201e.get(k10).f40209d;
        }
        return null;
    }
}
