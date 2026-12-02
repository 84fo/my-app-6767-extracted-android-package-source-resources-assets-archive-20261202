package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s */
/* JADX INFO: loaded from: classes.dex */
public final class C2159s implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f8866a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2195u f8867b;

    public C2159s(C2195u c2195u) {
        Objects.requireNonNull(c2195u);
        this.f8867b = c2195u;
        this.f8866a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8866a < this.f8867b.m11227b().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String strM11227b = this.f8867b.m11227b();
        int i10 = this.f8866a;
        if (i10 >= strM11227b.length()) {
            throw new NoSuchElementException();
        }
        this.f8866a = i10 + 1;
        return new C2195u(String.valueOf(i10));
    }
}
