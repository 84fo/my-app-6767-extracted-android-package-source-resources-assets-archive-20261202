package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import org.jetbrains.annotations.NotNull;
import p457tb.InterfaceC11284g;
import p586y8.C13169a;
import p586y8.C13171c;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1tSDK implements AFb1aSDK {

    @NotNull
    private final AFc1eSDK AFLogger;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final AFf1fSDK f7616d;

    @NotNull
    private final AFd1zSDK unregisterClient;

    public AFc1tSDK(@NotNull AFc1eSDK aFc1eSDK, @NotNull AFd1zSDK aFd1zSDK, @NotNull AFf1fSDK aFf1fSDK) {
        Intrinsics.checkNotNullParameter(aFc1eSDK, "");
        Intrinsics.checkNotNullParameter(aFd1zSDK, "");
        Intrinsics.checkNotNullParameter(aFf1fSDK, "");
        this.AFLogger = aFc1eSDK;
        this.unregisterClient = aFd1zSDK;
        this.f7616d = aFf1fSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerClient(AFc1tSDK aFc1tSDK, C13171c c13171c) {
        AFc1eSDK aFc1eSDK = aFc1tSDK.AFLogger;
        int iM50380b = c13171c.m50380b();
        String strM50379a = c13171c.m50379a();
        Intrinsics.checkNotNullExpressionValue(strM50379a, "");
        aFc1eSDK.setUserEmail = new AFc1rSDK(iM50380b, strM50379a);
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final boolean AFLogger() {
        return !this.f7616d.AFLogger() && !this.AFLogger.setCustomerUserId && AFj1qSDK.AFLogger(this.unregisterClient.f7656d) && AFj1qSDK.registerClient(this.unregisterClient.f7656d);
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final void unregisterClient() {
        Context context = this.unregisterClient.f7656d;
        if (context != null) {
            try {
                C13169a.m50378a(context).mo49108j().mo12263g(new InterfaceC11284g() { // from class: com.appsflyer.internal.b0
                    @Override // p457tb.InterfaceC11284g
                    public final void onSuccess(Object obj) {
                        AFc1tSDK.registerClient(this.f7826a, (C13171c) obj);
                    }
                });
            } catch (Throwable th2) {
                AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.APP_SET_ID, "Error while trying to  fetch App set ID", th2, false, false, false, false, 120, null);
                Unit unit = Unit.f28062a;
            }
        }
    }
}
