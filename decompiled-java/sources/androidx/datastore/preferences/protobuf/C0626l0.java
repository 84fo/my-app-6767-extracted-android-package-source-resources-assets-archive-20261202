package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0626l0<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b */
    public static final C0626l0<?, ?> f2638b;

    /* JADX INFO: renamed from: a */
    public boolean f2639a;

    static {
        C0626l0<?, ?> c0626l0 = new C0626l0<>();
        f2638b = c0626l0;
        c0626l0.m3109o();
    }

    public C0626l0() {
        this.f2639a = true;
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> int m3101a(Map<K, V> map) {
        int iM3102b = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iM3102b += m3102b(entry.getValue()) ^ m3102b(entry.getKey());
        }
        return iM3102b;
    }

    /* JADX INFO: renamed from: b */
    public static int m3102b(Object obj) {
        if (obj instanceof byte[]) {
            return C0662z.m3478d((byte[]) obj);
        }
        if (obj instanceof C0662z.a) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: c */
    public static void m3103c(Map<?, ?> map) {
        for (Object obj : map.keySet()) {
            C0662z.m3475a(obj);
            C0662z.m3475a(map.get(obj));
        }
    }

    /* JADX INFO: renamed from: e */
    public static <K, V> C0626l0<K, V> m3104e() {
        return (C0626l0<K, V>) f2638b;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m3105i(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: k */
    public static <K, V> boolean m3106k(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m3105i(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m3107f();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m3106k(this, (Map) obj);
    }

    /* JADX INFO: renamed from: f */
    public final void m3107f() {
        if (!m3108l()) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m3101a(this);
    }

    /* JADX INFO: renamed from: l */
    public boolean m3108l() {
        return this.f2639a;
    }

    /* JADX INFO: renamed from: o */
    public void m3109o() {
        this.f2639a = false;
    }

    /* JADX INFO: renamed from: p */
    public void m3110p(C0626l0<K, V> c0626l0) {
        m3107f();
        if (c0626l0.isEmpty()) {
            return;
        }
        putAll(c0626l0);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k10, V v8) {
        m3107f();
        C0662z.m3475a(k10);
        C0662z.m3475a(v8);
        return (V) super.put(k10, v8);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m3107f();
        m3103c(map);
        super.putAll(map);
    }

    /* JADX INFO: renamed from: r */
    public C0626l0<K, V> m3111r() {
        return isEmpty() ? new C0626l0<>() : new C0626l0<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m3107f();
        return (V) super.remove(obj);
    }

    public C0626l0(Map<K, V> map) {
        super(map);
        this.f2639a = true;
    }
}
