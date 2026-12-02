package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.jd */
/* JADX INFO: loaded from: classes.dex */
public final class C2008jd implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f8525a;

    /* JADX INFO: renamed from: b */
    public boolean f8526b;

    /* JADX INFO: renamed from: c */
    public Iterator f8527c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2046ld f8528d;

    public /* synthetic */ C2008jd(C2046ld c2046ld, byte[] bArr) {
        Objects.requireNonNull(c2046ld);
        this.f8528d = c2046ld;
        this.f8525a = -1;
    }

    /* JADX INFO: renamed from: b */
    public final Iterator m10729b() {
        if (this.f8527c == null) {
            this.f8527c = this.f8528d.m10921k().entrySet().iterator();
        }
        return this.f8527c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f8525a + 1;
        C2046ld c2046ld = this.f8528d;
        if (i10 >= c2046ld.m10920j()) {
            return !c2046ld.m10921k().isEmpty() && m10729b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f8526b = true;
        int i10 = this.f8525a + 1;
        this.f8525a = i10;
        C2046ld c2046ld = this.f8528d;
        return i10 < c2046ld.m10920j() ? (C1990id) c2046ld.m10919i()[i10] : (Map.Entry) m10729b().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f8526b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f8526b = false;
        C2046ld c2046ld = this.f8528d;
        c2046ld.m10918h();
        int i10 = this.f8525a;
        if (i10 >= c2046ld.m10920j()) {
            m10729b().remove();
        } else {
            this.f8525a = i10 - 1;
            c2046ld.m10917g(i10);
        }
    }
}
