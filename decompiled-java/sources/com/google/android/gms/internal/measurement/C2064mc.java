package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.mc */
/* JADX INFO: loaded from: classes.dex */
public final class C2064mc extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final C2064mc f8589b;

    /* JADX INFO: renamed from: a */
    public boolean f8590a;

    static {
        C2064mc c2064mc = new C2064mc();
        f8589b = c2064mc;
        c2064mc.f8590a = false;
    }

    public C2064mc() {
        this.f8590a = true;
    }

    /* JADX INFO: renamed from: a */
    public static C2064mc m10997a() {
        return f8589b;
    }

    /* JADX INFO: renamed from: i */
    public static int m10998i(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC2099ob) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM11253c = C2207ub.m11253c(length, bArr, 0, length);
        if (iM11253c == 0) {
            return 1;
        }
        return iM11253c;
    }

    /* JADX INFO: renamed from: b */
    public final void m10999b(C2064mc c2064mc) {
        m11003k();
        if (c2064mc.isEmpty()) {
            return;
        }
        putAll(c2064mc);
    }

    /* JADX INFO: renamed from: c */
    public final C2064mc m11000c() {
        return isEmpty() ? new C2064mc() : new C2064mc(this);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m11003k();
        super.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m11001e() {
        this.f8590a = false;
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
    public final boolean m11002f() {
        return this.f8590a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int iM10998i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM10998i += m10998i(entry.getValue()) ^ m10998i(entry.getKey());
        }
        return iM10998i;
    }

    /* JADX INFO: renamed from: k */
    public final void m11003k() {
        if (!this.f8590a) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m11003k();
        Charset charset = C2207ub.f8933a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m11003k();
        for (Object obj : map.keySet()) {
            Charset charset = C2207ub.f8933a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m11003k();
        return super.remove(obj);
    }

    public C2064mc(Map map) {
        super(map);
        this.f8590a = true;
    }
}
