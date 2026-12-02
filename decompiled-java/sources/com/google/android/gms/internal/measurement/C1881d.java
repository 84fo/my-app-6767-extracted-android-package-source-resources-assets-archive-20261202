package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1881d implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterator f8405a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Iterator f8406b;

    public C1881d(C1919f c1919f, Iterator it, Iterator it2) {
        this.f8405a = it;
        this.f8406b = it2;
        Objects.requireNonNull(c1919f);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f8405a.hasNext()) {
            return true;
        }
        return this.f8406b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f8405a;
        if (it.hasNext()) {
            return new C2195u(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f8406b;
        if (it2.hasNext()) {
            return new C2195u((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
