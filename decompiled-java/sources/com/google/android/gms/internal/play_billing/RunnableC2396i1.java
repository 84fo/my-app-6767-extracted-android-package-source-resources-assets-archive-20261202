package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2396i1<V> implements Runnable {

    /* JADX INFO: renamed from: a */
    public final AbstractC2440m1<V> f9215a;

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC2397i2<? extends V> f9216b;

    public RunnableC2396i1(AbstractC2440m1 abstractC2440m1, InterfaceFutureC2397i2 interfaceFutureC2397i2) {
        this.f9215a = abstractC2440m1;
        this.f9216b = interfaceFutureC2397i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f9215a.f9394a != this) {
            return;
        }
        if (AbstractC2506s1.m12089k(this.f9215a, this, AbstractC2440m1.m11952t(this.f9216b))) {
            AbstractC2440m1.m11954w(this.f9215a, false);
        }
    }
}
