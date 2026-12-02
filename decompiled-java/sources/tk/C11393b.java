package tk;

import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import org.jetbrains.annotations.NotNull;
import p104eh.C4258o;
import p135fn.C5266c;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tk.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a9\u0010\f\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\"\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {BuildConfig.FLAVOR, "d", "()V", "Leh/o;", BuildConfig.FLAVOR, "widgetType", "Ltk/f;", "widgetAction", "widgetSize", "Ltk/g;", "widgetLocation", "widgetId", "b", "(Leh/o;Ljava/lang/String;Ltk/f;Ljava/lang/String;Ltk/g;Ljava/lang/String;)V", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "a", "Lzt/h;", "c", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "recentlyPlayedActiveWidgetCounter", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11393b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final InterfaceC13940h f41908a = C13941i.m52686a(new Function0() { // from class: tk.a
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C11393b.m44530e();
        }
    });

    /* JADX INFO: renamed from: b */
    public static final void m44527b(@NotNull C4258o c4258o, @NotNull String widgetType, @NotNull EnumC11397f widgetAction, @NotNull String widgetSize, @NotNull EnumC11398g widgetLocation, @NotNull String widgetId) {
        Intrinsics.checkNotNullParameter(c4258o, "<this>");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetAction, "widgetAction");
        Intrinsics.checkNotNullParameter(widgetSize, "widgetSize");
        Intrinsics.checkNotNullParameter(widgetLocation, "widgetLocation");
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        C4258o.m20920c("androidMobileWidgetAction", "widgetAction", C7220p.m30218n(new NameValuePair("widgetType", widgetType), new NameValuePair("widgetAction", widgetAction.name()), new NameValuePair("widgetSize", widgetSize), new NameValuePair("widgetLocation", widgetLocation.name()), new NameValuePair("widgetId", widgetId)), false);
    }

    /* JADX INFO: renamed from: c */
    public static final TelemetryConfig m44528c() {
        return (TelemetryConfig) f41908a.getValue();
    }

    /* JADX INFO: renamed from: d */
    public static final void m44529d() {
        C5266c.m24373f(m44528c(), 0.0d, 2, null);
    }

    /* JADX INFO: renamed from: e */
    public static final TelemetryConfig m44530e() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("recently_played_active_widget_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 4, 15);
        aVar.mo24357a("Counts when device has at least one Recently Played Widget");
        return aVar.m24377d();
    }
}
