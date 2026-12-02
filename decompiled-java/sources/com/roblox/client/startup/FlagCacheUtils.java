package com.roblox.client.startup;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Keep;
import bh.C1250b1;
import bi.C1336h;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.startup.FlagCacheUtils;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEvent;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventData;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import com.roblox.universalapp.logging.LoggingProtocol;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import lu.C7719i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p135fn.C5266c;
import p140fu.C5447c;
import p200ik.FetchFlagResult;
import p340ok.C9727w;
import p634zt.C13941i;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.Charsets;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001UB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001d\u0010\u0003J\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010\u000eJ\u001f\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\u0012J\u0017\u0010#\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020%H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020%2\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u00105J\u0018\u00107\u001a\u0002062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087@¢\u0006\u0004\b7\u00108R\u0014\u00109\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010:R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010=\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010:R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010CR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010GR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u0010:R\u0014\u0010M\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010:R\u0014\u0010N\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010:R\u001b\u0010T\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S¨\u0006V"}, m29992d2 = {"Lcom/roblox/client/startup/FlagCacheUtils;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "fileName", "Ljava/io/File;", "getFlagCacheFileByName", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "getLegacyCacheFile", "Lcom/roblox/client/startup/b$b;", "readAndBurnVersionBFlagCache", "(Landroid/content/Context;)Lcom/roblox/client/startup/b$b;", Payload.RESPONSE, BuildConfig.FLAVOR, "storePendingVersionBWrite", "(Lcom/roblox/client/startup/b$b;Landroid/content/Context;)V", "flushPendingVersionBWrite", "(Landroid/content/Context;)V", "getLastCacheOutcomeValue", "()Ljava/lang/String;", "Lcom/roblox/client/startup/FlagCacheUtils$a;", "outcome", "recordVersionBCacheOutcome", "(Lcom/roblox/client/startup/FlagCacheUtils$a;)V", "flushPendingVersionBTelemetry", "recordRetryDialogShown", "flushRetryDialogTelemetry", "getVersionBCacheChannelMiss", "(Landroid/content/Context;)Lcom/roblox/client/startup/FlagCacheUtils$a;", "tryLoadVersionBCache", "writeVersionBCacheFromResponse", "errorMessage", "sendVersionBCacheWriteErrorEvent", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "writeUncompressedFlagCacheFile", "(Lcom/roblox/client/startup/b$b;Landroid/content/Context;)Z", "readVersionBCachedChannel", "(Landroid/content/Context;)Ljava/lang/String;", "channel", "writeVersionBCachedChannel", "(Landroid/content/Context;Ljava/lang/String;)V", "wasVersionBCacheWrittenByWorker", "(Landroid/content/Context;)Z", "byWorker", "setVersionBCacheWrittenByWorker", "(Landroid/content/Context;Z)V", "cachedChannel", "currentChannel", "isChannelMismatch", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lik/f0;", "scheduledFetchFlag", "(Landroid/content/Context;Leu/b;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "DEFAULT_FLAG_CACHE_SUBDIRECTORY_NAME", "DEFAULT_FLAG_CACHE_VB_FILE_NAME", "FLAG_CACHE_PREFS_NAME", "Lav/p0;", "backgroundScope", "Lav/p0;", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingVersionBWrite", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingVersionBTelemetryOutcome", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRetryDialogShown", "Ljava/util/concurrent/atomic/AtomicBoolean;", "homePageAlreadyLoaded", BuildConfig.FLAVOR, "standardFields", "Ljava/util/List;", "FLAG_CACHE_CHANNEL_KEY", "FLAG_CACHE_WRITTEN_BY_WORKER_KEY", "PRODUCTION_CHANNEL_NAME", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "retryDialogCounter$delegate", "Lzt/h;", "getRetryDialogCounter", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "retryDialogCounter", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class FlagCacheUtils {

    @NotNull
    private static final String DEFAULT_FLAG_CACHE_SUBDIRECTORY_NAME = "cache";

    @NotNull
    private static final String DEFAULT_FLAG_CACHE_VB_FILE_NAME = "flag_cache_vb.dat";

    @NotNull
    private static final String FLAG_CACHE_CHANNEL_KEY = "versionBCachedChannelName";

    @NotNull
    private static final String FLAG_CACHE_PREFS_NAME = "cached_flag_prefs";

    @NotNull
    private static final String FLAG_CACHE_WRITTEN_BY_WORKER_KEY = "versionBCacheWrittenByWorker";

    @NotNull
    private static final String PRODUCTION_CHANNEL_NAME = "production";

    @NotNull
    private static final String TAG = "FlagCacheUtils";

    @NotNull
    public static final FlagCacheUtils INSTANCE = new FlagCacheUtils();

    @NotNull
    private static final InterfaceC1021p0 backgroundScope = C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(C0979g1.m5662b()));

    @NotNull
    private static final AtomicReference<C3055b.b> pendingVersionBWrite = new AtomicReference<>(null);

    @NotNull
    private static final AtomicReference<EnumC3040a> pendingVersionBTelemetryOutcome = new AtomicReference<>(null);

    @NotNull
    private static final AtomicBoolean pendingRetryDialogShown = new AtomicBoolean(false);

    @NotNull
    private static final AtomicBoolean homePageAlreadyLoaded = new AtomicBoolean(false);

    @NotNull
    private static final List<String> standardFields = C7218o.m30201d(RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_OS_INFO);

    /* JADX INFO: renamed from: retryDialogCounter$delegate, reason: from kotlin metadata */
    @NotNull
    private static final InterfaceC13940h retryDialogCounter = C13941i.m52686a(new Function0() { // from class: ik.g0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlagCacheUtils.retryDialogCounter_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: com.roblox.client.startup.FlagCacheUtils$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m29992d2 = {"Lcom/roblox/client/startup/FlagCacheUtils$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "g", "h", "i", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum EnumC3040a {
        SUCCESS("success"),
        MISS_NO_CACHED_CHANNEL("miss_no_cached_channel"),
        MISS_CHANNEL_MISMATCH("miss_channel_mismatch"),
        MISS_NO_FILE("miss_no_file"),
        MISS_EXPIRED("miss_expired"),
        MISS_READ_ERROR("miss_read_error"),
        MISS_BURN_FAILED("miss_burn_failed"),
        MISS_NETWORK_WON("miss_network_won");


        /* JADX INFO: renamed from: k */
        public static final /* synthetic */ InterfaceC6361a f12234k = C6362b.m27375a(m15923a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String value;

        EnumC3040a(String str) {
            this.value = str;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.FlagCacheUtils$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.startup.FlagCacheUtils$flushPendingVersionBWrite$1", m26366f = "FlagCacheUtils.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3041b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12236t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C3055b.b f12237u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Context f12238v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3041b(C3055b.b bVar, Context context, InterfaceC4681b<? super C3041b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12237u = bVar;
            this.f12238v = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3041b(this.f12237u, this.f12238v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3041b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12236t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            FlagCacheUtils.writeVersionBCacheFromResponse(this.f12237u, this.f12238v);
            if (C1336h.m7066a().mo7431z3()) {
                FlagCacheUtils.INSTANCE.setVersionBCacheWrittenByWorker(this.f12238v, false);
            }
            Log.i(FlagCacheUtils.TAG, "[VersionB] Pending write flushed.");
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.FlagCacheUtils$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Lik/f0;", "<anonymous>", "(Lav/p0;)Lik/f0;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.startup.FlagCacheUtils$scheduledFetchFlag$2", m26366f = "FlagCacheUtils.kt", m26367l = {121}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3042c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super FetchFlagResult>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f12239t;

        /* JADX INFO: renamed from: u */
        public int f12240u;

        /* JADX INFO: renamed from: v */
        public long f12241v;

        /* JADX INFO: renamed from: w */
        public int f12242w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Context f12243x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3042c(Context context, InterfaceC4681b<? super C3042c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12243x = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3042c(this.f12243x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super FetchFlagResult> interfaceC4681b) {
            return ((C3042c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0031  */
        /* JADX WARN: Code duplicated, block: B:12:0x0053  */
        /* JADX WARN: Code duplicated, block: B:19:0x0088 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:0x007a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:? A[LOOP:0: B:9:0x002f->B:60:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0086 -> B:20:0x0089). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 336
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.roblox.client.startup.FlagCacheUtils.C3042c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.FlagCacheUtils$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.startup.FlagCacheUtils$storePendingVersionBWrite$1", m26366f = "FlagCacheUtils.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3043d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12244t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f12245u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3043d(Context context, InterfaceC4681b<? super C3043d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12245u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3043d(this.f12245u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3043d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12244t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            FlagCacheUtils.flushPendingVersionBWrite(this.f12245u);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.FlagCacheUtils$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.startup.FlagCacheUtils$storePendingVersionBWrite$2", m26366f = "FlagCacheUtils.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3044e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12246t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f12247u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3044e(Context context, InterfaceC4681b<? super C3044e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12247u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3044e(this.f12247u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3044e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12246t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            FlagCacheUtils.flushPendingVersionBWrite(this.f12247u);
            return Unit.f28062a;
        }
    }

    private FlagCacheUtils() {
    }

    public static final void flushPendingVersionBTelemetry() {
        EnumC3040a andSet = pendingVersionBTelemetryOutcome.getAndSet(null);
        if (andSet == null) {
            Log.i(TAG, "[VersionB] No pending telemetry outcome to flush.");
            return;
        }
        RobloxTelemetryEvent robloxTelemetryEventM16290b = RobloxTelemetryEvent.builder().mo16245e(RobloxTelemetryEvent.ROBLOX_TELEMETRY_EVENT_TYPE).mo16243c(RobloxTelemetryEventConfig.builder().mo16247c(C7218o.m30201d(RobloxTelemetryEventConfig.POINTS_BACKEND)).mo16249e(C1336h.m7066a().mo7128I4()).mo16248d("VersionBFlagCacheOutcome").m16291b()).mo16244d(RobloxTelemetryEventData.builder().mo16251c(C7218o.m30201d(Pair.create("cacheOutcome", andSet.getValue()))).m16292b()).m16290b();
        Intrinsics.checkNotNull(robloxTelemetryEventM16290b);
        LoggingProtocol.m16517j(robloxTelemetryEventM16290b);
        Log.i(TAG, "[VersionB] Telemetry flushed: outcome=" + andSet.getValue());
    }

    public static final void flushPendingVersionBWrite(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        homePageAlreadyLoaded.set(true);
        C3055b.b andSet = pendingVersionBWrite.getAndSet(null);
        if (andSet == null) {
            Log.i(TAG, "[VersionB] No pending write to flush.");
        } else {
            C0997k.m5804d(backgroundScope, null, null, new C3041b(andSet, context, null), 3, null);
        }
    }

    public static final void flushRetryDialogTelemetry() {
        if (C1336h.m7066a().mo7408w1() && pendingRetryDialogShown.getAndSet(false)) {
            C5266c.m24373f(INSTANCE.getRetryDialogCounter(), 0.0d, 2, null);
            Log.i(TAG, "Retry dialog telemetry flushed.");
        }
    }

    private final File getFlagCacheFileByName(Context context, String fileName) {
        File file = new File(C1336h.m7066a().mo7083C1() ? context.getFilesDir() : context.getCacheDir(), DEFAULT_FLAG_CACHE_SUBDIRECTORY_NAME);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, fileName);
    }

    @NotNull
    public static final String getLastCacheOutcomeValue() {
        String value;
        EnumC3040a enumC3040a = pendingVersionBTelemetryOutcome.get();
        return (enumC3040a == null || (value = enumC3040a.getValue()) == null) ? "unknown" : value;
    }

    private final File getLegacyCacheFile(Context context, String fileName) {
        File file = new File(new File(context.getCacheDir(), DEFAULT_FLAG_CACHE_SUBDIRECTORY_NAME), fileName);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    private final TelemetryConfig getRetryDialogCounter() {
        return (TelemetryConfig) retryDialogCounter.getValue();
    }

    @Nullable
    public static final EnumC3040a getVersionBCacheChannelMiss(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FlagCacheUtils flagCacheUtils = INSTANCE;
        String versionBCachedChannel = flagCacheUtils.readVersionBCachedChannel(context);
        if (versionBCachedChannel == null) {
            return EnumC3040a.MISS_NO_CACHED_CHANNEL;
        }
        String strM6763W = C1250b1.m6763W();
        Intrinsics.checkNotNullExpressionValue(strM6763W, "getRobloxChannel(...)");
        if (flagCacheUtils.isChannelMismatch(versionBCachedChannel, strM6763W)) {
            return EnumC3040a.MISS_CHANNEL_MISMATCH;
        }
        return null;
    }

    private final boolean isChannelMismatch(String cachedChannel, String currentChannel) {
        boolean z10 = cachedChannel.length() == 0 || C7318x.m30622E(cachedChannel, PRODUCTION_CHANNEL_NAME, true);
        boolean z11 = currentChannel.length() == 0 || C7318x.m30622E(currentChannel, PRODUCTION_CHANNEL_NAME, true);
        return (z10 == z11 && (z10 || z11 || C7318x.m30622E(cachedChannel, currentChannel, true))) ? false : true;
    }

    private final C3055b.b readAndBurnVersionBFlagCache(Context context) {
        C3055b.b bVar;
        File legacyCacheFile;
        File flagCacheFileByName = getFlagCacheFileByName(context, DEFAULT_FLAG_CACHE_VB_FILE_NAME);
        if (C1336h.m7066a().mo7083C1() && !flagCacheFileByName.exists() && (legacyCacheFile = getLegacyCacheFile(context, DEFAULT_FLAG_CACHE_VB_FILE_NAME)) != null) {
            Log.i(TAG, "[VersionB] Migrating cache file from legacy cacheDir location.");
            flagCacheFileByName = legacyCacheFile;
        }
        if (!flagCacheFileByName.exists()) {
            Log.i(TAG, "[VersionB] No cache file found.");
            recordVersionBCacheOutcome(EnumC3040a.MISS_NO_FILE);
            return null;
        }
        long jLastModified = flagCacheFileByName.lastModified();
        C7321a.Companion companion = C7321a.INSTANCE;
        long jM30676w = C7321a.m30676w(C7322b.m30699p(6, EnumC13960b.HOURS));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLastModified > jM30676w) {
            Log.i(TAG, "[VersionB] Flag cache expired. lastWrite=" + jLastModified + " current=" + jCurrentTimeMillis + " expiryMs=" + jM30676w);
            flagCacheFileByName.delete();
            return new C3055b.b(BuildConfig.FLAVOR, BuildConfig.FLAVOR, jLastModified);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            bVar = new C3055b.b(C7719i.m31870h(flagCacheFileByName, Charsets.UTF_8), BuildConfig.FLAVOR, jLastModified);
        } catch (IOException e10) {
            Log.e(TAG, "[VersionB] Error reading cache file: " + e10.getMessage());
            recordVersionBCacheOutcome(EnumC3040a.MISS_READ_ERROR);
            bVar = null;
        }
        Log.i(TAG, "[FlagCache] Flag cache file read took " + (System.currentTimeMillis() - jCurrentTimeMillis2) + " ms");
        if (flagCacheFileByName.delete()) {
            return bVar;
        }
        recordVersionBCacheOutcome(EnumC3040a.MISS_BURN_FAILED);
        return null;
    }

    private final String readVersionBCachedChannel(Context context) {
        return context.getSharedPreferences(FLAG_CACHE_PREFS_NAME, 0).getString(FLAG_CACHE_CHANNEL_KEY, null);
    }

    public static final void recordRetryDialogShown() {
        pendingRetryDialogShown.set(true);
    }

    public static final void recordVersionBCacheOutcome(@NotNull EnumC3040a outcome) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        pendingVersionBTelemetryOutcome.set(outcome);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryConfig retryDialogCounter_delegate$lambda$0() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("AndroidRetryDialogShown", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 6, 10);
        aVar.mo24357a("Counts when the flag prefetch retry dialog is shown to the user");
        return aVar.m24377d();
    }

    private final void sendVersionBCacheWriteErrorEvent(String errorMessage) {
        RobloxTelemetryEvent robloxTelemetryEventM16290b = RobloxTelemetryEvent.builder().mo16245e(RobloxTelemetryEvent.ROBLOX_TELEMETRY_EVENT_TYPE).mo16243c(RobloxTelemetryEventConfig.builder().mo16247c(C7218o.m30201d(RobloxTelemetryEventConfig.POINTS_BACKEND)).mo16249e(C1336h.m7066a().mo7128I4()).mo16248d("VersionBFlagCacheWriteError").m16291b()).mo16244d(RobloxTelemetryEventData.builder().mo16251c(C7218o.m30201d(Pair.create("errorMessage", errorMessage))).m16292b()).m16290b();
        Intrinsics.checkNotNull(robloxTelemetryEventM16290b);
        LoggingProtocol.m16517j(robloxTelemetryEventM16290b);
        Log.i(TAG, "[VersionB] Write error telemetry sent: " + errorMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVersionBCacheWrittenByWorker(Context context, boolean byWorker) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(FLAG_CACHE_PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(FLAG_CACHE_WRITTEN_BY_WORKER_KEY, byWorker);
        editorEdit.apply();
    }

    public static final void storePendingVersionBWrite(@NotNull C3055b.b response, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM16129d = response.m16129d();
        if (strM16129d == null || strM16129d.length() == 0) {
            Log.e(TAG, "[VersionB] Pending write skipped: empty response.");
            return;
        }
        pendingVersionBWrite.set(response);
        Log.i(TAG, "[VersionB] Network payload stored.");
        if (homePageAlreadyLoaded.get()) {
            Log.i(TAG, "[VersionB] LUA_HOME_PAGE_LOADED already fired; flushing immediately.");
            C0997k.m5804d(backgroundScope, null, null, new C3043d(context, null), 3, null);
        } else {
            if (!C1336h.m7066a().mo7358p0() || C9727w.m38985a(context).equals("foreground")) {
                return;
            }
            Log.i(TAG, "[VersionB] Background launch; flushing cache write immediately.");
            C0997k.m5804d(backgroundScope, null, null, new C3044e(context, null), 3, null);
        }
    }

    @Nullable
    public static final C3055b.b tryLoadVersionBCache(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strM6763W = C1250b1.m6763W();
        FlagCacheUtils flagCacheUtils = INSTANCE;
        String versionBCachedChannel = flagCacheUtils.readVersionBCachedChannel(context);
        if (versionBCachedChannel == null) {
            Log.i(TAG, "[VersionB] No cached channel in SharedPreferences; treating as miss.");
            recordVersionBCacheOutcome(EnumC3040a.MISS_NO_CACHED_CHANNEL);
            return null;
        }
        Intrinsics.checkNotNull(strM6763W);
        if (flagCacheUtils.isChannelMismatch(versionBCachedChannel, strM6763W)) {
            Log.e(TAG, "[VersionB] Channel mismatch: cached='" + versionBCachedChannel + "' current='" + strM6763W + "'");
            recordVersionBCacheOutcome(EnumC3040a.MISS_CHANNEL_MISMATCH);
            return null;
        }
        Log.i(TAG, "[VersionB] Channel match: cached='" + versionBCachedChannel + "' current='" + strM6763W + "'");
        C3055b.b andBurnVersionBFlagCache = flagCacheUtils.readAndBurnVersionBFlagCache(context);
        if (andBurnVersionBFlagCache == null) {
            return null;
        }
        String strM16129d = andBurnVersionBFlagCache.m16129d();
        if (strM16129d != null) {
            if (strM16129d.length() <= 0) {
                strM16129d = null;
            }
            if (strM16129d != null) {
                return new C3055b.b(strM16129d, andBurnVersionBFlagCache.m16130e(), andBurnVersionBFlagCache.m16127b());
            }
        }
        Log.i(TAG, "[VersionB] Flag cache body is empty (expired).");
        recordVersionBCacheOutcome(EnumC3040a.MISS_EXPIRED);
        return null;
    }

    public static final boolean wasVersionBCacheWrittenByWorker(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1336h.m7066a().mo7431z3()) {
            return context.getSharedPreferences(FLAG_CACHE_PREFS_NAME, 0).getBoolean(FLAG_CACHE_WRITTEN_BY_WORKER_KEY, false);
        }
        return false;
    }

    private final boolean writeUncompressedFlagCacheFile(C3055b.b response, Context context) {
        String strM16129d = response.m16129d();
        if (strM16129d != null) {
            if (strM16129d.length() <= 0) {
                strM16129d = null;
            }
            if (strM16129d != null) {
                File flagCacheFileByName = getFlagCacheFileByName(context, DEFAULT_FLAG_CACHE_VB_FILE_NAME);
                File parentFile = flagCacheFileByName.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                try {
                    if (C1336h.m7066a().mo7286e6()) {
                        File fileCreateTempFile = File.createTempFile(DEFAULT_FLAG_CACHE_VB_FILE_NAME, ".tmp", flagCacheFileByName.getParentFile());
                        try {
                            Intrinsics.checkNotNull(fileCreateTempFile);
                            C7719i.m31872j(fileCreateTempFile, strM16129d, Charsets.UTF_8);
                            if (!fileCreateTempFile.renameTo(flagCacheFileByName)) {
                                throw new IOException("Failed to rename " + fileCreateTempFile.getName() + " to " + flagCacheFileByName.getName());
                            }
                            fileCreateTempFile.delete();
                        } catch (Throwable th2) {
                            fileCreateTempFile.delete();
                            throw th2;
                        }
                    } else {
                        C7719i.m31872j(flagCacheFileByName, strM16129d, Charsets.UTF_8);
                    }
                    Log.i(TAG, "[VersionB] Wrote uncompressed cache: " + strM16129d.length() + " chars to " + flagCacheFileByName.getAbsolutePath());
                    return true;
                } catch (IOException e10) {
                    Log.e(TAG, "[VersionB] Error writing uncompressed cache: " + e10.getMessage(), e10);
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "unknown IOException";
                    }
                    sendVersionBCacheWriteErrorEvent(message);
                }
            }
        }
        return false;
    }

    public static final void writeVersionBCacheFromResponse(@NotNull C3055b.b response, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM16129d = response.m16129d();
        if (strM16129d == null || strM16129d.length() == 0) {
            Log.e(TAG, "[VersionB] Cache write skipped: empty response.");
            return;
        }
        LoggingProtocol.m16520m("vb_cache_write_begin", null, 2, null);
        FlagCacheUtils flagCacheUtils = INSTANCE;
        if (!flagCacheUtils.writeUncompressedFlagCacheFile(response, context)) {
            Log.e(TAG, "[VersionB] Cache write failed.");
            return;
        }
        String strM6763W = C1250b1.m6763W();
        Intrinsics.checkNotNullExpressionValue(strM6763W, "getRobloxChannel(...)");
        flagCacheUtils.writeVersionBCachedChannel(context, strM6763W);
        LoggingProtocol.m16520m("vb_cache_write_end", null, 2, null);
        Log.i(TAG, "[VersionB] Cache write complete.");
    }

    private final void writeVersionBCachedChannel(Context context, String channel) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(FLAG_CACHE_PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(FLAG_CACHE_CHANNEL_KEY, channel);
        editorEdit.apply();
    }

    @Nullable
    public final Object scheduledFetchFlag(@NotNull Context context, @NotNull InterfaceC4681b<? super FetchFlagResult> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new C3042c(context, null), interfaceC4681b);
    }
}
