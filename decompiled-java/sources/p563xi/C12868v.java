package p563xi;

import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryStandardizedField;
import org.jetbrains.annotations.NotNull;
import p135fn.C5266c;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xi.v */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010!\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001b\u0010$\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u001b\u0010'\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u001aR\u001b\u0010*\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u001aR\u001b\u0010-\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u001aR\u001b\u0010/\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b.\u0010\u001a¨\u00060"}, m29992d2 = {"Lxi/v;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "B", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "error", "y", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "A", "z", "(Ljava/lang/Throwable;)V", "outcome", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryBackend;", "backend", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "i", "(Ljava/lang/String;Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryBackend;)Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "t", "b", "Lzt/h;", "r", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "successCounter", "c", "s", "successEvent", "d", "l", "failureCounter", "e", "m", "failureEvent", "f", "p", "recoverySuccessCounter", "g", "q", "recoverySuccessEvent", "h", "n", "recoveryFailureCounter", "o", "recoveryFailureEvent", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12868v {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12868v f47146a = new C12868v();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h successCounter = C13941i.m52686a(new Function0() { // from class: xi.n
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12868v.m49240C();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h successEvent = C13941i.m52686a(new Function0() { // from class: xi.o
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12868v.m49241D();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h failureCounter = C13941i.m52686a(new Function0() { // from class: xi.p
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12868v.m49250j();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h failureEvent = C13941i.m52686a(new Function0() { // from class: xi.q
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12868v.m49251k();
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h recoverySuccessCounter = C13941i.m52686a(new Function0() { // from class: xi.r
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12868v.m49254w();
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h recoverySuccessEvent = C13941i.m52686a(new Function0() { // from class: xi.s
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12868v.m49255x();
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h recoveryFailureCounter = C13941i.m52686a(new Function0() { // from class: xi.t
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12868v.m49252u();
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h recoveryFailureEvent = C13941i.m52686a(new Function0() { // from class: xi.u
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12868v.m49253v();
        }
    });

    /* JADX INFO: renamed from: C */
    public static final TelemetryConfig m49240C() {
        return f47146a.m49258i("SuccessCounter", TelemetryBackend.COUNTER);
    }

    /* JADX INFO: renamed from: D */
    public static final TelemetryConfig m49241D() {
        return f47146a.m49258i("Success", TelemetryBackend.EVENT_INGEST);
    }

    /* JADX INFO: renamed from: j */
    public static final TelemetryConfig m49250j() {
        return f47146a.m49258i("FailureCounter", TelemetryBackend.COUNTER);
    }

    /* JADX INFO: renamed from: k */
    public static final TelemetryConfig m49251k() {
        return f47146a.m49258i("Failure", TelemetryBackend.EVENT_INGEST);
    }

    /* JADX INFO: renamed from: u */
    public static final TelemetryConfig m49252u() {
        return f47146a.m49267t("FailureCounter", TelemetryBackend.COUNTER);
    }

    /* JADX INFO: renamed from: v */
    public static final TelemetryConfig m49253v() {
        return f47146a.m49267t("Failure", TelemetryBackend.EVENT_INGEST);
    }

    /* JADX INFO: renamed from: w */
    public static final TelemetryConfig m49254w() {
        return f47146a.m49267t("SuccessCounter", TelemetryBackend.COUNTER);
    }

    /* JADX INFO: renamed from: x */
    public static final TelemetryConfig m49255x() {
        return f47146a.m49267t("Success", TelemetryBackend.EVENT_INGEST);
    }

    /* JADX INFO: renamed from: A */
    public final void m49256A() {
        C5266c.m24373f(m49263p(), 0.0d, 2, null);
        TelemetryConfig telemetryConfigM49264q = m49264q();
        C5266c.b bVar = new C5266c.b();
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24375h(telemetryConfigM49264q, bVar.m24388l());
    }

    /* JADX INFO: renamed from: B */
    public final void m49257B(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C5266c.m24373f(m49265r(), 0.0d, 2, null);
        TelemetryConfig telemetryConfigM49266s = m49266s();
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("iconName", name);
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24375h(telemetryConfigM49266s, bVar.m24388l());
    }

    /* JADX INFO: renamed from: i */
    public final TelemetryConfig m49258i(String outcome, TelemetryBackend backend) {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeAppIconSet" + outcome + "Android", C7221p0.m30227c(backend));
        aVar.mo24358b(2026, 10, 6);
        aVar.mo24357a("App icon request outcome; iconName is the logical name (empty for default).");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: l */
    public final TelemetryConfig m49259l() {
        return (TelemetryConfig) failureCounter.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final TelemetryConfig m49260m() {
        return (TelemetryConfig) failureEvent.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final TelemetryConfig m49261n() {
        return (TelemetryConfig) recoveryFailureCounter.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final TelemetryConfig m49262o() {
        return (TelemetryConfig) recoveryFailureEvent.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final TelemetryConfig m49263p() {
        return (TelemetryConfig) recoverySuccessCounter.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final TelemetryConfig m49264q() {
        return (TelemetryConfig) recoverySuccessEvent.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final TelemetryConfig m49265r() {
        return (TelemetryConfig) successCounter.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final TelemetryConfig m49266s() {
        return (TelemetryConfig) successEvent.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final TelemetryConfig m49267t(String outcome, TelemetryBackend backend) {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeAppIconRecovery" + outcome + "Android", C7221p0.m30227c(backend));
        aVar.mo24358b(2026, 10, 8);
        aVar.mo24357a("Outcome of restoring the default launcher alias when no alias is enabled.");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: y */
    public final void m49268y(@NotNull String name, @NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(error, "error");
        Log.w("LauncherIconManager", "App icon '" + name + "' failed", error);
        C5266c.m24373f(m49259l(), 0.0d, 2, null);
        TelemetryConfig telemetryConfigM49260m = m49260m();
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("iconName", name);
        String name2 = error.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        bVar.mo24362c("errorClass", name2);
        String message = error.getMessage();
        if (message == null) {
            message = BuildConfig.FLAVOR;
        }
        bVar.mo24362c("errorMessage", message);
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24375h(telemetryConfigM49260m, bVar.m24388l());
    }

    /* JADX INFO: renamed from: z */
    public final void m49269z(@NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Log.w("LauncherIconManager", "Could not restore launcher entry", error);
        C5266c.m24373f(m49261n(), 0.0d, 2, null);
        TelemetryConfig telemetryConfigM49262o = m49262o();
        C5266c.b bVar = new C5266c.b();
        String name = error.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        bVar.mo24362c("errorClass", name);
        String message = error.getMessage();
        if (message == null) {
            message = BuildConfig.FLAVOR;
        }
        bVar.mo24362c("errorMessage", message);
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24375h(telemetryConfigM49262o, bVar.m24388l());
    }
}
