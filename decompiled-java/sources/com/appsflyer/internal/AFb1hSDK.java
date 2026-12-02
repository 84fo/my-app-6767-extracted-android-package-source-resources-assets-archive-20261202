package com.appsflyer.internal;

import android.content.Intent;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1hSDK implements AFb1bSDK.AFa1zSDK {

    @NotNull
    private final Function0<Unit> AFKeystoreWrapper;

    @NotNull
    private final AFc1bSDK AFLogger;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final AFf1mSDK f7584d;

    @Nullable
    private final AFh1sSDK registerClient;

    public AFb1hSDK(@NotNull AFc1bSDK aFc1bSDK, @NotNull Function0<Unit> function0, @NotNull AFf1mSDK aFf1mSDK, @Nullable AFh1sSDK aFh1sSDK) {
        Intrinsics.checkNotNullParameter(aFc1bSDK, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(aFf1mSDK, "");
        this.AFLogger = aFc1bSDK;
        this.AFKeystoreWrapper = function0;
        this.f7584d = aFf1mSDK;
        this.registerClient = aFh1sSDK;
    }

    @Override // com.appsflyer.internal.AFb1bSDK.AFa1zSDK
    /* JADX INFO: renamed from: m_ */
    public final void mo9454m_(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        AFLoggerBase.i$default(AFLogger.INSTANCE, LogTag.GENERAL, "onActivityCreated with deeplink", false, 4, null);
        AFa1qSDK aFa1qSDKEnableTCFDataCollection = this.AFLogger.enableTCFDataCollection();
        AFa1kSDK.Companion companion = AFa1kSDK.INSTANCE;
        AFa1lSDK userPhone = this.AFLogger.setUserPhone();
        Intrinsics.checkNotNullExpressionValue(userPhone, "");
        aFa1qSDKEnableTCFDataCollection.m9434b_(AFa1kSDK.Companion.m9424d(userPhone), intent, this.AFLogger.valueOf().f7656d);
    }

    @Override // com.appsflyer.internal.AFb1bSDK.AFa1zSDK
    /* JADX INFO: renamed from: n_ */
    public final void mo9455n_(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        AFLoggerBase.i$default(AFLogger.INSTANCE, LogTag.GENERAL, "onBecameForeground", false, 4, null);
        this.AFLogger.mo9472e().AFLogger();
        this.AFLogger.setAppInviteOneLink().mo9675R_(intent);
        AFa1qSDK aFa1qSDKEnableTCFDataCollection = this.AFLogger.enableTCFDataCollection();
        AFa1kSDK.Companion companion = AFa1kSDK.INSTANCE;
        AFa1lSDK userPhone = this.AFLogger.setUserPhone();
        Intrinsics.checkNotNullExpressionValue(userPhone, "");
        aFa1qSDKEnableTCFDataCollection.m9434b_(AFa1kSDK.Companion.m9424d(userPhone), intent, this.AFLogger.valueOf().f7656d);
        this.AFLogger.mo9473i().AFKeystoreWrapper(this.f7584d);
        if (!AFe1jSDK.force) {
            this.AFLogger.afWarnLog().m9540d(new AFe1jSDK(this.AFLogger));
        }
        if (this.AFLogger.AFLogger().AFKeystoreWrapper.AFLogger("appsFlyerCount", 0) < 2) {
            this.AFLogger.afInfoLog().registerClient();
        }
        AFh1sSDK aFh1sSDK = this.registerClient;
        if (aFh1sSDK != null) {
            AFa1qSDK aFa1qSDKEnableTCFDataCollection2 = this.AFLogger.enableTCFDataCollection();
            Intrinsics.checkNotNullExpressionValue(aFa1qSDKEnableTCFDataCollection2, "");
            aFh1sSDK.mo9610D_(intent, aFa1qSDKEnableTCFDataCollection2);
        }
    }

    @Override // com.appsflyer.internal.AFb1bSDK.AFa1zSDK
    public final void registerClient() {
        AFLogger aFLogger = AFLogger.INSTANCE;
        LogTag logTag = LogTag.GENERAL;
        AFLoggerBase.i$default(aFLogger, logTag, "onBecameBackground", false, 4, null);
        AFh1xSDK aFh1xSDKMo9472e = this.AFLogger.mo9472e();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = aFh1xSDKMo9472e.f7761e;
        if (j10 != 0) {
            long j11 = jCurrentTimeMillis - j10;
            if (j11 > 0 && j11 < 1000) {
                j11 = 1000;
            }
            long seconds = TimeUnit.MILLISECONDS.toSeconds(j11);
            aFh1xSDKMo9472e.afInfoLog = seconds;
            aFh1xSDKMo9472e.AFKeystoreWrapper.AFLogger("prev_session_dur", seconds);
        } else {
            aFLogger.m9685i(logTag, "Metrics: fg ts is missing");
        }
        this.AFLogger.setAppInviteOneLink().registerClient();
        this.AFKeystoreWrapper.invoke();
    }
}
