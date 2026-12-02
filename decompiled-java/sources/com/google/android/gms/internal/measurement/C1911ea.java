package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ea */
/* JADX INFO: loaded from: classes.dex */
public final class C1911ea extends AbstractC1930fa {

    /* JADX INFO: renamed from: a */
    public int f8430a;

    /* JADX INFO: renamed from: b */
    public final int f8431b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC2043la f8432c;

    public C1911ea(AbstractC2043la abstractC2043la) {
        Objects.requireNonNull(abstractC2043la);
        this.f8432c = abstractC2043la;
        this.f8430a = 0;
        this.f8431b = abstractC2043la.mo10609d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8430a < this.f8431b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1968ha
    public final byte zza() {
        int i10 = this.f8430a;
        if (i10 >= this.f8431b) {
            throw new NoSuchElementException();
        }
        this.f8430a = i10 + 1;
        return this.f8432c.mo10608c(i10);
    }
}
