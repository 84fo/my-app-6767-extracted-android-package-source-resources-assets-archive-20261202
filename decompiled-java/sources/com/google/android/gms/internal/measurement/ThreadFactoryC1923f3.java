package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1923f3 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final ThreadFactory f8447a;

    public ThreadFactoryC1923f3(C2289z3 c2289z3) {
        Objects.requireNonNull(c2289z3);
        this.f8447a = Executors.defaultThreadFactory();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f8447a.newThread(runnable);
        threadNewThread.setName("ScionFrontendApi");
        return threadNewThread;
    }
}
