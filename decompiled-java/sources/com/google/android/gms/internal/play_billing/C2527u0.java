package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2527u0 extends AbstractC2363f1 {

    /* JADX INFO: renamed from: a */
    public final Object f9565a;

    /* JADX INFO: renamed from: b */
    public boolean f9566b;

    public C2527u0(Object obj) {
        this.f9565a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f9566b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f9566b) {
            throw new NoSuchElementException();
        }
        this.f9566b = true;
        return this.f9565a;
    }
}
