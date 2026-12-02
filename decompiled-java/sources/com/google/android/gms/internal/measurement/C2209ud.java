package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ud */
/* JADX INFO: loaded from: classes.dex */
public final class C2209ud extends AbstractC2227vd {
    public C2209ud(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2227vd
    /* JADX INFO: renamed from: a */
    public final void mo11215a(Object obj, long j10, byte b) {
        if (C2245wd.f8985h) {
            C2245wd.m11390d(obj, j10, b);
        } else {
            C2245wd.m11391e(obj, j10, b);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2227vd
    /* JADX INFO: renamed from: b */
    public final boolean mo11216b(Object obj, long j10) {
        return C2245wd.f8985h ? C2245wd.m11412z(obj, j10) : C2245wd.m11382A(obj, j10);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.wd.C(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to replace arg (r3v0 'z' boolean A[IMMUTABLE_TYPE, METHOD_ARGUMENT]) for method inline: com.google.android.gms.internal.measurement.wd.C(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.AbstractC2227vd
    /* JADX INFO: renamed from: c */
    public final void mo11217c(Object obj, long j10, boolean z10) {
        if (C2245wd.f8985h) {
            C2245wd.m11390d(obj, j10, z10 ? (byte) 1 : (byte) 0);
        } else {
            C2245wd.m11384C(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2227vd
    /* JADX INFO: renamed from: d */
    public final float mo11218d(Object obj, long j10) {
        return Float.intBitsToFloat(this.f8960a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2227vd
    /* JADX INFO: renamed from: e */
    public final void mo11219e(Object obj, long j10, float f10) {
        this.f8960a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2227vd
    /* JADX INFO: renamed from: f */
    public final double mo11220f(Object obj, long j10) {
        return Double.longBitsToDouble(this.f8960a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2227vd
    /* JADX INFO: renamed from: g */
    public final void mo11221g(Object obj, long j10, double d10) {
        this.f8960a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }
}
