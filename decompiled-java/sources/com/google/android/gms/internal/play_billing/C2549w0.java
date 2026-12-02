package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2549w0 extends AbstractC2450n0 {

    /* JADX INFO: renamed from: e */
    public static final AbstractC2450n0 f9577e = new C2549w0(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f9578c;

    /* JADX INFO: renamed from: d */
    public final transient int f9579d;

    public C2549w0(Object[] objArr, int i10) {
        this.f9578c = objArr;
        this.f9579d = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2450n0, com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: a */
    public final int mo11703a(Object[] objArr, int i10) {
        Object[] objArr2 = this.f9578c;
        int i11 = this.f9579d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: b */
    public final int mo11704b() {
        return this.f9579d;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: c */
    public final int mo11705c() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: e */
    public final boolean mo11548e() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2406j0
    /* JADX INFO: renamed from: f */
    public final Object[] mo11706f() {
        return this.f9578c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2559x.m12194a(i10, this.f9579d, "index");
        Object obj = this.f9578c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9579d;
    }
}
