package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c2 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2331c2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC2397i2 f9111a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2320b2 f9112b;

    public RunnableC2331c2(InterfaceFutureC2397i2 interfaceFutureC2397i2, InterfaceC2320b2 interfaceC2320b2) {
        this.f9111a = interfaceFutureC2397i2;
        this.f9112b = interfaceC2320b2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thM12019a;
        InterfaceFutureC2397i2 interfaceFutureC2397i2 = this.f9111a;
        if ((interfaceFutureC2397i2 instanceof AbstractC2463o2) && (thM12019a = C2474p2.m12019a((AbstractC2463o2) interfaceFutureC2397i2)) != null) {
            this.f9112b.zza(thM12019a);
            return;
        }
        try {
            if (!interfaceFutureC2397i2.isDone()) {
                throw new IllegalStateException(C2307a0.m11545b("Future was expected to be done: %s", interfaceFutureC2397i2));
            }
            boolean z10 = false;
            Future future = interfaceFutureC2397i2;
            while (true) {
                try {
                    obj = future.get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                    future = future;
                } catch (Throwable th2) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            this.f9112b.zzb(obj);
        } catch (ExecutionException e10) {
            this.f9112b.zza(e10.getCause());
        } catch (Throwable th3) {
            this.f9112b.zza(th3);
        }
    }

    public final String toString() {
        C2515t c2515tM12179a = C2537v.m12179a(this);
        c2515tM12179a.m12112a(this.f9112b);
        return c2515tM12179a.toString();
    }
}
