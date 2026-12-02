package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import com.appsflyer.share.AFInAppEventParameterName;
import com.appsflyer.share.AppsFlyerConversionListener;
import com.appsflyer.share.attribution.AppsFlyerRequestListener;
import com.appsflyer.share.network.http.ResponseNetwork;
import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1mSDK extends AFe1kSDK<Map<String, ? extends Object>> {

    @Nullable
    private final AppsFlyerConversionListener AFLoggerLogLevel;

    @NotNull
    private final AFh1xSDK afDebugLog;

    @Nullable
    private String afInfoLog;

    @Nullable
    private Map<String, ? extends Object> afWarnLog;

    @NotNull
    private final AFc1iSDK force;

    /* JADX INFO: renamed from: v */
    @NotNull
    private final AFc1kSDK f7727v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFg1mSDK(@NotNull AFc1bSDK aFc1bSDK) {
        super(AFd1bSDK.GCDSDK, new AFe1zSDK[]{AFd1bSDK.RC_CDN}, aFc1bSDK, "GCD-FETCH");
        Intrinsics.checkNotNullParameter(aFc1bSDK, "");
        AFc1iSDK aFc1iSDKAFLogger = aFc1bSDK.AFLogger();
        Intrinsics.checkNotNullExpressionValue(aFc1iSDKAFLogger, "");
        this.force = aFc1iSDKAFLogger;
        AFc1kSDK aFc1kSDKAFKeystoreWrapper = aFc1bSDK.AFKeystoreWrapper();
        Intrinsics.checkNotNullExpressionValue(aFc1kSDKAFKeystoreWrapper, "");
        this.f7727v = aFc1kSDKAFKeystoreWrapper;
        AFh1xSDK aFh1xSDKMo9472e = aFc1bSDK.mo9472e();
        Intrinsics.checkNotNullExpressionValue(aFh1xSDKMo9472e, "");
        this.afDebugLog = aFh1xSDKMo9472e;
        this.AFLoggerLogLevel = aFc1bSDK.setUserFirstName();
        AFd1bSDK aFd1bSDK = AFd1bSDK.CONVERSION;
        Intrinsics.checkNotNullParameter(aFd1bSDK, "");
        this.AFKeystoreWrapper.add(aFd1bSDK);
        AFd1bSDK aFd1bSDK2 = AFd1bSDK.LAUNCH;
        Intrinsics.checkNotNullParameter(aFd1bSDK2, "");
        this.AFKeystoreWrapper.add(aFd1bSDK2);
    }

    @Override // com.appsflyer.internal.AFe1kSDK, com.appsflyer.internal.AFe1ySDK
    public final boolean AFLogger() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1kSDK
    public final /* bridge */ /* synthetic */ AppsFlyerRequestListener afWarnLog() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1kSDK
    /* JADX INFO: renamed from: e */
    public final boolean mo9523e() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1kSDK, com.appsflyer.internal.AFe1ySDK
    public final void force() {
        super.force();
        Map<String, ? extends Object> map = this.afWarnLog;
        if (map != null) {
            AFg1kSDK.m9583d(map, this.AFLoggerLogLevel);
            return;
        }
        String str = this.afInfoLog;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            str = "Unknown error";
        }
        AFg1kSDK.registerClient(str, this.AFLoggerLogLevel);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:79:0x0135 A[SYNTHETIC] */
    @Override // com.appsflyer.internal.AFe1kSDK, com.appsflyer.internal.AFe1ySDK
    @NotNull
    public final AFd1cSDK registerClient() {
        AFd1cSDK aFd1cSDK;
        String str;
        if (getUnregisterClient().AFLogger()) {
            AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, "[GCD-E03] 'isStopTracking' enabled", false, 4, null);
            this.afInfoLog = "'isStopTracking' enabled";
            throw new AFe1qSDK();
        }
        int i10 = 0;
        while (i10 < 3) {
            boolean z10 = i10 == 2;
            this.afDebugLog.afDebugLog = System.currentTimeMillis();
            try {
                try {
                    super.registerClient();
                    ResponseNetwork responseNetwork = ((AFe1kSDK) this).v;
                    if (responseNetwork != null) {
                        int statusCode = responseNetwork.getStatusCode();
                        boolean z11 = statusCode == 403 || statusCode >= 500;
                        if (responseNetwork.isSuccessful() || statusCode == 404) {
                            Object body = responseNetwork.getBody();
                            Intrinsics.m30302d(body, "");
                            Map<String, ? extends Object> mapM30363d = C7260h0.m30363d(body);
                            if (responseNetwork.getStatusCode() == 404) {
                                mapM30363d.remove("error_reason");
                                mapM30363d.remove("status_code");
                                mapM30363d.put("af_status", "Organic");
                                mapM30363d.put("af_message", "organic install");
                            }
                            Object obj = mapM30363d.get("iscache");
                            Boolean bool = Boolean.FALSE;
                            if (Intrinsics.m30301c(obj, bool)) {
                                this.f7727v.AFLogger("appsflyerConversionDataCacheExpiration", System.currentTimeMillis());
                            }
                            if (mapM30363d.containsKey("af_siteid")) {
                                if (mapM30363d.containsKey(AFInAppEventParameterName.AF_CHANNEL)) {
                                    str = "[Invite] Detected App-Invite via channel: " + mapM30363d.get(AFInAppEventParameterName.AF_CHANNEL);
                                } else {
                                    str = String.format("[CrossPromotion] App was installed via %s's Cross Promotion", Arrays.copyOf(new Object[]{mapM30363d.get("af_siteid")}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str, "");
                                }
                                AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, str, false, 4, null);
                            }
                            mapM30363d.put("is_first_launch", bool);
                            this.f7727v.mo9484d("attributionId", new JSONObject(mapM30363d).toString());
                            if (!this.f7727v.AFKeystoreWrapper("sixtyDayConversionData")) {
                                mapM30363d.put("is_first_launch", Boolean.TRUE);
                            }
                            this.afWarnLog = mapM30363d;
                            aFd1cSDK = AFd1cSDK.SUCCESS;
                        } else if (z10 || !z11) {
                            this.afInfoLog = "Error connection to server: " + statusCode;
                            aFd1cSDK = AFd1cSDK.FAILURE;
                        }
                        if (aFd1cSDK == null) {
                            this.afDebugLog.AFLogger(i10);
                            AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, "[GCD-A03] Server retrieving attempt finished", false, 4, null);
                            return aFd1cSDK;
                        }
                        this.afDebugLog.AFLogger(i10);
                        AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, "[GCD-A03] Server retrieving attempt finished", false, 4, null);
                        i10++;
                    }
                    aFd1cSDK = null;
                    if (aFd1cSDK == null) {
                        this.afDebugLog.AFLogger(i10);
                        AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, "[GCD-A03] Server retrieving attempt finished", false, 4, null);
                        return aFd1cSDK;
                    }
                    this.afDebugLog.AFLogger(i10);
                    AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, "[GCD-A03] Server retrieving attempt finished", false, 4, null);
                    i10++;
                } catch (AFe1uSDK e10) {
                    AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, "[GCD-E05] AppsFlyer dev key is missing", false, 4, null);
                    this.afInfoLog = "AppsFlyer dev key is missing";
                    throw e10;
                } catch (Exception e11) {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    LogTag logTag = LogTag.GCD;
                    String message = e11.getMessage();
                    if (message == null) {
                        message = "unknown error during GCD fetch";
                    }
                    AFLoggerBase.e$default(aFLogger, logTag, "[GCD] Error: " + message, e11, true, false, false, false, 64, null);
                    if (z10) {
                        this.afInfoLog = e11.getMessage();
                        throw e11;
                    }
                    this.afDebugLog.AFLogger(i10);
                    AFLoggerBase.d$default(aFLogger, logTag, "[GCD-A03] Server retrieving attempt finished", false, 4, null);
                }
            } catch (Throwable th2) {
                this.afDebugLog.AFLogger(i10);
                AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, "[GCD-A03] Server retrieving attempt finished", false, 4, null);
                throw th2;
            }
        }
        return AFd1cSDK.FAILURE;
    }

    @Override // com.appsflyer.internal.AFe1kSDK
    @NotNull
    public final AFd1pSDK<Map<String, ? extends Object>> AFLogger(@NotNull String str) {
        String str2 = BuildConfig.FLAVOR;
        Intrinsics.checkNotNullParameter(str, "");
        AFc1kSDK aFc1kSDK = this.f7727v;
        String strAFLogger = this.force.AFLogger("CHANNEL");
        if (strAFLogger != null && strAFLogger.equals(BuildConfig.FLAVOR)) {
            strAFLogger = null;
        }
        String strM9445d = AFa1tSDK.m9445d(aFc1kSDK, strAFLogger);
        if (strM9445d != null && !StringsKt.m30512p0(strM9445d)) {
            List list = AFg1jSDK.AFKeystoreWrapper;
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            String lowerCase = strM9445d.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            if (list.contains(lowerCase)) {
                AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, "[GCD] AF detected using redundant Google-Play channel for attribution - " + strM9445d + ". Using without channel postfix.", false, 4, null);
            } else {
                str2 = "-" + strM9445d;
            }
        }
        AFd1pSDK<Map<String, ? extends Object>> aFd1pSDKAFKeystoreWrapper = getD().AFKeystoreWrapper(str2, str);
        AFLoggerBase.d$default(AFLogger.INSTANCE, LogTag.GCD, "[GCD-B01] URL: " + aFd1pSDKAFKeystoreWrapper.unregisterClient.f7632d, false, 4, null);
        Intrinsics.checkNotNull(aFd1pSDKAFKeystoreWrapper);
        return aFd1pSDKAFKeystoreWrapper;
    }
}
