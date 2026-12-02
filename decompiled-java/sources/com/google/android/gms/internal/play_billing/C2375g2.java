package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2375g2 implements InterfaceFutureC2397i2 {

    /* JADX INFO: renamed from: b */
    public static final C2386h2 f9151b = new C2386h2(C2375g2.class);

    /* JADX INFO: renamed from: a */
    public final Object f9152a;

    public C2375g2(Object obj) {
        this.f9152a = obj;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC2397i2
    /* JADX INFO: renamed from: b */
    public final void mo11798b(Runnable runnable, Executor executor) {
        C2559x.m12196c(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f9151b.m11822a().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", "RuntimeException while executing runnable " + runnable.toString() + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f9152a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        Object obj = this.f9152a;
        return super.toString() + "[status=SUCCESS, result=[" + obj.toString() + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f9152a;
    }
}
