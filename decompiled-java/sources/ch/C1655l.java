package ch;

import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryStandardizedField;
import org.jetbrains.annotations.NotNull;
import p135fn.C5266c;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: ch.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lch/b;", "phase", BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "e", "(Lch/b;Ljava/lang/String;)V", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "a", "Lzt/h;", "c", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "getQueryInfoResultConfig", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1655l {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final InterfaceC13940h f6790a = C13941i.m52686a(new Function0() { // from class: ch.k
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C1655l.m9063d();
        }
    });

    /* JADX INFO: renamed from: c */
    public static final TelemetryConfig m9062c() {
        return (TelemetryConfig) f6790a.getValue();
    }

    /* JADX INFO: renamed from: d */
    public static final TelemetryConfig m9063d() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("RewardedVideoGetQueryInfoResult", C7221p0.m30227c(TelemetryBackend.EVENT_INGEST));
        aVar.mo24359c(Integer.valueOf(C1336h.m7066a().mo7246Z5()));
        aVar.mo24358b(2026, 8, 11);
        aVar.mo24357a("Outcome (success / bounded failure reason) of a rewarded-video getQueryInfo attempt");
        return aVar.m24377d();
    }

    /* JADX INFO: renamed from: e */
    public static final void m9064e(EnumC1645b enumC1645b, String str) {
        TelemetryConfig telemetryConfigM9062c = m9062c();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24360a(C7220p.m30218n(TelemetryStandardizedField.ADD_OS_INFO, TelemetryStandardizedField.ADD_UNIVERSE_ID, TelemetryStandardizedField.ADD_PLAY_SESSION_ID, TelemetryStandardizedField.ADD_PLACE_ID));
        bVar.mo24362c("phase", enumC1645b.getValue());
        if (str != null) {
            bVar.mo24362c("result", str);
        }
        C5266c.m24375h(telemetryConfigM9062c, bVar.m24388l());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m9065f(EnumC1645b enumC1645b, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        m9064e(enumC1645b, str);
    }
}
