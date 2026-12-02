package com.google.android.gms.internal.play_billing;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2423k6 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final Comparable f9240a;

    /* JADX INFO: renamed from: b */
    public Object f9241b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2478p6 f9242c;

    public C2423k6(C2478p6 c2478p6, Comparable comparable, Object obj) {
        Objects.requireNonNull(c2478p6);
        this.f9242c = c2478p6;
        this.f9240a = comparable;
        this.f9241b = obj;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m11909b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: a */
    public final Comparable m11910a() {
        return this.f9240a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f9240a.compareTo(((C2423k6) obj).f9240a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return m11909b(this.f9240a, entry.getKey()) && m11909b(this.f9241b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f9240a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f9241b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f9240a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f9241b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f9242c.m12041o();
        Object obj2 = this.f9241b;
        this.f9241b = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f9240a) + "=" + String.valueOf(this.f9241b);
    }
}
