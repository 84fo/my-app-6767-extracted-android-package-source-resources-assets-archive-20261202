package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.zb */
/* JADX INFO: loaded from: classes.dex */
public final class C2297zb implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f9059a;

    public C2297zb(Iterator it) {
        this.f9059a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9059a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f9059a.next();
        return entry.getValue() instanceof C1837ac ? new C2279yb(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f9059a.remove();
    }
}
