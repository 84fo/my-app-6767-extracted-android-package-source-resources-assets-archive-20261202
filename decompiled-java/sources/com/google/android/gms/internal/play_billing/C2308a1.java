package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2308a1 extends AbstractC2450n0 {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f9066c;

    /* JADX INFO: renamed from: d */
    public final transient int f9067d;

    /* JADX INFO: renamed from: e */
    public final transient int f9068e;

    public C2308a1(Object[] objArr, int i10, int i11) {
        this.f9066c = objArr;
        this.f9067d = i10;
        this.f9068e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: e */
    public final boolean mo11548e() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2559x.m12194a(i10, this.f9068e, "index");
        Object obj = this.f9066c[i10 + i10 + this.f9067d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9068e;
    }
}
