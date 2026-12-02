package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2342d2 extends C2364f2 {
    /* JADX INFO: renamed from: a */
    public static InterfaceFutureC2397i2 m11734a(Object obj) {
        return new C2375g2(obj);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceFutureC2397i2 m11735b(InterfaceFutureC2397i2 interfaceFutureC2397i2, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return interfaceFutureC2397i2.isDone() ? interfaceFutureC2397i2 : C2452n2.m11992z(interfaceFutureC2397i2, 28500L, timeUnit, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: c */
    public static void m11736c(InterfaceFutureC2397i2 interfaceFutureC2397i2, InterfaceC2320b2 interfaceC2320b2, Executor executor) {
        interfaceFutureC2397i2.mo11798b(new RunnableC2331c2(interfaceFutureC2397i2, interfaceC2320b2), executor);
    }
}
