package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.vd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2227vd {

    /* JADX INFO: renamed from: a */
    public final Unsafe f8960a;

    public AbstractC2227vd(Unsafe unsafe) {
        this.f8960a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo11215a(Object obj, long j10, byte b);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo11216b(Object obj, long j10);

    /* JADX INFO: renamed from: c */
    public abstract void mo11217c(Object obj, long j10, boolean z10);

    /* JADX INFO: renamed from: d */
    public abstract float mo11218d(Object obj, long j10);

    /* JADX INFO: renamed from: e */
    public abstract void mo11219e(Object obj, long j10, float f10);

    /* JADX INFO: renamed from: f */
    public abstract double mo11220f(Object obj, long j10);

    /* JADX INFO: renamed from: g */
    public abstract void mo11221g(Object obj, long j10, double d10);
}
