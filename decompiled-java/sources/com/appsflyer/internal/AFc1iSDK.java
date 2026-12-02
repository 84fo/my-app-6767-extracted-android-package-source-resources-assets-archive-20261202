package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.LogTag;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1iSDK {
    private static String AFLogger = "386";
    public final AFc1kSDK AFKeystoreWrapper;

    /* JADX INFO: renamed from: d */
    public final AFd1zSDK f7609d;

    /* JADX INFO: renamed from: i */
    private final Executor f7610i;
    public final AFc1eSDK registerClient;

    /* JADX INFO: renamed from: w */
    private PackageInfo f7611w;
    private Bundle force = null;
    public String unregisterClient = BuildConfig.FLAVOR;

    public AFc1iSDK(AFd1zSDK aFd1zSDK, AFc1kSDK aFc1kSDK, AFc1eSDK aFc1eSDK, Executor executor) {
        this.f7609d = aFd1zSDK;
        this.AFKeystoreWrapper = aFc1kSDK;
        this.registerClient = aFc1eSDK;
        this.f7610i = executor;
    }

    /* JADX INFO: renamed from: d */
    public static String m9488d() {
        StringBuilder sb2 = new StringBuilder("version: 7.0.1 (build ");
        sb2.append(AFLogger);
        sb2.append(")");
        return sb2.toString();
    }

    @NonNull
    public static String unregisterClient() {
        return "7.0.1";
    }

    @SuppressLint({"DiscouragedApi"})
    public final String AFKeystoreWrapper(String str) {
        try {
            int identifier = this.f7609d.f7656d.getResources().getIdentifier(str, InquiryField.StringField.TYPE, this.f7609d.f7656d.getPackageName());
            if (identifier != 0) {
                return this.f7609d.f7656d.getString(identifier);
            }
            return null;
        } catch (Resources.NotFoundException e10) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            LogTag logTag = LogTag.GENERAL;
            StringBuilder sb2 = new StringBuilder("Could not load string resource: ");
            sb2.append(e10.getMessage() != null ? e10.getMessage() : "resource not found");
            aFLogger.m9681e(logTag, sb2.toString(), e10);
            return null;
        }
    }

    public final String AFLogger(String str) {
        Object obj;
        try {
            if (this.force == null) {
                this.force = ((PackageItemInfo) this.f7609d.f7656d.getPackageManager().getApplicationInfo(this.f7609d.f7656d.getPackageName(), Barcode.FORMAT_ITF)).metaData;
            }
            Bundle bundle = this.force;
            if (bundle == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable th2) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            LogTag logTag = LogTag.GENERAL;
            StringBuilder sb2 = new StringBuilder("Could not load manifest metadata: ");
            sb2.append(th2.getMessage() != null ? th2.getMessage() : "unknown error");
            aFLogger.m9681e(logTag, sb2.toString(), th2);
            return null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: r_ */
    public final PackageInfo m9489r_() {
        if (this.f7611w == null) {
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    this.f7611w = this.f7609d.f7656d.getPackageManager().getPackageInfo(this.f7609d.f7656d.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
                } else {
                    this.f7611w = this.f7609d.f7656d.getPackageManager().getPackageInfo(this.f7609d.f7656d.getPackageName(), 0);
                }
            } catch (PackageManager.NameNotFoundException e10) {
                AFLogger.INSTANCE.mo9417e(LogTag.GENERAL, "Exception while trying fo get PackageInfo", e10, false, false, true, false);
            }
        }
        return this.f7611w;
    }

    public final String registerClient(Context context) {
        try {
            return new AFb1mSDK(context, this.f7610i).registerClient();
        } catch (Throwable th2) {
            AFLogger.INSTANCE.m9684e(LogTag.PUBLIC_API, "Exception while collecting facebook's attribution ID. ", th2, true, false, false);
            return null;
        }
    }

    public final long unregisterClient(String str, long j10) {
        String strAFLogger = AFLogger(str);
        if (strAFLogger != null) {
            try {
                return Long.parseLong(strAFLogger);
            } catch (NumberFormatException unused) {
            }
        }
        return j10;
    }

    public final boolean AFKeystoreWrapper(Context context) {
        try {
            return (this.f7609d.f7656d.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 1) != 0;
        } catch (PackageManager.NameNotFoundException e10) {
            AFLogger.INSTANCE.m9681e(LogTag.PUBLIC_API, "Could not check if app is pre installed", e10);
        }
    }

    public final String AFLogger() {
        AdvertisingIdData advertisingIdData = this.registerClient.updateServerUninstallToken;
        AFb1lSDK aFb1lSDK = advertisingIdData != null ? new AFb1lSDK(advertisingIdData.advertisingId, advertisingIdData.isLimited) : null;
        if (aFb1lSDK != null) {
            return aFb1lSDK.f7586d;
        }
        return null;
    }
}
