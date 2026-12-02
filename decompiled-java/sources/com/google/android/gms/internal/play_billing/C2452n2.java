package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2452n2 extends C2583z1 {

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC2397i2 f9334h;

    /* JADX INFO: renamed from: i */
    public ScheduledFuture f9335i;

    public C2452n2(InterfaceFutureC2397i2 interfaceFutureC2397i2) {
        this.f9334h = interfaceFutureC2397i2;
    }

    /* JADX INFO: renamed from: z */
    public static InterfaceFutureC2397i2 m11992z(InterfaceFutureC2397i2 interfaceFutureC2397i2, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        C2452n2 c2452n2 = new C2452n2(interfaceFutureC2397i2);
        RunnableC2419k2 runnableC2419k2 = new RunnableC2419k2(c2452n2);
        c2452n2.f9335i = scheduledExecutorService.schedule(runnableC2419k2, 28500L, timeUnit);
        interfaceFutureC2397i2.mo11798b(runnableC2419k2, EnumC2572y1.INSTANCE);
        return c2452n2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2440m1
    /* JADX INFO: renamed from: n */
    public final String mo11957n() {
        InterfaceFutureC2397i2 interfaceFutureC2397i2 = this.f9334h;
        ScheduledFuture scheduledFuture = this.f9335i;
        if (interfaceFutureC2397i2 == null) {
            return null;
        }
        String str = "inputFuture=[" + interfaceFutureC2397i2.toString() + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2440m1
    /* JADX INFO: renamed from: p */
    public final void mo11958p() {
        InterfaceFutureC2397i2 interfaceFutureC2397i2 = this.f9334h;
        if ((this.f9394a instanceof C2385h1) & (interfaceFutureC2397i2 != null)) {
            Object obj = this.f9394a;
            interfaceFutureC2397i2.cancel((obj instanceof C2385h1) && ((C2385h1) obj).f9196a);
        }
        ScheduledFuture scheduledFuture = this.f9335i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f9334h = null;
        this.f9335i = null;
    }
}
