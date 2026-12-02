package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final class AFb1gSDK implements Application.ActivityLifecycleCallbacks {

    @Nullable
    private ScheduledFuture<?> AFKeystoreWrapper;

    @NotNull
    final AFb1bSDK.AFa1zSDK AFLogger;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final AFa1qSDK f7582d;

    @NotNull
    private final ScheduledExecutorService registerClient;
    private volatile boolean unregisterClient;

    /* JADX INFO: renamed from: v */
    @NotNull
    private final Runnable f7583v;

    public AFb1gSDK(@NotNull ScheduledExecutorService scheduledExecutorService, @NotNull AFb1bSDK.AFa1zSDK aFa1zSDK, @NotNull AFa1qSDK aFa1qSDK) {
        Intrinsics.checkNotNullParameter(scheduledExecutorService, "");
        Intrinsics.checkNotNullParameter(aFa1zSDK, "");
        Intrinsics.checkNotNullParameter(aFa1qSDK, "");
        this.registerClient = scheduledExecutorService;
        this.AFLogger = aFa1zSDK;
        this.f7582d = aFa1qSDK;
        this.f7583v = new Runnable() { // from class: com.appsflyer.internal.o
            @Override // java.lang.Runnable
            public final void run() {
                AFb1gSDK.registerClient(this.f7876a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i_ */
    public static final void m9459i_(AFb1gSDK aFb1gSDK, Intent intent) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            AFb1bSDK.AFa1zSDK aFa1zSDK = aFb1gSDK.AFLogger;
            Intrinsics.checkNotNull(intent);
            aFa1zSDK.mo9454m_(intent);
            objM52691b = C13946n.m52691b(Unit.f28062a);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.DDL, "onActivityCreatedWithDeeplink failed with a throwable", thM52694e, false, false, false, false, 120, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j_ */
    public static final void m9460j_(AFb1gSDK aFb1gSDK, Intent intent) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            AFb1bSDK.AFa1zSDK aFa1zSDK = aFb1gSDK.AFLogger;
            Intrinsics.checkNotNull(intent);
            aFa1zSDK.mo9455n_(intent);
            objM52691b = C13946n.m52691b(Unit.f28062a);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.SDK_LIFECYCLE, "Listener threw an exception", thM52694e, false, false, false, false, 120, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerClient(AFb1gSDK aFb1gSDK) {
        Object objM52691b;
        aFb1gSDK.unregisterClient = false;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            aFb1gSDK.AFLogger.registerClient();
            objM52691b = C13946n.m52691b(Unit.f28062a);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.SDK_LIFECYCLE, "Background task failed with a throwable", thM52694e, false, false, false, false, 120, null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "");
        if (this.unregisterClient) {
            return;
        }
        final Intent intent = activity.getIntent();
        if (this.f7582d.m9438e_(intent)) {
            this.registerClient.execute(new Runnable() { // from class: com.appsflyer.internal.p
                @Override // java.lang.Runnable
                public final void run() {
                    AFb1gSDK.m9459i_(this.f7878a, intent);
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        if (this.unregisterClient) {
            ScheduledExecutorService scheduledExecutorService = this.registerClient;
            Runnable runnable = this.f7583v;
            AFb1bSDK.Companion companion = AFb1bSDK.INSTANCE;
            this.AFKeystoreWrapper = scheduledExecutorService.schedule(runnable, AFb1bSDK.Companion.unregisterClient(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        if (!this.unregisterClient) {
            this.unregisterClient = true;
            final Intent intent = activity.getIntent();
            this.registerClient.execute(new Runnable() { // from class: com.appsflyer.internal.q
                @Override // java.lang.Runnable
                public final void run() {
                    AFb1gSDK.m9460j_(this.f7881a, intent);
                }
            });
        } else {
            ScheduledFuture<?> scheduledFuture = this.AFKeystoreWrapper;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(bundle, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }
}
