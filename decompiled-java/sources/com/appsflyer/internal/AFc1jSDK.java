package com.appsflyer.internal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1jSDK {

    @NotNull
    private static final InterfaceC13940h unregisterClient = C13941i.m52686a(new Function0() { // from class: com.appsflyer.internal.z
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AFc1jSDK.registerClient();
        }
    });

    @NotNull
    public static final ScheduledExecutorService AFKeystoreWrapper() {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewScheduledThreadPool, "");
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    @NotNull
    public static final ScheduledExecutorService AFLogger() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "");
        return scheduledExecutorServiceNewSingleThreadScheduledExecutor;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final ExecutorService m9491d() {
        Object value = unregisterClient.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        return (ExecutorService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecutorService registerClient() {
        return Executors.newSingleThreadExecutor();
    }

    @NotNull
    public static final ExecutorService unregisterClient() {
        AFc1oSDK aFc1oSDK = new AFc1oSDK(1, 4, 30L, TimeUnit.SECONDS, new SynchronousQueue(), null, 32, null);
        aFc1oSDK.allowCoreThreadTimeOut(true);
        return aFc1oSDK;
    }
}
