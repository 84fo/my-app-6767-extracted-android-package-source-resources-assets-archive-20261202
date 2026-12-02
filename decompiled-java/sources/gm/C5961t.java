package gm;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import org.jetbrains.annotations.NotNull;
import p135fn.C5266c;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gm.t */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R\u001b\u0010)\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R\u001b\u0010,\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"R\u001b\u0010/\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"R\u001b\u00101\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b0\u0010\"¨\u00062"}, m29992d2 = {"Lgm/t;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "isAuthenticated", BuildConfig.FLAVOR, "localeCountry", BuildConfig.FLAVOR, "m", "(ZLjava/lang/String;)V", "destination", "success", "o", "(Ljava/lang/String;Z)V", "updateType", "p", "(Ljava/lang/String;)V", "codeName", "n", "(Ljava/lang/String;Ljava/lang/String;Z)V", BuildConfig.FLAVOR, "bucket", "group", "r", "(ILjava/lang/String;)V", BuildConfig.FLAVOR, "btid", "q", "(JILjava/lang/String;)V", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "b", "Lzt/h;", "g", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "pgsAuthenticatedCounter", "c", "k", "pgsReplicatorCounter", "d", "l", "pgsStreakCounter", "e", "j", "pgsGrantAchievementCounter", "f", "i", "pgsExperimentStartupEvent", "h", "pgsExperimentEnrollmentEvent", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5961t {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C5961t f23095a = new C5961t();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h pgsAuthenticatedCounter = C13941i.m52686a(new Function0() { // from class: gm.n
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5961t.m26223s();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h pgsReplicatorCounter = C13941i.m52686a(new Function0() { // from class: gm.o
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5961t.m26227w();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h pgsStreakCounter = C13941i.m52686a(new Function0() { // from class: gm.p
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5961t.m26228x();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h pgsGrantAchievementCounter = C13941i.m52686a(new Function0() { // from class: gm.q
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5961t.m26226v();
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h pgsExperimentStartupEvent = C13941i.m52686a(new Function0() { // from class: gm.r
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5961t.m26225u();
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h pgsExperimentEnrollmentEvent = C13941i.m52686a(new Function0() { // from class: gm.s
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5961t.m26224t();
        }
    });

    /* JADX INFO: renamed from: s */
    public static final TelemetryConfig m26223s() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("pgs_authenticated_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 10, 14);
        aVar.mo24357a("PGS authenticated counter");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: t */
    public static final TelemetryConfig m26224t() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("pgs_experiment_enrollment", C7223q0.m30234g(TelemetryBackend.EVENT_INGEST, TelemetryBackend.POINTS));
        aVar.mo24358b(2026, 6, 24);
        aVar.mo24357a("PGS experiment enrollment with BTID");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: u */
    public static final TelemetryConfig m26225u() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("pgs_experiment_startup", C7223q0.m30234g(TelemetryBackend.EVENT_INGEST, TelemetryBackend.POINTS));
        aVar.mo24358b(2026, 6, 24);
        aVar.mo24357a("PGS experiment dice roll at startup");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: v */
    public static final TelemetryConfig m26226v() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("pgs_grant_achievement_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 4, 15);
        aVar.mo24357a("PGS grant achievement counter");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: w */
    public static final TelemetryConfig m26227w() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("pgs_replicator_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 4, 15);
        aVar.mo24357a("PGS replicator counter");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: x */
    public static final TelemetryConfig m26228x() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("pgs_streak_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 4, 1);
        aVar.mo24357a("PGS streak counter");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: g */
    public final TelemetryConfig m26229g() {
        return (TelemetryConfig) pgsAuthenticatedCounter.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final TelemetryConfig m26230h() {
        return (TelemetryConfig) pgsExperimentEnrollmentEvent.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final TelemetryConfig m26231i() {
        return (TelemetryConfig) pgsExperimentStartupEvent.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final TelemetryConfig m26232j() {
        return (TelemetryConfig) pgsGrantAchievementCounter.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final TelemetryConfig m26233k() {
        return (TelemetryConfig) pgsReplicatorCounter.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final TelemetryConfig m26234l() {
        return (TelemetryConfig) pgsStreakCounter.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final void m26235m(boolean isAuthenticated, @NotNull String localeCountry) {
        Intrinsics.checkNotNullParameter(localeCountry, "localeCountry");
        TelemetryConfig telemetryConfigM26229g = m26229g();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("authenticated", String.valueOf(isAuthenticated));
        bVar.mo24362c("localeCountry", localeCountry);
        C5266c.m24374g(telemetryConfigM26229g, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m26236n(@NotNull String destination, @NotNull String codeName, boolean success) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(codeName, "codeName");
        TelemetryConfig telemetryConfigM26232j = m26232j();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("destination", destination);
        bVar.mo24362c("codeName", codeName);
        bVar.mo24362c("success", String.valueOf(success));
        C5266c.m24374g(telemetryConfigM26232j, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: o */
    public final void m26237o(@NotNull String destination, boolean success) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        TelemetryConfig telemetryConfigM26233k = m26233k();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("destination", destination);
        bVar.mo24362c("success", String.valueOf(success));
        C5266c.m24374g(telemetryConfigM26233k, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m26238p(@NotNull String updateType) {
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        TelemetryConfig telemetryConfigM26234l = m26234l();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c(Payload.TYPE, updateType);
        C5266c.m24374g(telemetryConfigM26234l, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m26239q(long btid, int bucket, @NotNull String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        TelemetryConfig telemetryConfigM26230h = m26230h();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("btid", String.valueOf(btid));
        bVar.mo24362c("bucket", String.valueOf(bucket));
        bVar.mo24362c("group", group);
        C5266c.m24375h(telemetryConfigM26230h, bVar.m24388l());
    }

    /* JADX INFO: renamed from: r */
    public final void m26240r(int bucket, @NotNull String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        TelemetryConfig telemetryConfigM26231i = m26231i();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("bucket", String.valueOf(bucket));
        bVar.mo24362c("group", group);
        C5266c.m24375h(telemetryConfigM26231i, bVar.m24388l());
    }
}
