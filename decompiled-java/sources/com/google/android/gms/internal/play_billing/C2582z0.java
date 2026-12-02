package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2582z0 extends AbstractC2505s0 {

    /* JADX INFO: renamed from: c */
    public final transient AbstractC2483q0 f9599c;

    /* JADX INFO: renamed from: d */
    public final transient AbstractC2450n0 f9600d;

    public C2582z0(AbstractC2483q0 abstractC2483q0, AbstractC2450n0 abstractC2450n0) {
        this.f9599c = abstractC2483q0;
        this.f9600d = abstractC2450n0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: a */
    public final int mo11703a(Object[] objArr, int i10) {
        return this.f9600d.mo11703a(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f9599c.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2505s0, com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: d */
    public final AbstractC2450n0 mo11755d() {
        return this.f9600d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f9600d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9599c.size();
    }
}
