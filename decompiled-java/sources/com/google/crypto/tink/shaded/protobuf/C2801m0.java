package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2801m0<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b */
    public static final C2801m0<?, ?> f11018b;

    /* JADX INFO: renamed from: a */
    public boolean f11019a;

    static {
        C2801m0<?, ?> c2801m0 = new C2801m0<>();
        f11018b = c2801m0;
        c2801m0.m14337o();
    }

    public C2801m0() {
        this.f11019a = true;
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> int m14329a(Map<K, V> map) {
        int iM14330b = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iM14330b += m14330b(entry.getValue()) ^ m14330b(entry.getKey());
        }
        return iM14330b;
    }

    /* JADX INFO: renamed from: b */
    public static int m14330b(Object obj) {
        if (obj instanceof byte[]) {
            return C2765a0.m13739d((byte[]) obj);
        }
        if (obj instanceof C2765a0.c) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: c */
    public static void m14331c(Map<?, ?> map) {
        for (Object obj : map.keySet()) {
            C2765a0.m13736a(obj);
            C2765a0.m13736a(map.get(obj));
        }
    }

    /* JADX INFO: renamed from: e */
    public static <K, V> C2801m0<K, V> m14332e() {
        return (C2801m0<K, V>) f11018b;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m14333i(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: k */
    public static <K, V> boolean m14334k(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m14333i(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m14335f();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m14334k(this, (Map) obj);
    }

    /* JADX INFO: renamed from: f */
    public final void m14335f() {
        if (!m14336l()) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m14329a(this);
    }

    /* JADX INFO: renamed from: l */
    public boolean m14336l() {
        return this.f11019a;
    }

    /* JADX INFO: renamed from: o */
    public void m14337o() {
        this.f11019a = false;
    }

    /* JADX INFO: renamed from: p */
    public void m14338p(C2801m0<K, V> c2801m0) {
        m14335f();
        if (c2801m0.isEmpty()) {
            return;
        }
        putAll(c2801m0);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k10, V v8) {
        m14335f();
        C2765a0.m13736a(k10);
        C2765a0.m13736a(v8);
        return (V) super.put(k10, v8);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m14335f();
        m14331c(map);
        super.putAll(map);
    }

    /* JADX INFO: renamed from: r */
    public C2801m0<K, V> m14339r() {
        return isEmpty() ? new C2801m0<>() : new C2801m0<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m14335f();
        return (V) super.remove(obj);
    }

    public C2801m0(Map<K, V> map) {
        super(map);
        this.f11019a = true;
    }
}
