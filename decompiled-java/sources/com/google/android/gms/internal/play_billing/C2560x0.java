package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2560x0 extends AbstractC2450n0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2571y0 f9582c;

    public C2560x0(C2571y0 c2571y0) {
        Objects.requireNonNull(c2571y0);
        this.f9582c = c2571y0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: e */
    public final boolean mo11548e() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        C2571y0 c2571y0 = this.f9582c;
        C2559x.m12194a(i10, c2571y0.f9591e, "index");
        int i11 = i10 + i10;
        Object obj = c2571y0.f9590d[i11];
        Objects.requireNonNull(obj);
        Object obj2 = c2571y0.f9590d[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9582c.f9591e;
    }
}
