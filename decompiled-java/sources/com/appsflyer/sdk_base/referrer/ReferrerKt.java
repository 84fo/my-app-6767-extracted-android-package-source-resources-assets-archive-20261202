package com.appsflyer.sdk_base.referrer;

import android.content.ComponentName;
import android.content.Context;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a/\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Ljava/lang/Class;", "Lcom/appsflyer/sdk_base/referrer/BaseReferrerInitProvider;", "Landroid/content/Context;", "context", "Lcom/appsflyer/sdk_base/logger/AFLoggerBase;", "logger", "Lzt/n;", BuildConfig.FLAVOR, "disableInitProvider", "(Ljava/lang/Class;Landroid/content/Context;Lcom/appsflyer/sdk_base/logger/AFLoggerBase;)Ljava/lang/Object;", "sdk_base_release"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class ReferrerKt {
    @NotNull
    public static final Object disableInitProvider(@NotNull Class<? extends BaseReferrerInitProvider> cls, @NotNull Context context, @NotNull AFLoggerBase logger) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls), 2, 1);
            AFLoggerBase.d$default(logger, LogTag.RFR_INIT_PROVIDER, "Disabled provider: " + cls.getName(), false, 4, null);
            return C13946n.m52691b(Unit.f28062a);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(th2));
        }
    }
}
