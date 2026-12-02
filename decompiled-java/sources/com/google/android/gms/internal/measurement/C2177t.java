package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2177t implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f8899a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2195u f8900b;

    public C2177t(C2195u c2195u) {
        Objects.requireNonNull(c2195u);
        this.f8900b = c2195u;
        this.f8899a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8899a < this.f8900b.m11227b().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        C2195u c2195u = this.f8900b;
        String strM11227b = c2195u.m11227b();
        int i10 = this.f8899a;
        if (i10 >= strM11227b.length()) {
            throw new NoSuchElementException();
        }
        this.f8899a = i10 + 1;
        return new C2195u(String.valueOf(c2195u.m11227b().charAt(i10)));
    }
}
