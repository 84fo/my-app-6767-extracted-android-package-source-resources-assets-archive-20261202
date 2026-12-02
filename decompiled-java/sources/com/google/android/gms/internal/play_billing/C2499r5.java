package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2499r5 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final C2499r5 f9383b;

    /* JADX INFO: renamed from: a */
    public boolean f9384a;

    static {
        C2499r5 c2499r5 = new C2499r5();
        f9383b = c2499r5;
        c2499r5.f9384a = false;
    }

    public C2499r5() {
        this.f9384a = true;
    }

    /* JADX INFO: renamed from: a */
    public static C2499r5 m12076a() {
        return f9383b;
    }

    /* JADX INFO: renamed from: i */
    public static int m12077i(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC2542v4) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM12237b = C2586z4.m12237b(length, bArr, 0, length);
        if (iM12237b == 0) {
            return 1;
        }
        return iM12237b;
    }

    /* JADX INFO: renamed from: b */
    public final C2499r5 m12078b() {
        return isEmpty() ? new C2499r5() : new C2499r5(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m12079c() {
        this.f9384a = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m12082k();
        super.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m12080e(C2499r5 c2499r5) {
        m12082k();
        if (c2499r5.isEmpty()) {
            return;
        }
        putAll(c2499r5);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12081f() {
        return this.f9384a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int iM12077i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM12077i += m12077i(entry.getValue()) ^ m12077i(entry.getKey());
        }
        return iM12077i;
    }

    /* JADX INFO: renamed from: k */
    public final void m12082k() {
        if (!this.f9384a) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m12082k();
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m12082k();
        for (Object obj : map.keySet()) {
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m12082k();
        return super.remove(obj);
    }

    public C2499r5(Map map) {
        super(map);
        this.f9384a = true;
    }
}
