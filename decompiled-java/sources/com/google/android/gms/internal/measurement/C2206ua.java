package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ua */
/* JADX INFO: loaded from: classes.dex */
public final class C2206ua {

    /* JADX INFO: renamed from: a */
    public final Object f8931a;

    /* JADX INFO: renamed from: b */
    public final int f8932b;

    public C2206ua(Object obj, int i10) {
        this.f8931a = obj;
        this.f8932b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2206ua)) {
            return false;
        }
        C2206ua c2206ua = (C2206ua) obj;
        return this.f8931a == c2206ua.f8931a && this.f8932b == c2206ua.f8932b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f8931a) * 65535) + this.f8932b;
    }
}
