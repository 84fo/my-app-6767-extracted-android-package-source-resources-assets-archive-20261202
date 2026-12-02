package com.google.android.gms.internal.play_billing;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2428l0 extends AbstractC2450n0 {

    /* JADX INFO: renamed from: c */
    public final transient int f9262c;

    /* JADX INFO: renamed from: d */
    public final transient int f9263d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC2450n0 f9264e;

    public C2428l0(AbstractC2450n0 abstractC2450n0, int i10, int i11) {
        Objects.requireNonNull(abstractC2450n0);
        this.f9264e = abstractC2450n0;
        this.f9262c = i10;
        this.f9263d = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: b */
    public final int mo11704b() {
        return this.f9264e.mo11705c() + this.f9262c + this.f9263d;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: c */
    public final int mo11705c() {
        return this.f9264e.mo11705c() + this.f9262c;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: e */
    public final boolean mo11548e() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: f */
    public final Object[] mo11706f() {
        return this.f9264e.mo11706f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2450n0
    /* JADX INFO: renamed from: g */
    public final AbstractC2450n0 subList(int i10, int i11) {
        C2559x.m12197d(i10, i11, this.f9263d);
        int i12 = this.f9262c;
        return this.f9264e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2559x.m12194a(i10, this.f9263d, "index");
        return this.f9264e.get(i10 + this.f9262c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9263d;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2450n0, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
