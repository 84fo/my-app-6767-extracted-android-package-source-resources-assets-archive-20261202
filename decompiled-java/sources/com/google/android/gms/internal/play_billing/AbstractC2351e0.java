package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2351e0 extends AbstractC2374g1 {

    /* JADX INFO: renamed from: a */
    public final int f9123a;

    /* JADX INFO: renamed from: b */
    public int f9124b;

    public AbstractC2351e0(int i10, int i11) {
        C2559x.m12195b(i11, i10, "index");
        this.f9123a = i10;
        this.f9124b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo11754a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f9124b < this.f9123a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f9124b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f9124b;
        this.f9124b = i10 + 1;
        return mo11754a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f9124b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f9124b - 1;
        this.f9124b = i10;
        return mo11754a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f9124b - 1;
    }
}
