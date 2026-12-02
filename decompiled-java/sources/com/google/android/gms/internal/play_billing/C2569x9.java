package com.google.android.gms.internal.play_billing;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2569x9 implements InterfaceFutureC2397i2 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f9586a;

    /* JADX INFO: renamed from: b */
    public final C2514s9 f9587b = new C2558w9(this);

    public C2569x9(C2525t9 c2525t9) {
        this.f9586a = new WeakReference(c2525t9);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC2397i2
    /* JADX INFO: renamed from: b */
    public final void mo11798b(@NonNull Runnable runnable, @NonNull Executor executor) {
        this.f9587b.mo11798b(runnable, executor);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12223c(Object obj) {
        return this.f9587b.mo12109e(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C2525t9 c2525t9 = (C2525t9) this.f9586a.get();
        boolean zCancel = this.f9587b.cancel(z10);
        if (!zCancel || c2525t9 == null) {
            return zCancel;
        }
        c2525t9.m12141a();
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12224d(Throwable th2) {
        C2443m4 c2443m4 = new C2443m4(th2);
        AbstractC2561x1 abstractC2561x1 = C2514s9.f9549f;
        C2514s9 c2514s9 = this.f9587b;
        if (!abstractC2561x1.mo11790d(c2514s9, null, c2443m4)) {
            return false;
        }
        C2514s9.m12105d(c2514s9);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f9587b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f9587b.f9551a instanceof C2485q2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f9587b.isDone();
    }

    public final String toString() {
        return this.f9587b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, @NonNull TimeUnit timeUnit) {
        return this.f9587b.get(j10, timeUnit);
    }
}
