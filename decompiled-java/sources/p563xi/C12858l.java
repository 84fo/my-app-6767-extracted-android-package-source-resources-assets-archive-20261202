package p563xi;

import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryData;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryStandardizedField;
import org.jetbrains.annotations.NotNull;
import p135fn.C5266c;
import p155gk.C5940f;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.C13950r;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xi.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\bJ\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0015\u0010\u0010R!\u0010\u001c\u001a\u00020\u00168BX\u0083\u0084\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u0019\u0010\u001aR!\u0010 \u001a\u00020\u00168BX\u0083\u0084\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001e\u0010\u001aR\u001b\u0010#\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001b\u0010&\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u001aR\u001b\u0010)\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u001aR\u001b\u0010,\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010\u001aR\u001b\u0010/\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0018\u001a\u0004\b.\u0010\u001aR\u001b\u00101\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b0\u0010\u001a¨\u00062"}, m29992d2 = {"Lxi/l;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "classicActive", BuildConfig.FLAVOR, "t", "(Z)V", "Lgk/f$a;", "migration", "v", "(Lgk/f$a;)V", BuildConfig.FLAVOR, "error", "r", "(ZLjava/lang/Throwable;)V", BuildConfig.FLAVOR, "q", "(Z)Ljava/lang/String;", "u", "s", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "b", "Lzt/h;", "l", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "getSetSuccessConfig$annotations", "setSuccessConfig", "c", "i", "getSetFailureConfig$annotations", "setFailureConfig", "d", "m", "setSuccessCounterConfig", "e", "n", "setSuccessEventConfig", "f", "j", "setFailureCounterConfig", "g", "k", "setFailureEventConfig", "h", "o", "shortcutMigrationCounterConfig", "p", "shortcutMigrationEventConfig", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12858l {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12858l f47125a = new C12858l();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h setSuccessConfig = C13941i.m52686a(new Function0() { // from class: xi.d
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12858l.m49213z();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h setFailureConfig = C13941i.m52686a(new Function0() { // from class: xi.e
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12858l.m49210w();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h setSuccessCounterConfig = C13941i.m52686a(new Function0() { // from class: xi.f
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12858l.m49198A();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h setSuccessEventConfig = C13941i.m52686a(new Function0() { // from class: xi.g
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12858l.m49199B();
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h setFailureCounterConfig = C13941i.m52686a(new Function0() { // from class: xi.h
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12858l.m49211x();
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h setFailureEventConfig = C13941i.m52686a(new Function0() { // from class: xi.i
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12858l.m49212y();
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h shortcutMigrationCounterConfig = C13941i.m52686a(new Function0() { // from class: xi.j
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12858l.m49200C();
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h shortcutMigrationEventConfig = C13941i.m52686a(new Function0() { // from class: xi.k
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C12858l.m49201D();
        }
    });

    /* JADX INFO: renamed from: A */
    public static final TelemetryConfig m49198A() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeClassicIconSetSuccessCounterAndroid", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 9, 4);
        aVar.mo24357a("Counter for successful Classic Theme launcher-icon swaps.");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: B */
    public static final TelemetryConfig m49199B() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeClassicIconSetSuccessAndroid", C7221p0.m30227c(TelemetryBackend.EVENT_INGEST));
        aVar.mo24358b(2026, 9, 4);
        aVar.mo24357a("Event for a successful Classic Theme launcher-icon swap (iconName: \"classic\" = swapped to the Classic icon, \"default\" = reverted).");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: C */
    public static final TelemetryConfig m49200C() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeClassicIconShortcutMigrationCounterAndroid", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 9, 18);
        aVar.mo24357a("Counter for pinned-shortcut migrations off the launcher aliases, attempted during a Classic Theme launcher-icon swap.");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: D */
    public static final TelemetryConfig m49201D() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeClassicIconShortcutMigrationAndroid", C7221p0.m30227c(TelemetryBackend.EVENT_INGEST));
        aVar.mo24358b(2026, 9, 18);
        aVar.mo24357a("Event for a pinned-shortcut migration off the launcher aliases during a Classic Theme launcher-icon swap (outcome: \"migrated\" or \"failed\", the number of shortcuts involved, and the failure reason). A failure means the icon swap was deferred to protect the shortcuts.");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: w */
    public static final TelemetryConfig m49210w() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeClassicIconSetFailureAndroid", C7223q0.m30234g(TelemetryBackend.COUNTER, TelemetryBackend.EVENT_INGEST));
        aVar.mo24359c(Integer.valueOf(C1336h.m7066a().mo7163N4()));
        aVar.mo24358b(2026, 8, 28);
        aVar.mo24357a("A Classic Theme launcher-icon swap failed; the event carries classicActive and the error class/message (the counter carries classicActive only).");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: x */
    public static final TelemetryConfig m49211x() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeClassicIconSetFailureCounterAndroid", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 9, 4);
        aVar.mo24357a("Counter for a failed Classic Theme launcher-icon swap.");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: y */
    public static final TelemetryConfig m49212y() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeClassicIconSetFailureAndroid", C7221p0.m30227c(TelemetryBackend.EVENT_INGEST));
        aVar.mo24358b(2026, 9, 4);
        aVar.mo24357a("Event for a failed Classic Theme launcher-icon swap, with error details.");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: z */
    public static final TelemetryConfig m49213z() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("SystemThemeClassicIconSetSuccessAndroid", C7223q0.m30234g(TelemetryBackend.COUNTER, TelemetryBackend.EVENT_INGEST));
        aVar.mo24359c(Integer.valueOf(C1336h.m7066a().mo7163N4()));
        aVar.mo24358b(2026, 8, 28);
        aVar.mo24357a("Successful Classic Theme launcher-icon swaps (classicActive: true = swapped to the Classic icon, false = reverted to default).");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: i */
    public final TelemetryConfig m49214i() {
        return (TelemetryConfig) setFailureConfig.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final TelemetryConfig m49215j() {
        return (TelemetryConfig) setFailureCounterConfig.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final TelemetryConfig m49216k() {
        return (TelemetryConfig) setFailureEventConfig.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final TelemetryConfig m49217l() {
        return (TelemetryConfig) setSuccessConfig.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final TelemetryConfig m49218m() {
        return (TelemetryConfig) setSuccessCounterConfig.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final TelemetryConfig m49219n() {
        return (TelemetryConfig) setSuccessEventConfig.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final TelemetryConfig m49220o() {
        return (TelemetryConfig) shortcutMigrationCounterConfig.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final TelemetryConfig m49221p() {
        return (TelemetryConfig) shortcutMigrationEventConfig.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final String m49222q(boolean classicActive) {
        return classicActive ? "classic" : "default";
    }

    /* JADX INFO: renamed from: r */
    public final void m49223r(boolean classicActive, @NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (!C1336h.m7066a().mo7421y0()) {
            m49224s(classicActive, error);
            return;
        }
        C5266c.m24373f(m49215j(), 0.0d, 2, null);
        TelemetryConfig telemetryConfigM49216k = m49216k();
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("iconName", f47125a.m49222q(classicActive));
        String name = error.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        bVar.mo24362c("errorClass", name);
        String message = error.getMessage();
        if (message == null) {
            message = BuildConfig.FLAVOR;
        }
        bVar.mo24362c("errorMessage", message);
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24375h(telemetryConfigM49216k, bVar.m24388l());
    }

    /* JADX INFO: renamed from: s */
    public final void m49224s(boolean classicActive, Throwable error) {
        TelemetryConfig telemetryConfigM49214i = m49214i();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24364e("classicActive", classicActive);
        TelemetryStandardizedField telemetryStandardizedField = TelemetryStandardizedField.ADD_OS_INFO;
        bVar.mo24367h(telemetryStandardizedField);
        C5266c.m24374g(telemetryConfigM49214i, bVar.m24388l(), 0.0d, 4, null);
        TelemetryConfig telemetryConfigM49214i2 = m49214i();
        C5266c.b bVar2 = new C5266c.b();
        bVar2.mo24364e("classicActive", classicActive);
        String name = error.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        bVar2.mo24362c("errorClass", name);
        String message = error.getMessage();
        if (message == null) {
            message = BuildConfig.FLAVOR;
        }
        bVar2.mo24362c("errorMessage", message);
        bVar2.mo24367h(telemetryStandardizedField);
        C5266c.m24375h(telemetryConfigM49214i2, bVar2.m24388l());
    }

    /* JADX INFO: renamed from: t */
    public final void m49225t(boolean classicActive) {
        if (!C1336h.m7066a().mo7421y0()) {
            m49226u(classicActive);
            return;
        }
        C5266c.m24373f(m49218m(), 0.0d, 2, null);
        TelemetryConfig telemetryConfigM49219n = m49219n();
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("iconName", f47125a.m49222q(classicActive));
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24375h(telemetryConfigM49219n, bVar.m24388l());
    }

    /* JADX INFO: renamed from: u */
    public final void m49226u(boolean classicActive) {
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24364e("classicActive", classicActive);
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        TelemetryData telemetryDataM24388l = bVar.m24388l();
        C5266c.m24374g(m49217l(), telemetryDataM24388l, 0.0d, 4, null);
        C5266c.m24375h(m49217l(), telemetryDataM24388l);
    }

    /* JADX INFO: renamed from: v */
    public final void m49227v(@NotNull C5940f.a migration) {
        C13950r c13950r;
        Intrinsics.checkNotNullParameter(migration, "migration");
        if (migration instanceof C5940f.a.c) {
            return;
        }
        if (migration instanceof C5940f.a.Migrated) {
            c13950r = new C13950r("migrated", Integer.valueOf(((C5940f.a.Migrated) migration).getCount()), null);
        } else {
            if (!(migration instanceof C5940f.a.Failed)) {
                throw new C13944l();
            }
            C5940f.a.Failed failed = (C5940f.a.Failed) migration;
            c13950r = new C13950r("failed", Integer.valueOf(failed.getCount()), failed.getReason());
        }
        String str = (String) c13950r.m52702a();
        int iIntValue = ((Number) c13950r.m52703b()).intValue();
        String str2 = (String) c13950r.m52704c();
        C5266c.m24373f(m49220o(), 0.0d, 2, null);
        TelemetryConfig telemetryConfigM49221p = m49221p();
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("outcome", str);
        bVar.mo24365f("shortcutCount", iIntValue);
        if (str2 != null) {
            bVar.mo24362c("failureReason", str2);
        }
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24375h(telemetryConfigM49221p, bVar.m24388l());
    }
}
