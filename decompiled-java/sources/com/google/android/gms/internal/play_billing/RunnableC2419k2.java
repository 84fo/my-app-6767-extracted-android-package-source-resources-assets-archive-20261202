package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2419k2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public C2452n2 f9231a;

    public RunnableC2419k2(C2452n2 c2452n2) {
        this.f9231a = c2452n2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC2397i2 interfaceFutureC2397i2;
        C2452n2 c2452n2 = this.f9231a;
        if (c2452n2 == null || (interfaceFutureC2397i2 = c2452n2.f9334h) == null) {
            return;
        }
        this.f9231a = null;
        if (interfaceFutureC2397i2.isDone()) {
            c2452n2.m11960s(interfaceFutureC2397i2);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = c2452n2.f9335i;
            c2452n2.f9335i = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th2) {
                    c2452n2.m11959r(new C2430l2(str, null));
                    throw th2;
                }
            }
            c2452n2.m11959r(new C2430l2(str + ": " + interfaceFutureC2397i2.toString(), null));
            interfaceFutureC2397i2.cancel(true);
        } catch (Throwable th3) {
            interfaceFutureC2397i2.cancel(true);
            throw th3;
        }
    }
}
