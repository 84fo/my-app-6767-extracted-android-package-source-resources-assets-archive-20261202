package p597yl;

import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.externalidentityplatforminterface.generated.ExternalIdentityProvider;
import com.roblox.protocols.externalidentityplatforminterface.generated.ExternalIdentityStatus;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p135fn.C5266c;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yl.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001d\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, m29992d2 = {"Lyl/f;", "Lyl/a;", "<init>", "()V", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProvider;", "provider", BuildConfig.FLAVOR, "b", "(Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProvider;)V", BuildConfig.FLAVOR, "result", "errorClass", BuildConfig.FLAVOR, "durationMs", "a", "(Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProvider;Ljava/lang/String;Ljava/lang/String;J)V", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityStatus;", "status", "j", "(Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityStatus;)Ljava/lang/String;", "h", "(Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProvider;)Ljava/lang/String;", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "Lzt/h;", "e", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "launchConfig", "c", "f", "resultConfig", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13291f implements InterfaceC13286a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13291f f48640a = new C13291f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h launchConfig = C13941i.m52686a(new Function0() { // from class: yl.d
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C13291f.m50760g();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h resultConfig = C13941i.m52686a(new Function0() { // from class: yl.e
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C13291f.m50761i();
        }
    });

    /* JADX INFO: renamed from: yl.f$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48643a;

        static {
            int[] iArr = new int[ExternalIdentityProvider.values().length];
            try {
                iArr[ExternalIdentityProvider.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExternalIdentityProvider.APPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f48643a = iArr;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final TelemetryConfig m50760g() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("externalIdentityLaunch", C7221p0.m30227c(TelemetryBackend.EVENT_INGEST));
        aVar.mo24359c(Integer.valueOf(BacktraceMetrics.defaultTimeBetweenRetriesMs));
        aVar.mo24358b(2026, 9, 29);
        aVar.mo24357a("Native external identity provider UI was launched");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: i */
    public static final TelemetryConfig m50761i() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("externalIdentityResult", C7221p0.m30227c(TelemetryBackend.EVENT_INGEST));
        aVar.mo24359c(Integer.valueOf(BacktraceMetrics.defaultTimeBetweenRetriesMs));
        aVar.mo24358b(2026, 9, 29);
        aVar.mo24357a("Native external identity provider interaction completed");
        return aVar.m24377d();
    }

    @Override // p597yl.InterfaceC13286a
    /* JADX INFO: renamed from: a */
    public void mo50756a(@NotNull ExternalIdentityProvider provider, @NotNull String result, @Nullable String errorClass, long durationMs) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(result, "result");
        TelemetryConfig telemetryConfigM50763f = m50763f();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24363d("externalIdentity");
        bVar.mo24362c("provider", f48640a.m50764h(provider));
        bVar.mo24362c("result", result);
        if (errorClass != null && errorClass.length() != 0) {
            bVar.mo24362c("errorClass", errorClass);
        }
        bVar.mo24366g("durationMs", durationMs);
        C5266c.m24375h(telemetryConfigM50763f, bVar.m24388l());
    }

    @Override // p597yl.InterfaceC13286a
    /* JADX INFO: renamed from: b */
    public void mo50757b(@NotNull ExternalIdentityProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        TelemetryConfig telemetryConfigM50762e = m50762e();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24363d("externalIdentity");
        bVar.mo24362c("provider", f48640a.m50764h(provider));
        C5266c.m24375h(telemetryConfigM50762e, bVar.m24388l());
    }

    /* JADX INFO: renamed from: e */
    public final TelemetryConfig m50762e() {
        return (TelemetryConfig) launchConfig.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final TelemetryConfig m50763f() {
        return (TelemetryConfig) resultConfig.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final String m50764h(ExternalIdentityProvider provider) {
        int i10 = a.f48643a[provider.ordinal()];
        if (i10 == 1) {
            return Payload.SOURCE_GOOGLE;
        }
        if (i10 == 2) {
            return "apple";
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final String m50765j(@NotNull ExternalIdentityStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        String lowerCase = status.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
