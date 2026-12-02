package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.id */
/* JADX INFO: loaded from: classes.dex */
public final class C1990id implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final Comparable f8504a;

    /* JADX INFO: renamed from: b */
    public Object f8505b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2046ld f8506c;

    public C1990id(C2046ld c2046ld, Comparable comparable, Object obj) {
        Objects.requireNonNull(c2046ld);
        this.f8506c = c2046ld;
        this.f8504a = comparable;
        this.f8505b = obj;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m10673b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: a */
    public final Comparable m10674a() {
        return this.f8504a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f8504a.compareTo(((C1990id) obj).f8504a);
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
        return m10673b(this.f8504a, entry.getKey()) && m10673b(this.f8505b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f8504a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f8505b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f8504a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f8505b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f8506c.m10918h();
        Object obj2 = this.f8505b;
        this.f8505b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f8504a);
        String strValueOf2 = String.valueOf(this.f8505b);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append("=");
        sb2.append(strValueOf2);
        return sb2.toString();
    }
}
