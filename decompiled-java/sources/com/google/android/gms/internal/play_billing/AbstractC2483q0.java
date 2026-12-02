package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2483q0 implements Map, Serializable {

    /* JADX INFO: renamed from: a */
    public transient AbstractC2505s0 f9363a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC2505s0 f9364b;

    /* JADX INFO: renamed from: c */
    public transient AbstractC2406j0 f9365c;

    /* JADX INFO: renamed from: c */
    public static AbstractC2483q0 m12058c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        C2362f0.m11779a("com.android.vending.billing.PURCHASES_UPDATED", obj2);
        C2362f0.m11779a("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", obj4);
        C2362f0.m11779a("com.android.vending.billing.ALTERNATIVE_BILLING", obj6);
        return C2319b1.m11651g(3, new Object[]{"com.android.vending.billing.PURCHASES_UPDATED", obj2, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", obj4, "com.android.vending.billing.ALTERNATIVE_BILLING", obj6}, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC2406j0 mo11652a();

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AbstractC2406j0 values() {
        AbstractC2406j0 abstractC2406j0 = this.f9365c;
        if (abstractC2406j0 != null) {
            return abstractC2406j0;
        }
        AbstractC2406j0 abstractC2406j0Mo11652a = mo11652a();
        this.f9365c = abstractC2406j0Mo11652a;
        return abstractC2406j0Mo11652a;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC2505s0 mo11653d();

    /* JADX INFO: renamed from: e */
    public abstract AbstractC2505s0 mo11654e();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final AbstractC2505s0 entrySet() {
        AbstractC2505s0 abstractC2505s0 = this.f9363a;
        if (abstractC2505s0 != null) {
            return abstractC2505s0;
        }
        AbstractC2505s0 abstractC2505s0Mo11653d = mo11653d();
        this.f9363a = abstractC2505s0Mo11653d;
        return abstractC2505s0Mo11653d;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return C2341d1.m11733a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        AbstractC2505s0 abstractC2505s0 = this.f9364b;
        if (abstractC2505s0 != null) {
            return abstractC2505s0;
        }
        AbstractC2505s0 abstractC2505s0Mo11654e = mo11654e();
        this.f9364b = abstractC2505s0Mo11654e;
        return abstractC2505s0Mo11654e;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException("size cannot be negative but was: " + size);
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }
}
