package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2032l implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterator f8546a;

    public C2032l(Iterator it) {
        this.f8546a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8546a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new C2195u((String) this.f8546a.next());
    }
}
