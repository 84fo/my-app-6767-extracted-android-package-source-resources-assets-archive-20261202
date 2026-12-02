package p155gk;

import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import p135fn.C5266c;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: gk.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m29992d2 = {"Lgk/b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, PinShortcutHandler.EXTRA_PLACE_ID, BuildConfig.FLAVOR, "d", "(J)V", "e", BuildConfig.FLAVOR, "h", "(J)Ljava/lang/String;", "g", "Lgk/b$a;", "action", "f", "(JLgk/b$a;)V", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "b", "Lzt/h;", "c", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "config", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5936b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C5936b f23035a = new C5936b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h config = C13941i.m52686a(new Function0() { // from class: gk.a
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5936b.m26187b();
        }
    });

    /* JADX INFO: renamed from: gk.b$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m29992d2 = {"Lgk/b$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum a {
        PIN_SHORTCUT_REQUESTED,
        PIN_SHORTCUT_SUCCESSFUL;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC6361a f23040d = C6362b.m27375a(m26194a());
    }

    /* JADX INFO: renamed from: b */
    public static final TelemetryConfig m26187b() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("androidPinnedShortcutAction", C7223q0.m30234g(TelemetryBackend.EVENT_INGEST, TelemetryBackend.POINTS));
        aVar.mo24358b(2026, 8, 7);
        aVar.mo24357a("Tracks Android app shortcut pin request and success actions");
        aVar.mo24359c(Integer.valueOf(C1336h.m7066a().mo7266c2()));
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: c */
    public final TelemetryConfig m26188c() {
        return (TelemetryConfig) config.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m26189d(long placeId) {
        m26191f(placeId, a.PIN_SHORTCUT_REQUESTED);
    }

    /* JADX INFO: renamed from: e */
    public final void m26190e(long placeId) {
        m26191f(placeId, a.PIN_SHORTCUT_SUCCESSFUL);
    }

    /* JADX INFO: renamed from: f */
    public final void m26191f(long placeId, a action) {
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("shortcutId", C1336h.m7066a().mo7249a1() ? f23035a.m26192g(placeId) : f23035a.m26193h(placeId));
        bVar.mo24362c("shortcutAction", action.name());
        C5266c.m24375h(m26188c(), bVar.m24388l());
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final String m26192g(long placeId) {
        return "experience_edp_" + placeId;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final String m26193h(long placeId) {
        return "experience_" + placeId;
    }
}
