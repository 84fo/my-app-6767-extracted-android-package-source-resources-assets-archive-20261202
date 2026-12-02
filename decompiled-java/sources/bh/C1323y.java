package bh;

import al.C0204d;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryStandardizedField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p135fn.C5266c;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: bh.y */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000e\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lbh/y;", "Lal/d$b;", "<init>", "()V", BuildConfig.FLAVOR, "moduleID", "functionName", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "Lzt/h;", "c", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "nativeAndroidHybridModuleCommandCounter", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1323y implements C0204d.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h nativeAndroidHybridModuleCommandCounter = C13941i.m52686a(new Function0() { // from class: bh.x
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C1323y.m6931d();
        }
    });

    /* JADX INFO: renamed from: d */
    public static final TelemetryConfig m6931d() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("NativeAndroidHybridModuleCommandCounter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2025, 10, 22);
        aVar.mo24357a("Counter for commands handle by Hybrid Modules on Android");
        return aVar.m24377d();
    }

    @Override // al.C0204d.b
    /* JADX INFO: renamed from: a */
    public void mo682a(@Nullable String moduleID, @Nullable String functionName) {
        if (moduleID == null && functionName == null) {
            return;
        }
        TelemetryConfig telemetryConfigM6932c = m6932c();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        if (moduleID != null) {
            bVar.mo24362c("moduleId", moduleID);
        }
        if (functionName != null) {
            bVar.mo24362c("functionName", functionName);
        }
        bVar.mo24367h(TelemetryStandardizedField.ADD_OS_INFO);
        C5266c.m24374g(telemetryConfigM6932c, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: c */
    public final TelemetryConfig m6932c() {
        return (TelemetryConfig) this.nativeAndroidHybridModuleCommandCounter.getValue();
    }
}
