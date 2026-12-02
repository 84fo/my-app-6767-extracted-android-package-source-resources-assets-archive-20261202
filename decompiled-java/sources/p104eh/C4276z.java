package p104eh;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.os.SystemClock;
import bi.C1336h;
import bi.InterfaceC1337i;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import java.util.function.BooleanSupplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p135fn.C5266c;
import p340ok.C9721q;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: eh.z */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\"\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b$\u0010\u001fJ'\u0010(\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b*\u0010\u001fJ\u000f\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b+\u0010\u001dJ\u0019\u0010.\u001a\u00020\u00112\b\u0010-\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b0\u0010\u001fJ\u0017\u00101\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b1\u0010\u001fR\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010:\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u00106R\u0018\u0010=\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, m29992d2 = {"Leh/z;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Leh/d0;", "l", "(Landroid/content/Context;)Leh/d0;", "Leh/s;", "E", "(Landroid/content/Context;)Leh/s;", BuildConfig.FLAVOR, "v", "()J", "Leh/f0;", "event", BuildConfig.FLAVOR, "s", "(Leh/f0;)V", "Leh/g0;", "u", "(Leh/g0;)V", BuildConfig.FLAVOR, "outcome", "t", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "r", "()Z", "w", "(Landroid/content/Context;)V", "applySharingFilter", "dmaConsented", "z", "(Landroid/content/Context;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "y", "consentRequired", "Leh/a0;", "cache", "A", "(Landroid/content/Context;ZLeh/a0;)V", "x", "F", "Ljava/util/function/BooleanSupplier;", "provider", "G", "(Ljava/util/function/BooleanSupplier;)V", "C", "B", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "b", "Lzt/h;", "p", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "outcomeCounter", "c", "q", "timeToDecisionCounter", "d", "Leh/d0;", "gate", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "trackingOptOutProvider", "f", "Ljava/lang/Boolean;", "buildInScopeOverride", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4276z {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4276z f17604a = new C4276z();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h outcomeCounter = C13941i.m52686a(new Function0() { // from class: eh.t
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4276z.m20997D();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h timeToDecisionCounter = C13941i.m52686a(new Function0() { // from class: eh.u
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4276z.m21000I();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static volatile C4237d0 gate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static volatile Function0<Boolean> trackingOptOutProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public static volatile Boolean buildInScopeOverride;

    /* JADX INFO: renamed from: eh.z$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function1<String, Unit> {
        public a(Object obj) {
            super(1, obj, C4276z.class, "logOutcome", "logOutcome(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m21029d(String p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            ((C4276z) this.receiver).m21026t(p8);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m21029d(str);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: eh.z$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b extends C7265k implements Function0<Boolean> {
        public b(Object obj) {
            super(0, obj, C4276z.class, "readTrackingOptOut", "readTrackingOptOut()Z", 0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((C4276z) this.receiver).m21021F());
        }
    }

    /* JADX INFO: renamed from: eh.z$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c extends C7265k implements Function1<FirebaseOutcomeEvent, Unit> {
        public c(Object obj) {
            super(1, obj, C4276z.class, "logEvent", "logEvent(Lcom/roblox/client/analytics/FirebaseOutcomeEvent;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m21031d(FirebaseOutcomeEvent p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            ((C4276z) this.receiver).m21025s(p8);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FirebaseOutcomeEvent firebaseOutcomeEvent) {
            m21031d(firebaseOutcomeEvent);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: eh.z$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d extends C7265k implements Function1<FirebaseTimeToDecisionEvent, Unit> {
        public d(Object obj) {
            super(1, obj, C4276z.class, "logTimeToDecision", "logTimeToDecision(Lcom/roblox/client/analytics/FirebaseTimeToDecisionEvent;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m21032d(FirebaseTimeToDecisionEvent p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            ((C4276z) this.receiver).m21027u(p8);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FirebaseTimeToDecisionEvent firebaseTimeToDecisionEvent) {
            m21032d(firebaseTimeToDecisionEvent);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: eh.z$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class e extends C7265k implements Function0<Long> {
        public e(Object obj) {
            super(0, obj, C4276z.class, "msSinceProcessStart", "msSinceProcessStart()J", 0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(((C4276z) this.receiver).m21028v());
        }
    }

    /* JADX INFO: renamed from: A */
    public static final void m20994A(@NotNull Context context, boolean consentRequired, @NotNull InterfaceC4231a0 cache) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cache, "cache");
        if (m21015r()) {
            try {
                f17604a.m21022l(context).m20833r(Boolean.valueOf(consentRequired), cache);
            } catch (Throwable th2) {
                C9721q.m38951k("FirebaseConsent", "onEligibilityResolved failed: " + th2);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public static final void m20995B(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (m21015r()) {
            try {
                f17604a.m21022l(context).m20834s();
            } catch (Throwable th2) {
                C9721q.m38951k("FirebaseConsent", "onSessionEnded failed: " + th2);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public static final void m20996C(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (m21015r()) {
            try {
                f17604a.m21022l(context).m20835t();
            } catch (Throwable th2) {
                C9721q.m38951k("FirebaseConsent", "onTrackingOptOutChanged failed: " + th2);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public static final TelemetryConfig m20997D() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("AndroidFirebaseConsentOutcome", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 10, 27);
        aVar.mo24357a("Outcome of the Firebase Analytics sell or share gate");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: G */
    public static final void m20998G(@Nullable final BooleanSupplier provider) {
        trackingOptOutProvider = provider != null ? new Function0() { // from class: eh.y
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C4276z.m20999H(provider));
            }
        } : null;
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m20999H(BooleanSupplier booleanSupplier) {
        return booleanSupplier.getAsBoolean();
    }

    /* JADX INFO: renamed from: I */
    public static final TelemetryConfig m21000I() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("AndroidFirebaseConsentTimeToDecision", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 10, 28);
        aVar.mo24357a("Time from process start to the first Firebase On or Off decision, bucketed");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m21012m() {
        return C1336h.m7066a().mo7354o3();
    }

    /* JADX INFO: renamed from: n */
    public static final FirebaseColdStartInputs m21013n(Context context) {
        return f17604a.m21020E(context);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m21014o() {
        return C1336h.m7066a().mo7117H0();
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m21015r() {
        Boolean bool = buildInScopeOverride;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public static final void m21016w(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (m21015r()) {
            try {
                f17604a.m21022l(context).m20830n();
            } catch (Throwable th2) {
                C9721q.m38951k("FirebaseConsent", "onAppStart failed: " + th2);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m21017x(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (m21015r()) {
            try {
                f17604a.m21022l(context).m20831o();
            } catch (Throwable th2) {
                C9721q.m38951k("FirebaseConsent", "onAttributionBlocked failed: " + th2);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public static final void m21018y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (m21015r()) {
            try {
                f17604a.m21022l(context).m20832p(Boolean.TRUE, null, "backstop");
            } catch (Throwable th2) {
                C9721q.m38951k("FirebaseConsent", "onBackstopResolved failed: " + th2);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m21019z(@NotNull Context context, @Nullable Boolean applySharingFilter, @Nullable Boolean dmaConsented) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (m21015r()) {
            try {
                C4237d0.m20816q(f17604a.m21022l(context), applySharingFilter, dmaConsented, null, 4, null);
            } catch (Throwable th2) {
                C9721q.m38951k("FirebaseConsent", "onConsentResolved failed: " + th2);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final FirebaseColdStartInputs m21020E(Context context) {
        InterfaceC1337i interfaceC1337iM7066a = C1336h.m7066a();
        SharedPreferences sharedPreferences = context.getSharedPreferences("APPS_FLYER_SHARED_PREFS", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return C4230a.m20805c(sharedPreferences, System.currentTimeMillis(), 2592000000L, interfaceC1337iM7066a.mo7132J1(), interfaceC1337iM7066a.mo7142K4());
    }

    /* JADX INFO: renamed from: F */
    public final boolean m21021F() {
        Function0<Boolean> function0 = trackingOptOutProvider;
        if (function0 != null) {
            return function0.invoke().booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final C4237d0 m21022l(final Context context) {
        C4237d0 c4237d0;
        C4237d0 c4237d1 = gate;
        if (c4237d1 != null) {
            return c4237d1;
        }
        synchronized (this) {
            c4237d0 = gate;
            if (c4237d0 == null) {
                Function0 function0 = new Function0() { // from class: eh.v
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C4276z.m21012m());
                    }
                };
                C4251k0 c4251k0 = new C4251k0(context);
                C4276z c4276z = f17604a;
                C4237d0 c4237d2 = new C4237d0(function0, c4251k0, new a(c4276z), new b(c4276z), new Function0() { // from class: eh.w
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C4276z.m21013n(context);
                    }
                }, new c(c4276z), new d(c4276z), new e(c4276z), new Function0() { // from class: eh.x
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C4276z.m21014o());
                    }
                });
                gate = c4237d2;
                c4237d0 = c4237d2;
            }
        }
        return c4237d0;
    }

    /* JADX INFO: renamed from: p */
    public final TelemetryConfig m21023p() {
        return (TelemetryConfig) outcomeCounter.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final TelemetryConfig m21024q() {
        return (TelemetryConfig) timeToDecisionCounter.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final void m21025s(FirebaseOutcomeEvent event) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            TelemetryConfig telemetryConfigM21023p = m21023p();
            C5266c c5266c = C5266c.f20809a;
            C5266c.b bVar = new C5266c.b();
            bVar.mo24362c("outcome", event.getOutcome());
            bVar.mo24362c("geo", event.getGeo());
            bVar.mo24362c("trigger", event.getTrigger());
            objM52691b = C13946n.m52691b(Boolean.valueOf(C5266c.m24374g(telemetryConfigM21023p, bVar.m24388l(), 0.0d, 4, null)));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            C9721q.m38951k("FirebaseConsent", "counter failed for " + event.getOutcome() + ": " + thM52694e);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m21026t(String outcome) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            TelemetryConfig telemetryConfigM21023p = m21023p();
            C5266c c5266c = C5266c.f20809a;
            C5266c.b bVar = new C5266c.b();
            bVar.mo24362c("outcome", outcome);
            objM52691b = C13946n.m52691b(Boolean.valueOf(C5266c.m24374g(telemetryConfigM21023p, bVar.m24388l(), 0.0d, 4, null)));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            C9721q.m38951k("FirebaseConsent", "counter failed for " + outcome + ": " + thM52694e);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m21027u(FirebaseTimeToDecisionEvent event) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            TelemetryConfig telemetryConfigM21024q = m21024q();
            C5266c c5266c = C5266c.f20809a;
            C5266c.b bVar = new C5266c.b();
            bVar.mo24362c("bucket", event.getBucket());
            bVar.mo24362c("state", event.getState());
            bVar.mo24362c("trigger", event.getTrigger());
            objM52691b = C13946n.m52691b(Boolean.valueOf(C5266c.m24374g(telemetryConfigM21024q, bVar.m24388l(), 0.0d, 4, null)));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            C9721q.m38951k("FirebaseConsent", "time to decision counter failed: " + thM52694e);
        }
    }

    /* JADX INFO: renamed from: v */
    public final long m21028v() {
        return C7285d.m30409d(SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime(), 0L);
    }
}
