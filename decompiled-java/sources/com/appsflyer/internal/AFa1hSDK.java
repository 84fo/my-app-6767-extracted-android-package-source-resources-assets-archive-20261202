package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import com.appsflyer.sdk_base.util.JsonUtils;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFa1hSDK implements AFa1lSDK {

    /* JADX INFO: renamed from: d */
    @NotNull
    private final AFc1kSDK f7567d;

    public AFa1hSDK(@NotNull AFc1kSDK aFc1kSDK) {
        Intrinsics.checkNotNullParameter(aFc1kSDK, "");
        this.f7567d = aFc1kSDK;
    }

    @Override // com.appsflyer.internal.AFa1lSDK
    /* JADX INFO: renamed from: d */
    public final void mo9423d(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.f7567d.mo9484d("deeplink_data", new JSONObject(map).toString());
    }

    @Override // com.appsflyer.internal.AFa1lSDK
    public final void registerClient() {
        this.f7567d.AFLogger("deeplink_data");
    }

    @Override // com.appsflyer.internal.AFa1lSDK
    @NotNull
    public final Map<String, Object> unregisterClient() {
        if (this.f7567d.registerClient("deeplink_data")) {
            try {
                String strMo9482d = this.f7567d.mo9482d("deeplink_data");
                return strMo9482d == null ? C7211k0.m30117j() : JsonUtils.toMap(new JSONObject(strMo9482d));
            } catch (Throwable th2) {
                AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.DDL, "Exception while parsing stored deeplink data", th2, false, true, false, false, 72, null);
            }
        }
        return C7211k0.m30117j();
    }
}
