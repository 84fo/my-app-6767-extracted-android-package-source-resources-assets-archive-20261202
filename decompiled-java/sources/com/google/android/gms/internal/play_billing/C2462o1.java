package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2462o1 extends AbstractC2451n1 {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater<C2495r1, Thread> f9344a = AtomicReferenceFieldUpdater.newUpdater(C2495r1.class, Thread.class, "a");

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater<C2495r1, C2495r1> f9345b = AtomicReferenceFieldUpdater.newUpdater(C2495r1.class, C2495r1.class, "b");

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater<? super AbstractC2506s1<?>, C2495r1> f9346c = AtomicReferenceFieldUpdater.newUpdater(AbstractC2506s1.class, C2495r1.class, "c");

    /* JADX INFO: renamed from: d */
    public static final AtomicReferenceFieldUpdater<? super AbstractC2506s1<?>, C2418k1> f9347d = AtomicReferenceFieldUpdater.newUpdater(AbstractC2506s1.class, C2418k1.class, "b");

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater<? super AbstractC2506s1<?>, Object> f9348e = AtomicReferenceFieldUpdater.newUpdater(AbstractC2506s1.class, Object.class, "a");

    public /* synthetic */ C2462o1(C2550w1 c2550w1) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: a */
    public final C2418k1 mo11982a(AbstractC2506s1 abstractC2506s1, C2418k1 c2418k1) {
        return f9347d.getAndSet(abstractC2506s1, c2418k1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: b */
    public final C2495r1 mo11983b(AbstractC2506s1 abstractC2506s1, C2495r1 c2495r1) {
        return f9346c.getAndSet(abstractC2506s1, c2495r1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: c */
    public final void mo11984c(C2495r1 c2495r1, C2495r1 c2495r2) {
        f9345b.lazySet(c2495r1, c2495r2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: d */
    public final void mo11985d(C2495r1 c2495r1, Thread thread) {
        f9344a.lazySet(c2495r1, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: e */
    public final boolean mo11986e(AbstractC2506s1 abstractC2506s1, C2418k1 c2418k1, C2418k1 c2418k2) {
        return C2517t1.m12114a(f9347d, abstractC2506s1, c2418k1, c2418k2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: f */
    public final boolean mo11987f(AbstractC2506s1 abstractC2506s1, Object obj, Object obj2) {
        return C2517t1.m12114a(f9348e, abstractC2506s1, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: g */
    public final boolean mo11988g(AbstractC2506s1 abstractC2506s1, C2495r1 c2495r1, C2495r1 c2495r2) {
        return C2517t1.m12114a(f9346c, abstractC2506s1, c2495r1, c2495r2);
    }
}
