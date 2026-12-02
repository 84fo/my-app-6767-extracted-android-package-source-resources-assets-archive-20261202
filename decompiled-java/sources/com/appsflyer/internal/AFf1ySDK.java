package com.appsflyer.internal;

import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import com.google.mlkit.common.MlKitException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p635zu.EnumC13960b;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.IntRange;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1ySDK {
    private static final long AFKeystoreWrapper;

    /* JADX INFO: renamed from: d */
    private static final int f7717d;

    @NotNull
    private static final IntRange unregisterClient;

    static {
        C7321a.Companion companion = C7321a.INSTANCE;
        EnumC13960b enumC13960b = EnumC13960b.SECONDS;
        AFKeystoreWrapper = C7321a.m30676w(C7322b.m30699p(60, enumC13960b));
        f7717d = (int) C7321a.m30676w(C7322b.m30699p(2, enumC13960b));
        unregisterClient = new IntRange(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 305);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x_ */
    public static final Map<String, Object> m9576x_(Uri uri) {
        String headerField;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AFLogger aFLogger = AFLogger.INSTANCE;
        LogTag logTag = LogTag.DDL;
        AFLoggerBase.d$default(aFLogger, logTag, "ESP deeplink resolving is started: " + uri, false, 4, null);
        HttpURLConnection httpURLConnection = null;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
            Intrinsics.m30302d(uRLConnectionOpenConnection, "");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setInstanceFollowRedirects(false);
            int i10 = f7717d;
            httpURLConnection2.setReadTimeout(i10);
            httpURLConnection2.setConnectTimeout(i10);
            httpURLConnection2.setRequestProperty("User-agent", "Dalvik/2.1.0 (Linux; U; Android 6.0.1; Nexus 5 Build/M4B30Z)");
            httpURLConnection2.setRequestProperty("af-esp", "7.0.1");
            try {
                int responseCode = httpURLConnection2.getResponseCode();
                linkedHashMap.put("status", Integer.valueOf(responseCode));
                IntRange intRange = unregisterClient;
                int first = intRange.getFirst();
                if (responseCode <= intRange.getLast() && first <= responseCode && (headerField = httpURLConnection2.getHeaderField("Location")) != null) {
                    linkedHashMap.put("res", headerField);
                }
                AFLoggerBase.d$default(aFLogger, logTag, "ESP deeplink resolving is finished", false, 4, null);
                httpURLConnection2.disconnect();
                return linkedHashMap;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnection2;
                Throwable th3 = th;
                try {
                    String localizedMessage = th3.getLocalizedMessage();
                    if (localizedMessage != null) {
                        linkedHashMap.put("error", localizedMessage);
                    }
                    AFLogger aFLogger2 = AFLogger.INSTANCE;
                    LogTag logTag2 = LogTag.DDL;
                    String message = th3.getMessage();
                    if (message == null) {
                        message = "Error resolving ESP deeplink";
                    }
                    AFLoggerBase.e$default(aFLogger2, logTag2, message, th3, false, false, false, false, 120, null);
                    return linkedHashMap;
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
