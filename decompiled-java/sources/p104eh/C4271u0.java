package p104eh;

import android.os.Debug;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryStandardizedField;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.net.URI;
import org.jetbrains.annotations.NotNull;
import p135fn.C5266c;
import p340ok.C9721q;
import p532wh.C12588b;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: eh.u0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u001e#4B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u001b\u0010(\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u001b\u0010+\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!R\u001b\u0010.\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b-\u0010!R\u001b\u00101\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001f\u001a\u0004\b0\u0010!R\u001b\u00103\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b2\u0010!¨\u00065"}, m29992d2 = {"Leh/u0;", BuildConfig.FLAVOR, "<init>", "()V", "Leh/u0$b;", "surface", BuildConfig.FLAVOR, "url", BuildConfig.FLAVOR, "w", "(Leh/u0$b;Ljava/lang/String;)V", "Leh/u0$c;", "outcome", "v", "(Leh/u0$c;)V", "r", "(Ljava/lang/String;)V", "u", "Leh/u0$a;", "closeSource", "q", "(Leh/u0$a;)V", "t", BuildConfig.FLAVOR, "level", "s", "(I)V", "h", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "b", "Lzt/h;", "l", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "urlOpenSourceSurfaceCounter", "c", "k", "urlHandlingCounter", "d", "i", "impressionCounter", "e", "j", "nativeMobileWebOpenCounter", "f", "m", "webClosedCounter", "g", "n", "webViewMemoryOnCloseCounter", "o", "webViewMemoryOnTrimCounter", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4271u0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4271u0 f17558a = new C4271u0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h urlOpenSourceSurfaceCounter = C13941i.m52686a(new Function0() { // from class: eh.n0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4271u0.m20979z();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h urlHandlingCounter = C13941i.m52686a(new Function0() { // from class: eh.o0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4271u0.m20978y();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h impressionCounter = C13941i.m52686a(new Function0() { // from class: eh.p0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4271u0.m20969p();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h nativeMobileWebOpenCounter = C13941i.m52686a(new Function0() { // from class: eh.q0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4271u0.m20977x();
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h webClosedCounter = C13941i.m52686a(new Function0() { // from class: eh.r0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4271u0.m20959A();
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h webViewMemoryOnCloseCounter = C13941i.m52686a(new Function0() { // from class: eh.s0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4271u0.m20960B();
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h webViewMemoryOnTrimCounter = C13941i.m52686a(new Function0() { // from class: eh.t0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4271u0.m20961C();
        }
    });

    /* JADX INFO: renamed from: eh.u0$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m29992d2 = {"Leh/u0$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum a {
        CLOSE_BUTTON("close_button"),
        BACK_BUTTON("back_button"),
        PROGRAMMATIC("programmatic");


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC6361a f17570f = C6362b.m27375a(m20988a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String value;

        a(String str) {
            this.value = str;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: eh.u0$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m29992d2 = {"Leh/u0$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum b {
        BROWSER_SERVICE_BRIDGE("browser_service_bridge"),
        WEB_ACTIVITY("web_activity"),
        WEB_FRAGMENT("web_fragment"),
        WEB_DIALOG_FRAGMENT("web_dialog_fragment"),
        NOTIFICATION_STREAM_ACTIVITY("notification_stream_activity"),
        NOTIFICATION_STREAM_WEB_FRAGMENT("notification_stream_web_fragment"),
        RESET_PASSWORD_ACTIVITY("reset_password_activity"),
        ROBLOX_MODAL_WEB_FRAGMENT("roblox_modal_web_fragment"),
        ROBUX_PREMIUM_DIALOG_FRAGMENT("robux_premium_dialog_fragment"),
        ROBUX_PREMIUM_FRAGMENT("robux_premium_fragment"),
        GENERIC_WEB_FRAGMENT("generic_web_fragment");


        /* JADX INFO: renamed from: n */
        public static final /* synthetic */ InterfaceC6361a f17584n = C6362b.m27375a(m20990a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String value;

        b(String str) {
            this.value = str;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: eh.u0$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m29992d2 = {"Leh/u0$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum c {
        URL_NULL("url_null"),
        ACTIVITY_FINISHING("activity_finishing"),
        NETWORK_DISCONNECTED("network_disconnected"),
        WEB_LINK("web_link"),
        SOCIAL_MEDIA("social_media"),
        PASSWORD_RESET("password_reset"),
        SESSION_EXPIRED("session_expired"),
        PURCHASE("purchase"),
        DEEPLINK_INTERCEPT("deeplink_intercept"),
        FIRST_PARTY_LOAD("first_party_load"),
        SECOND_PARTY_LOAD("second_party_load"),
        THIRD_PARTY_EXTERNAL("third_party_external"),
        DEFAULT_LOAD("default_load");


        /* JADX INFO: renamed from: p */
        public static final /* synthetic */ InterfaceC6361a f17600p = C6362b.m27375a(m20992a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String value;

        c(String str) {
            this.value = str;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: A */
    public static final TelemetryConfig m20959A() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("web_closed_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 6, 11);
        aVar.mo24357a("Counts how many times the user explicitly closes a GenericWebFragment (MOBAPP-2510)");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: B */
    public static final TelemetryConfig m20960B() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("webview_memory_on_close_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 8, 18);
        aVar.mo24357a("Logs memory usage when a WebView is destroyed (dev builds only, MOBAPP-2891)");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: C */
    public static final TelemetryConfig m20961C() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("webview_memory_on_trim_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 8, 18);
        aVar.mo24357a("Logs memory usage when onTrimMemory is triggered (dev builds only, MOBAPP-2891)");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: p */
    public static final TelemetryConfig m20969p() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("webview_impression_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 6, 3);
        aVar.mo24357a("Counter for webview impressions — page fully loaded and visible to the user");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: q */
    public static final void m20970q(@NotNull a closeSource) {
        Intrinsics.checkNotNullParameter(closeSource, "closeSource");
        C9721q.m38942b("WebViewAnalytics", "logCounter(web_closed_counter): closeSource=" + closeSource.getValue());
        TelemetryConfig telemetryConfigM20985m = f17558a.m20985m();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("close_source", closeSource.getValue());
        C5266c.m24374g(telemetryConfigM20985m, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: r */
    public static final void m20971r(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C4271u0 c4271u0 = f17558a;
        String strM20980h = c4271u0.m20980h(url);
        C9721q.m38942b("WebViewAnalytics", "logCounter(webview_impression_counter): url=" + strM20980h);
        TelemetryConfig telemetryConfigM20981i = c4271u0.m20981i();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("url", strM20980h);
        C5266c.m24374g(telemetryConfigM20981i, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: s */
    public static final void m20972s(int level) {
        if (C12588b.m48187a()) {
            Runtime runtime = Runtime.getRuntime();
            long j10 = 1048576;
            long jFreeMemory = (runtime.totalMemory() - runtime.freeMemory()) / j10;
            long jMaxMemory = runtime.maxMemory() / j10;
            long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize() / j10;
            C9721q.m38942b("WebViewAnalytics", "logCounter(webview_memory_on_trim_counter): javaHeap=" + jFreeMemory + "MB native=" + nativeHeapAllocatedSize + "MB max=" + jMaxMemory + "MB trimLevel=" + level);
            TelemetryConfig telemetryConfigM20987o = f17558a.m20987o();
            C5266c c5266c = C5266c.f20809a;
            C5266c.b bVar = new C5266c.b();
            bVar.mo24362c("java_heap_mb", String.valueOf(jFreeMemory));
            bVar.mo24362c("native_heap_mb", String.valueOf(nativeHeapAllocatedSize));
            bVar.mo24362c("java_heap_max_mb", String.valueOf(jMaxMemory));
            bVar.mo24362c("trim_level", String.valueOf(level));
            C5266c.m24374g(telemetryConfigM20987o, bVar.m24388l(), 0.0d, 4, null);
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m20973t() {
        if (C12588b.m48187a()) {
            Runtime runtime = Runtime.getRuntime();
            long j10 = 1048576;
            long jFreeMemory = (runtime.totalMemory() - runtime.freeMemory()) / j10;
            long jMaxMemory = runtime.maxMemory() / j10;
            long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize() / j10;
            C9721q.m38942b("WebViewAnalytics", "logCounter(webview_memory_on_close_counter): javaHeap=" + jFreeMemory + "MB native=" + nativeHeapAllocatedSize + "MB max=" + jMaxMemory + "MB");
            TelemetryConfig telemetryConfigM20986n = f17558a.m20986n();
            C5266c c5266c = C5266c.f20809a;
            C5266c.b bVar = new C5266c.b();
            bVar.mo24362c("java_heap_mb", String.valueOf(jFreeMemory));
            bVar.mo24362c("native_heap_mb", String.valueOf(nativeHeapAllocatedSize));
            bVar.mo24362c("java_heap_max_mb", String.valueOf(jMaxMemory));
            C5266c.m24374g(telemetryConfigM20986n, bVar.m24388l(), 0.0d, 4, null);
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m20974u(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C4271u0 c4271u0 = f17558a;
        String strM20980h = c4271u0.m20980h(url);
        C9721q.m38942b("WebViewAnalytics", "logCounter(native_mobile_web_open_counter): url=" + strM20980h);
        TelemetryConfig telemetryConfigM20982j = c4271u0.m20982j();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("url", strM20980h);
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24374g(telemetryConfigM20982j, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: v */
    public static final void m20975v(@NotNull c outcome) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        C9721q.m38942b("WebViewAnalytics", "logCounter(webview_url_handling_counter): outcome=" + outcome.getValue());
        TelemetryConfig telemetryConfigM20983k = f17558a.m20983k();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("outcome", outcome.getValue());
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24374g(telemetryConfigM20983k, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: w */
    public static final void m20976w(@NotNull b surface, @NotNull String url) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(url, "url");
        C4271u0 c4271u0 = f17558a;
        String strM20980h = c4271u0.m20980h(url);
        C9721q.m38942b("WebViewAnalytics", "logCounter(android_webview_url_open_counter): surface=" + surface.getValue() + " authorityAndPath=" + strM20980h);
        TelemetryConfig telemetryConfigM20984l = c4271u0.m20984l();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("surface", surface.getValue());
        bVar.mo24362c("url", strM20980h);
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24374g(telemetryConfigM20984l, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: x */
    public static final TelemetryConfig m20977x() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("native_mobile_web_open_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 6, 10);
        aVar.mo24357a("Tracks WebView sessions opened via the native openWindow protocol from the C++ engine (MOBAPP-2589)");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: y */
    public static final TelemetryConfig m20978y() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("webview_url_handling_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 6, 10);
        aVar.mo24357a("Tracks the outcome of every URL navigation decision in RobloxWebDialogFragment (MOBAPP-2589)");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: z */
    public static final TelemetryConfig m20979z() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("android_webview_url_open_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 5, 27);
        aVar.mo24357a("Counts WebView opens per surface and URL scheme (MOBAPP-2516)");
        return aVar.m24377d();
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final String m20980h(@NotNull String url) {
        Object objM52691b;
        Object objM52691b2;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(new URI(url));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52697h(objM52691b)) {
            try {
                URI uri = (URI) objM52691b;
                String authority = uri.getAuthority();
                if (authority == null) {
                    throw new IllegalStateException(("URI authority is null for url: " + url).toString());
                }
                String path = uri.getPath();
                if (path == null) {
                    path = BuildConfig.FLAVOR;
                }
                objM52691b2 = C13946n.m52691b(new Pair(authority, StringsKt.m30515q1(path, '/')));
            } catch (Throwable th3) {
                C13946n.Companion companion3 = C13946n.INSTANCE;
                objM52691b2 = C13946n.m52691b(C13947o.m52700a(th3));
            }
        } else {
            objM52691b2 = C13946n.m52691b(objM52691b);
        }
        if (C13946n.m52697h(objM52691b2)) {
            Pair pair = (Pair) objM52691b2;
            objM52691b2 = ((String) pair.m29998a()) + "/" + ((String) pair.m29999b());
        }
        Object objM52691b3 = C13946n.m52691b(objM52691b2);
        Throwable thM52694e = C13946n.m52694e(objM52691b3);
        if (thM52694e == null) {
            String strP1 = StringsKt.m30513p1((String) objM52691b3, '/');
            return strP1.length() == 0 ? "unknown" : strP1;
        }
        C9721q.m38946f("WebViewAnalytics", "Failed to extract authority and path from url", thM52694e);
        return "unknown";
    }

    /* JADX INFO: renamed from: i */
    public final TelemetryConfig m20981i() {
        return (TelemetryConfig) impressionCounter.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final TelemetryConfig m20982j() {
        return (TelemetryConfig) nativeMobileWebOpenCounter.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final TelemetryConfig m20983k() {
        return (TelemetryConfig) urlHandlingCounter.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final TelemetryConfig m20984l() {
        return (TelemetryConfig) urlOpenSourceSurfaceCounter.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final TelemetryConfig m20985m() {
        return (TelemetryConfig) webClosedCounter.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final TelemetryConfig m20986n() {
        return (TelemetryConfig) webViewMemoryOnCloseCounter.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final TelemetryConfig m20987o() {
        return (TelemetryConfig) webViewMemoryOnTrimCounter.getValue();
    }
}
