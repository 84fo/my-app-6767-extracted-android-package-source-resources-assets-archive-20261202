package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import com.github.luben.zstd.BuildConfig;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7258g0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;
import p638kotlin.text.Regex;
import p638kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0015\u0010\u0011\u001a\u00020\u000e8BX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0015\u0010\u000f\u001a\u00020\u000e8BX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u0015R\u0011\u0010\u0012\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u0015"}, m29992d2 = {"Lcom/appsflyer/internal/AFd1jSDK;", BuildConfig.FLAVOR, "Lcom/appsflyer/internal/AFc1iSDK;", "p0", "Lcom/appsflyer/internal/AFc1kSDK;", "p1", "<init>", "(Lcom/appsflyer/internal/AFc1iSDK;Lcom/appsflyer/internal/AFc1kSDK;)V", "i", "Lcom/appsflyer/internal/AFc1iSDK;", "registerClient", "v", "Lcom/appsflyer/internal/AFc1kSDK;", "d", BuildConfig.FLAVOR, "w", "Lzt/h;", "unregisterClient", "AFKeystoreWrapper", BuildConfig.FLAVOR, "()Z", "()Ljava/lang/String;", "AFLogger", "AFa1tSDK"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class AFd1jSDK {

    /* JADX INFO: renamed from: d */
    @Nullable
    public static AFd1gSDK f7628d;

    /* JADX INFO: renamed from: AFKeystoreWrapper, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h w;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final AFc1iSDK registerClient;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private final AFc1kSDK d;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13940h unregisterClient;

    /* JADX INFO: renamed from: AFa1tSDK, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static String AFLogger = "https://%scdn-%ssettings.%s/android/v2/%s/settings";

    @NotNull
    public static String unregisterClient = "https://%scdn-%stestsettings.%s/android/v2/%s/settings";

    @NotNull
    public static List<String> registerClient = C7220p.m30218n("googleplay", "playstore", "googleplaystore");

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1jSDK$AFa1tSDK, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u001e\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\"\u0004\b\b\u0010\u000f"}, m29992d2 = {"Lcom/appsflyer/internal/AFd1jSDK$AFa1tSDK;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "AFLogger", "Ljava/lang/String;", "AFKeystoreWrapper", "unregisterClient", "registerClient", BuildConfig.FLAVOR, "Ljava/util/List;", "Lcom/appsflyer/internal/AFd1gSDK;", "d", "Lcom/appsflyer/internal/AFd1gSDK;", "(Lcom/appsflyer/internal/AFd1gSDK;)V"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static void unregisterClient(@Nullable AFd1gSDK aFd1gSDK) {
            AFd1jSDK.f7628d = aFd1gSDK;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class AFa1ySDK {
        public static final /* synthetic */ int[] AFKeystoreWrapper;

        static {
            int[] iArr = new int[AFd1dSDK.values().length];
            try {
                iArr[AFd1dSDK.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFd1dSDK.API.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AFd1dSDK.RC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            AFKeystoreWrapper = iArr;
        }
    }

    public AFd1jSDK(@NotNull AFc1iSDK aFc1iSDK, @NotNull AFc1kSDK aFc1kSDK) {
        Intrinsics.checkNotNullParameter(aFc1iSDK, "");
        Intrinsics.checkNotNullParameter(aFc1kSDK, "");
        this.registerClient = aFc1iSDK;
        this.d = aFc1kSDK;
        this.unregisterClient = C13941i.m52686a(new Function0() { // from class: com.appsflyer.internal.c0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AFd1jSDK.m9498d(this.f7829a);
            }
        });
        this.w = C13941i.m52686a(new Function0() { // from class: com.appsflyer.internal.d0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AFd1jSDK.AFKeystoreWrapper(this.f7832a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AFKeystoreWrapper(AFd1jSDK aFd1jSDK) throws NoSuchAlgorithmException {
        String packageName = aFd1jSDK.registerClient.f7609d.f7656d.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        String str = packageName + ((String) aFd1jSDK.unregisterClient.getValue());
        Intrinsics.checkNotNullParameter(str, "");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
        String strEncodeToString = Base64.encodeToString(bArrDigest, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "");
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "");
        String lowerCase = strEncodeToString.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        String strSubstring = new Regex("[^\\w]+").replace(lowerCase, BuildConfig.FLAVOR).substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        return strSubstring + ".";
    }

    public static final void AFLogger(@Nullable AFd1gSDK aFd1gSDK) {
        Companion.unregisterClient(aFd1gSDK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final String m9498d(AFd1jSDK aFd1jSDK) {
        AFc1kSDK aFc1kSDK = aFd1jSDK.d;
        String strAFLogger = aFd1jSDK.registerClient.AFLogger("CHANNEL");
        String str = BuildConfig.FLAVOR;
        if (strAFLogger != null && strAFLogger.equals(BuildConfig.FLAVOR)) {
            strAFLogger = null;
        }
        String strM9445d = AFa1tSDK.m9445d(aFc1kSDK, strAFLogger);
        if (strM9445d != null && !StringsKt.m30512p0(strM9445d)) {
            String string = StringsKt.m30509n1(strM9445d).toString();
            List<String> list = registerClient;
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            String lowerCase = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            if (list.contains(lowerCase)) {
                AFLogger aFLogger = AFLogger.INSTANCE;
                LogTag logTag = LogTag.GENERAL;
                C7258g0 c7258g0 = C7258g0.f28165a;
                String str2 = String.format(Locale.US, "AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", Arrays.copyOf(new Object[]{string}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "");
                AFLoggerBase.w$default(aFLogger, logTag, str2, false, 4, null);
                strM9445d = BuildConfig.FLAVOR;
            } else {
                strM9445d = "-" + string;
            }
        }
        if (strM9445d != null) {
            str = strM9445d;
        }
        return StringsKt.m30509n1(str).toString();
    }

    @NotNull
    public final String registerClient() {
        int i10 = AFa1ySDK.AFKeystoreWrapper[(f7628d == null ? AFd1dSDK.DEFAULT : AFd1dSDK.API).ordinal()];
        if (i10 == 1) {
            return (String) this.w.getValue();
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return BuildConfig.FLAVOR;
            }
            throw new C13944l();
        }
        AFd1gSDK aFd1gSDK = f7628d;
        String str = aFd1gSDK != null ? aFd1gSDK.registerClient : null;
        return str == null ? BuildConfig.FLAVOR : str;
    }

    public static boolean AFKeystoreWrapper() {
        return f7628d == null;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m9499d() {
        AFd1dSDK aFd1dSDK;
        if (f7628d == null) {
            aFd1dSDK = AFd1dSDK.DEFAULT;
        } else {
            aFd1dSDK = AFd1dSDK.API;
        }
        int i10 = AFa1ySDK.AFKeystoreWrapper[aFd1dSDK.ordinal()];
        if (i10 == 1) {
            return "appsflyersdk.com";
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return BuildConfig.FLAVOR;
            }
            throw new C13944l();
        }
        AFd1gSDK aFd1gSDK = f7628d;
        String str = aFd1gSDK != null ? aFd1gSDK.AFLogger : null;
        return str == null ? BuildConfig.FLAVOR : str;
    }
}
