package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1900e implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f8422a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1919f f8423b;

    public C1900e(C1919f c1919f) {
        Objects.requireNonNull(c1919f);
        this.f8423b = c1919f;
        this.f8422a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8422a < this.f8423b.m10514j();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        C1919f c1919f = this.f8423b;
        if (this.f8422a < c1919f.m10514j()) {
            int i10 = this.f8422a;
            this.f8422a = i10 + 1;
            return c1919f.m10516m(i10);
        }
        int i11 = this.f8422a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 21);
        sb2.append("Out of bounds index: ");
        sb2.append(i11);
        throw new NoSuchElementException(sb2.toString());
    }
}
