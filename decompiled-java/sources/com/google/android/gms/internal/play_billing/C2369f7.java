package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2369f7 extends AbstractC2561x1 {

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceFieldUpdater f9144a;

    /* JADX INFO: renamed from: b */
    public final AtomicReferenceFieldUpdater f9145b;

    /* JADX INFO: renamed from: c */
    public final AtomicReferenceFieldUpdater f9146c;

    /* JADX INFO: renamed from: d */
    public final AtomicReferenceFieldUpdater f9147d;

    /* JADX INFO: renamed from: e */
    public final AtomicReferenceFieldUpdater f9148e;

    public C2369f7(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.f9144a = atomicReferenceFieldUpdater;
        this.f9145b = atomicReferenceFieldUpdater2;
        this.f9146c = atomicReferenceFieldUpdater3;
        this.f9147d = atomicReferenceFieldUpdater4;
        this.f9148e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: a */
    public final void mo11787a(C2492q9 c2492q9, C2492q9 c2492q10) {
        this.f9145b.lazySet(c2492q9, c2492q10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: b */
    public final void mo11788b(C2492q9 c2492q9, Thread thread) {
        this.f9144a.lazySet(c2492q9, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: c */
    public final boolean mo11789c(C2514s9 c2514s9, C2422k5 c2422k5, C2422k5 c2422k6) {
        return C2434l6.m11920a(this.f9147d, c2514s9, c2422k5, c2422k6);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: d */
    public final boolean mo11790d(C2514s9 c2514s9, Object obj, Object obj2) {
        return C2434l6.m11920a(this.f9148e, c2514s9, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2561x1
    /* JADX INFO: renamed from: e */
    public final boolean mo11791e(C2514s9 c2514s9, C2492q9 c2492q9, C2492q9 c2492q10) {
        return C2434l6.m11920a(this.f9146c, c2514s9, c2492q9, c2492q10);
    }
}
