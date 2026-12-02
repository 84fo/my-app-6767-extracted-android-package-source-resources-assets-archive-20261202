package com.appsflyer.internal;

import android.content.SharedPreferences;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1gSDK implements AFc1kSDK {

    /* JADX INFO: renamed from: d */
    @NotNull
    private final AFc1dSDK<SharedPreferences> f7603d;

    @NotNull
    private final InterfaceC13940h registerClient;

    public AFc1gSDK(@NotNull AFc1dSDK<SharedPreferences> aFc1dSDK) {
        Intrinsics.checkNotNullParameter(aFc1dSDK, "");
        this.f7603d = aFc1dSDK;
        this.registerClient = C13941i.m52686a(new Function0() { // from class: com.appsflyer.internal.y
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AFc1gSDK.m9481q_(this.f7903a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q_ */
    public static final SharedPreferences m9481q_(AFc1gSDK aFc1gSDK) {
        return aFc1gSDK.f7603d.AFKeystoreWrapper.invoke();
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    public final boolean AFKeystoreWrapper(@Nullable String str) {
        try {
            return ((SharedPreferences) this.registerClient.getValue()).getBoolean(str, false);
        } catch (ClassCastException e10) {
            AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.PREFERENCES, "Unexpected data type found for key " + str, e10, false, false, false, false, 120, null);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    public final void AFLogger(@Nullable String str, long j10) {
        ((SharedPreferences) this.registerClient.getValue()).edit().putLong(str, j10).apply();
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    /* JADX INFO: renamed from: d */
    public final void mo9484d(@Nullable String str, @Nullable String str2) {
        ((SharedPreferences) this.registerClient.getValue()).edit().putString(str, str2).apply();
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    @NotNull
    /* JADX INFO: renamed from: p_ */
    public final SharedPreferences mo9485p_() {
        return (SharedPreferences) this.registerClient.getValue();
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    public final void registerClient(@Nullable String str, boolean z10) {
        ((SharedPreferences) this.registerClient.getValue()).edit().putBoolean(str, z10).apply();
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    public final long unregisterClient(@Nullable String str, long j10) {
        try {
            return ((SharedPreferences) this.registerClient.getValue()).getLong(str, j10);
        } catch (ClassCastException e10) {
            AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.PREFERENCES, "Unexpected data type found for key " + str, e10, false, false, false, false, 120, null);
            return j10;
        }
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    public final int AFLogger(@Nullable String str, int i10) {
        try {
            return ((SharedPreferences) this.registerClient.getValue()).getInt(str, i10);
        } catch (ClassCastException e10) {
            AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.PREFERENCES, "Unexpected data type found for key " + str, e10, false, false, false, false, 120, null);
            return i10;
        }
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    @Nullable
    /* JADX INFO: renamed from: d */
    public final String mo9482d(@Nullable String str) {
        try {
            return ((SharedPreferences) this.registerClient.getValue()).getString(str, null);
        } catch (ClassCastException e10) {
            AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.PREFERENCES, "Unexpected data type found for key " + str, e10, false, false, false, false, 120, null);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    public final boolean registerClient(@Nullable String str) {
        return ((SharedPreferences) this.registerClient.getValue()).contains(str);
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    public final void AFLogger(@Nullable String str) {
        ((SharedPreferences) this.registerClient.getValue()).edit().remove(str).apply();
    }

    @Override // com.appsflyer.internal.AFc1kSDK
    /* JADX INFO: renamed from: d */
    public final void mo9483d(@Nullable String str, int i10) {
        ((SharedPreferences) this.registerClient.getValue()).edit().putInt(str, i10).apply();
    }
}
