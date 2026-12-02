package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2323b5 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f9097a;

    public C2323b5(Iterator it) {
        this.f9097a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9097a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f9097a.next();
        return entry.getValue() instanceof C2345d5 ? new C2312a5(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f9097a.remove();
    }
}
