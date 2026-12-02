package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2352e1 extends AbstractC2505s0 {

    /* JADX INFO: renamed from: c */
    public final transient Object f9125c;

    public C2352e1(Object obj) {
        obj.getClass();
        this.f9125c = obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: a */
    public final int mo11703a(Object[] objArr, int i10) {
        objArr[0] = this.f9125c;
        return 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f9125c.equals(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2505s0, com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: d */
    public final AbstractC2450n0 mo11755d() {
        return AbstractC2450n0.m11979l(this.f9125c);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2505s0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f9125c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new C2527u0(this.f9125c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f9125c.toString() + "]";
    }
}
