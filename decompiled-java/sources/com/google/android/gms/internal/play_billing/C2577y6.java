package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2577y6 extends AbstractC2588z6 {
    public C2577y6(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2588z6
    /* JADX INFO: renamed from: a */
    public final double mo12205a(Object obj, long j10) {
        return Double.longBitsToDouble(this.f9604a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2588z6
    /* JADX INFO: renamed from: b */
    public final float mo12206b(Object obj, long j10) {
        return Float.intBitsToFloat(this.f9604a.getInt(obj, j10));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.play_billing.a7.m(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.play_billing.a7.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z10' boolean)' in method call: com.google.android.gms.internal.play_billing.a7.m(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z10' boolean)' in method call: com.google.android.gms.internal.play_billing.a7.n(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.play_billing.AbstractC2588z6
    /* JADX INFO: renamed from: c */
    public final void mo12207c(Object obj, long j10, boolean z10) {
        if (C2314a7.f9091g) {
            C2314a7.m11628m(obj, j10, z10);
        } else {
            C2314a7.m11629n(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2588z6
    /* JADX INFO: renamed from: d */
    public final void mo12208d(Object obj, long j10, byte b) {
        if (C2314a7.f9091g) {
            C2314a7.m11618c(obj, j10, b);
        } else {
            C2314a7.m11619d(obj, j10, b);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2588z6
    /* JADX INFO: renamed from: e */
    public final void mo12209e(Object obj, long j10, double d10) {
        this.f9604a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2588z6
    /* JADX INFO: renamed from: f */
    public final void mo12210f(Object obj, long j10, float f10) {
        this.f9604a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2588z6
    /* JADX INFO: renamed from: g */
    public final boolean mo12211g(Object obj, long j10) {
        return C2314a7.f9091g ? C2314a7.m11639x(obj, j10) : C2314a7.m11640y(obj, j10);
    }
}
